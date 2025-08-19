package X;

import Y.AObserverS256S0100000_26;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.core.StateType;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hO0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1206250hO0 extends BaseModule {
    public final List<StateType> d = CollectionsKt__CollectionsKt.listOf((Object[]) new StateType[]{StateType.ASR, StateType.VOICE_BROADCAST});
    public final C1206580hOX e = new InterfaceC1207070hPK() { // from class: X.0hOX
        /* JADX WARN: Removed duplicated region for block: B:35:0x0078  */
        @Override // X.InterfaceC1207070hPK
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LJLIIIL(com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.core.StateType r6, java.lang.Object r7) {
            /*
                r5 = this;
                java.lang.String r0 = "stateType"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.core.StateType r3 = com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.core.StateType.ASR
                r2 = 0
                if (r6 != r3) goto L24
                boolean r0 = r7 instanceof X.C0UO5
                if (r0 == 0) goto L24
                r0 = r7
                X.0UO5 r0 = (X.C0UO5) r0
                com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.asr.AiAsrStateValue r1 = r0.LIZ
                com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.asr.AiAsrStateValue r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.asr.AiAsrStateValue.IDLE
                if (r1 != r0) goto L24
                java.lang.String r1 = "onPanelAsrEnd"
            L19:
                com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<X.0UUZ> r0 = X.C1204600hLL.LIZ
                X.0UUY r0 = new X.0UUY
                r0.<init>(r1, r2)
                X.C1204600hLL.LIZ(r0)
            L23:
                return
            L24:
                if (r6 != r3) goto L36
                boolean r0 = r7 instanceof X.C0UO5
                if (r0 == 0) goto L36
                r0 = r7
                X.0UO5 r0 = (X.C0UO5) r0
                com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.asr.AiAsrStateValue r1 = r0.LIZ
                com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.asr.AiAsrStateValue r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.asr.AiAsrStateValue.RECORDING
                if (r1 != r0) goto L36
                java.lang.String r1 = "onPanelAsrStart"
                goto L19
            L36:
                com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.core.StateType r4 = com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.core.StateType.VOICE_BROADCAST
                if (r6 != r4) goto L78
                boolean r0 = r7 instanceof X.C1206590hOY
                if (r0 == 0) goto L78
                r3 = r7
                X.0hOY r3 = (X.C1206590hOY) r3
                com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.voice.AiChatVoiceBroadcastStateValue r1 = r3.LIZ
                com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.voice.AiChatVoiceBroadcastStateValue r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.voice.AiChatVoiceBroadcastStateValue.IDLE
                if (r1 != r0) goto L78
                X.0hO0 r0 = r5.a
                java.lang.Integer r3 = r3.LIZJ
                r0.getClass()
                com.ss.android.ugc.aweme.search.ai.commonbiz.tts.PlayingStatusStopEvent$Code r0 = com.ss.android.ugc.aweme.search.ai.commonbiz.tts.PlayingStatusStopEvent.Code.STOP_INTERRUPT
                int r1 = r0.getValue()
                if (r3 == 0) goto L5c
                int r0 = r3.intValue()
                if (r0 == r1) goto L78
            L5c:
                com.ss.android.ugc.aweme.search.ai.commonbiz.tts.PlayingStatusStopEvent$Code r0 = com.ss.android.ugc.aweme.search.ai.commonbiz.tts.PlayingStatusStopEvent.Code.STOP_INTERRUPT_BY_NEXT_QUERY
                int r1 = r0.getValue()
                if (r3 == 0) goto L6a
                int r0 = r3.intValue()
                if (r0 == r1) goto L78
            L6a:
                com.ss.android.ugc.aweme.search.ai.commonbiz.tts.PlayingStatusStopEvent$Code r0 = com.ss.android.ugc.aweme.search.ai.commonbiz.tts.PlayingStatusStopEvent.Code.STOP_INTERRUPT_BY_VOICE_INPUT
                int r1 = r0.getValue()
                if (r3 == 0) goto L89
                int r0 = r3.intValue()
                if (r0 != r1) goto L89
            L78:
                if (r6 != r4) goto L23
                boolean r0 = r7 instanceof X.C1206590hOY
                if (r0 == 0) goto L23
                X.0hOY r7 = (X.C1206590hOY) r7
                com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.voice.AiChatVoiceBroadcastStateValue r1 = r7.LIZ
                com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.voice.AiChatVoiceBroadcastStateValue r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.voice.AiChatVoiceBroadcastStateValue.BROADCASTING
                if (r1 != r0) goto L23
                java.lang.String r1 = "onPanelVoiceBroadCastStart"
                goto L19
            L89:
                java.lang.String r1 = "onPanelVoiceBroadCastEnd"
                goto L19
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1206580hOX.LJLIIIL(com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.core.StateType, java.lang.Object):void");
        }
    };
    public final AObserverS256S0100000_26 f = new AObserverS256S0100000_26(this, 103);

    public final C1204110hKY I0() {
        FragmentActivity fragmentActivity;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null) {
            return C1202960hIh.LIZ(fragmentActivity);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        C874120YAt c874120YAt;
        Object obj;
        Object next;
        NextLiveData<Boolean> nextLiveData;
        super.onDetach();
        C1204110hKY c1204110hKYI0 = I0();
        if (c1204110hKYI0 != null && (nextLiveData = c1204110hKYI0.d) != null) {
            nextLiveData.removeObserver(this.f);
        }
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC1206260hO1) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC1206260hO1) {
                obj = next;
            }
            InterfaceC1206260hO1 interfaceC1206260hO1 = (InterfaceC1206260hO1) obj;
            if (interfaceC1206260hO1 != null) {
                interfaceC1206260hO1.V(this.d, this.e);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        NextLiveData<Boolean> nextLiveData;
        Object obj;
        Object next;
        NextLiveData<Boolean> nextLiveData2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        C1204110hKY c1204110hKYI0 = I0();
        if (c1204110hKYI0 != null && (nextLiveData2 = c1204110hKYI0.d) != null) {
            nextLiveData2.observe(moduleContext.LIZJ, this.f);
        }
        C1204110hKY c1204110hKYI02 = I0();
        if (c1204110hKYI02 != null && (nextLiveData = c1204110hKYI02.d) != null && Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE)) {
            Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC1206260hO1) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC1206260hO1) {
                obj = next;
            }
            InterfaceC1206260hO1 interfaceC1206260hO1 = (InterfaceC1206260hO1) obj;
            if (interfaceC1206260hO1 != null) {
                interfaceC1206260hO1.LJIJJLI(this.d, this.e);
            }
        }
    }
}
