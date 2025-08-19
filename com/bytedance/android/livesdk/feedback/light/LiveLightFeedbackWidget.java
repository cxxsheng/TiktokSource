package com.bytedance.android.livesdk.feedback.light;

import X.AbstractC1816306xC;
import X.C0ZSF;
import X.C0ZW2;
import X.C0ZW3;
import X.C2359291HGy;
import X.C274770Aj2;
import X.C274780Aj3;
import X.C290110BIo;
import X.InterfaceC1162704Zy;
import X.InterfaceC1418980mv7;
import X.InterfaceC1702306eo;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.feedback.light.LiveLightFeedbackWidget;
import com.bytedance.android.livesdk.feedback.utils.FeedbackMonitor;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feedback.ILiveFeedbackService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public abstract class LiveLightFeedbackWidget extends RoomRecyclableWidget implements Observer<KVData> {
    public C0ZW2 a;
    public HybridCard b;
    public ViewGroup d;
    public final CompositeDisposable c = new CompositeDisposable();
    public long e = -1;

    public void Ig(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
    }

    public void Jg(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
    }

    public abstract C0ZW2 Kg();

    @Override // androidx.lifecycle.Observer
    public void onChanged(KVData kVData) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public abstract void uh(HybridCard hybridCard);

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onUnload() {
        InterfaceC1702306eo<C0ZW3> interfaceC1702306eoXd0;
        C0ZW3 value;
        C0ZW2 c0zw2 = this.a;
        if (c0zw2 != null && (interfaceC1702306eoXd0 = c0zw2.xd0()) != null && (value = interfaceC1702306eoXd0.getValue()) != null) {
            value.LIZIZ();
        }
        this.c.clear();
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            viewGroup.setVisibility(8);
        }
        th();
        HybridCard hybridCard = this.b;
        if (hybridCard != null) {
            hybridCard.release();
        }
        this.b = null;
        this.e = -1L;
        C0ZW2 c0zw22 = this.a;
        if (c0zw22 != null) {
            c0zw22.s90(false);
            c0zw22.xd0().getValue().LIZLLL();
        }
        this.d = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x015d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void th() {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feedback.light.LiveLightFeedbackWidget.th():void");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        ViewGroup viewGroup;
        View view = this.contentView;
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        this.d = viewGroup;
    }

    public final void vh(FeedbackCard.FeedbackStatus feedbackStatus) {
        InterfaceC1162704Zy<? extends FeedItem> interfaceC1162704ZyWM0;
        FeedItem value;
        Room room;
        FeedbackCard feedbackCard;
        C0ZW2 c0zw2 = this.a;
        if (c0zw2 != null && (interfaceC1162704ZyWM0 = c0zw2.wM0()) != null && (value = interfaceC1162704ZyWM0.getValue()) != null && (room = value.getRoom()) != null && (feedbackCard = room.mFeedbackCard) != null) {
            feedbackCard.updateFeedbackStatus(feedbackStatus);
        }
    }

    public final String wh(String str) {
        try {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            return builderBuildUpon.appendQueryParameter("fullscreen", String.valueOf(true)).toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.fee2.lig8.liv356", "urapp", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LiveLightFeedbackWidget", "url append params faild.", e);
            return null;
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onLoad(Object[] objArr) {
        this.e = -1L;
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            viewGroup.setVisibility(8);
        }
        C0ZW2 c0zw2Kg = Kg();
        this.a = c0zw2Kg;
        if (c0zw2Kg != null) {
            c0zw2Kg.q40(this.dataCenter);
        }
        C0ZW2 c0zw2 = this.a;
        if (c0zw2 != null) {
            InterfaceC1162704Zy<? extends FeedItem> interfaceC1162704ZyWM0 = c0zw2.wM0();
            FeedItem value = interfaceC1162704ZyWM0.getValue();
            if (value != null) {
                Lg(value);
            }
            RxUtilKt.LIZIZ(interfaceC1162704ZyWM0.onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 209), 88), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(99), 88)), this.c);
            RxUtilKt.LIZIZ(c0zw2.FE().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 210), 88)), this.c);
            if (C0ZSF.LIZ.getValue().getEnableDelete()) {
                RxUtilKt.LIZIZ(c0zw2.Mg0().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 211), 88)), this.c);
            }
            RxUtilKt.LIZIZ(c0zw2.ND().onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 212), 88)), this.c);
            RxUtilKt.LIZIZ(c0zw2.Ha0().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, c0zw2, 46), 88), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(100), 88)), this.c);
            RxUtilKt.LIZIZ(c0zw2.vx().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 213), 88), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(98), 88)), this.c);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("DATA_IS_HIDE_INTERACTION", this);
        }
        runWithRoomEntered(new ALambdaS906S0100000_22(this, 214));
    }

    public final void Lg(FeedItem feedItem) {
        String idStr;
        Long lValueOf;
        String idStr2;
        String strWh;
        String strWh2;
        AbstractC1816306xC abstractC1816306xC;
        FeedbackCard feedbackCard;
        String json;
        String str;
        String str2;
        String str3;
        String idStr3;
        String logInfo;
        String string;
        String recentRoomIds;
        Integer index;
        Map<String, String> map;
        Map<String, String> map2;
        Map<String, String> map3;
        InterfaceC1162704Zy<? extends FeedItem> interfaceC1162704ZyWM0;
        FeedItem value;
        Room room;
        String webUrl;
        String lynxUrl;
        Room room2;
        Room room3;
        FeedbackMonitor.Monitor monitor = new FeedbackMonitor.Monitor();
        monitor.LIZ = "LiveLightFeedbackWidget";
        monitor.LIZJ("initLynxAndShowFeedback");
        Pair[] pairArr = new Pair[2];
        DataCenter dataCenter = this.dataCenter;
        HybridCard hybridCard = null;
        if (dataCenter != null && (room3 = DataCenterExtensionsKt.room(dataCenter)) != null) {
            idStr = room3.getIdStr();
        } else {
            idStr = null;
        }
        pairArr[0] = TuplesKt.to("roomId", idStr);
        Room room4 = feedItem.getRoom();
        if (room4 != null) {
            lValueOf = Long.valueOf(room4.getId());
        } else {
            lValueOf = null;
        }
        pairArr[1] = TuplesKt.to("feedbackCard roomId", lValueOf);
        monitor.LIZIZ(pairArr);
        monitor.LIZLLL();
        long id = feedItem.getRoom().getId();
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        if (id == DataCenterExtensionsKt.room(dataCenter2).getId()) {
            FeedbackMonitor.Monitor monitor2 = new FeedbackMonitor.Monitor();
            monitor2.LIZ = "LiveLightFeedbackWidget";
            monitor2.LIZJ("initLynxContainer");
            Pair[] pairArr2 = new Pair[1];
            DataCenter dataCenter3 = this.dataCenter;
            if (dataCenter3 != null && (room2 = DataCenterExtensionsKt.room(dataCenter3)) != null) {
                idStr2 = room2.getIdStr();
            } else {
                idStr2 = null;
            }
            pairArr2[0] = TuplesKt.to("roomId", idStr2);
            monitor2.LIZIZ(pairArr2);
            monitor2.LIZLLL();
            C0ZW2 c0zw2 = this.a;
            if (c0zw2 != null && (lynxUrl = c0zw2.getLynxUrl()) != null) {
                strWh = wh(lynxUrl);
            } else {
                strWh = null;
            }
            C0ZW2 c0zw22 = this.a;
            if (c0zw22 != null && (webUrl = c0zw22.getWebUrl()) != null) {
                strWh2 = wh(webUrl);
            } else {
                strWh2 = null;
            }
            Uri uriLIZ = C290110BIo.LIZ(strWh, strWh2);
            if (uriLIZ != null) {
                IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class);
                Context context = this.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                HybridCard hybridCard2 = iBaseBrowserService.getHybridCard(context, uriLIZ, -1, new CommonLifecycle() { // from class: X.0ZW4
                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onLoadSuccess(View view) {
                        String idStr4;
                        Room room5;
                        super.onLoadSuccess(view);
                        FeedbackMonitor.Monitor monitor3 = new FeedbackMonitor.Monitor();
                        monitor3.LIZ = "LiveLightFeedbackWidget";
                        monitor3.LIZJ("initLynxContainer---onLoadSuccess");
                        Pair[] pairArr3 = new Pair[1];
                        DataCenter dataCenter4 = this.LIZ.dataCenter;
                        if (dataCenter4 != null && (room5 = DataCenterExtensionsKt.room(dataCenter4)) != null) {
                            idStr4 = room5.getIdStr();
                        } else {
                            idStr4 = null;
                        }
                        pairArr3[0] = TuplesKt.to("roomId", idStr4);
                        monitor3.LIZIZ(pairArr3);
                        monitor3.LIZLLL();
                        LiveLightFeedbackWidget liveLightFeedbackWidget = this.LIZ;
                        liveLightFeedbackWidget.getClass();
                        ALogger.d("LiveLightFeedbackWidget", "onLynxLoadSuccess");
                        HybridCard hybridCard3 = liveLightFeedbackWidget.b;
                        if (hybridCard3 != null) {
                            liveLightFeedbackWidget.uh(hybridCard3);
                        }
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onLoadStart(View view, boolean z) {
                        super.onLoadStart(view, z);
                        this.LIZ.getClass();
                        ALogger.d("LiveLightFeedbackWidget", "onLynxLoadStart");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final boolean onFallback(int i, String errorMessage) {
                        String idStr4;
                        Room room5;
                        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                        FeedbackMonitor.Monitor monitor3 = new FeedbackMonitor.Monitor();
                        monitor3.LIZ = "LiveLightFeedbackWidget";
                        monitor3.LIZJ("initLynxContainer---onFallback");
                        Pair[] pairArr3 = new Pair[1];
                        DataCenter dataCenter4 = this.LIZ.dataCenter;
                        if (dataCenter4 != null && (room5 = DataCenterExtensionsKt.room(dataCenter4)) != null) {
                            idStr4 = room5.getIdStr();
                        } else {
                            idStr4 = null;
                        }
                        pairArr3[0] = TuplesKt.to("roomId", idStr4);
                        monitor3.LIZIZ(pairArr3);
                        monitor3.LIZLLL();
                        return super.onFallback(i, errorMessage);
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onInnerFallback(int i, String errorMessage) {
                        String idStr4;
                        Room room5;
                        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                        FeedbackMonitor.Monitor monitor3 = new FeedbackMonitor.Monitor();
                        monitor3.LIZ = "LiveLightFeedbackWidget";
                        monitor3.LIZJ("initLynxContainer---onInnerFallback");
                        Pair[] pairArr3 = new Pair[1];
                        DataCenter dataCenter4 = this.LIZ.dataCenter;
                        if (dataCenter4 != null && (room5 = DataCenterExtensionsKt.room(dataCenter4)) != null) {
                            idStr4 = room5.getIdStr();
                        } else {
                            idStr4 = null;
                        }
                        pairArr3[0] = TuplesKt.to("roomId", idStr4);
                        monitor3.LIZIZ(pairArr3);
                        monitor3.LIZLLL();
                        super.onInnerFallback(i, errorMessage);
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onLoadFail(View view, String str4, String str5) {
                        String idStr4;
                        Room room5;
                        Room room6;
                        super.onLoadFail(view, str4, str5);
                        FeedbackMonitor.Monitor monitor3 = new FeedbackMonitor.Monitor();
                        monitor3.LIZ = "LiveLightFeedbackWidget";
                        monitor3.LIZJ("initLynxContainer---onLoadFail");
                        Pair[] pairArr3 = new Pair[1];
                        DataCenter dataCenter4 = this.LIZ.dataCenter;
                        String idStr5 = null;
                        if (dataCenter4 != null && (room6 = DataCenterExtensionsKt.room(dataCenter4)) != null) {
                            idStr4 = room6.getIdStr();
                        } else {
                            idStr4 = null;
                        }
                        pairArr3[0] = TuplesKt.to("roomId", idStr4);
                        monitor3.LIZIZ(pairArr3);
                        monitor3.LIZLLL();
                        LiveLightFeedbackWidget liveLightFeedbackWidget = this.LIZ;
                        liveLightFeedbackWidget.getClass();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("the light feedback lynx load fail");
                        DataCenter dataCenter5 = liveLightFeedbackWidget.dataCenter;
                        if (dataCenter5 != null && (room5 = DataCenterExtensionsKt.room(dataCenter5)) != null) {
                            idStr5 = room5.getIdStr();
                        }
                        sb.append(idStr5);
                        ALogger.e("LiveLightFeedbackWidget", StringBuilderCache.release(sb));
                    }
                });
                if (hybridCard2 != null) {
                    hybridCard2.setJSBridgeListener(new InterfaceC1418980mv7() { // from class: X.0ZW5
                        @Override // X.InterfaceC1418980mv7
                        public final void onJSBridgeCreated(IJSBridgeManager manager) {
                            List<Pair<String, BaseStatefulMethod.Provider>> listAy;
                            Intrinsics.checkNotNullParameter(manager, "manager");
                            C0ZW2 c0zw23 = this.a.a;
                            if (c0zw23 != null && (listAy = c0zw23.ay()) != null) {
                                Iterator<T> it = listAy.iterator();
                                while (it.hasNext()) {
                                    Pair pair = (Pair) it.next();
                                    manager.registerMethod((String) pair.getFirst(), (BaseStatefulMethod.Provider) pair.getSecond());
                                }
                            }
                        }
                    });
                    ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                    if (filter instanceof C274770Aj2) {
                        abstractC1816306xC = (AbstractC1816306xC) filter;
                    } else {
                        abstractC1816306xC = null;
                    }
                    HashMap map4 = new HashMap();
                    C0ZW2 c0zw23 = this.a;
                    if (c0zw23 != null && (interfaceC1162704ZyWM0 = c0zw23.wM0()) != null && (value = interfaceC1162704ZyWM0.getValue()) != null && (room = value.getRoom()) != null) {
                        feedbackCard = room.mFeedbackCard;
                    } else {
                        feedbackCard = null;
                    }
                    String str4 = "";
                    if (feedbackCard == null || (json = GsonProtectorUtils.toJson(GsonHelper.get(), feedbackCard)) == null) {
                        json = "";
                    }
                    map4.put("feedbackData", json);
                    DataCenter dataCenter4 = this.dataCenter;
                    Intrinsics.checkNotNullExpressionValue(dataCenter4, "dataCenter");
                    map4.put("room_id", String.valueOf(DataCenterExtensionsKt.room(dataCenter4).getId()));
                    if (abstractC1816306xC == null || (map3 = abstractC1816306xC.LIZ) == null || (str = map3.get("enter_from_merge")) == null) {
                        str = "";
                    }
                    map4.put("enter_from_merge", str);
                    if (abstractC1816306xC == null || (map2 = abstractC1816306xC.LIZ) == null || (str2 = map2.get("enter_method")) == null) {
                        str2 = "";
                    }
                    map4.put("enter_method", str2);
                    if (abstractC1816306xC == null || (map = abstractC1816306xC.LIZ) == null || (str3 = map.get("action_type")) == null) {
                        str3 = "";
                    }
                    map4.put("action_type", str3);
                    DataCenter dataCenter5 = this.dataCenter;
                    Intrinsics.checkNotNullExpressionValue(dataCenter5, "dataCenter");
                    String requestId = DataCenterExtensionsKt.room(dataCenter5).getRequestId();
                    if (requestId == null) {
                        requestId = "";
                    }
                    map4.put("request_id", requestId);
                    DataCenter dataCenter6 = this.dataCenter;
                    Intrinsics.checkNotNullExpressionValue(dataCenter6, "dataCenter");
                    User owner = DataCenterExtensionsKt.room(dataCenter6).getOwner();
                    if (owner != null) {
                        idStr3 = owner.getIdStr();
                    } else {
                        idStr3 = null;
                    }
                    map4.put("anchor_id", String.valueOf(idStr3));
                    map4.put("flow_type", "room");
                    if (feedbackCard == null || (logInfo = feedbackCard.getLogInfo()) == null) {
                        logInfo = "";
                    }
                    map4.put("question_text", logInfo);
                    map4.put("question_type", "single");
                    if (feedbackCard == null || (index = feedbackCard.getIndex()) == null || (string = index.toString()) == null) {
                        string = "0";
                    }
                    map4.put("draw_order", string);
                    ILiveFeedbackService iLiveFeedbackService = (ILiveFeedbackService) ServiceManager.getService(ILiveFeedbackService.class);
                    if (iLiveFeedbackService != null && (recentRoomIds = iLiveFeedbackService.getRecentRoomIds()) != null) {
                        str4 = recentRoomIds;
                    }
                    map4.put("recent_room_ids", str4);
                    map4.put("pk_id", Long.valueOf(((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiDataHolderExternal().LJJJJLL()));
                    Jg(map4);
                    hybridCard2.load(null, map4);
                    hybridCard = hybridCard2;
                }
            }
            this.b = hybridCard;
        }
    }
}
