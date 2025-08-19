package X;

import com.bytedance.android.livesdk.revenue.service.livecore.IRegion;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P6A, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P6A extends AbstractC643770P6u {
    public final InterfaceC641520OzD b;

    @Override // X.AbstractC643770P6u, X.InterfaceC406280Fpf
    /* renamed from: LJJ, reason: merged with bridge method [inline-methods] */
    public InterfaceC641520OzD LIZ() {
        return this.b;
    }

    public C0P6A(InterfaceC641520OzD real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.b = real;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC643770P6u
    public boolean LJIL(InterfaceC643860P7d interfaceC643860P7d, InterfaceC20993016yj interfaceC20993016yj) {
        C641810Ozg c641810Ozg;
        C641880Ozn c641880Ozn = null;
        if (interfaceC643860P7d instanceof C641810Ozg) {
            c641810Ozg = (C641810Ozg) interfaceC643860P7d;
        } else {
            c641810Ozg = null;
        }
        if (interfaceC20993016yj instanceof C641880Ozn) {
            c641880Ozn = (C641880Ozn) interfaceC20993016yj;
        }
        return LIZ().LIZ(c641810Ozg, c641880Ozn);
    }

    @Override // X.AbstractC643770P6u
    public String LJIJJ(int i, int i2, List<? extends IRegion> regions) {
        Intrinsics.checkNotNullParameter(regions, "regions");
        InterfaceC641520OzD interfaceC641520OzDLIZ = LIZ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(regions, 10));
        Iterator<T> it = regions.iterator();
        while (it.hasNext()) {
            Object objLIZ = ((IRegion) it.next()).LIZ();
            if (!(objLIZ instanceof C641740OzZ)) {
                objLIZ = null;
            }
            arrayList.add(objLIZ);
        }
        String strLIZIZ = interfaceC641520OzDLIZ.LIZIZ(i, i2, arrayList);
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "mixStream(...)");
        return strLIZIZ;
    }
}
