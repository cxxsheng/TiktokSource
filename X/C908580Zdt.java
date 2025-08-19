package X;

import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveNetworkPredict;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0Zdt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C908580Zdt {
    public static boolean LIZ(Long l) {
        ILiveService service;
        ILiveNetworkPredict liveNetworkPredict;
        C0ZTJ strategyOuterService;
        InterfaceC912590ZkM featureManager;
        Lazy lazy = ServiceCache.LIZ;
        if (!((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).isLiveValid() || (service = Live.getService()) == null || (liveNetworkPredict = service.getLiveNetworkPredict()) == null) {
            return false;
        }
        int iY1 = liveNetworkPredict.y1();
        C908560Zdr c908560Zdr = C908570Zds.LIZLLL;
        String strLJ = c908560Zdr.LJ();
        if (strLJ == null) {
            strLJ = ProfileManager.VERSION;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLJ, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        if (c908560Zdr.LIZ() && c908560Zdr.LJFF()) {
            IFeatureService iFeatureService = (IFeatureService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IFeatureService.class);
            if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null && featureManager.LJIIJJI("preview_show_score_predict_room_id")) {
                if (!Intrinsics.areEqual(String.valueOf(l), featureManager.getFeature("preview_show_score_predict_room_id", ""))) {
                    JSONObject jSONObject = (JSONObject) featureManager.getFeature("preview_show_score_predict_results", new JSONObject());
                    featureManager.LJIILL("preview_show_score_predict_is_same_room", Boolean.FALSE, FeatureType.DYNAMIC);
                    Object objOpt = jSONObject.opt(String.valueOf(l));
                    if (objOpt == null) {
                        objOpt = 0;
                    }
                    featureManager.LJIILL("preview_show_score_predict_score_cache", objOpt, FeatureType.DYNAMIC);
                } else {
                    featureManager.LJIILL("preview_show_score_predict_is_same_room", Boolean.TRUE, FeatureType.DYNAMIC);
                    featureManager.removeFeature("preview_show_score_predict_score_cache");
                }
            }
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService == null || (strategyOuterService = liveService.getStrategyOuterService()) == null) {
                return false;
            }
            return ((Boolean) strategyOuterService.LJFF("live_preview_extremely_weak_net_opt", Boolean.FALSE, true, false)).booleanValue();
        }
        return listSplit$default.contains(String.valueOf(iY1));
    }
}
