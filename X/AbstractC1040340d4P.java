package X;

import X.InterfaceC961310b0w;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0d4P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1040340d4P<S extends InterfaceC961310b0w> extends AbstractC1040350d4Q<S> {
    public final List<AbstractC1040350d4Q<? extends InterfaceC961310b0w>> LJI = new ArrayList();

    @Override // X.AbstractC1040350d4Q
    public void LJIILL(S state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    public abstract List<AbstractC1040350d4Q<? extends InterfaceC961310b0w>> LJJ();

    public <T> Object LJJIFFI(T t2) {
        return t2;
    }

    @Override // X.AbstractC1040350d4Q
    public void LJIJJLI() {
        Iterator<AbstractC1040350d4Q<? extends InterfaceC961310b0w>> it = this.LJI.iterator();
        while (it.hasNext()) {
            it.next().LJIJJLI();
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final <T> void LJIILLIIL(T t2) {
        super.LJIILLIIL(t2);
        LJJI(t2);
    }

    public final <T> void LJJI(T t2) {
        Object objLJJIFFI = LJJIFFI(t2);
        if (objLJJIFFI == null) {
            return;
        }
        Iterator<AbstractC1040350d4Q<? extends InterfaceC961310b0w>> it = this.LJI.iterator();
        while (it.hasNext()) {
            it.next().LJIILLIIL(objLJJIFFI);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1040350d4Q
    public final <S, T> void LJIIZILJ(S s, T t2) {
        super.LJIIZILJ(s, t2);
        Object objLJJIFFI = LJJIFFI(s);
        if (objLJJIFFI != null) {
            Iterator it = ((ArrayList) this.LJI).iterator();
            while (it.hasNext()) {
                ((AbstractC1040350d4Q) it.next()).LJIIZILJ(objLJJIFFI, t2);
            }
        }
    }

    @Override // X.AbstractC1040350d4Q
    public void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        ((ArrayList) this.LJI).clear();
        final List<AbstractC1040350d4Q<? extends InterfaceC961310b0w>> listLJJ = LJJ();
        ((ArrayList) this.LJI).addAll(listLJJ);
        if (this.LIZ == null) {
            this.LIZ = new C1040370d4S(listLJJ);
        } else {
            Iterator<T> it = listLJJ.iterator();
            while (it.hasNext()) {
                AbstractC1040350d4Q abstractC1040350d4Q = (AbstractC1040350d4Q) it.next();
                InterfaceC1040380d4T interfaceC1040380d4T = this.LIZ;
                if (interfaceC1040380d4T != null) {
                    interfaceC1040380d4T.LIZ(abstractC1040350d4Q.getClass(), abstractC1040350d4Q);
                }
            }
        }
        Iterator it2 = ((ArrayList) this.LJI).iterator();
        while (it2.hasNext()) {
            ((AbstractC1040350d4Q) it2.next()).LIZ = this.LIZ;
        }
        if (this.LIZIZ == null) {
            this.LIZIZ = new InterfaceC788980UqT(listLJJ) { // from class: X.0UqR
                public final Map<Class<? extends InterfaceC788970UqS>, InterfaceC788970UqS> LIZ;

                @Override // X.InterfaceC788980UqT
                public final <T extends InterfaceC788970UqS> T getService(Class<T> c) {
                    Intrinsics.checkNotNullParameter(c, "c");
                    InterfaceC788970UqS interfaceC788970UqS = this.LIZ.get(c);
                    if (interfaceC788970UqS instanceof InterfaceC788970UqS) {
                        return (T) interfaceC788970UqS;
                    }
                    return null;
                }

                {
                    Intrinsics.checkNotNullParameter(listLJJ, "abilityList");
                    LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJ, 10)), 16));
                    for (Object obj : listLJJ) {
                        linkedHashMap.put(obj.getClass(), obj);
                    }
                    this.LIZ = MapsKt__MapsKt.toMutableMap(linkedHashMap);
                }

                @Override // X.InterfaceC788980UqT
                public final void LIZ(Class c, AbstractC1040350d4Q instance) {
                    Intrinsics.checkNotNullParameter(c, "c");
                    Intrinsics.checkNotNullParameter(instance, "instance");
                    this.LIZ.put(c, instance);
                }
            };
        }
        Iterator<T> it3 = listLJJ.iterator();
        while (it3.hasNext()) {
            AbstractC1040350d4Q abstractC1040350d4Q2 = (AbstractC1040350d4Q) it3.next();
            InterfaceC788980UqT interfaceC788980UqT = this.LIZIZ;
            if (interfaceC788980UqT != null) {
                interfaceC788980UqT.LIZ(abstractC1040350d4Q2.getClass(), abstractC1040350d4Q2);
            }
            Class<?>[] interfaces = abstractC1040350d4Q2.getClass().getInterfaces();
            Intrinsics.checkNotNull(interfaces);
            for (Class<?> c : interfaces) {
                if (InterfaceC788970UqS.class.isAssignableFrom(c)) {
                    Intrinsics.checkNotNull(c, "null cannot be cast to non-null type java.lang.Class<com.ss.android.ugc.aweme.widget.vh.IComponentService>");
                    Intrinsics.checkNotNullParameter(c, "c");
                    InterfaceC788980UqT interfaceC788980UqT2 = this.LIZIZ;
                    if (interfaceC788980UqT2 != null) {
                        interfaceC788980UqT2.LIZ(c, abstractC1040350d4Q2);
                    }
                }
            }
        }
        Iterator it4 = ((ArrayList) this.LJI).iterator();
        while (it4.hasNext()) {
            ((AbstractC1040350d4Q) it4.next()).LIZIZ = this.LIZIZ;
        }
        Iterator it5 = ((ArrayList) this.LJI).iterator();
        while (it5.hasNext()) {
            ((AbstractC1040350d4Q) it5.next()).LJIILJJIL(itemView, holder);
        }
    }
}
