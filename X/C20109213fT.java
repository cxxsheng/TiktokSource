package X;

import com.ss.android.ugc.aweme.player.sdk.api.IPlayInfoCallback;
import com.ss.android.ugc.aweme.player.sdk.psmv3.arch.ColdBootAsyncSessionProvider;
import com.ss.android.ugc.aweme.player.sdk.psmv3.session.PlaySessionV3;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13fT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20109213fT extends PlaySessionV3 {
    public volatile boolean LJJIFFI;
    public volatile boolean LJJII;

    @Override // X.C20072813Zb
    public final void LJIIJJI() {
        super.LJIIJJI();
        this.LJJII = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20109213fT(PlayerConfig.Type playerType, InterfaceC20110413ff playThread, ColdBootAsyncSessionProvider.AccelerateSessionCallback sessionCallback, IPlayInfoCallback iPlayInfoCallback) {
        super(playerType, playThread, null, sessionCallback, iPlayInfoCallback);
        Intrinsics.checkNotNullParameter(playerType, "playerType");
        Intrinsics.checkNotNullParameter(playThread, "playThread");
        Intrinsics.checkNotNullParameter(sessionCallback, "sessionCallback");
    }
}
