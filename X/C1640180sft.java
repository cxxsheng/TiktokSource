package X;

import com.bytedance.android.livesdk.gift.effect.model.EffectMessage;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sft, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1640180sft extends AbstractC1640150sfq<EffectMessage> {
    public final List<EffectMessage> LIZJ = new ArrayList();

    @Override // X.InterfaceC1640190sfu
    public final void clear() {
        ((ArrayList) this.LIZJ).clear();
    }

    @Override // X.InterfaceC1640190sfu
    public final InterfaceC1639790sfG<EffectMessage> iterator() {
        return new InterfaceC1639790sfG<EffectMessage>(this) { // from class: X.0sfw
            public final Iterator<EffectMessage> LIZ;

            @Override // X.InterfaceC1639790sfG
            public final boolean hasNext() {
                return this.LIZ.hasNext();
            }

            @Override // X.InterfaceC1639790sfG
            public final EffectMessage next() {
                return this.LIZ.next();
            }

            @Override // X.InterfaceC1639790sfG
            public final void remove() {
                this.LIZ.remove();
            }

            {
                this.LIZ = ((ArrayList) this.LIZJ).iterator();
            }
        };
    }

    public C1640180sft() {
        this.LIZIZ = "EffectMsgQueue";
    }

    @Override // X.InterfaceC1640190sfu
    public final int LIZJ() {
        return ((ArrayList) this.LIZJ).size();
    }

    @Override // X.InterfaceC1640190sfu
    public final int size() {
        return ((ArrayList) this.LIZJ).size();
    }

    @Override // X.InterfaceC1640190sfu
    public final Object pollFirst() {
        if (((ArrayList) this.LIZJ).size() == 0) {
            return null;
        }
        return ((ArrayList) this.LIZJ).remove(0);
    }

    @Override // X.InterfaceC1640190sfu
    public final boolean LIZIZ(NormalGiftMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return false;
    }

    @Override // X.InterfaceC1640190sfu
    public final void put(Object msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ((ArrayList) this.LIZJ).add(msg);
        LIZLLL();
    }

    @Override // X.InterfaceC1640190sfu
    public final void putFirst(Object msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ((ArrayList) this.LIZJ).add(0, msg);
        LIZLLL();
    }
}
