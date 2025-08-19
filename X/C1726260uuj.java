package X;

import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.players.PlaySourceRacePolicy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uuj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1726260uuj implements InterfaceC1726320uup {
    public final String LIZ;
    public final String LIZIZ;

    @Override // X.InterfaceC1726320uup
    public final String LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1725230ut4
    public final PlaySourceRacePolicy LIZJ() {
        return PlaySourceRacePolicy.DISCARD;
    }

    @Override // X.InterfaceC1726320uup
    public final String LIZLLL() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1725230ut4
    public final boolean LIZ() {
        return C1900090zR6.LIZ(C1743750vMw.LIZ(this.LIZIZ));
    }

    @Override // X.InterfaceC1725230ut4
    public final boolean LJ(InterfaceC1725230ut4 playSource) {
        Intrinsics.checkNotNullParameter(playSource, "playSource");
        return false;
    }

    public C1726260uuj(String name, String videoLocalPath) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(videoLocalPath, "videoLocalPath");
        this.LIZ = name;
        this.LIZIZ = videoLocalPath;
    }
}
