package Y;

import X.C030C;
import X.C03PR;
import X.C03PX;
import X.C1232530i4O;
import X.C1238920iEh;
import X.C2209831BUc;
import X.C2227308hI;
import X.C796002x1;
import X.C826310WMw;
import X.C879603Pb;
import X.C880103Pg;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.experiment.FeedPreloadRequestBusinessOptAB;
import com.ss.android.ugc.aweme.feed.experiment.FeedIndexFeatureConfig;
import com.ss.android.ugc.aweme.feed.experiment.FeedSingleFeatureReportConfig;
import com.ss.android.ugc.aweme.feed.experiment.SessionIndexFeatureConfig;
import com.ss.android.ugc.aweme.feed.feature.SingleFeatureCenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils.SequenceStatisticsCenter;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.monitor.SequenceStatisticProviderKt;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.BaseFreeRideApiSelector;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.SequenceUploadHandler;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.SequenceConfig;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.specact.homepage.HpSpecactDecoupleHelper;
import com.ss.android.ugc.aweme.specact.legacy.SpecActServiceImpl;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class ARunnableS340S0100000_1 implements Runnable {
    public final int $t;
    public Object l0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS340S0100000_1 aRunnableS340S0100000_1) {
        Function0 task = (Function0) aRunnableS340S0100000_1.l0;
        Intrinsics.checkNotNullParameter(task, "$task");
        task.invoke();
    }

    public static final void run$3(ARunnableS340S0100000_1 aRunnableS340S0100000_1) {
        Runnable runnable = (Runnable) aRunnableS340S0100000_1.l0;
        if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            ThreadPoolHelper.getBackgroundExecutor().execute(runnable);
        }
    }

    public static final void run$4(ARunnableS340S0100000_1 aRunnableS340S0100000_1) {
        Function0 task = (Function0) aRunnableS340S0100000_1.l0;
        Intrinsics.checkNotNullParameter(task, "$task");
        try {
            task.invoke();
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static final void run$5(ARunnableS340S0100000_1 aRunnableS340S0100000_1) {
        ((HpSpecactDecoupleHelper) aRunnableS340S0100000_1.l0).getClass();
        View viewLJII = C2209831BUc.LJII();
        if (viewLJII != null) {
            SpecActServiceImpl.LJIILJJIL().LJFF(viewLJII);
        }
    }

    public static final void run$2(ARunnableS340S0100000_1 aRunnableS340S0100000_1) {
        Video video;
        for (Aweme aweme : (List) aRunnableS340S0100000_1.l0) {
            if (aweme != null && (video = aweme.getVideo()) != null) {
                Lighten.load(C2227308hI.LIZ(video.getOriginCover())).LIZIZ();
            }
        }
    }

    public static final void run$1(ARunnableS340S0100000_1 aRunnableS340S0100000_1) {
        Context context = (Context) aRunnableS340S0100000_1.l0;
        if (C1238920iEh.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(context.getPackageName());
            sb.append("_preferences");
            KevaSpAopHook.getSharedPreferences(context, StringBuilderCache.release(sb), 0).getInt("d", 0);
            KevaSpAopHook.getSharedPreferences(context, "MainTabPreferences", 0).getInt("d", 0);
        }
        if (C1232530i4O.LIZ()) {
            C826310WMw.LIZ();
        }
        FeedPreloadRequestBusinessOptAB feedPreloadRequestBusinessOptAB = FeedPreloadRequestBusinessOptAB.LIZ;
        AObjectS35S0000000_27 aObjectS35S0000000_27 = new AObjectS35S0000000_27(0);
        if (FeedPreloadRequestBusinessOptAB.LIZ(4)) {
            synchronized (feedPreloadRequestBusinessOptAB) {
                if (!FeedPreloadRequestBusinessOptAB.LIZLLL) {
                    FeedPreloadRequestBusinessOptAB.LJ = aObjectS35S0000000_27.invoke();
                }
            }
        }
        Keva.getRepo("ab_repo_cold_boot").getInt("key_session_index_feature", 0);
        Keva.getRepo("ab_repo_cold_boot").getInt("key_session_index_feature_in_strict_mode", 0);
        Keva.getRepo("ab_repo_cold_boot").getInt("key_session_save_day", 0);
        SessionIndexFeatureConfig.LIZ.getValue();
        FeedIndexFeatureConfig.LIZ.getValue();
        FeedSingleFeatureReportConfig.LIZIZ.getValue();
        SequenceStatisticProviderKt.LIZ.getValue();
        List<SequenceConfig> list = C796002x1.LIZIZ;
        HashSet hashSet = new HashSet();
        hashSet.add("network_speed");
        SingleFeatureCenter singleFeatureCenter = SingleFeatureCenter.LIZ;
        SingleFeatureCenter.LIZJ(hashSet, null);
        C030C c030c = C030C.LIZ;
        BaseFreeRideApiSelector.LIZ.getValue();
        SequenceUploadHandler.LIZ.getClass();
        C880103Pg.c.getClass();
        C03PX c03px = C03PX.LIZ;
        JSONObject jSONObject = C03PX.LIZLLL;
        if (jSONObject == null || jSONObject.length() <= 0) {
            C03PX.LIZJ.length();
        }
        if (C879603Pb.LIZIZ.length() > 0) {
            JSONObject jSONObject2 = C879603Pb.LIZ;
        }
        C03PR.c.getClass();
        SequenceStatisticsCenter sequenceStatisticsCenter = SequenceStatisticsCenter.a;
        DeepLinkServiceImpl.LIZ().preloadUGLibraQueryNetworkPartnerTask();
    }

    public ARunnableS340S0100000_1(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
