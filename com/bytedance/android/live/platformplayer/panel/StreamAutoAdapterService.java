package com.bytedance.android.live.platformplayer.panel;

import X.C0ZNM;
import X.C1483580obJ;
import X.C1HH8;
import X.C1HHB;
import X.C1HHC;
import X.C1HHG;
import X.C1HHH;
import X.C274780Aj3;
import Y.AConsumerS138S0100000_51;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.platformplayer.model.LivePanelEvent;
import com.bytedance.android.live.platformplayer.model.LivePanelType;
import com.bytedance.android.live.platformplayer.service.IStreamAutoAdapterService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.NewLiveProfileDialogShowEvent;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.StreamAutoAdapterConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class StreamAutoAdapterService implements IStreamAutoAdapterService {
    public static C1HHG e;
    public static C1HHH h;
    public static DataCenter k;
    public static long n;
    public static volatile boolean o;
    public static final StreamAutoAdapterService a = new StreamAutoAdapterService();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(12));
    public static final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(10));
    public static final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(13));
    public static final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(9));
    public static final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(397));
    public static final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(11));
    public static final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(8));
    public static final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(396));

    /* renamed from: m, reason: collision with root package name */
    public static final Lazy f6037m = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(7));

    public static StreamAutoAdapterConfig LIZIZ() {
        return (StreamAutoAdapterConfig) l.getValue();
    }

    public final void init() {
        ServiceManager.registerService(IStreamAutoAdapterService.class, this);
        C1HHB c1hhb = (C1HHB) b.getValue();
        c1hhb.getClass();
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(LivePanelEvent.class).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(c1hhb, 9), 10)), c1hhb.LIZIZ);
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C1483580obJ.class).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(c1hhb, 10), 10)), c1hhb.LIZIZ);
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(NewLiveProfileDialogShowEvent.class).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(c1hhb, 11), 10), new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(c1hhb, 12), 10)), c1hhb.LIZIZ);
    }

    public final void LJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.i("stream_auto_adapter", msg);
    }

    @Override // com.bytedance.android.live.platformplayer.service.IStreamAutoAdapterService
    public final void notifyPanelEvent(LivePanelEvent panelEvent) {
        Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
        if (panelEvent.LJII) {
            LIZJ(panelEvent);
        } else {
            RxBus.LIZJ().LIZ(panelEvent);
        }
    }

    public static void LJFF(LivePanelEvent panelEvent) {
        Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
        if (Intrinsics.areEqual(panelEvent.LIZIZ, "close")) {
            return;
        }
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        HashMap map = new HashMap();
        map.put("panel_scene", panelEvent.LIZ.getIdentifier());
        map.put("strategy_type", ProfileManager.VERSION);
        middlewareLiveLoggerInst.sendLog("livesdk_live_screen_adaptive_strategy", map, IRoom.class, C274780Aj3.class);
    }

    public final void LIZJ(LivePanelEvent panelEvent) {
        boolean zBooleanValue;
        Boolean bool;
        Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
        if (!o) {
            LJFF(panelEvent);
            return;
        }
        Lazy lazy = g;
        C0ZNM c0znm = (C0ZNM) lazy.getValue();
        if (((Boolean) c0znm.LJIIIZ.getValue()).booleanValue()) {
            c0znm.LIZ(c0znm.LJIIIIZZ);
        }
        if (c0znm.LJII.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("in ");
            sb.append(((C0ZNM) lazy.getValue()).LJII);
            sb.append(" disable stream auto adapter");
            LJ(StringBuilderCache.release(sb));
            return;
        }
        DataCenter dataCenter = k;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        C1HHH c1hhh = h;
        if (c1hhh != null && c1hhh.LIZ(panelEvent, ((C1HHC) c.getValue()).LIZJ, !zBooleanValue)) {
            if (Intrinsics.areEqual(panelEvent.LIZIZ, "open")) {
                C1HHG c1hhg = e;
                if (c1hhg != null) {
                    c1hhg.LIZLLL(((C1HHC) c.getValue()).LIZJ, panelEvent, Boolean.valueOf(!zBooleanValue));
                    return;
                }
                return;
            }
            C1HHG c1hhg2 = e;
            if (c1hhg2 == null) {
                return;
            }
            c1hhg2.LIZ(panelEvent, Boolean.valueOf(!zBooleanValue));
        }
    }

    @Override // com.bytedance.android.live.platformplayer.service.IStreamAutoAdapterService
    public final void handlePanelScroll(LivePanelType panelType, float f2) {
        boolean zBooleanValue;
        C1HHG c1hhg;
        Boolean bool;
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        if (!o) {
            return;
        }
        DataCenter dataCenter = k;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        C1HHH c1hhh = h;
        if (c1hhh != null && c1hhh.LIZIZ(panelType, !zBooleanValue) && (c1hhg = e) != null) {
            c1hhg.LIZJ(f2);
        }
    }

    @Override // com.bytedance.android.live.platformplayer.service.IStreamAutoAdapterService
    public final void l1(long j2, DataCenter dataCenter) {
        int iHashCode;
        if (j2 != n) {
            return;
        }
        if (new SSettingKey<Boolean>() { // from class: X.0Okc
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            k = null;
        }
        if (!o) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRoomExit dataCenter@");
        if (dataCenter != null) {
            iHashCode = dataCenter.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append('}');
        LJ(StringBuilderCache.release(sb));
        C1HHB c1hhb = (C1HHB) b.getValue();
        if (dataCenter != null) {
            dataCenter.removeObserver("cmd_gift_dialog_switch", c1hhb.LIZLLL);
        } else {
            c1hhb.getClass();
        }
        ((C1HH8) d.getValue()).LJZL();
        C1HHG c1hhg = e;
        if (c1hhg != null) {
            c1hhg.LJZL();
        }
        C0ZNM c0znm = (C0ZNM) g.getValue();
        DataCenter dataCenter2 = c0znm.LIZIZ.get();
        if (dataCenter2 != null) {
            dataCenter2.removeObserver(c0znm.LJIIJ);
        }
        c0znm.LJII = "";
        c0znm.LJIIIIZZ = null;
        C1HHC c1hhc = (C1HHC) c.getValue();
        if (dataCenter == null) {
            c1hhc.getClass();
        } else {
            OnMessageListener onMessageListenerRemove = c1hhc.LIZIZ.remove(Integer.valueOf(dataCenter.hashCode()));
            IMessageManager iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
            if (iMessageManager != null) {
                iMessageManager.removeMessageListener(onMessageListenerRemove);
            }
            c1hhc.LIZJ = null;
        }
        C1HHH c1hhh = h;
        if (c1hhh != null) {
            c1hhh.clear();
        }
        o = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a3  */
    @Override // com.bytedance.android.live.platformplayer.service.IStreamAutoAdapterService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRoomEnter(com.bytedance.ies.sdk.widgets.DataCenter r10, com.bytedance.android.livesdkapi.roomplayer.LivePlayerView r11) {
        /*
            Method dump skipped, instructions count: 441
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.platformplayer.panel.StreamAutoAdapterService.onRoomEnter(com.bytedance.ies.sdk.widgets.DataCenter, com.bytedance.android.livesdkapi.roomplayer.LivePlayerView):void");
    }
}
