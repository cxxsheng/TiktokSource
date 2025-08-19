package X;

import android.app.Activity;
import android.graphics.Point;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bje, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C300630Bje {
    public static final List<WeakReference<View>> LIZ = new ArrayList();

    public static void LIZ(View view) {
        if (view != null && view.getId() == R.id.b_j_res_0x7f0a12b1) {
            ((ArrayList) LIZ).add(new WeakReference(view));
        }
        if (!(view instanceof ViewGroup)) {
            return;
        }
        try {
            int childCount = ((ViewGroup) view).getChildCount();
            for (int i = 0; i < childCount; i++) {
                LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) view, i));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.off18", "fintarvie", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static int LIZIZ(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (systemService instanceof WindowManager) {
            ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics);
        }
        Pair pair = TuplesKt.to(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels));
        return Math.min(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
    }

    public static float LIZJ(Activity context, String enterFrom) {
        float f;
        int measuredHeight;
        View viewFindViewById;
        int i;
        float fDip2Px;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (Intrinsics.areEqual(enterFrom, "general_search")) {
            f = 30.0f;
        } else if (Intrinsics.areEqual(enterFrom, "challenge")) {
            f = 86.0f;
        } else {
            f = 10.0f;
        }
        ArrayList arrayList = (ArrayList) LIZ;
        arrayList.clear();
        LIZ(context.findViewById(android.R.id.content));
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            measuredHeight = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            View view = (View) ((Reference) next).get();
            if (view != null && view.isShown() && view.getWidth() > 0 && view.getHeight() > 0) {
                arrayList2.add(next);
            }
        }
        if ((!arrayList2.isEmpty()) && ((Reference) arrayList2.get(0)).get() != null) {
            viewFindViewById = (View) ((Reference) arrayList2.get(0)).get();
        } else {
            viewFindViewById = context.findViewById(R.id.b_j_res_0x7f0a12b1);
        }
        Point point = new Point();
        Object systemService = context.getSystemService("window");
        boolean z = systemService instanceof WindowManager;
        if (z) {
            ((WindowManager) systemService).getDefaultDisplay().getRealSize(point);
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (z) {
            ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics);
        }
        if (Build.VERSION.SDK_INT > 29) {
            i = displayMetrics.heightPixels;
        } else {
            i = point.y;
        }
        if (viewFindViewById != null && viewFindViewById.getBottom() != 0) {
            int bottom = i - viewFindViewById.getBottom();
            View viewFindViewById2 = context.findViewById(R.id._00y_res_0x7f0aafb6);
            if (viewFindViewById2 != null) {
                measuredHeight = viewFindViewById2.getMeasuredHeight();
            }
            return (bottom - measuredHeight) + UIUtils.dip2Px(context, f);
        }
        int statusBarHeight = StatusBarUtils.getStatusBarHeight(context);
        int navigationBarHeight = ScreenUtils.getNavigationBarHeight(context);
        int i2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().heightPixels;
        int i3 = statusBarHeight + i2;
        if (i == i3 + navigationBarHeight) {
            i2 = i3;
        } else if (i != navigationBarHeight + i2) {
            i2 = i;
        }
        float fDip2Px2 = (i - i2) + UIUtils.dip2Px(context, f);
        if (viewFindViewById != null) {
            fDip2Px = UIUtils.dip2Px(context, 58.0f);
        } else {
            fDip2Px = 0.0f;
        }
        return fDip2Px2 + fDip2Px;
    }
}
