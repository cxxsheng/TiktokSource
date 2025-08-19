package X;

import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.players.PlaySourceRacePolicy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0usz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1725180usz implements InterfaceC1726320uup {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    @Override // X.InterfaceC1726320uup
    public final String LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1725230ut4
    public final PlaySourceRacePolicy LIZJ() {
        return PlaySourceRacePolicy.InQueue_SEIZE;
    }

    @Override // X.InterfaceC1726320uup
    public final String LIZLLL() {
        String str = this.LIZ;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC1725230ut4
    public final boolean LIZ() {
        return C1900090zR6.LIZ(C1743750vMw.LIZ(LIZLLL()));
    }

    @Override // X.InterfaceC1725230ut4
    public final boolean LJ(InterfaceC1725230ut4 playSource) {
        Intrinsics.checkNotNullParameter(playSource, "playSource");
        return false;
    }

    public C1725180usz(String str, String videoName, boolean z) {
        Intrinsics.checkNotNullParameter(videoName, "videoName");
        this.LIZ = str;
        this.LIZIZ = videoName;
        this.LIZJ = z;
    }
}
