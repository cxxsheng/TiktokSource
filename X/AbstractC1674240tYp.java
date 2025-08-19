package X;

import Y.AConsumerS120S0100000_33;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.ugc.aweme.FeedCardEventPushConfig;
import com.ss.ugc.aweme.FeedCardEventTrackInfo;
import com.ss.ugc.aweme.FeedCardLynxConfig;
import com.ss.ugc.aweme.FeedCardSubscribeConfig;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0tYp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1674240tYp implements InterfaceC1674260tYr {
    public Aweme a;
    public InterfaceC1659530tB6 b;
    public String c;
    public C1674280tYt d;
    public Disposable e;
    public Long f;
    public boolean g;
    public Boolean h;
    public final C1674250tYq i;
    public final List<String> j;
    public final C03UB k;

    public List<String> LJIIJ() {
        return null;
    }

    public void LJIILLIIL(boolean z) {
    }

    public void LJIJ(boolean z) {
    }

    public void LJIJI(boolean z) {
    }

    public final Long LJIILJJIL() {
        FeedParam feedParamP;
        Long l = this.f;
        String eventType = null;
        if (l == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
        this.f = null;
        Aweme aweme = this.a;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.b;
        if (interfaceC1659530tB6 != null && (feedParamP = interfaceC1659530tB6.getFeedParamP()) != null) {
            eventType = feedParamP.getEventType();
        }
        C1675190taM.LJIILIIL(aweme, eventType, jCurrentTimeMillis, this.h);
        return Long.valueOf(jCurrentTimeMillis);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.03UB] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0tYq] */
    public AbstractC1674240tYp() {
        Intrinsics.checkNotNullExpressionValue(getClass().getSimpleName(), "getSimpleName(...)");
        this.i = new IMuteModeChangeListener() { // from class: X.0tYq
            @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener
            public final void onMuteModeHearVoiceStatusChanged(boolean z) {
                IMuteModeChangeListener.DefaultImpls.onMuteModeHearVoiceStatusChanged(this, z);
            }

            @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener
            public final void onMuteModeStatusChanged(int i) throws JSONException {
                AbstractC1674240tYp abstractC1674240tYp = this.a;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("is_global_mute", MuteModeService.LIZIZ.LIZIZ() ? 1 : 0);
                abstractC1674240tYp.LJJ("onMuteModeChange", jSONObject);
            }
        };
        ArrayList arrayList = new ArrayList();
        List<String> listLJIIJ = LJIIJ();
        if (listLJIIJ != null) {
            arrayList.addAll(listLJIIJ);
        }
        arrayList.add("card_template_button_click");
        arrayList.add("card_template_close");
        arrayList.add("subscribe_dissimilation_card");
        arrayList.add("unsubscribe_dissimilation_card");
        arrayList.add("card_template_video_info");
        arrayList.add("getUpdateServerData");
        this.j = arrayList;
        this.k = new JsEventSubscriber() { // from class: X.03UB
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Map<String, Object> map;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                String eventName = jsEvent.getEventName();
                XReadableMap params = jsEvent.getParams();
                if (params != null && (map = params.toMap()) != null) {
                    this.a.onJsBroadCastEvent(eventName, new JSONObject(map));
                }
            }
        };
    }

    @Override // X.InterfaceC1653600t1X
    public final void unBind() {
        String aid;
        FeedEventCardInfo feedEventCardInfo;
        String str = null;
        this.d = null;
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        Iterator it = ((ArrayList) this.j).iterator();
        while (it.hasNext()) {
            EventCenter.unregisterJsEventSubscriber((String) it.next(), this.k);
        }
        MuteModeService.LIZIZ.removeMuteStatusChangeListener(this.i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unBind: ");
        sb.append(this.c);
        sb.append(", aid:");
        Aweme aweme = this.a;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", businessId:");
        Aweme aweme2 = this.a;
        if (aweme2 != null && (feedEventCardInfo = aweme2.feedEventCardInfo) != null) {
            str = feedEventCardInfo.businessId;
        }
        sb.append(str);
        LJIIJJI(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1653600t1X
    public final void LIZLLL(FeedPlayProgressParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    public final void LJIIJJI(String str) {
        CrashlyticsWrapper.log(4, "AbsAlienCardCallback", str);
    }

    public void LJIILL(JSONObject optJSONObject) {
        Intrinsics.checkNotNullParameter(optJSONObject, "optJSONObject");
    }

    public void LJIJJ(JSONObject optJSONObject) {
        Intrinsics.checkNotNullParameter(optJSONObject, "optJSONObject");
    }

    public void LJIL(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC1653600t1X
    public final void LJFF(InterfaceC1659530tB6 context) {
        String aid;
        Intrinsics.checkNotNullParameter(context, "context");
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        this.f = lValueOf;
        C1675200taN.LIZLLL(context, lValueOf);
        LJIJI(true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResume: ");
        sb.append(this.c);
        sb.append(", aid:");
        Aweme aweme = this.a;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        LJIIJJI(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1674260tYr
    public final void LJI(boolean z) throws JSONException {
        String str;
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        if (z) {
            JSONObject jSONObject = new JSONObject();
            Aweme aweme = this.a;
            if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null) {
                str = feedCardTemplateInfo.leftSlideSchema;
            } else {
                str = null;
            }
            jSONObject.put("schema", str);
            LJJ("leftSlideDidEnter", jSONObject);
        }
    }

    @Override // X.InterfaceC1653600t1X
    public final void LIZIZ(InterfaceC1659530tB6 context) {
        String aid;
        Intrinsics.checkNotNullParameter(context, "context");
        Long lLJIILJJIL = LJIILJJIL();
        C1675200taN.LJFF = false;
        C1675200taN.LIZLLL = 0L;
        C1675200taN.LJ = 0L;
        C1674270tYs.LIZ(this.a, this.d);
        LJIJ(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewHolderUnSelected: ");
        sb.append(this.c);
        sb.append(", aid:");
        Aweme aweme = this.a;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", duration:");
        sb.append(lLJIILJJIL);
        LJIIJJI(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1653600t1X
    public final void LIZJ(InterfaceC1659530tB6 context) {
        String aid;
        Intrinsics.checkNotNullParameter(context, "context");
        Long lLJIILJJIL = LJIILJJIL();
        C1674270tYs.LIZ(this.a, this.d);
        LJIJ(true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPause: ");
        sb.append(this.c);
        sb.append(", aid:");
        Aweme aweme = this.a;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", duration:");
        sb.append(lLJIILJJIL);
        LJIIJJI(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1653600t1X
    public final void LIZ(InterfaceC1659530tB6 context) {
        String eventType;
        Fragment fragmentP;
        Long lValueOf;
        Boolean boolValueOf;
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedCardSubscribeConfig feedCardSubscribeConfig;
        FeedParam feedParamP;
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = Long.valueOf(System.currentTimeMillis());
        C1675200taN.LIZJ = 0L;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1675200taN.LIZLLL = jCurrentTimeMillis;
        C1675200taN.LJ = jCurrentTimeMillis;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.b;
        String aid = null;
        if (interfaceC1659530tB6 != null && (feedParamP = interfaceC1659530tB6.getFeedParamP()) != null) {
            eventType = feedParamP.getEventType();
        } else {
            eventType = null;
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        InterfaceC1659530tB6 interfaceC1659530tB62 = this.b;
        if (interfaceC1659530tB62 != null) {
            fragmentP = interfaceC1659530tB62.getFragmentP();
        } else {
            fragmentP = null;
        }
        String pageId = btmSDK.getPageId(PageFinder.via(fragmentP));
        if (Intrinsics.areEqual(eventType, "homepage_hot")) {
            AlienCardTemplateManager.LIZ.getClass();
            lValueOf = Long.valueOf(AlienCardTemplateManager.LJ - 1);
        } else {
            lValueOf = null;
        }
        this.h = null;
        Set<String> set = C1675600tb1.LIZ;
        if (C1675600tb1.LJII(this.a)) {
            Aweme aweme = this.a;
            if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (feedCardSubscribeConfig = feedCardTemplateInfo.subscribeCardConfig) != null) {
                boolValueOf = Boolean.valueOf(feedCardSubscribeConfig.isSubscribedForClient);
            } else {
                boolValueOf = null;
            }
            this.h = boolValueOf;
        }
        C1675190taM.LJIIL(this.a, eventType, pageId, lValueOf, this.h);
        LJIJI(false);
        LJIL(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewHolderSelected: ");
        sb.append(this.c);
        sb.append(", aid:");
        Aweme aweme2 = this.a;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        sb.append(aid);
        LJIIJJI(StringBuilderCache.release(sb));
    }

    public final void LJIIL(String loadStatus) {
        String eventType;
        String aid;
        String str;
        String str2;
        Boolean boolValueOf;
        String str3;
        String str4;
        String str5;
        LogPbBean logPbBean;
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedCardLynxConfig feedCardLynxConfig;
        FeedEventCardInfo feedEventCardInfo2;
        FeedEventCardInfo feedEventCardInfo3;
        FeedCardTemplateInfo feedCardTemplateInfo2;
        FeedCardEventTrackInfo feedCardEventTrackInfo;
        FeedEventCardInfo feedEventCardInfo4;
        FeedCardTemplateInfo feedCardTemplateInfo3;
        FeedCardEventPushConfig feedCardEventPushConfig;
        FeedEventCardInfo feedEventCardInfo5;
        FeedCardTemplateInfo feedCardTemplateInfo4;
        FeedEventCardInfo feedEventCardInfo6;
        FeedParam feedParamP;
        Aweme aweme = this.a;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.b;
        String imprId = null;
        if (interfaceC1659530tB6 != null && (feedParamP = interfaceC1659530tB6.getFeedParamP()) != null) {
            eventType = feedParamP.getEventType();
        } else {
            eventType = null;
        }
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        JSONObject jSONObjectLIZIZ = C1675190taM.LIZIZ(eventMapBuilderNewBuilder, aweme);
        if (jSONObjectLIZIZ != null) {
            C1675190taM.LIZ(eventMapBuilderNewBuilder, jSONObjectLIZIZ);
        }
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme != null && (feedEventCardInfo6 = aweme.feedEventCardInfo) != null) {
            str = feedEventCardInfo6.businessId;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("business_id", str);
        if (aweme != null && (feedEventCardInfo5 = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo4 = feedEventCardInfo5.feedCardTemplate) != null) {
            str2 = feedCardTemplateInfo4.feedCardUuid;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("feed_card_uuid", str2);
        if (aweme != null && (feedEventCardInfo4 = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo3 = feedEventCardInfo4.feedCardTemplate) != null && (feedCardEventPushConfig = feedCardTemplateInfo3.eventPushConfig) != null) {
            boolValueOf = Boolean.valueOf(feedCardEventPushConfig.enable);
        } else {
            boolValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_bytelink_subscribe", boolValueOf);
        eventMapBuilderNewBuilder.appendParam("load_status", loadStatus);
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        eventMapBuilderNewBuilder.appendParam("is_pitaya", 0);
        if (aweme != null && (feedEventCardInfo3 = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo2 = feedEventCardInfo3.feedCardTemplate) != null && (feedCardEventTrackInfo = feedCardTemplateInfo2.eventTrack) != null) {
            str3 = feedCardEventTrackInfo.transType;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("trans_type", str3);
        if (aweme != null && (feedEventCardInfo2 = aweme.feedEventCardInfo) != null) {
            str4 = feedEventCardInfo2.schema;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("schema", str4);
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (feedCardLynxConfig = feedCardTemplateInfo.lynxConfig) != null) {
            str5 = feedCardLynxConfig.dynamicUrl;
        } else {
            str5 = null;
        }
        eventMapBuilderNewBuilder.appendParam("dynamic_url", str5);
        if (aweme != null && (logPbBean = aweme.logPb) != null) {
            imprId = logPbBean.getImprId();
        }
        eventMapBuilderNewBuilder.appendParam("impr_id", imprId);
        Set<String> set = C1675600tb1.LIZ;
        eventMapBuilderNewBuilder.appendParam("main_card_type", C1675600tb1.LIZIZ(aweme));
        C1675190taM.LIZLLL(eventMapBuilderNewBuilder, aweme);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_card_bullet_load_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardTemplateTrackerKt", "com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardTemplateTrackerKt", "trackFeedCardBulletLoadStatus", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    @Override // X.InterfaceC1653600t1X
    public final void LJIIIIZZ(Aweme aweme, InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    public void LJIIZILJ(Aweme aweme, InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // X.InterfaceC1653600t1X
    public final void LJII(InterfaceC1659530tB6 context, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(context, "context");
        LJIIL("success");
    }

    public void LJIJJLI(String eventName, JSONObject optJSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(optJSONObject, "optJSONObject");
        C1146800fq7.onJsBroadCastEvent(this, eventName, optJSONObject);
    }

    public final void LJJ(String name, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(name, "name");
        C1674280tYt c1674280tYt = this.d;
        if (c1674280tYt != null) {
            c1674280tYt.LJIILIIL(c1674280tYt.LJIILJJIL(name, jSONObject));
        }
    }

    @Override // X.InterfaceC1653600t1X
    public final void LJIIIZ(InterfaceC1659530tB6 context, Throwable th) {
        String aid;
        Intrinsics.checkNotNullParameter(context, "context");
        LJIIL("failure");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadFail: ");
        sb.append(this.c);
        sb.append(", aid:");
        Aweme aweme = this.a;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        LJIIJJI(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1653600t1X
    public final void LJ(Aweme aweme, InterfaceC1659530tB6 feedContext) {
        String aid;
        String str;
        LogPbBean logPbBean;
        FeedEventCardInfo feedEventCardInfo;
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.a = aweme;
        this.b = feedContext;
        this.c = feedContext.getFeedParamP().getEventType();
        this.e = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 260), 37));
        Iterator it = ((ArrayList) this.j).iterator();
        while (it.hasNext()) {
            EventCenter.registerJsEventSubscriber((String) it.next(), this.k);
        }
        MuteModeService.LIZIZ.addMuteStatusChangeListener(this.i);
        LJIIL("start");
        LJIIZILJ(aweme, feedContext);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBind: ");
        sb.append(this.c);
        sb.append(", aid:");
        String imprId = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", businessId:");
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null) {
            str = feedEventCardInfo.businessId;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", logId:");
        if (aweme != null && (logPbBean = aweme.logPb) != null) {
            imprId = logPbBean.getImprId();
        }
        sb.append(imprId);
        LJIIJJI(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC1674260tYr, X.InterfaceC1653600t1X
    public final void onJsBroadCastEvent(String eventName, JSONObject optJSONObject) {
        String aid;
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedCardSubscribeConfig feedCardSubscribeConfig;
        FeedEventCardInfo feedEventCardInfo2;
        FeedCardTemplateInfo feedCardTemplateInfo2;
        FeedCardSubscribeConfig feedCardSubscribeConfig2;
        IFeedDataContext iFeedDataContextFeedDataContext;
        String aid2;
        Integer numValueOf;
        String aid3;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(optJSONObject, "optJSONObject");
        String strOptString = optJSONObject.optString("group_id");
        String strOptString2 = optJSONObject.optString("aweme_id");
        Aweme aweme = this.a;
        String aid4 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid, strOptString2)) {
            Aweme aweme2 = this.a;
            if (aweme2 != null) {
                aid3 = aweme2.getAid();
            } else {
                aid3 = null;
            }
            if (!Intrinsics.areEqual(aid3, strOptString)) {
                return;
            }
        }
        if (optJSONObject.optInt("from_pre_create") == 1) {
            return;
        }
        if (Intrinsics.areEqual(eventName, "loadDataFail") && this.g) {
            return;
        }
        switch (eventName.hashCode()) {
            case -1692248280:
                if (eventName.equals("card_template_video_info")) {
                    C1674270tYs.LIZ.onJsVideoInfoEvent(optJSONObject.optJSONArray("item_list"));
                    break;
                }
                break;
            case -1222559506:
                if (eventName.equals("loadDataFail")) {
                    this.g = true;
                    try {
                        numValueOf = Integer.valueOf(JSONObjectProtectorUtils.getInt(optJSONObject, "error_code"));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ali.tem.typ.lyn78.cal1.abs64", "ojsbrocase", "java/lang/Exception", ProfileManager.VERSION);
                        numValueOf = null;
                    }
                    LJIILIIL(numValueOf, "failure", optJSONObject.optString(PushMessageHelper.ERROR_MESSAGE));
                    StringBuilder sb = new StringBuilder("onJsBroadCastEvent: ");
                    sb.append(this.c);
                    sb.append(", aid:");
                    Aweme aweme3 = this.a;
                    if (aweme3 != null) {
                        aid4 = aweme3.getAid();
                    }
                    sb.append(aid4);
                    sb.append(", eventName:");
                    sb.append(eventName);
                    LJIIJJI(sb.toString());
                    break;
                }
                break;
            case -1188108815:
                if (eventName.equals("card_template_button_click")) {
                    String strOptString3 = optJSONObject.optString("type");
                    if (strOptString3 != null) {
                        int iHashCode = strOptString3.hashCode();
                        if (iHashCode != -1422950858) {
                            if (iHashCode != 951530617) {
                                if (iHashCode == 1671642405 && strOptString3.equals("dislike")) {
                                    LJIJJ(optJSONObject);
                                }
                            } else if (strOptString3.equals(MiPushMessage.KEY_CONTENT)) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                C1675200taN.LIZJ = jCurrentTimeMillis;
                                long j = C1675200taN.LJ;
                                C1675200taN.LJ = 0L;
                                C1675200taN.LJII = Long.valueOf(jCurrentTimeMillis - j);
                            }
                        } else if (strOptString3.equals("action")) {
                            LJIILL(optJSONObject);
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            C1675200taN.LIZJ = jCurrentTimeMillis2;
                            long j2 = C1675200taN.LJ;
                            C1675200taN.LJ = 0L;
                            C1675200taN.LJII = Long.valueOf(jCurrentTimeMillis2 - j2);
                        }
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onJsBroadCastEvent: ");
                    sb2.append(this.c);
                    sb2.append(", aid:");
                    Aweme aweme4 = this.a;
                    if (aweme4 != null) {
                        aid4 = aweme4.getAid();
                    }
                    sb2.append(aid4);
                    sb2.append(", eventName:");
                    sb2.append(eventName);
                    sb2.append(", type:");
                    sb2.append(strOptString3);
                    LJIIJJI(StringBuilderCache.release(sb2));
                    break;
                }
                break;
            case -728052685:
                if (eventName.equals("loadDataSuccess")) {
                    LJIILIIL(null, "success", null);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onJsBroadCastEvent: ");
                    sb3.append(this.c);
                    sb3.append(", aid:");
                    Aweme aweme5 = this.a;
                    if (aweme5 != null) {
                        aid4 = aweme5.getAid();
                    }
                    sb3.append(aid4);
                    sb3.append(", eventName:");
                    sb3.append(eventName);
                    LJIIJJI(StringBuilderCache.release(sb3));
                    break;
                }
                break;
            case -294121812:
                if (eventName.equals("getUpdateServerData")) {
                    String strOptString4 = optJSONObject.optString("feed_card_uuid");
                    InterfaceC1659530tB6 interfaceC1659530tB6 = this.b;
                    if (interfaceC1659530tB6 == null) {
                        return;
                    }
                    C1674220tYn c1674220tYn = C1674220tYn.LIZ;
                    Intrinsics.checkNotNull(strOptString2);
                    Intrinsics.checkNotNull(strOptString4);
                    c1674220tYn.onReceiveGetServerDataEvent(interfaceC1659530tB6, strOptString2, strOptString4);
                    break;
                }
                break;
            case 396540674:
                if (eventName.equals("card_template_close")) {
                    InterfaceC1659530tB6 interfaceC1659530tB62 = this.b;
                    if (interfaceC1659530tB62 != null && (iFeedDataContextFeedDataContext = interfaceC1659530tB62.feedDataContext()) != null) {
                        Aweme aweme6 = this.a;
                        if (aweme6 != null) {
                            aid2 = aweme6.getAid();
                        } else {
                            aid2 = null;
                        }
                        iFeedDataContextFeedDataContext.LJIIJ(aid2, "none");
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("onJsBroadCastEvent: ");
                    sb4.append(this.c);
                    sb4.append(", aid:");
                    Aweme aweme7 = this.a;
                    if (aweme7 != null) {
                        aid4 = aweme7.getAid();
                    }
                    sb4.append(aid4);
                    sb4.append(", eventName:");
                    sb4.append(eventName);
                    LJIIJJI(StringBuilderCache.release(sb4));
                    break;
                }
                break;
            case 1879066779:
                if (eventName.equals("subscribe_dissimilation_card")) {
                    Aweme aweme8 = this.a;
                    if (aweme8 != null && (feedEventCardInfo2 = aweme8.feedEventCardInfo) != null && (feedCardTemplateInfo2 = feedEventCardInfo2.feedCardTemplate) != null && (feedCardSubscribeConfig2 = feedCardTemplateInfo2.subscribeCardConfig) != null) {
                        feedCardSubscribeConfig2.isSubscribedForClient = true;
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("onJsBroadCastEvent: ");
                    sb5.append(this.c);
                    sb5.append(", aid:");
                    Aweme aweme9 = this.a;
                    if (aweme9 != null) {
                        aid4 = aweme9.getAid();
                    }
                    sb5.append(aid4);
                    sb5.append(", eventName:");
                    sb5.append(eventName);
                    LJIIJJI(StringBuilderCache.release(sb5));
                    break;
                }
                break;
            case 2134828980:
                if (eventName.equals("unsubscribe_dissimilation_card")) {
                    Aweme aweme10 = this.a;
                    if (aweme10 != null && (feedEventCardInfo = aweme10.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (feedCardSubscribeConfig = feedCardTemplateInfo.subscribeCardConfig) != null) {
                        feedCardSubscribeConfig.isSubscribedForClient = false;
                    }
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("onJsBroadCastEvent: ");
                    sb6.append(this.c);
                    sb6.append(", aid:");
                    Aweme aweme11 = this.a;
                    if (aweme11 != null) {
                        aid4 = aweme11.getAid();
                    }
                    sb6.append(aid4);
                    sb6.append(", eventName:");
                    sb6.append(eventName);
                    LJIIJJI(StringBuilderCache.release(sb6));
                    break;
                }
                break;
        }
        LJIJJLI(eventName, optJSONObject);
    }

    public final void LJIILIIL(Integer num, String loadResult, String str) {
        String eventType;
        String aid;
        String str2;
        String str3;
        Boolean boolValueOf;
        String str4;
        String str5;
        String str6;
        LogPbBean logPbBean;
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedCardLynxConfig feedCardLynxConfig;
        FeedEventCardInfo feedEventCardInfo2;
        FeedEventCardInfo feedEventCardInfo3;
        FeedCardTemplateInfo feedCardTemplateInfo2;
        FeedCardEventTrackInfo feedCardEventTrackInfo;
        FeedEventCardInfo feedEventCardInfo4;
        FeedCardTemplateInfo feedCardTemplateInfo3;
        FeedCardEventPushConfig feedCardEventPushConfig;
        FeedEventCardInfo feedEventCardInfo5;
        FeedCardTemplateInfo feedCardTemplateInfo4;
        FeedEventCardInfo feedEventCardInfo6;
        FeedParam feedParamP;
        Aweme aweme = this.a;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.b;
        String imprId = null;
        if (interfaceC1659530tB6 != null && (feedParamP = interfaceC1659530tB6.getFeedParamP()) != null) {
            eventType = feedParamP.getEventType();
        } else {
            eventType = null;
        }
        Intrinsics.checkNotNullParameter(loadResult, "loadResult");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        JSONObject jSONObjectLIZIZ = C1675190taM.LIZIZ(eventMapBuilderNewBuilder, aweme);
        if (jSONObjectLIZIZ != null) {
            C1675190taM.LIZ(eventMapBuilderNewBuilder, jSONObjectLIZIZ);
        }
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme != null && (feedEventCardInfo6 = aweme.feedEventCardInfo) != null) {
            str2 = feedEventCardInfo6.businessId;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("business_id", str2);
        if (aweme != null && (feedEventCardInfo5 = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo4 = feedEventCardInfo5.feedCardTemplate) != null) {
            str3 = feedCardTemplateInfo4.feedCardUuid;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("feed_card_uuid", str3);
        if (aweme != null && (feedEventCardInfo4 = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo3 = feedEventCardInfo4.feedCardTemplate) != null && (feedCardEventPushConfig = feedCardTemplateInfo3.eventPushConfig) != null) {
            boolValueOf = Boolean.valueOf(feedCardEventPushConfig.enable);
        } else {
            boolValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_bytelink_subscribe", boolValueOf);
        eventMapBuilderNewBuilder.appendParam("load_result", loadResult);
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        eventMapBuilderNewBuilder.appendParam("is_pitaya", 0);
        if (aweme != null && (feedEventCardInfo3 = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo2 = feedEventCardInfo3.feedCardTemplate) != null && (feedCardEventTrackInfo = feedCardTemplateInfo2.eventTrack) != null) {
            str4 = feedCardEventTrackInfo.transType;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("trans_type", str4);
        if (aweme != null && (feedEventCardInfo2 = aweme.feedEventCardInfo) != null) {
            str5 = feedEventCardInfo2.schema;
        } else {
            str5 = null;
        }
        eventMapBuilderNewBuilder.appendParam("schema", str5);
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (feedCardLynxConfig = feedCardTemplateInfo.lynxConfig) != null) {
            str6 = feedCardLynxConfig.dynamicUrl;
        } else {
            str6 = null;
        }
        eventMapBuilderNewBuilder.appendParam("dynamic_url", str6);
        eventMapBuilderNewBuilder.appendParam("error_code", num);
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_MESSAGE, str);
        if (aweme != null && (logPbBean = aweme.logPb) != null) {
            imprId = logPbBean.getImprId();
        }
        eventMapBuilderNewBuilder.appendParam("impr_id", imprId);
        Set<String> set = C1675600tb1.LIZ;
        eventMapBuilderNewBuilder.appendParam("main_card_type", C1675600tb1.LIZIZ(aweme));
        C1675190taM.LIZLLL(eventMapBuilderNewBuilder, aweme);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_card_lynx_load_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardTemplateTrackerKt", "com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardTemplateTrackerKt", "trackFeedCardLynxLoadResult", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
