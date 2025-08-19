package X;

import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18Vi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21337118Vi {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Aweme aweme) {
        if (aweme == null) {
            return "UnKnown";
        }
        if (CommonAdDataBaseUtils.LJJJIL(aweme)) {
            return "Bid";
        }
        return "Brand";
    }

    public static String LIZIZ(Aweme aweme) {
        if (aweme == null) {
            return "UnKnown";
        }
        if (CommonAdDataBaseUtils.LJJLIIJ(aweme)) {
            return "TopLive";
        }
        return "TopView";
    }

    public static boolean LIZJ(Aweme aweme) {
        long jLongValue;
        AwemeRawAd awemeRawAdLIZIZ;
        JSONObject logExtraJSONObject;
        Long brandNonStdProjectId;
        if (!CommonAdDataBaseUtils.LJLJJL(aweme)) {
            if (aweme != null) {
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ2 != null && (brandNonStdProjectId = awemeRawAdLIZIZ2.getBrandNonStdProjectId()) != null) {
                    jLongValue = brandNonStdProjectId.longValue();
                } else {
                    jLongValue = -1;
                }
                if (jLongValue <= 0 && (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (logExtraJSONObject = awemeRawAdLIZIZ.getLogExtraJSONObject()) == null || logExtraJSONObject.optLong("brand_nonstd_project_id") <= 0)) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public static void LJ(String splashState, Aweme aweme, Boolean bool, int i) {
        if ((i & 2) != 0) {
            aweme = null;
        }
        if ((i & 4) != 0) {
            bool = null;
        }
        Intrinsics.checkNotNullParameter(splashState, "splashState");
        ThreadUtils.LIZIZ(new RunnableC21337018Vh(splashState, aweme, bool, null));
    }

    public static void LIZLLL(SplashPublicLifecycleVM splashPublicLifecycleVM, Aweme aweme, Boolean bool, boolean z) {
        String str;
        String strLIZ;
        boolean zLIZJ;
        String aid;
        Boolean bool2 = Boolean.TRUE;
        String str2 = "NormalSplash";
        if (Intrinsics.areEqual(bool, bool2)) {
            splashPublicLifecycleVM.LIZIZ.setValue(new C21337418Vl(true, z, LIZ(aweme), LIZIZ(aweme), null, 16));
        } else {
            splashPublicLifecycleVM.LIZJ.setValue(new C21337318Vk(true, "NormalSplash", 4));
        }
        C1673830tYA<C21337218Vj> c1673830tYA = splashPublicLifecycleVM.LIZ;
        if (Intrinsics.areEqual(bool, bool2) && z) {
            str = "FadingOut";
        } else {
            str = "Showing";
        }
        if (Intrinsics.areEqual(bool, bool2)) {
            str2 = "TopView";
        }
        if (Intrinsics.areEqual(bool, bool2)) {
            strLIZ = LIZ(aweme);
        } else {
            strLIZ = "Brand";
        }
        if (Intrinsics.areEqual(bool, bool2)) {
            zLIZJ = LIZJ(aweme);
        } else {
            zLIZJ = false;
        }
        c1673830tYA.setValue(new C21337218Vj(str, str2, strLIZ, zLIZJ));
        SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSplashShowing, ");
        sb.append(bool);
        sb.append(' ');
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(' ');
        sb.append(LIZ(aweme));
        sb.append(' ');
        sb.append(LIZIZ(aweme));
        splashAdLogger.i("SplashPublicLifecycle", StringBuilderCache.release(sb));
    }
}
