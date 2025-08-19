package X;

import com.bytedance.android.anya.DiffContext;
import com.bytedance.android.anya.MVIState;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.17ch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21111217ch<STATE extends MVIState<?>> {
    public final STATE LIZ;
    public final DiffContext LIZIZ;
    public final C21111317ci<STATE> LIZJ;

    public C21111217ch() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T extends MVIState<?>> C21111217ch<T> LIZ(InterfaceC21118617dt<?, T> interfaceC21118617dt) {
        C21111317ci<?> c21111317ci;
        C21111317ci<STATE> c21111317ci2 = this.LIZJ;
        if (c21111317ci2.LJ) {
            C21111317ci<?> c21111317ci3 = c21111317ci2.LIZIZ.get(interfaceC21118617dt);
            if (!(c21111317ci3 instanceof C21111317ci)) {
                c21111317ci3 = null;
            }
            c21111317ci = c21111317ci3;
            if (c21111317ci == null) {
                return null;
            }
        } else {
            if (!c21111317ci2.LIZLLL && !CollectionsKt___CollectionsKt.contains(c21111317ci2.LIZJ.modifiedProperties, interfaceC21118617dt)) {
                return null;
            }
            c21111317ci = new C21111317ci<>((MVIState) ((AbstractC21117617dj) interfaceC21118617dt).LIZJ(), c21111317ci2.LIZLLL, false, null);
        }
        return new C21111217ch<>(c21111317ci.LIZJ, this.LIZIZ, c21111317ci);
    }

    public C21111217ch(MVIState mVIState, DiffContext diffContext, boolean z) {
        this(mVIState, diffContext, (C21111317ci<MVIState>) new C21111317ci(mVIState, z, false, null));
    }

    public C21111217ch(STATE state, DiffContext diffContext, C21111317ci<STATE> c21111317ci) {
        this.LIZ = state;
        this.LIZIZ = diffContext;
        this.LIZJ = c21111317ci;
    }
}
