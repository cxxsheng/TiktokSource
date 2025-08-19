package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.players.PlaySourceRacePolicy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ut1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1725200ut1 implements InterfaceC1726320uup {
    public final String LIZ;
    public final Message LIZIZ;
    public final boolean LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1725200ut1() {
        this(7, (Message) null, (String) (0 == true ? 1 : 0));
    }

    @Override // X.InterfaceC1725230ut4
    public final boolean LIZ() {
        return true;
    }

    @Override // X.InterfaceC1726320uup
    public final String LIZIZ() {
        return "ecommerce_gift_animate_01";
    }

    @Override // X.InterfaceC1725230ut4
    public final PlaySourceRacePolicy LIZJ() {
        return PlaySourceRacePolicy.DISCARD;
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
    public final boolean LJ(InterfaceC1725230ut4 playSource) {
        Intrinsics.checkNotNullParameter(playSource, "playSource");
        return false;
    }

    public /* synthetic */ C1725200ut1(int i, Message message, String str) {
        this((i & 2) != 0 ? null : message, (i & 1) != 0 ? null : str, false);
    }

    public C1725200ut1(Message message, String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = message;
        this.LIZJ = z;
    }
}
