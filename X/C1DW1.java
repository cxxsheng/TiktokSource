package X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.Display;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.RelatedVideoEnterParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.model.router.MediumVideoRelatedParams;
import com.ss.ugc.aweme.FakeHorizontalStruct;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DW1, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DW1 {
    @JvmStatic
    public static final float LJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return LJFF(aweme) / LIZJ(aweme);
    }

    @JvmStatic
    public static final boolean LJIIIZ(Aweme aweme) {
        if (aweme == null || aweme.fakeHorizontalInfo == null) {
            return false;
        }
        return true;
    }

    public static boolean LJIIL(Context context) {
        Configuration configuration;
        Resources resources;
        C1670630tT0 c1670630tT0 = C1670630tT0.LIZ;
        FragmentActivity fragmentActivityLIZ = C300640Bjf.LIZ(context);
        if (fragmentActivityLIZ != null && (resources = fragmentActivityLIZ.getResources()) != null) {
            configuration = resources.getConfiguration();
        } else {
            configuration = null;
        }
        c1670630tT0.getClass();
        return C1670630tT0.LIZ(configuration);
    }

    public static int LIZJ(Aweme aweme) {
        Integer numValueOf;
        FakeHorizontalStruct fakeHorizontalStruct = aweme.fakeHorizontalInfo;
        if (fakeHorizontalStruct != null) {
            double dLJ = C0G0D.LJ(Double.valueOf(fakeHorizontalStruct.bottom)) - C0G0D.LJ(Double.valueOf(fakeHorizontalStruct.top));
            Video video = aweme.getVideo();
            if (video != null) {
                numValueOf = Integer.valueOf(video.getHeight());
            } else {
                numValueOf = null;
            }
            return (int) (dLJ * C0G0D.LJI(numValueOf));
        }
        return 0;
    }

    public static float LJFF(Aweme aweme) {
        Integer numValueOf;
        FakeHorizontalStruct fakeHorizontalStruct = aweme.fakeHorizontalInfo;
        if (fakeHorizontalStruct != null) {
            double dLJ = C0G0D.LJ(Double.valueOf(fakeHorizontalStruct.right)) - C0G0D.LJ(Double.valueOf(fakeHorizontalStruct.left));
            Video video = aweme.getVideo();
            if (video != null) {
                numValueOf = Integer.valueOf(video.getWidth());
            } else {
                numValueOf = null;
            }
            return (float) (dLJ * C0G0D.LJI(numValueOf));
        }
        return 0.0f;
    }

    @JvmStatic
    public static final boolean LJIIJ(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        Integer num = aweme.horizontalType;
        if (num == null) {
            Video video = aweme.getVideo();
            if (video == null) {
                return false;
            }
            int width = video.getWidth();
            Video video2 = aweme.getVideo();
            if (video2 == null || width <= video2.getHeight()) {
                return false;
            }
            return true;
        }
        if (num.intValue() != 1) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final float LJIIJJI(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getVideo() != null) {
            return r2.getWidth() / r2.getHeight();
        }
        if (!LJIIJ(aweme) && !LJIIIZ(aweme)) {
            return 0.5625f;
        }
        return 1.7777778f;
    }

    public static boolean LJIILIIL(Context context) {
        Display defaultDisplay;
        FragmentActivity fragmentActivityLIZ = C300640Bjf.LIZ(context);
        if (fragmentActivityLIZ != null) {
            try {
                WindowManager windowManager = fragmentActivityLIZ.getWindowManager();
                if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
                    int rotation = defaultDisplay.getRotation();
                    if (rotation != 1 && rotation != 3) {
                        return false;
                    }
                    return true;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.vid181", "islan2", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static int LJII(Context context) {
        float fLIZLLL;
        Intrinsics.checkNotNullParameter(context, "context");
        C1DW4 c1dw4 = C1DW4.LIZIZ;
        if (c1dw4.LIZIZ()) {
            fLIZLLL = c1dw4.LIZLLL();
        } else {
            fLIZLLL = 1.0f;
        }
        AhaUtil.Companion.getClass();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        int iLIZIZ = C553640Lgl.LIZIZ(appContextManager.getApplicationContext());
        int iLIZ = C553640Lgl.LIZ(appContextManager.getApplicationContext());
        if (!LJIILIIL(context) && !LJIIL(context)) {
            return Math.min(iLIZIZ, iLIZ);
        }
        return (int) (Math.max(iLIZIZ, iLIZ) * fLIZLLL);
    }

    @JvmStatic
    public static final float LJI(Context context, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        return LIZIZ(context, aweme);
    }

    public static int LIZ(Context context, Aweme aweme) {
        if (C1DW4.LIZIZ.LIZIZ() && LJIILIIL(context)) {
            return Math.max((LJII(context) * 2) / 3, LIZIZ(context, aweme));
        }
        if (LJIIL(context)) {
            return Math.max((LJII(context) * 2) / 3, LIZIZ(context, aweme));
        }
        return (LJII(context) * 8) / 7;
    }

    public static int LIZLLL(Context context, Aweme aweme) {
        float fFloatValue;
        int iLIZ = LIZ(context, aweme);
        int iLIZIZ = LIZIZ(context, aweme);
        float fLJFF = LJFF(aweme);
        int iLIZJ = LIZJ(aweme);
        Float fValueOf = Float.valueOf(0.0f);
        fValueOf.floatValue();
        int iLJII = 0;
        if (iLIZJ == 0) {
            fFloatValue = fValueOf.floatValue();
        } else {
            fFloatValue = fLJFF / iLIZJ;
        }
        if (fFloatValue > 0.0f) {
            iLJII = (int) (LJII(context) / fFloatValue);
        }
        return Math.min(Math.max(iLJII, iLIZIZ), iLIZ);
    }

    @JvmStatic
    public static final int LJIIIIZZ(Context context, Aweme aweme) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (LJIIJ(aweme)) {
            int iLIZIZ = LIZIZ(context, aweme);
            int iLIZ = LIZ(context, aweme);
            int iLJII = (int) (LJII(context) / LJIIJJI(aweme));
            if (iLJII >= iLIZIZ) {
                if (iLIZIZ <= iLJII && iLJII <= iLIZ) {
                    return iLJII;
                }
                return iLIZ;
            }
            return iLIZIZ;
        }
        if (LJIIIZ(aweme)) {
            return LIZLLL(context, aweme);
        }
        return LIZ(context, aweme);
    }

    public static int LIZIZ(Context context, Aweme aweme) {
        int iLJII;
        float fLJII;
        Intent intent;
        RelatedVideoEnterParams relatedVideoEnterParamsLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if ((C1DW4.LIZIZ.LIZIZ() && LJIILIIL(context)) || LJIIL(context)) {
            int iLJII2 = LJII(context);
            return (int) (iLJII2 / 1.7777778f);
        }
        FragmentActivity fragmentActivityLIZ = C300640Bjf.LIZ(context);
        Boolean boolValueOf = null;
        if (fragmentActivityLIZ != null && (intent = fragmentActivityLIZ.getIntent()) != null && (relatedVideoEnterParamsLIZ = C0XIT.LIZ(intent)) != null) {
            MediumVideoRelatedParams mediumVideoRelatedParamsLJI = relatedVideoEnterParamsLIZ.LJI();
            if (mediumVideoRelatedParamsLJI != null) {
                boolValueOf = Boolean.valueOf(mediumVideoRelatedParamsLJI.LIZ());
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && !LJIIJ(aweme) && !LJIIIZ(aweme)) {
                fLJII = LJII(context) / 1.3333334f;
            } else {
                iLJII = LJII(context);
                fLJII = iLJII / 1.7777778f;
            }
        } else {
            iLJII = LJII(context);
            fLJII = iLJII / 1.7777778f;
        }
        return (int) fLJII;
    }
}
