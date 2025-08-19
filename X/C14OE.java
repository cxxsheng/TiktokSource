package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.preinit.LiveInitOptNewABProxy;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.14OE, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14OE implements ILiveFeedOuterService {
    public static final C14OE a = new C14OE();

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public final Context appContext() {
        ILiveFeedOuterService iLiveFeedOuterServiceFeedOuterService;
        Lazy lazy = ServiceCache.LIZ;
        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
        if (liveService != null && (iLiveFeedOuterServiceFeedOuterService = liveService.feedOuterService()) != null) {
            return iLiveFeedOuterServiceFeedOuterService.appContext();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public final Fragment createDrawerFeedFragment() {
        ILiveFeedOuterService iLiveFeedOuterServiceFeedOuterService;
        Lazy lazy = ServiceCache.LIZ;
        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
        if (liveService != null && (iLiveFeedOuterServiceFeedOuterService = liveService.feedOuterService()) != null) {
            return iLiveFeedOuterServiceFeedOuterService.createDrawerFeedFragment();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public final Fragment createLiveFeedFragment() {
        ILiveFeedOuterService iLiveFeedOuterServiceFeedOuterService;
        Lazy lazy = ServiceCache.LIZ;
        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
        if (liveService != null && (iLiveFeedOuterServiceFeedOuterService = liveService.feedOuterService()) != null) {
            return iLiveFeedOuterServiceFeedOuterService.createLiveFeedFragment();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public final Locale currentLocale() {
        ILiveFeedOuterService iLiveFeedOuterServiceFeedOuterService;
        Lazy lazy = ServiceCache.LIZ;
        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
        if (liveService != null && (iLiveFeedOuterServiceFeedOuterService = liveService.feedOuterService()) != null) {
            return iLiveFeedOuterServiceFeedOuterService.currentLocale();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public final void delayInit() {
        ILiveFeedOuterService iLiveFeedOuterServiceFeedOuterService;
        Lazy lazy = ServiceCache.LIZ;
        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
        if (liveService != null && (iLiveFeedOuterServiceFeedOuterService = liveService.feedOuterService()) != null) {
            iLiveFeedOuterServiceFeedOuterService.delayInit();
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public final void feedProtoInit() {
        ILiveFeedOuterService iLiveFeedOuterServiceFeedOuterService;
        Lazy lazy = ServiceCache.LIZ;
        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
        if (liveService != null && (iLiveFeedOuterServiceFeedOuterService = liveService.feedOuterService()) != null) {
            iLiveFeedOuterServiceFeedOuterService.feedProtoInit();
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public final void init() {
        ILiveFeedOuterService iLiveFeedOuterServiceFeedOuterService;
        Lazy lazy = ServiceCache.LIZ;
        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
        if (liveService != null && (iLiveFeedOuterServiceFeedOuterService = liveService.feedOuterService()) != null) {
            iLiveFeedOuterServiceFeedOuterService.init();
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public final IService feedUrlService() {
        try {
            return (IService) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.livesdk.feed.tab.FeedUrlService").getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.liv692", "feedUrlService", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [T, java.util.HashMap] */
    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public final Map<String, String> getSettingExtraParams() {
        Map<String, String> settingExtraParams;
        Map<String, String> settingExtraParams2;
        C20297414Nl.LIZ.getClass();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = new HashMap();
        }
        Map<String, String> map = (Map) callScope.getCallResult().value;
        C2329561G0p c2329561G0p = C2329561G0p.LIZ;
        C2329561G0p.LJIIIIZZ();
        if (LiveInitOptNewABProxy.LIZ().LIZ()) {
            Lazy lazy = ServiceCache.LIZ;
            ILiveFeedOuterService iLiveFeedOuterService = (ILiveFeedOuterService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getServiceWithLookup(ILiveFeedOuterService.class);
            if (iLiveFeedOuterService != null && (settingExtraParams2 = iLiveFeedOuterService.getSettingExtraParams()) != null) {
                return settingExtraParams2;
            }
        } else {
            Lazy lazy2 = ServiceCache.LIZ;
            ILiveFeedOuterService iLiveFeedOuterService2 = (ILiveFeedOuterService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(ILiveFeedOuterService.class);
            if (iLiveFeedOuterService2 != null && (settingExtraParams = iLiveFeedOuterService2.getSettingExtraParams()) != null) {
                return settingExtraParams;
            }
        }
        return map;
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public final boolean hasShowFlowRemindInOneMonth(Context context) {
        ILiveFeedOuterService iLiveFeedOuterServiceFeedOuterService;
        Lazy lazy = ServiceCache.LIZ;
        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
        if (liveService == null || (iLiveFeedOuterServiceFeedOuterService = liveService.feedOuterService()) == null) {
            return false;
        }
        return iLiveFeedOuterServiceFeedOuterService.hasShowFlowRemindInOneMonth(context);
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public final boolean showRecordPublishChannelDot(Context context) {
        ILiveFeedOuterService iLiveFeedOuterServiceFeedOuterService;
        Lazy lazy = ServiceCache.LIZ;
        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
        if (liveService == null || (iLiveFeedOuterServiceFeedOuterService = liveService.feedOuterService()) == null) {
            return false;
        }
        return iLiveFeedOuterServiceFeedOuterService.showRecordPublishChannelDot(context);
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public final void updateFlowRemind(Context context) {
        ILiveFeedOuterService iLiveFeedOuterServiceFeedOuterService;
        Lazy lazy = ServiceCache.LIZ;
        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
        if (liveService != null && (iLiveFeedOuterServiceFeedOuterService = liveService.feedOuterService()) != null) {
            iLiveFeedOuterServiceFeedOuterService.updateFlowRemind(context);
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public final void updateRecordPublishChannel(Context context) {
        ILiveFeedOuterService iLiveFeedOuterServiceFeedOuterService;
        Lazy lazy = ServiceCache.LIZ;
        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
        if (liveService != null && (iLiveFeedOuterServiceFeedOuterService = liveService.feedOuterService()) != null) {
            iLiveFeedOuterServiceFeedOuterService.updateRecordPublishChannel(context);
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public final void setAppContext(Context context) {
        if (LiveInitOptNewABProxy.LIZ().LIZ()) {
            Lazy lazy = ServiceCache.LIZ;
            ILiveFeedOuterService iLiveFeedOuterService = (ILiveFeedOuterService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getServiceWithLookup(ILiveFeedOuterService.class);
            if (iLiveFeedOuterService != null) {
                iLiveFeedOuterService.setAppContext(context);
                return;
            }
            return;
        }
        Lazy lazy2 = ServiceCache.LIZ;
        ILiveFeedOuterService iLiveFeedOuterService2 = (ILiveFeedOuterService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(ILiveFeedOuterService.class);
        if (iLiveFeedOuterService2 == null) {
            return;
        }
        iLiveFeedOuterService2.setAppContext(context);
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public final void putCommonParams(Map<String, String> liveCommonParams) throws JSONException {
        Intrinsics.checkNotNullParameter(liveCommonParams, "liveCommonParams");
        C20297414Nl.LIZ.getClass();
        C2329561G0p c2329561G0p = C2329561G0p.LIZ;
        C2329561G0p.LJIIIIZZ();
        if (LiveInitOptNewABProxy.LIZ().LIZ()) {
            Lazy lazy = ServiceCache.LIZ;
            ILiveFeedOuterService iLiveFeedOuterService = (ILiveFeedOuterService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getServiceWithLookup(ILiveFeedOuterService.class);
            if (iLiveFeedOuterService != null) {
                iLiveFeedOuterService.putCommonParams(liveCommonParams);
                return;
            } else {
                C20297414Nl.LIZIZ("add commonParams fallback");
                Live.putCommonParams(liveCommonParams);
                return;
            }
        }
        Lazy lazy2 = ServiceCache.LIZ;
        ILiveFeedOuterService iLiveFeedOuterService2 = (ILiveFeedOuterService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(ILiveFeedOuterService.class);
        if (iLiveFeedOuterService2 != null) {
            iLiveFeedOuterService2.putCommonParams(liveCommonParams);
        } else {
            C20297414Nl.LIZIZ("add commonParams fallback");
            Live.putCommonParams(liveCommonParams);
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public final void updateSettings(Context context, JsonObject jsonObject) {
        LIZIZ(context, jsonObject);
    }

    public static boolean LIZIZ(Context context, JsonObject jsonObject) {
        C20297414Nl.LIZ.getClass();
        C2329561G0p c2329561G0p = C2329561G0p.LIZ;
        C2329561G0p.LJIIIIZZ();
        Lazy lazy = ServiceCache.LIZ;
        ILiveFeedOuterService iLiveFeedOuterService = (ILiveFeedOuterService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(ILiveFeedOuterService.class);
        if (iLiveFeedOuterService != null) {
            iLiveFeedOuterService.updateSettings(context, jsonObject);
            return true;
        }
        C20297414Nl.LIZIZ("write setting fail");
        return true;
    }
}
