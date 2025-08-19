package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.players.PlaySourceRacePolicy;
import com.ss.android.ugc.aweme.im.sdk.resource.SpecialInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vAO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1735970vAO implements InterfaceC1726320uup {
    public final String LIZ;
    public final SpecialInfo LIZIZ;
    public final Message LIZJ;

    @Override // X.InterfaceC1726320uup
    public final String LIZIZ() {
        return "";
    }

    @Override // X.InterfaceC1725230ut4
    public final PlaySourceRacePolicy LIZJ() {
        return PlaySourceRacePolicy.DISCARD;
    }

    public C1735970vAO() {
        this(null, null, null);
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

    public C1735970vAO(String str, SpecialInfo specialInfo, Message message) {
        this.LIZ = str;
        this.LIZIZ = specialInfo;
        this.LIZJ = message;
    }
}
