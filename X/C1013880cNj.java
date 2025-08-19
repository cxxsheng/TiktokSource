package X;

import com.bytedance.apm.util.ThreadUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.GrouponCacheSaasData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabConfig;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabInfo;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2HomepageDitoResponse;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2HomepageInfo;
import com.bytedance.locallife.aweme.groupon.container.impl.model.ditoprotocol.GrouponNode;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeAdData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeBizData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeCardData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeControlInfo;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeDitoResponse;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeRoomPlayInfo;
import com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedGsonPreheatV2Exp;
import com.ss.android.ugc.aweme.bizmodule.common.tabnotice.topguide.RecommendCardDynamicInfo;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.TabActivityBgStruct;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.fence.NearbyC2SearchStyleConfig;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0cNj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1013880cNj {
    public static final C1013880cNj LIZ = new C1013880cNj();
    public static volatile boolean LIZIZ;

    public final synchronized void LIZ() {
        if (LIZIZ) {
            return;
        }
        LIZIZ = true;
        try {
            GsonReflectExperiment.INSTANCE.forcePreloadAdapter(new Runnable() { // from class: X.0bQ8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Gson gson = GsonHolder.LIZIZ().getGson();
                    gson.getAdapter(NearbyC2HomepageDitoResponse.class);
                    gson.getAdapter(C973750bL0.class);
                    gson.getAdapter(GrouponNode.class);
                    gson.getAdapter(GrouponCacheSaasData.class);
                    gson.getAdapter(NearbyC2CardData.class);
                    gson.getAdapter(GuessLikeDitoResponse.class);
                    gson.getAdapter(C975320bNX.class);
                    gson.getAdapter(C975330bNY.class);
                    gson.getAdapter(GuessLikeNode.class);
                    gson.getAdapter(GuessLikeCardData.class);
                    gson.getAdapter(GuessLikeBizData.class);
                    gson.getAdapter(GuessLikeRoomPlayInfo.class);
                    gson.getAdapter(GuessLikeControlInfo.class);
                    gson.getAdapter(GuessLikeAdData.class);
                    C021T.LIZIZ().getAdapter(AwemeRawAd.class);
                    C021T.LIZIZ().getAdapter(C976610bPc.class);
                    C021T.LIZIZ().getAdapter(GuessLikeCardData.class);
                    C021T.LIZIZ().getAdapter(RecommendCardDynamicInfo.class);
                    C021T.LIZIZ().getAdapter(GrouponNode.class);
                    C021T.LIZIZ().getAdapter(NearbyC2HomepageInfo.class);
                    C021T.LIZIZ().getAdapter(C976630bPe.class);
                    C021T.LIZIZ().getAdapter(FeedTabConfig.class);
                    C021T.LIZIZ().getAdapter(FeedTabInfo.class);
                    C021T.LIZIZ().getAdapter(NearbyCities.CityBean.class);
                    C021T.LIZIZ().getAdapter(NearbyC2SearchStyleConfig.class);
                    C021T.LIZIZ().getAdapter(TabActivityBgStruct.class);
                    C021T.LIZIZ().getAdapter(C980970bWe.class);
                    C021T.LIZIZ().getAdapter(C975320bNX.class);
                    C1002310c54.LIZJ("nearby_gson_preheat_cost", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("cost", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis))));
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.f.op.boo3.lif30", "int1pre26gs", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
    }

    public final void LIZIZ() {
        Lazy lazy = NearbyC2FeedGsonPreheatV2Exp.LIZ;
        if (!((Boolean) NearbyC2FeedGsonPreheatV2Exp.LIZ.getValue()).booleanValue() || LIZIZ) {
            return;
        }
        if (ThreadUtils.isMainThread()) {
            ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0cNi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1013880cNj.LIZ.LIZ();
                }
            });
        } else {
            LIZ();
        }
    }
}
