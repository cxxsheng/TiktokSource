package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Objects;

/* renamed from: X.19Ys, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21600719Ys {
    public static int LIZ;
    public static int LIZIZ;

    public static boolean LJFF(int i) {
        return i == 0 || i == 6 || i == 8 || i == 11;
    }

    public static boolean LJI(int i) {
        return i == 1 || i == 7 || i == 9 || i == 12;
    }

    public static Activity LIZIZ(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    public static int LIZJ(Context context) {
        WindowManager windowManager;
        try {
            Activity activityLIZ = C21600619Yr.LIZ(context);
            if (activityLIZ != null && (windowManager = activityLIZ.getWindowManager()) != null) {
                int rotation = windowManager.getDefaultDisplay().getRotation();
                if (rotation == 0) {
                    return 1;
                }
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
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.videoshop.ut.VideoUIUtils", "getCurrentOrientation", "java/lang/Exception", ProfileManager.VERSION);
        }
        return -1;
    }

    public static void LIZ(View view) {
        if (view != null && view.getParent() != null) {
            ViewParent parent = view.getParent();
            if (!(parent instanceof ViewGroup)) {
                Objects.toString(view.getContext());
                Objects.toString(parent);
                return;
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.videoshop.ut.VideoUIUtils", "ensureDetachFromParent", "java/lang/Exception", ProfileManager.VERSION);
                Logger.throwException(e);
                Objects.toString(view.getContext());
                Objects.toString(parent);
            }
            ViewParent parent2 = view.getParent();
            if (parent2 instanceof ViewGroup) {
                try {
                    ((ViewGroup) parent2).endViewTransition(view);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent2, view);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.videoshop.ut.VideoUIUtils", "ensureDetachFromParent", "java/lang/Exception", ProfileManager.VERSION);
                    Logger.throwException(e2);
                    Objects.toString(view.getContext());
                    Objects.toString(parent2);
                }
            }
        }
    }

    public static int LIZLLL(Context context) {
        int iMax = 0;
        if (context == null) {
            return 0;
        }
        if (LIZ <= 0) {
            try {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                Activity activityLIZIZ = LIZIZ(context);
                if (activityLIZIZ != null) {
                    activityLIZIZ.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
                } else {
                    displayMetrics = context.getResources().getDisplayMetrics();
                    if (displayMetrics == null) {
                    }
                    LIZ = iMax;
                }
                iMax = Math.max(displayMetrics.heightPixels, displayMetrics.widthPixels);
                LIZ = iMax;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.videoshop.ut.VideoUIUtils", "gscrhe", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return LIZ;
    }

    public static int LJ(Context context) {
        int iMin = 0;
        if (context == null) {
            return 0;
        }
        if (LIZIZ <= 0) {
            try {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                Activity activityLIZIZ = LIZIZ(context);
                if (activityLIZIZ != null) {
                    activityLIZIZ.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
                } else {
                    displayMetrics = context.getResources().getDisplayMetrics();
                    if (displayMetrics == null) {
                    }
                    LIZIZ = iMin;
                }
                iMin = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
                LIZIZ = iMin;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.videoshop.ut.VideoUIUtils", "gscrwid1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return LIZIZ;
    }
}
