package com.bytedance.android.livesdk.feed;

import X.AbstractC212611182c;
import X.C1485980ofB;
import X.C1606010rmm;
import X.C1EMY;
import X.C2284171EMa;
import X.C468020IGv;
import X.C937190aO2;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.sp.TTLiveSPUtil;
import com.bytedance.android.live.core.setting.TTLiveSettingUtil;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.feed.context.LiveFeedContext;
import com.bytedance.android.livesdk.feed.tab.FeedUrlService;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class LiveFeedOuterService implements ILiveFeedOuterService {
    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public Context appContext() {
        init();
        return LiveFeedContext.appContext();
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public Locale currentLocale() {
        init();
        return LiveFeedContext.currentLocale();
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public void delayInit() {
        init();
        LiveFeedContext.delayInit();
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public void feedProtoInit() {
        init();
        LiveFeedContext.feedProtoInit();
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public Fragment createDrawerFeedFragment() {
        init();
        return new C1EMY();
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public Fragment createLiveFeedFragment() {
        init();
        LiveFeedContext.getService().getClass();
        return new C2284171EMa();
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public IService feedUrlService() {
        init();
        return new FeedUrlService();
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public Map<String, String> getSettingExtraParams() {
        LiveInitAssistant.INSTANCE.getClass();
        if (!LiveInitAssistant.LJFF.LIZ()) {
            init();
        }
        Map<String, String> settingExtraParams = TTLiveSettingUtil.getSettingExtraParams();
        Intrinsics.checkNotNullExpressionValue(settingExtraParams, "getSettingExtraParams(...)");
        return settingExtraParams;
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public void init() {
        if (C1606010rmm.LIZIZ != null) {
            LiveFeedContext.init(C1606010rmm.LIZIZ);
            return;
        }
        LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
        Throwable th = new Throwable("LiveFeedOuterService init: hostService empty");
        liveTraceLoggerInst.getClass();
        AbstractC212611182c.LJFF("ttlive_init", th);
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public boolean hasShowFlowRemindInOneMonth(Context context) {
        init();
        return TTLiveSPUtil.hasShowFlowRemindInOneMonth(context);
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public boolean showRecordPublishChannelDot(Context context) {
        init();
        return TTLiveSPUtil.showRecordPublishChannelDot(context);
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public void updateFlowRemind(Context context) {
        init();
        TTLiveSPUtil.updateFlowRemind(context);
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public void updateRecordPublishChannel(Context context) {
        init();
        TTLiveSPUtil.updateRecordPublishChannel(context);
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public void setAppContext(Context context) {
        LiveInitAssistant.INSTANCE.getClass();
        if (!LiveInitAssistant.LJFF.LIZ()) {
            init();
        }
        LiveFeedContext.setAppContext(context);
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public void putCommonParams(Map<String, String> liveCommonParams) {
        INetworkService iNetworkService;
        Intrinsics.checkNotNullParameter(liveCommonParams, "liveCommonParams");
        LiveInitAssistant.INSTANCE.getClass();
        if (!LiveInitAssistant.LJFF.LIZ()) {
            init();
        }
        if (LiveInitAssistant.LJFF.LIZ()) {
            iNetworkService = (INetworkService) ServiceManager.LIZ(INetworkService.class);
        } else {
            iNetworkService = (INetworkService) ServiceManager.getService(INetworkService.class);
        }
        if (iNetworkService == null) {
            if (LiveInitAssistant.LJFF.LIZ()) {
                new C1485980ofB().putCommonParams(liveCommonParams);
                return;
            }
            liveCommonParams.put("webcast_sdk_version", String.valueOf(C468020IGv.LIZ));
            liveCommonParams.put("webcast_locale", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().locale.toString());
            Gson gson = C937190aO2.LIZ;
            return;
        }
        iNetworkService.putCommonParams(liveCommonParams);
    }

    @Override // com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService
    public void updateSettings(Context context, JsonObject jsonObject) {
        LiveInitAssistant.INSTANCE.getClass();
        if (!LiveInitAssistant.LJFF.LIZ()) {
            init();
        }
        TTLiveSettingUtil.updateSettings(context, jsonObject);
    }
}
