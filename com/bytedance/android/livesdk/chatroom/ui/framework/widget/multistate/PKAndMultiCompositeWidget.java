package com.bytedance.android.livesdk.chatroom.ui.framework.widget.multistate;

import X.C0CMU;
import X.C1543505uI;
import X.C1563605xX;
import X.C1572805z1;
import X.C15909064q;
import X.C1633706Lc;
import X.C672110QHu;
import X.InterfaceC1540405tn;
import X.InterfaceC1554905w8;
import X.InterfaceC1558805wl;
import X.InterfaceC1560405x1;
import X.InterfaceC1702406ep;
import X.InterfaceC312270C5u;
import Y.AActionS406S0200000_3;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS143S0100000_3;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.link.data.RevPkState;
import com.bytedance.android.live.liveinteract.api.chatroom.event.LinkInRoomAudioEvent;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.ApmTraceEvent;
import com.bytedance.android.livesdk.chatroom.event.LinkCrossRoomEvent;
import com.bytedance.android.livesdk.chatroom.event.VideoTalkRoomEvent;
import com.bytedance.android.livesdk.chatroom.ui.framework.IComponentAbilityKt;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.config.LIVE_KSONG_PUBLIC_SCREEN_ADJUST;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class PKAndMultiCompositeWidget extends MiddlewareRoomWidget implements Observer<KVData> {
    public InterfaceC1540405tn a;
    public InterfaceC1558805wl b;
    public InterfaceC1554905w8 c;
    public float d;
    public boolean e;
    public final CompositeDisposable f = new CompositeDisposable();

    public void Ah() {
    }

    public void Bh(int i) {
    }

    public void Ch(RevPkState pkState) {
        Intrinsics.checkNotNullParameter(pkState, "pkState");
    }

    public void Dh(boolean z, boolean z2) {
    }

    public void Eh(VideoTalkRoomEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public void Ig(boolean z) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public boolean th() {
        return false;
    }

    public void uh(boolean z) {
    }

    public void vh(boolean z) {
    }

    public void wh(int i) {
    }

    public void xh() {
    }

    public final View Cz0() {
        InterfaceC1558805wl interfaceC1558805wl = this.b;
        if (interfaceC1558805wl != null) {
            return interfaceC1558805wl.Cz0();
        }
        return null;
    }

    public final InterfaceC1560405x1 Jg() {
        LayerContext componentContext = getComponentContext();
        if (componentContext != null) {
            return C1572805z1.LIZLLL(componentContext);
        }
        return null;
    }

    public final View Kg() {
        InterfaceC1558805wl interfaceC1558805wl = this.b;
        if (interfaceC1558805wl != null) {
            return interfaceC1558805wl.ap();
        }
        return null;
    }

    public final boolean Lg() {
        InterfaceC1554905w8 interfaceC1554905w8 = this.c;
        if (interfaceC1554905w8 == null || interfaceC1554905w8.Ad0(C15909064q.LJJJJIZL) == null) {
            return false;
        }
        return true;
    }

    public final boolean Qj0() {
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null) {
            return interfaceC1540405tn.Qj0();
        }
        return false;
    }

    public final Room getRoom() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            return DataCenterExtensionsKt.room(dataCenter);
        }
        return null;
    }

    public final int jv0() {
        InterfaceC1558805wl interfaceC1558805wl = this.b;
        if (interfaceC1558805wl != null) {
            return interfaceC1558805wl.jv0();
        }
        return 0;
    }

    public final boolean isAudioLiveMode() {
        LiveMode liveMode;
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null) {
            liveMode = interfaceC1540405tn.getLiveMode();
        } else {
            liveMode = null;
        }
        if (liveMode == LiveMode.AUDIO) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        this.f.dispose();
        this.a = null;
        this.b = null;
        this.c = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        PropertyOwner loadState;
        Disposable disposableLJ;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epIn1;
        InterfaceC312270C5u value;
        BehaviorSubject behaviorSubjectLJJIIJ;
        Disposable disposableSubscribe;
        C0CMU pkServiceExternal;
        IKtvService iKtvService;
        Observable<Integer> ktvAllStateObservable;
        Disposable disposableSubscribe2;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        this.a = C1572805z1.LIZIZ(getComponentContext());
        this.b = C1572805z1.LJI(getComponentContext());
        this.c = C1572805z1.LIZ(getComponentContext());
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("cmd_interact_audio", this);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.observe("data_is_score_open", this);
        }
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            dataCenter3.observeForever("cmd_pk_state_change", this);
        }
        DataCenter dataCenter4 = this.dataCenter;
        if (dataCenter4 != null) {
            dataCenter4.observeForever("cmd_multi_state_change", this);
        }
        DataCenter dataCenter5 = this.dataCenter;
        if (dataCenter5 != null) {
            dataCenter5.observeForever("cmd_video_talkroom_state_change", this);
        }
        DataCenter dataCenter6 = this.dataCenter;
        if (dataCenter6 != null) {
            dataCenter6.observeForever("cmd_equal_talkroom_state_change", this);
        }
        DataCenter dataCenter7 = this.dataCenter;
        if (dataCenter7 != null) {
            dataCenter7.observe("cmd_enter_room_multil_link_room_mode_sysnc", this);
        }
        DataCenter dataCenter8 = this.dataCenter;
        if (dataCenter8 != null) {
            dataCenter8.observe("data_link_state", this);
        }
        if (LIVE_KSONG_PUBLIC_SCREEN_ADJUST.INSTANCE.getValue().booleanValue() && (iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class)) != null && (ktvAllStateObservable = iKtvService.getKtvAllStateObservable()) != null && (disposableSubscribe2 = ktvAllStateObservable.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 526), 308))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.f);
        }
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal != null && (pkServiceExternal = iLinkServiceExternal.getPkServiceExternal()) != null) {
            AObjectS143S0100000_3 aObjectS143S0100000_3 = new AObjectS143S0100000_3(this, 90);
            pkServiceExternal.LJI(aObjectS143S0100000_3);
            this.f.add(Disposables.LIZ(new AActionS406S0200000_3(pkServiceExternal, aObjectS143S0100000_3, 9)));
        }
        MiddlewareRoomContext middlewareRoomContext = getMiddlewareRoomContext();
        if ((middlewareRoomContext instanceof RoomContext) && middlewareRoomContext != null && (interfaceC1702406epIn1 = middlewareRoomContext.in1()) != null && (value = interfaceC1702406epIn1.getValue()) != null && (behaviorSubjectLJJIIJ = value.LJJIIJ()) != null && (disposableSubscribe = behaviorSubjectLJJIIJ.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 527), 308))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.f);
        }
        InterfaceC1554905w8 interfaceC1554905w8 = this.c;
        if (interfaceC1554905w8 != null && (loadState = interfaceC1554905w8.getLoadState()) != null && (disposableLJ = IComponentAbilityKt.LJ(loadState, new ALambdaS834S0100000_3(this, 243))) != null) {
            RxUtilKt.LIZIZ(disposableLJ, this.f);
        }
    }

    public void zh(C672110QHu event) {
        Room room;
        View viewCz0;
        View viewCz02;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Qj0() || (room = getRoom()) == null) {
            return;
        }
        int i = event.LJ;
        boolean z = false;
        if (i == 1) {
            if (room.isLiveTypeAudio() && (viewCz02 = Cz0()) != null) {
                viewCz02.setVisibility(8);
            }
            Ah();
            InterfaceC1560405x1 interfaceC1560405x1Jg = Jg();
            if (interfaceC1560405x1Jg != null) {
                Integer numValueOf = Integer.valueOf(event.LJI);
                Integer numValueOf2 = Integer.valueOf(event.LJFF);
                InterfaceC1540405tn interfaceC1540405tn = this.a;
                if (interfaceC1540405tn != null && interfaceC1540405tn.LP0()) {
                    z = true;
                }
                interfaceC1560405x1Jg.zx0(true, numValueOf, numValueOf2, Boolean.valueOf(z));
                return;
            }
            return;
        }
        if (i != 2) {
            return;
        }
        if (room.isLiveTypeAudio() && (viewCz0 = Cz0()) != null) {
            viewCz0.setVisibility(0);
        }
        xh();
        InterfaceC1560405x1 interfaceC1560405x1Jg2 = Jg();
        if (interfaceC1560405x1Jg2 == null) {
            return;
        }
        interfaceC1560405x1Jg2.zx0(false, null, null, null);
    }

    public void onPkStateChanged(LinkCrossRoomEvent event) {
        Room room;
        View viewCz0;
        View viewCz02;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Qj0() || (room = getRoom()) == null) {
            return;
        }
        int i = event.LIZ;
        boolean z = false;
        if (i == 0) {
            if (room.isLiveTypeAudio() && (viewCz02 = Cz0()) != null) {
                viewCz02.setVisibility(8);
            }
            IService service = ServiceManager.getService(ILinkServiceExternal.class);
            Intrinsics.checkNotNull(service);
            int i2 = ((ILinkServiceExternal) service).getPkServiceExternal().Bc().LIZ;
            IService service2 = ServiceManager.getService(ILinkServiceExternal.class);
            Intrinsics.checkNotNull(service2);
            int i3 = ((ILinkServiceExternal) service2).getPkServiceExternal().Bc().LIZJ + i2;
            InterfaceC1560405x1 interfaceC1560405x1Jg = Jg();
            if (interfaceC1560405x1Jg != null) {
                Integer numValueOf = Integer.valueOf(i2);
                Integer numValueOf2 = Integer.valueOf(i3);
                InterfaceC1540405tn interfaceC1540405tn = this.a;
                if (interfaceC1540405tn != null && interfaceC1540405tn.LP0()) {
                    z = true;
                }
                interfaceC1560405x1Jg.Gg0(true, numValueOf, numValueOf2, Boolean.valueOf(z));
                return;
            }
            return;
        }
        if (i != 1) {
            return;
        }
        Object obj = event.LIZIZ;
        if (obj instanceof Boolean) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) obj).booleanValue()) {
                return;
            }
        }
        if (room.isLiveTypeAudio() && (viewCz0 = Cz0()) != null) {
            viewCz0.setVisibility(0);
        }
        InterfaceC1560405x1 interfaceC1560405x1Jg2 = Jg();
        if (interfaceC1560405x1Jg2 == null) {
            return;
        }
        interfaceC1560405x1Jg2.Gg0(false, null, null, null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        boolean z;
        String key;
        Integer num;
        VideoTalkRoomEvent videoTalkRoomEvent;
        boolean zBooleanValue;
        C672110QHu c672110QHu;
        Integer num2;
        LinkCrossRoomEvent linkCrossRoomEvent;
        InterfaceC1540405tn interfaceC1540405tn;
        Room room;
        Map<String, Long> map;
        String key2;
        KVData kVData = (KVData) obj;
        InterfaceC1540405tn interfaceC1540405tn2 = this.a;
        boolean zBooleanValue2 = false;
        int iHb0 = 0;
        boolean z2 = false;
        boolean zBooleanValue3 = false;
        if (interfaceC1540405tn2 != null && interfaceC1540405tn2.Qj0()) {
            InterfaceC1540405tn interfaceC1540405tn3 = this.a;
            if (interfaceC1540405tn3 != null && interfaceC1540405tn3.LP0()) {
                z = true;
            } else {
                z = false;
            }
            Integer numValueOf = null;
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("key:");
                if (kVData != null) {
                    key2 = kVData.getKey();
                } else {
                    key2 = null;
                }
                sb.append(key2);
                sb.append("---top:");
                View viewKg = Kg();
                if (viewKg != null) {
                    numValueOf = Integer.valueOf(viewKg.getTop());
                }
                sb.append(numValueOf);
                ALogger.i("fragment_onChanged", StringBuilderCache.release(sb));
            }
            if (kVData == null || (key = kVData.getKey()) == null) {
                return;
            }
            switch (key.hashCode()) {
                case -1540323875:
                    if (key.equals("cmd_pk_state_change") && (linkCrossRoomEvent = (LinkCrossRoomEvent) kVData.getData()) != null) {
                        InterfaceC1540405tn interfaceC1540405tn4 = this.a;
                        if (((interfaceC1540405tn4 != null && interfaceC1540405tn4.LP0()) || ((interfaceC1540405tn = this.a) != null && interfaceC1540405tn.isAudiencePortrait())) && Qj0() && ((room = getRoom()) == null || (map = room.linkMap) == null || !map.containsKey(ProfileManager.VERSION))) {
                            InterfaceC1558805wl interfaceC1558805wl = this.b;
                            if (interfaceC1558805wl != null) {
                                iHb0 = interfaceC1558805wl.Hb0();
                            }
                            th();
                            C1563605xX.LIZ(linkCrossRoomEvent, iHb0);
                        }
                        onPkStateChanged(linkCrossRoomEvent);
                        C1543505uI.LIZIZ(this.dataCenter, "CMD_LINK_CROSS_ROOM_STATE_CHANGE");
                        RxBus.LIZJ().LIZ(new ApmTraceEvent("LinkCrossRoom", String.valueOf(linkCrossRoomEvent.LIZ)));
                        break;
                    }
                    break;
                case -1470664839:
                    if (key.equals("cmd_enter_room_multil_link_room_mode_sysnc") && (num2 = (Integer) kVData.getData()) != null) {
                        Bh(num2.intValue());
                        break;
                    }
                    break;
                case -1091008631:
                    if (key.equals("cmd_multi_state_change") && (c672110QHu = (C672110QHu) kVData.getData()) != null) {
                        C1543505uI.LIZIZ(this.dataCenter, "CMD_LINK_MULTI_ROOM_STATE_CHANGE");
                        zh(c672110QHu);
                        RxBus.LIZJ().LIZ(new ApmTraceEvent("MultiAnchor", String.valueOf(c672110QHu.LJ)));
                        break;
                    }
                    break;
                case -1073136005:
                    if (key.equals("data_talk_room_capture_audio_notification_show_state")) {
                        Boolean bool = (Boolean) kVData.getData();
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        Dh(zBooleanValue, false);
                        break;
                    }
                    break;
                case -271145422:
                    if (key.equals("cmd_interact_audio")) {
                        LinkInRoomAudioEvent linkInRoomAudioEvent = (LinkInRoomAudioEvent) kVData.getData();
                        if (linkInRoomAudioEvent != null) {
                            z2 = linkInRoomAudioEvent.mInteractState;
                        }
                        C1543505uI.LIZ(this.dataCenter, "ForVoiceChat");
                        Ig(z2);
                        break;
                    }
                    break;
                case -261927283:
                    if (key.equals("cmd_video_talkroom_state_change") && (videoTalkRoomEvent = (VideoTalkRoomEvent) kVData.getData()) != null) {
                        C1543505uI.LIZIZ(this.dataCenter, "CMD_LINK_MULTI_ROOM_STATE_CHANGE");
                        Eh(videoTalkRoomEvent);
                        RxBus.LIZJ().LIZ(new ApmTraceEvent("VideoTalkRoom", String.valueOf(videoTalkRoomEvent.what)));
                        break;
                    }
                    break;
                case 139872040:
                    if (key.equals("DATA_DISCONNECT_LINK")) {
                        Dh(false, false);
                        break;
                    }
                    break;
                case 694542470:
                    if (key.equals("cmd_equal_talkroom_state_change")) {
                        C1543505uI.LIZ(this.dataCenter, "CMD_LINK_EQUAL_TALK_ROOM_STATE_CHANGE");
                        break;
                    }
                    break;
                case 791939802:
                    if (key.equals("data_self_is_silenced")) {
                        Boolean bool2 = (Boolean) kVData.getData();
                        if (bool2 != null) {
                            zBooleanValue3 = bool2.booleanValue();
                        }
                        Dh(!zBooleanValue3, true);
                        break;
                    }
                    break;
                case 872172481:
                    if (key.equals("data_link_state") && (num = (Integer) kVData.getData()) != null) {
                        wh(num.intValue());
                        break;
                    }
                    break;
                case 1420969527:
                    if (key.equals("data_is_score_open")) {
                        Boolean bool3 = (Boolean) kVData.getData();
                        if (bool3 != null) {
                            zBooleanValue2 = bool3.booleanValue();
                        }
                        vh(zBooleanValue2);
                        break;
                    }
                    break;
            }
        }
    }
}
