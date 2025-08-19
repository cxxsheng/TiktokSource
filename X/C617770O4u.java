package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O4u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C617770O4u {
    public static boolean LIZJ(View view) {
        if (view.getAlpha() >= 1.0f && view.getBackground() != null && view.getBackground().getOpacity() != -2 && view.getBackground().getOpacity() != -3 && view.getBackground().getAlpha() >= 255) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(Rect rect, View view) {
        try {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            int width = view.getWidth() + i;
            int height = view.getHeight() + i2;
            if (i <= rect.left && width >= rect.right && i2 <= rect.top && height >= rect.bottom) {
                return true;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.pri.av.ut.cov9", "iscov", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }

    public static boolean LIZLLL(Rect rect, View view) {
        if (view instanceof ViewGroup) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(view);
            while (!linkedList.isEmpty()) {
                ViewGroup viewGroup = (ViewGroup) linkedList.removeFirst();
                if (viewGroup.getChildCount() == 0) {
                    return false;
                }
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt instanceof ViewGroup) {
                        linkedList.add(childAt);
                    }
                }
                Intrinsics.checkNotNull(viewGroup);
                if (LIZ(rect, viewGroup) && !LIZJ(viewGroup)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean LIZIZ(View view, View view2, View view3) {
        boolean zLIZLLL = false;
        if (view != null) {
            try {
                Rect rect = new Rect();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(view, rect);
                if (rect.isEmpty()) {
                    return false;
                }
                if (!LIZ(rect, view2) || LIZJ(view2)) {
                    if (!LIZ(rect, view2)) {
                        return false;
                    }
                    if (!LIZ(rect, view3) || LIZJ(view3)) {
                        if (!LIZ(rect, view3)) {
                            return false;
                        }
                        zLIZLLL = LIZLLL(rect, view3);
                        return zLIZLLL;
                    }
                }
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.co.pri.av.ut.cov9", "iscov6bnepag", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return zLIZLLL;
    }
}
