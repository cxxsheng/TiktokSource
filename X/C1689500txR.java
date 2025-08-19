package X;

import com.ss.android.ugc.aweme.o.oplayer.client.player.provider.DPlayBaseProvider;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0txR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1689500txR extends DPlayBaseProvider implements InterfaceC20120713hK {
    @Override // X.InterfaceC20120713hK
    public final void LLIIIL() {
        LJJJLZIJ().reset();
    }

    @Override // X.InterfaceC20120713hK
    public final int LJIILIIL() {
        return LJJJLZIJ().getPlayState().getState();
    }

    @Override // X.InterfaceC20120713hK
    public final boolean LJJLIIIJJIZ() {
        return LJJJLZIJ().getPlayState().isLoading();
    }

    @Override // X.InterfaceC20120713hK
    public final boolean LJJLIIIJL() {
        return LJJJLZIJ().getPlayState().isPlaying();
    }

    @Override // X.InterfaceC20120713hK
    public final boolean LJLJJL() {
        return LJJJLZIJ().getPlayState().LIZJ();
    }

    @Override // X.InterfaceC20120713hK
    public final boolean LLD() {
        return LJJJLZIJ().getPlayState().isPaused();
    }

    @Override // X.InterfaceC20120713hK
    public final ISimPlayer.IPlayState LLII() {
        ISimPlayer.IPlayState playState = LJJJLZIJ().getPlayState();
        Intrinsics.checkNotNullExpressionValue(playState, "getPlayState(...)");
        return playState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1689500txR(DClientConfig clientConfig) {
        super(clientConfig);
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
    }

    @Override // X.InterfaceC20120713hK
    public final int LJLIIIL(String str) {
        return LJJJLZIJ().getPlayState().LJ(str);
    }

    @Override // X.InterfaceC20120713hK
    public final boolean LLIFFJFJJ(String str) {
        if (LJJJLZIJ().getPlayState().LJ(str) == 102) {
            return true;
        }
        return false;
    }
}
