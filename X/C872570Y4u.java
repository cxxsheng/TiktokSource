package X;

import com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;

/* renamed from: X.0Y4u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C872570Y4u extends SearchVideoMob {
    public InterfaceC872580Y4v e;

    @Override // com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob, X.C0Y3F, X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        InterfaceC872580Y4v interfaceC872580Y4v = this.e;
        if (interfaceC872580Y4v != null) {
            interfaceC872580Y4v.LIZ();
        }
        super.LJJLIIIJLJLI();
    }

    @Override // com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob
    public final void LJIILIIL(long j) {
        super.LJIILIIL(j);
    }

    @Override // com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob, X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        InterfaceC872580Y4v interfaceC872580Y4v = this.e;
        if (interfaceC872580Y4v != null) {
            interfaceC872580Y4v.onFirstFrame();
        }
        super.onRenderFirstFrame(playerFirstFrameEvent);
    }

    @Override // com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob, X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
        C875950YHu scene;
        InterfaceC872580Y4v interfaceC872580Y4v = this.e;
        if (interfaceC872580Y4v != null && (scene = interfaceC872580Y4v.setScene("pause")) != null) {
            scene.LIZJ();
            scene.LIZLLL();
        }
        L5(false);
    }
}
