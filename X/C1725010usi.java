package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.players.PlaySourceRacePolicy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0usi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1725010usi implements InterfaceC1725230ut4 {
    public final Message LIZ;
    public String LIZIZ;

    @Override // X.InterfaceC1725230ut4
    public final boolean LIZ() {
        return true;
    }

    @Override // X.InterfaceC1725230ut4
    public final PlaySourceRacePolicy LIZJ() {
        return PlaySourceRacePolicy.DISCARD;
    }

    public C1725010usi() {
        this(null);
    }

    @Override // X.InterfaceC1725230ut4
    public final boolean LJ(InterfaceC1725230ut4 playSource) {
        Intrinsics.checkNotNullParameter(playSource, "playSource");
        return false;
    }

    public C1725010usi(Message message) {
        this.LIZ = message;
        this.LIZIZ = "first_play";
    }
}
