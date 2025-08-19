package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.players.PlaySourceRacePolicy;
import com.ss.android.ugc.aweme.im.utils.specialemoji.check.SpecialEmojiType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vAK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1735930vAK implements InterfaceC1726320uup {
    public final Message LIZ;
    public final InterfaceC1726320uup LIZIZ;
    public final SpecialEmojiType LIZJ;

    @Override // X.InterfaceC1725230ut4
    public PlaySourceRacePolicy LIZJ() {
        return PlaySourceRacePolicy.DISCARD;
    }

    @Override // X.InterfaceC1726320uup
    public final String LIZIZ() {
        return this.LIZIZ.LIZIZ();
    }

    @Override // X.InterfaceC1726320uup
    public final String LIZLLL() {
        return this.LIZIZ.LIZLLL();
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

    public C1735930vAK(Message message, InterfaceC1726320uup playSource, SpecialEmojiType type) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(playSource, "playSource");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = message;
        this.LIZIZ = playSource;
        this.LIZJ = type;
    }
}
