package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wu0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C842130Wu0 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ(Context context) {
        int iLIZIZ = LIZIZ(context);
        if (iLIZIZ != 0 && iLIZIZ != 8) {
            return false;
        }
        return true;
    }

    public static void LJFF(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getVisibility() != 0) {
            view.setVisibility(0);
        }
    }

    public static boolean LIZLLL(Integer num) {
        if (num != null) {
            if (num.intValue() == 0 || num.intValue() == 8) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LJ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getVisibility() != 8) {
            view.setVisibility(8);
        }
    }

    public static void LIZ(View view) {
        ViewGroup viewGroup;
        if (view != null && view.getParent() != null) {
            ViewParent parent = view.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.pl.ut.vid67", "detachFromParent$aweme_classroom_release", "java/lang/Exception", ProfileManager.VERSION);
                    C844080Wx9.LIZJ("EPVideoPlayer", e);
                }
            }
        }
    }

    public static int LIZIZ(Context context) {
        WindowManager windowManager;
        try {
            Activity activityLJI = LJI(context);
            if (activityLJI != null && (windowManager = activityLJI.getWindowManager()) != null) {
                int rotation = windowManager.getDefaultDisplay().getRotation();
                if (rotation != 0) {
                    if (rotation != 1) {
                        if (rotation != 2) {
                            if (rotation != 3) {
                                return -1;
                            }
                            return 8;
                        }
                        return 9;
                    }
                    return 0;
                }
                return 1;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.pl.ut.vid67", "getCurrentOrientation$aweme_classroom_release", "java/lang/Exception", ProfileManager.VERSION);
        }
        return -1;
    }

    public static Activity LJI(Context context) {
        if (context == null) {
            return null;
        }
        if (Activity.class.isInstance(context)) {
            return (Activity) context;
        }
        if (!ContextWrapper.class.isInstance(context)) {
            return null;
        }
        return LJI(((ContextWrapper) context).getBaseContext());
    }
}
