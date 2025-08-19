package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.players.PlaySourceRacePolicy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uXE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1711690uXE implements InterfaceC1726320uup {
    public final Message LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    @Override // X.InterfaceC1725230ut4
    public final PlaySourceRacePolicy LIZJ() {
        return PlaySourceRacePolicy.DISCARD;
    }

    @Override // X.InterfaceC1726320uup
    public final String LIZIZ() {
        String str = this.LIZJ;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC1726320uup
    public final String LIZLLL() {
        String str = this.LIZLLL;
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

    public C1711690uXE(Message message, String resType, String str, String str2) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(resType, "resType");
        this.LIZ = message;
        this.LIZIZ = resType;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
