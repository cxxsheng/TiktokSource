package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dvg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C359050Dvg {
    public static final int[] LIZ = new int[2];
    public static final Point LIZIZ = new Point();
    public static int LIZJ = -1;
    public static int LIZLLL = -1;
    public static final int[] LJ = new int[2];
    public static int[] LJFF;
    public static int[] LJI;

    public static boolean LIZIZ(int i, View view) {
        Activity activity;
        WindowManager windowManager;
        Display defaultDisplay;
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getVisibility() != 0) {
            return false;
        }
        try {
            int[] iArr = LIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            int i2 = iArr[0];
            int i3 = iArr[1];
            int measuredWidth = view.getMeasuredWidth() + i2;
            int measuredHeight = view.getMeasuredHeight() + i3;
            if (LIZLLL < 0 || LIZJ < 0) {
                Context context = view.getContext();
                if ((context instanceof Activity) && (activity = (Activity) context) != null && (windowManager = activity.getWindowManager()) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
                    defaultDisplay.getSize(LIZIZ);
                }
                Point point = LIZIZ;
                LIZJ = point.x;
                LIZLLL = point.y;
            }
            int i4 = (i2 + measuredWidth) / 2;
            int i5 = (i3 + measuredHeight) / 2;
            int i6 = -view.getMeasuredWidth();
            int measuredWidth2 = LIZJ + view.getMeasuredWidth();
            int i7 = -view.getMeasuredHeight();
            int measuredHeight2 = (LIZLLL - i) + view.getMeasuredHeight();
            if (i4 <= i6 || i4 >= measuredWidth2 || i5 <= i7 || i5 >= measuredHeight2) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.ite1.pro261", "isvisoscr", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static int[] LIZ(RecyclerView recyclerView, int i) {
        int[] iArr;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            iArr = LJ;
            iArr[0] = linearLayoutManager.findFirstVisibleItemPosition();
            iArr[1] = linearLayoutManager.findLastVisibleItemPosition();
        } else if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager2 = (LinearLayoutManager) layoutManager;
            iArr = LJ;
            iArr[0] = linearLayoutManager2.findFirstVisibleItemPosition();
            iArr[1] = linearLayoutManager2.findLastVisibleItemPosition();
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            int[] iArr2 = LJFF;
            if (iArr2 == null || iArr2.length != staggeredGridLayoutManager.getSpanCount()) {
                iArr2 = new int[staggeredGridLayoutManager.getSpanCount()];
            }
            LJFF = iArr2;
            int[] iArr3 = LJI;
            if (iArr3 == null || iArr3.length != staggeredGridLayoutManager.getSpanCount()) {
                iArr3 = new int[staggeredGridLayoutManager.getSpanCount()];
            }
            LJI = iArr3;
            staggeredGridLayoutManager.findFirstVisibleItemPositions(LJFF);
            staggeredGridLayoutManager.findLastVisibleItemPositions(LJI);
            int[] iArr4 = LJFF;
            Intrinsics.checkNotNull(iArr4);
            int[] iArr5 = LJI;
            Intrinsics.checkNotNull(iArr5);
            int i4 = iArr4[0];
            int i5 = iArr5[0];
            int length = iArr4.length;
            for (int i6 = 1; i6 < length; i6++) {
                int i7 = iArr4[i6];
                if (i4 > i7) {
                    i4 = i7;
                }
            }
            int length2 = iArr5.length;
            for (int i8 = 1; i8 < length2; i8++) {
                int i9 = iArr5[i8];
                if (i5 < i9) {
                    i5 = i9;
                }
            }
            iArr = LJ;
            iArr[0] = i4;
            iArr[1] = i5;
        } else {
            iArr = null;
        }
        if (iArr != null && iArr.length >= 2 && layoutManager != null) {
            if (C083500Cw.LIZ && (i2 = iArr[0]) >= 0 && (i3 = iArr[1]) >= 0 && i2 <= i3) {
                System.nanoTime();
                int i10 = iArr[0];
                int i11 = iArr[1];
                while (i10 <= i11 && i10 <= iArr[1]) {
                    View viewFindViewByPosition = layoutManager.findViewByPosition(i10);
                    if (viewFindViewByPosition == null || LIZIZ(i, viewFindViewByPosition)) {
                        break;
                    }
                    i10++;
                }
                while (i10 <= i11 && i11 >= iArr[0]) {
                    View viewFindViewByPosition2 = layoutManager.findViewByPosition(i11);
                    if (viewFindViewByPosition2 == null || LIZIZ(i, viewFindViewByPosition2)) {
                        break;
                    }
                    i11--;
                }
                if (i10 <= iArr[1] && i11 >= iArr[0] && i10 <= i11) {
                    iArr[0] = i10;
                    iArr[1] = i11;
                } else {
                    iArr[0] = -1;
                    iArr[1] = -1;
                }
                System.nanoTime();
                return iArr;
            }
            return iArr;
        }
        int[] iArr6 = LJ;
        iArr6[0] = -1;
        iArr6[1] = -1;
        return iArr6;
    }
}
