package X;

import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.players.PlaySourceRacePolicy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ut9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1725280ut9 implements InterfaceC1726320uup {
    public final String LIZ;
    public final String LIZIZ;

    @Override // X.InterfaceC1725230ut4
    public final PlaySourceRacePolicy LIZJ() {
        return PlaySourceRacePolicy.DISCARD;
    }

    @Override // X.InterfaceC1726320uup
    public final String LIZIZ() {
        String str = this.LIZIZ;
        if (str == null) {
            return "";
        }
        return str;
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

    public C1725280ut9(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
