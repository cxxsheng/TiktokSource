package Y;

import X.C1294080jff;
import X.C136B;
import X.C136D;
import X.C1399070mP0;
import X.C13U1;
import X.C19889812lB;
import X.C20058113Tk;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.bytedance.aweme.smart_client_api.SmartClientLiteModeConfig;
import com.bytedance.aweme.smart_client_api.SmartClientPluginInitListener;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.mutilinstance.HostSetupWatcher;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.follow.preload.player.FollowAidPreloadPlayDataMgr;
import com.ss.android.ugc.aweme.main.smartclient.SmartClientPluginInitHelper;
import com.ss.android.ugc.aweme.ml.ab.FeedLoadMorePlan;
import com.ss.android.ugc.aweme.ml.ab.SmartFeedLoadMoreStrategyConfig;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.api.SmartFeedPreloadService;
import com.ss.android.ugc.aweme.ml.common.MLConstants;
import com.ss.android.ugc.aweme.player.ab.PlayerTypeAbConfig;
import com.ss.android.ugc.aweme.shortvideo.scan.utils.ScanPitayaUitls;
import com.ss.android.ugc.aweme.shortvideo.scan.utils.ScanPitayaUitls$preDownloadBusiness$1;
import com.ss.android.ugc.aweme.socialnotice.cache.NoticeListCacheManager;
import com.ss.android.ugc.aweme.video.simplayer.tt.IVideoThumbAbility;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class ACallableS17S1000000_40 implements Callable {
    public final int $t;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS17S1000000_40 aCallableS17S1000000_40) {
        FollowAidPreloadPlayDataMgr followAidPreloadPlayDataMgr = FollowAidPreloadPlayDataMgr.LIZ;
        String str = aCallableS17S1000000_40.s0;
        synchronized (followAidPreloadPlayDataMgr) {
            FollowAidPreloadPlayDataMgr.LIZIZ(str);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS17S1000000_40 aCallableS17S1000000_40) {
        Lazy lazy = NoticeListCacheManager.LIZ;
        NoticeListCacheManager.LIZ(aCallableS17S1000000_40.s0);
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS17S1000000_40 aCallableS17S1000000_40) {
        C1399070mP0 c1399070mP0 = new C1399070mP0();
        String str = aCallableS17S1000000_40.s0;
        IVideoThumbAbility iVideoThumbAbility = (IVideoThumbAbility) InjectedConfigManager.getConfig(IVideoThumbAbility.class);
        Bitmap thumbBitmap = null;
        if (iVideoThumbAbility != null && iVideoThumbAbility.enable()) {
            thumbBitmap = iVideoThumbAbility.getThumbBitmap(str, null);
        }
        c1399070mP0.LIZ = thumbBitmap;
        return c1399070mP0;
    }

    public static final Object call$2(ACallableS17S1000000_40 aCallableS17S1000000_40) {
        if (!HostSetupWatcher.INSTANCE.isHostSetup()) {
            SmartClientLiteModeConfig smartClientLiteModeConfig = new SmartClientLiteModeConfig(3, null);
            SmartClientPluginInitHelper smartClientPluginInitHelper = SmartClientPluginInitHelper.INSTANCE;
            final String str = aCallableS17S1000000_40.s0;
            return Boolean.valueOf(smartClientPluginInitHelper.loadPlugin(smartClientLiteModeConfig, false, new SmartClientPluginInitListener() { // from class: X.13Dc
                @Override // com.bytedance.aweme.smart_client_api.SmartClientPluginInitListener
                public final void onFailed() {
                }

                @Override // com.bytedance.aweme.smart_client_api.SmartClientPluginInitListener
                public final void onSuccess() {
                    Lazy lazy = ScanPitayaUitls.LIZ;
                    String businessName = str;
                    Intrinsics.checkNotNullParameter(businessName, "businessName");
                    IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
                    core.queryPackage(businessName, new ScanPitayaUitls$preDownloadBusiness$1(core, businessName));
                }
            }));
        }
        Lazy lazy = ScanPitayaUitls.LIZ;
        String businessName = aCallableS17S1000000_40.s0;
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
        core.queryPackage(businessName, new ScanPitayaUitls$preDownloadBusiness$1(core, businessName));
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS17S1000000_40 aCallableS17S1000000_40) {
        boolean z;
        String string;
        String string2;
        MLCommonService.instance().setAwemeAdapter(C19889812lB.LIZIZ, aCallableS17S1000000_40.s0);
        PlayerTypeAbConfig playerTypeAbConfig = C20058113Tk.LIZ;
        boolean z2 = false;
        if (ABManager.getInstance().getIntValue(true, "player_v3_up_enable", 31744, 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            SmartFeedPreloadService.instance().addResultListener(C136B.LIZIZ);
            String smartPreloadStrategyV2ExperimentJsonString = SmartFeedPreloadService.instance().getSmartPreloadStrategyV2ExperimentJsonString();
            if (!TextUtils.isEmpty(smartPreloadStrategyV2ExperimentJsonString)) {
                C13U1.LIZ().LJIILJJIL(smartPreloadStrategyV2ExperimentJsonString);
            }
            if (!C136D.LIZ) {
                C136D.LIZ = true;
                boolean z3 = MLConstants.debug;
                if (z3) {
                    System.currentTimeMillis();
                }
                C136D.LIZIZ = (JsonObject) ABManager.getInstance().getValueSafely(true, "video_smart_range_request_v1", 31744, JsonObject.class, null);
                if (z3) {
                    System.currentTimeMillis();
                    Objects.toString(C136D.LIZIZ);
                }
            }
            if (C136D.LIZIZ == null) {
                string = null;
            } else {
                JsonObject jsonObject = new JsonObject();
                jsonObject.add("video_smart_range_request_v1", C136D.LIZIZ);
                string = jsonObject.toString();
            }
            if (!TextUtils.isEmpty(string)) {
                C13U1.LIZ().LJJ(string);
            }
            JsonArray jsonArray = new JsonArray();
            JsonArray jsonArray2 = new JsonArray();
            C1294080jff.LIZ.getClass();
            SmartFeedLoadMoreStrategyConfig smartFeedLoadMoreStrategyConfigLIZ = C1294080jff.LIZ();
            if (smartFeedLoadMoreStrategyConfigLIZ != null && smartFeedLoadMoreStrategyConfigLIZ.getPlans() != null) {
                List<FeedLoadMorePlan> plans = smartFeedLoadMoreStrategyConfigLIZ.getPlans();
                Intrinsics.checkNotNull(plans);
                for (FeedLoadMorePlan feedLoadMorePlan : plans) {
                    if (feedLoadMorePlan != null && feedLoadMorePlan.getPreloadPlan() != null) {
                        JsonObject jsonObject2 = new JsonObject();
                        jsonObject2.addProperty("preload_duration", Integer.valueOf(feedLoadMorePlan.getPreloadDuration()));
                        jsonObject2.add("preload_plan", GsonProtectorUtils.toJsonTree(new Gson(), feedLoadMorePlan.getPreloadPlan()));
                        jsonArray2.add(jsonObject2);
                        boolean preload = feedLoadMorePlan.getPreload();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("loadmore-");
                        sb.append(preload);
                        String strRelease = StringBuilderCache.release(sb);
                        jsonArray.add(strRelease);
                        if (C1294080jff.LJ == null) {
                            C1294080jff.LJ = new HashMap<>();
                        }
                        HashMap<Boolean, String> map = C1294080jff.LJ;
                        Intrinsics.checkNotNull(map);
                        map.put(Boolean.valueOf(feedLoadMorePlan.getPreload()), strRelease);
                        z2 = true;
                    }
                }
                C1294080jff.LIZLLL = z2;
            }
            if (jsonArray.size() > 0 && jsonArray2.size() > 0) {
                JsonObject jsonObject3 = new JsonObject();
                jsonObject3.add("lable_index_mapping", jsonArray);
                jsonObject3.add("plan", jsonArray2);
                JsonObject jsonObject4 = new JsonObject();
                jsonObject4.add("timeliness_preload_config", jsonObject3);
                string2 = jsonObject4.toString();
            } else {
                string2 = null;
            }
            if (!TextUtils.isEmpty(string2)) {
                C13U1.LIZ().LJJJLZIJ(string2);
            }
        }
        return null;
    }

    public ACallableS17S1000000_40(String str, int i) {
        this.$t = i;
        if (i != 0) {
            this.s0 = str;
        } else {
            this.s0 = str;
        }
    }
}
