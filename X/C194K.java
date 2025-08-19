package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.ab.SlideBackExperiment;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.FollowModelHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeNationalTask;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.194K, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C194K {
    public final C146D LIZ;
    public final Function0<Long> LIZIZ;

    public final Aweme LIZIZ() {
        return this.LIZ.getAweme();
    }

    public final boolean LJI() {
        String type;
        AwemeRawAd awemeRawAdLIZLLL = LIZLLL();
        if (awemeRawAdLIZLLL == null || (type = awemeRawAdLIZLLL.getType()) == null || !type.equals("live_appoint")) {
            return false;
        }
        return true;
    }

    public final boolean LJII() {
        if (LIZIZ() != null) {
            Lazy lazy = FollowModelHelper.LIZ;
            Aweme awemeLIZIZ = LIZIZ();
            Intrinsics.checkNotNull(awemeLIZIZ);
            if (!TextUtils.isEmpty(FollowModelHelper.LIZ(awemeLIZIZ))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final AwemeRawAd LIZLLL() {
        Aweme awemeLIZIZ;
        AwemeNationalTask awemeNationalTask;
        Aweme awemeLIZIZ2 = LIZIZ();
        if (awemeLIZIZ2 != null && AwemeRawAdExtensions.LIZIZ(awemeLIZIZ2) != null) {
            Aweme awemeLIZIZ3 = LIZIZ();
            if (awemeLIZIZ3 == null) {
                return null;
            }
            return AwemeRawAdExtensions.LIZIZ(awemeLIZIZ3);
        }
        if (!LJIIIIZZ() || (awemeLIZIZ = LIZIZ()) == null || (awemeNationalTask = awemeLIZIZ.getAwemeNationalTask()) == null) {
            return null;
        }
        return awemeNationalTask.getLiveAppointment();
    }

    public final boolean LJFF() {
        AwemeRawAd awemeRawAdLIZLLL = LIZLLL();
        List<AdLynxContainerModel> adLynxContainerModel = null;
        if (awemeRawAdLIZLLL != null) {
            adLynxContainerModel = awemeRawAdLIZLLL.getAdLynxContainerModel();
        }
        if (adLynxContainerModel != null) {
            for (Object obj : adLynxContainerModel) {
                AdLynxContainerModel adLynxContainerModel2 = (AdLynxContainerModel) obj;
                if (adLynxContainerModel2.getLynxType() == 5 || adLynxContainerModel2.getLynxType() == 13) {
                    if (obj != null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean LJIIIIZZ() {
        Aweme awemeLIZIZ;
        AwemeNationalTask awemeNationalTask;
        Aweme awemeLIZIZ2 = LIZIZ();
        if (awemeLIZIZ2 != null && awemeLIZIZ2.getAwemeNationalTask() != null && (awemeLIZIZ = LIZIZ()) != null && (awemeNationalTask = awemeLIZIZ.getAwemeNationalTask()) != null && awemeNationalTask.getLiveAppointment() != null) {
            return true;
        }
        return false;
    }

    public final int LJ() {
        int showButtonSeconds;
        if (SlideBackExperiment.LIZ(this.LIZ, true)) {
            return 1000;
        }
        C191Y c191yLIZ = C1569790qqM.LIZ(this.LIZ.getFragment());
        AwemeRawAd awemeRawAdLIZLLL = LIZLLL();
        if (awemeRawAdLIZLLL != null) {
            showButtonSeconds = awemeRawAdLIZLLL.getShowButtonSeconds();
        } else {
            showButtonSeconds = 0;
        }
        if (c191yLIZ != null && c191yLIZ.Yk1() && c191yLIZ.e.LJII > 0) {
            showButtonSeconds -= c191yLIZ.c;
        }
        int iLongValue = (int) ((showButtonSeconds * 1000) - this.LIZIZ.invoke().longValue());
        if (iLongValue < 0) {
            return 0;
        }
        return iLongValue;
    }

    public static String LIZJ(String str) {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("button_info");
            if (jSONObjectOptJSONObject != null) {
                return jSONObjectOptJSONObject.optString("live_group_id");
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.lok.con2.mig4.lynxbtn.LynxBtnHelper", "glivgrid", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public final boolean LIZ(C21615119bm adViewController) {
        AwemeRawAd awemeRawAdLIZIZ;
        String eventType;
        Integer numValueOf;
        AwemeRawAd awemeRawAdLIZIZ2;
        Intrinsics.checkNotNullParameter(adViewController, "adViewController");
        Aweme awemeLIZIZ = LIZIZ();
        if (awemeLIZIZ == null) {
            return false;
        }
        if (!adViewController.hasLandPage() && !adViewController.hasAdPhone() && (((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZIZ)) == null || !Intrinsics.areEqual("follow", awemeRawAdLIZIZ.getType())) && !CommonAdDataBaseUtils.LJJZ(awemeLIZIZ))) {
            AwemeNationalTask awemeNationalTask = awemeLIZIZ.getAwemeNationalTask();
            String openUrl = null;
            if ((awemeNationalTask == null || awemeNationalTask.getLiveAppointment() == null) && ((!CommonAdDataBaseUtils.LJJJJL(awemeLIZIZ) || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLIZIZ)) == null || awemeRawAdLIZIZ2.getLynxRawData() == null) && !AwemeRawAdExtensions.LJIILLIIL(awemeLIZIZ))) {
                C146D c146d = this.LIZ;
                if (c146d != null) {
                    eventType = c146d.getEventType();
                } else {
                    eventType = null;
                }
                if (!C193I.LJIIJJI(eventType)) {
                    return false;
                }
                AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(awemeLIZIZ);
                if (awemeRawAdLIZIZ3 != null) {
                    numValueOf = Integer.valueOf(awemeRawAdLIZIZ3.getLocalAssetType());
                } else {
                    numValueOf = null;
                }
                if (C0G0D.LJI(numValueOf) <= 0 || !C877410YNk.LJIILJJIL(AwemeRawAdExtensions.LIZIZ(awemeLIZIZ))) {
                    return false;
                }
                AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(awemeLIZIZ);
                if (awemeRawAdLIZIZ4 != null) {
                    openUrl = awemeRawAdLIZIZ4.getOpenUrl();
                }
                if (!StringExtKt.isNotNullOrEmpty(openUrl)) {
                    return false;
                }
            }
        }
        return true;
    }

    public C194K(C146D provider, Function0<Long> getPlayElapsedTime) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(getPlayElapsedTime, "getPlayElapsedTime");
        this.LIZ = provider;
        this.LIZIZ = getPlayElapsedTime;
    }
}
