package X;

import android.view.ViewGroup;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AEK, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AEK<Item> extends C1AEB<Item> {
    public final C1AEA<Item> LJ = new C1AEA<>();

    public final void LIZJ(Function1 dsl) {
        Intrinsics.checkNotNullParameter(dsl, "dsl");
        final C2180231AEg c2180231AEg = new C2180231AEg();
        dsl.invoke(c2180231AEg);
        if (c2180231AEg.LIZIZ != null) {
            Object obj = new InterfaceC2180221AEf<Item, VH>(c2180231AEg) { // from class: X.1AEq
                public final Function2<Item, Integer, Boolean> LIZ;
                public final Function2<ViewGroup, C2180391AEw<Item, ?, ?>, VH> LIZIZ;

                @Override // X.InterfaceC2180191AEc
                public final void LJFF(VH holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    if (holder instanceof InterfaceC2180361AEt) {
                        ((InterfaceC2180361AEt) holder).LIZIZ();
                    }
                }

                @Override // X.InterfaceC2180191AEc
                public final void LJI(VH holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    if (holder instanceof InterfaceC2180361AEt) {
                        ((InterfaceC2180361AEt) holder).detach();
                    }
                }

                @Override // X.InterfaceC2180191AEc
                public final boolean LJII(VH holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(this, "this");
                    return false;
                }

                @Override // X.InterfaceC2180191AEc
                public final void onViewRecycled(VH holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    if (holder instanceof InterfaceC2180351AEs) {
                        ((InterfaceC2180351AEs) holder).unbind();
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(c2180231AEg, "init");
                    this.LIZ = c2180231AEg.LIZ;
                    Function2<ViewGroup, C2180391AEw<Item, ?, ?>, VH> function2 = c2180231AEg.LIZIZ;
                    if (function2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onCreateViewHolderDsl");
                        function2 = null;
                    }
                    this.LIZIZ = function2;
                }

                @Override // X.InterfaceC2180221AEf
                public final boolean LIZIZ(int i, Object obj2) {
                    Boolean boolInvoke;
                    Function2<Item, Integer, Boolean> function2 = this.LIZ;
                    if (function2 != null && (boolInvoke = function2.invoke(obj2, Integer.valueOf(i))) != null) {
                        return boolInvoke.booleanValue();
                    }
                    return true;
                }

                @Override // X.InterfaceC2180191AEc
                public final VH LJIIIIZZ(ViewGroup parent, C2180391AEw<Item, ?, ?> manager) {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(manager, "manager");
                    return this.LIZIZ.invoke(parent, manager);
                }

                @Override // X.InterfaceC2180221AEf
                public final void LIZJ(VH holder, Item item, int i, C2180391AEw<Item, ?, ?> manager) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(manager, "manager");
                    if (holder instanceof InterfaceC2180351AEs) {
                        ((InterfaceC2180351AEs) holder).d(item, i, C1078590e46.LIZ(holder), manager);
                    }
                }
            };
            C1AEA<Item> c1aea = this.LJ;
            c1aea.getClass();
            ((ArrayList) c1aea.LJ).add(obj);
            return;
        }
        throw new IllegalStateException("The onCreateViewHolder dsl isn't called.");
    }

    public final void LIZIZ(int i, Function1 dsl) {
        Intrinsics.checkNotNullParameter(dsl, "dsl");
        C1AGK c1agk = new C1AGK(i);
        dsl.invoke(c1agk);
        C1AEA<Item> c1aea = this.LJ;
        c1aea.getClass();
        c1aea.LJI = c1agk;
    }
}
