package X;

import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData;
import java.util.Collection;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0syu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1651970syu<STATE extends MVIState<?>> extends AbstractC1652570szs<STATE, C1651970syu<STATE>> {
    public STATE LIZ;
    public final AbstractC1652270szO<STATE, ?> LIZIZ;

    public C1651970syu() {
        this(0);
    }

    public final STATE LJI() {
        STATE state = this.LIZ;
        if (state == null) {
            Intrinsics.throwUninitializedPropertyAccessException("state");
        }
        return state;
    }

    public final void LJIIIIZZ(STATE state) {
        this.LIZ = state;
    }

    public C1651970syu(AbstractC1652270szO<STATE, ?> abstractC1652270szO) {
        this.LIZIZ = abstractC1652270szO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJ(InterfaceC21118117do interfaceC21118117do) {
        ((List) ((AbstractC21117617dj) interfaceC21118117do).LIZJ()).clear();
    }

    public /* synthetic */ C1651970syu(int i) {
        this(new C21109017cL());
    }

    public final <T extends MVIState<?>> InterfaceC21102317bG LJIIJ(T t2) {
        AbstractC1652270szO<STATE, ?> abstractC1652270szO = this.LIZIZ;
        if (abstractC1652270szO != null) {
            return t2.toBusinessState(abstractC1652270szO);
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.anya.ReadOnlyStateContext<STATE, *>");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIIZ(InterfaceC21118517ds interfaceC21118517ds, Object obj) {
        ((AbstractC21117617dj) interfaceC21118517ds).LIZ(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZJ(InterfaceC21118117do interfaceC21118117do, ItemListData itemListData) {
        ((List) ((AbstractC21117617dj) interfaceC21118117do).LIZJ()).add(itemListData);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZLLL(InterfaceC21118117do interfaceC21118117do, Collection collection) {
        ((List) ((AbstractC21117617dj) interfaceC21118117do).LIZJ()).addAll(collection);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJII(InterfaceC21118117do interfaceC21118117do, List list) {
        ((InterfaceC21120617eD) ((AbstractC21117617dj) interfaceC21118117do).LIZJ()).LJJ(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C1652550szq LJFF(InterfaceC21118117do interfaceC21118117do, int i) {
        return new C1652550szq((MVIState) ((List) ((AbstractC21117617dj) interfaceC21118117do).LIZJ()).get(i), new C1651970syu(0));
    }
}
