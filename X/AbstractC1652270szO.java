package X;

import X.AbstractC1652270szO;
import com.bytedance.android.anya.MVIState;
import java.util.List;

/* renamed from: X.0szO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1652270szO<STATE extends MVIState<?>, CONTEXT extends AbstractC1652270szO<STATE, CONTEXT>> extends AbstractC1652570szs<STATE, CONTEXT> {
    public final <T extends MVIState<?>> InterfaceC21102317bG LJ(T t2) {
        return t2.toBusinessState(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List LIZJ(InterfaceC21118117do interfaceC21118117do) {
        return (List) ((AbstractC21117617dj) interfaceC21118117do).LIZJ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MVIState LIZLLL(InterfaceC21118117do interfaceC21118117do, int i) {
        return (MVIState) ((List) ((AbstractC21117617dj) interfaceC21118117do).LIZJ()).get(i);
    }
}
