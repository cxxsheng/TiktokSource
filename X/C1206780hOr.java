package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity.AiChatEntityStateValue;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.activity.AiChatActivityStateModelValue;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.asr.AiAsrStateValue;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.core.StateType;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.ruyi.AiChatRuyiPlayerStateValue;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.share.AiChatShareStateValue;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.video.AiChatPlayerStateValue;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.voice.AiChatVoiceBroadcastStateValue;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hOr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1206780hOr implements InterfaceC1207070hPK {
    public final InterfaceC1206880hP1 a;
    public final List<StateType> b;
    public final Map<StateType, InterfaceC1206770hOq> c;
    public final C1206690hOi d;

    public static void LIZ() {
        EventCenter.enqueueEvent(new Event("search_ai_ruyi_audio_pause", System.currentTimeMillis(), null));
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [X.0hOi] */
    public C1206780hOr(C1206890hP2 stateProvider) {
        Intrinsics.checkNotNullParameter(stateProvider, "stateProvider");
        this.a = stateProvider;
        StateType stateType = StateType.VOICE_BROADCAST;
        StateType stateType2 = StateType.VIDEO;
        StateType stateType3 = StateType.ACTIVITY_STATE;
        StateType stateType4 = StateType.ASR;
        StateType stateType5 = StateType.SHARE;
        StateType stateType6 = StateType.RUYI_VIDEO;
        StateType stateType7 = StateType.AI_ENTITY;
        this.b = CollectionsKt__CollectionsKt.listOf((Object[]) new StateType[]{stateType, stateType2, stateType3, stateType4, stateType5, stateType6, StateType.RUYI_AUDIO, stateType7});
        this.c = MapsKt__MapsKt.mapOf(TuplesKt.to(stateType, new InterfaceC1206770hOq() { // from class: X.0hOs
            @Override // X.InterfaceC1206770hOq
            public final void LIZ(Object obj) {
                C1206590hOY c1206590hOY;
                if ((obj instanceof C1206590hOY) && (c1206590hOY = (C1206590hOY) obj) != null) {
                    C1206780hOr c1206780hOr = this.LIZ;
                    if (c1206590hOY.LIZ == AiChatVoiceBroadcastStateValue.BROADCASTING) {
                        c1206780hOr.getClass();
                        C1206780hOr.LIZ();
                    }
                }
            }
        }), TuplesKt.to(stateType2, new InterfaceC1206770hOq() { // from class: X.0UO2
            @Override // X.InterfaceC1206770hOq
            public final void LIZ(Object obj) {
                C0UO1 c0uo1;
                if ((obj instanceof C0UO1) && (c0uo1 = (C0UO1) obj) != null) {
                    C1206780hOr c1206780hOr = this.LIZ;
                    if (c0uo1.LIZ == AiChatPlayerStateValue.PLAYING) {
                        c1206780hOr.getClass();
                        C1206780hOr.LIZ();
                    }
                }
            }
        }), TuplesKt.to(stateType3, new InterfaceC1206770hOq() { // from class: X.0UNk
            @Override // X.InterfaceC1206770hOq
            public final void LIZ(Object obj) {
                C775540UNp c775540UNp;
                AiChatActivityStateModelValue aiChatActivityStateModelValue;
                if ((obj instanceof C775540UNp) && (c775540UNp = (C775540UNp) obj) != null && (aiChatActivityStateModelValue = c775540UNp.LIZ) != null) {
                    int i = C775480UNj.LIZ[aiChatActivityStateModelValue.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        this.LIZ.getClass();
                        C1206780hOr.LIZ();
                    }
                }
            }
        }), TuplesKt.to(stateType4, new InterfaceC1206770hOq() { // from class: X.0UO4
            @Override // X.InterfaceC1206770hOq
            public final void LIZ(Object obj) {
                C0UO5 c0uo5;
                AiAsrStateValue aiAsrStateValue = null;
                if ((obj instanceof C0UO5) && (c0uo5 = (C0UO5) obj) != null) {
                    aiAsrStateValue = c0uo5.LIZ;
                }
                if (aiAsrStateValue == AiAsrStateValue.RECORDING) {
                    this.LIZ.getClass();
                    C1206780hOr.LIZ();
                }
            }
        }), TuplesKt.to(stateType5, new InterfaceC1206770hOq() { // from class: X.0hOt
            @Override // X.InterfaceC1206770hOq
            public final void LIZ(Object obj) {
                C1205920hNT c1205920hNT;
                AiChatShareStateValue aiChatShareStateValue = null;
                if ((obj instanceof C1205920hNT) && (c1205920hNT = (C1205920hNT) obj) != null) {
                    aiChatShareStateValue = c1205920hNT.LIZ;
                }
                if (aiChatShareStateValue == AiChatShareStateValue.SELECTED) {
                    this.LIZ.getClass();
                    C1206780hOr.LIZ();
                }
            }
        }), TuplesKt.to(stateType7, new InterfaceC1206770hOq() { // from class: X.0UNn
            @Override // X.InterfaceC1206770hOq
            public final void LIZ(Object obj) {
                C775530UNo c775530UNo;
                AiChatEntityStateValue aiChatEntityStateValue = null;
                if ((obj instanceof C775530UNo) && (c775530UNo = (C775530UNo) obj) != null) {
                    aiChatEntityStateValue = c775530UNo.LIZ;
                }
                if (aiChatEntityStateValue == AiChatEntityStateValue.SHOW) {
                    this.LIZ.getClass();
                    C1206780hOr.LIZ();
                }
            }
        }), TuplesKt.to(stateType6, new InterfaceC1206770hOq() { // from class: X.0UNz
            @Override // X.InterfaceC1206770hOq
            public final void LIZ(Object obj) {
                C0UO0 c0uo0;
                AiChatRuyiPlayerStateValue aiChatRuyiPlayerStateValue = null;
                if ((obj instanceof C0UO0) && (c0uo0 = (C0UO0) obj) != null) {
                    aiChatRuyiPlayerStateValue = c0uo0.LIZ;
                }
                if (aiChatRuyiPlayerStateValue == AiChatRuyiPlayerStateValue.PLAYING) {
                    this.LIZ.getClass();
                    C1206780hOr.LIZ();
                }
            }
        }));
        this.d = new JsEventSubscriber() { // from class: X.0hOi
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    string = params.getString("status");
                } else {
                    string = null;
                }
                if (Intrinsics.areEqual(string, ProfileManager.VERSION)) {
                    AbstractC1206910hP4 abstractC1206910hP4 = (AbstractC1206910hP4) this.a.a.LIZ(StateType.RUYI_AUDIO);
                    if (abstractC1206910hP4 != null) {
                        C0UO0 c0uo0 = new C0UO0();
                        c0uo0.LIZ = AiChatRuyiPlayerStateValue.PLAYING;
                        abstractC1206910hP4.LIZIZ(c0uo0);
                        return;
                    }
                    return;
                }
                AbstractC1206910hP4 abstractC1206910hP42 = (AbstractC1206910hP4) this.a.a.LIZ(StateType.RUYI_AUDIO);
                if (abstractC1206910hP42 == null) {
                    return;
                }
                C0UO0 c0uo02 = new C0UO0();
                c0uo02.LIZ = AiChatRuyiPlayerStateValue.IDLE;
                abstractC1206910hP42.LIZIZ(c0uo02);
            }
        };
    }

    @Override // X.InterfaceC1207070hPK
    public final void LJLIIIL(StateType stateType, Object obj) {
        Intrinsics.checkNotNullParameter(stateType, "stateType");
        InterfaceC1206770hOq interfaceC1206770hOq = this.c.get(stateType);
        if (interfaceC1206770hOq != null) {
            interfaceC1206770hOq.LIZ(obj);
        }
    }
}
