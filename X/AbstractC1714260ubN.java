package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ubN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1714260ubN implements InterfaceC1714420ubd {
    public final C1714630uby LIZ = new C1714630uby(this);

    public abstract Map<Integer, AbstractC1714280ubP<?>> LIZIZ();

    public abstract void LIZLLL(List<Message> list, int i, String str, ReceiveMsgExtra receiveMsgExtra, List<C1714590ubu> list2);

    @Override // X.InterfaceC1714420ubd
    public void LIZ(Object obj) {
        C1714270ubO c1714270ubO;
        Intrinsics.checkNotNullParameter(obj, "obj");
        if ((obj instanceof C1714270ubO) && (c1714270ubO = (C1714270ubO) obj) != null) {
            LIZJ(c1714270ubO.LIZ, c1714270ubO.LIZIZ, c1714270ubO.LIZJ, c1714270ubO.LIZLLL, c1714270ubO.LJ, c1714270ubO.LJFF);
        }
    }

    public final void LIZJ(List<Message> list, int i, int i2, String from, ReceiveMsgExtra receiveMsgExtra, List<C1714590ubu> list2) {
        Intrinsics.checkNotNullParameter(from, "from");
        AbstractC1714280ubP<?> abstractC1714280ubP = LIZIZ().get(Integer.valueOf(i2));
        Intrinsics.checkNotNull(abstractC1714280ubP);
        AbstractC1714280ubP<?> abstractC1714280ubP2 = abstractC1714280ubP;
        C1714560ubr c1714560ubrLIZ = abstractC1714280ubP2.LIZ();
        c1714560ubrLIZ.LIZIZ(c1714560ubrLIZ.LIZ(list, i, from, receiveMsgExtra, list2, abstractC1714280ubP2.LIZ), this);
    }
}
