package X;

import X.C19463010yX;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10yA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19460710yA<T extends C19463010yX> implements InterfaceC716150RwI {
    public final LifecycleOwner LIZ;
    public final C19460210y5 LIZIZ;
    public final Map<String, AbstractC19460410y7<T, ? extends InterfaceC19458910xs>> LIZJ = new LinkedHashMap();
    public final C19461010yD LIZLLL;

    @Override // X.InterfaceC716150RwI
    public final AbstractC19460410y7 LIZ() {
        return (AbstractC19460410y7) ((LinkedHashMap) this.LIZJ).get("background_block");
    }

    public final void LJ() {
        Iterator it = ((LinkedHashMap) this.LIZJ).values().iterator();
        while (it.hasNext()) {
            ((AbstractC19460410y7) it.next()).LJI();
        }
    }

    public final void LIZLLL(T data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator it = ((LinkedHashMap) this.LIZJ).values().iterator();
        while (it.hasNext()) {
            ((AbstractC19460410y7) it.next()).LIZIZ(data);
        }
    }

    public final void LIZJ(T data, String tag) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(tag, "tag");
        AbstractC19460410y7 abstractC19460410y7 = (AbstractC19460410y7) ((LinkedHashMap) this.LIZJ).get(tag);
        if (abstractC19460410y7 != null) {
            abstractC19460410y7.LIZIZ(data);
        }
    }

    public static void LIZIZ(C19460710yA c19460710yA, AbstractC19460410y7 cellBlock) {
        c19460710yA.getClass();
        Intrinsics.checkNotNullParameter(cellBlock, "cellBlock");
        c19460710yA.LIZJ.put(cellBlock.getTag(), cellBlock);
        LifecycleOwner lifecycleOwner = c19460710yA.LIZ;
        Intrinsics.checkNotNull(lifecycleOwner);
        C19461010yD c19461010yD = c19460710yA.LIZLLL;
        C19460210y5 c19460210y5 = c19460710yA.LIZIZ;
        Intrinsics.checkNotNull(c19460210y5);
        cellBlock.LJFF(lifecycleOwner, c19461010yD, c19460210y5, c19460710yA);
    }

    public C19460710yA(LifecycleOwner lifecycleOwner, C19460210y5 c19460210y5, RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter) {
        this.LIZ = lifecycleOwner;
        this.LIZIZ = c19460210y5;
        this.LIZLLL = new C19461010yD(lifecycleOwner, adapter);
    }
}
