package X;

import com.bytedance.ies.ugc.aweme.category.utils.bean.PropertyInitMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kq1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1338940kq1<V> implements InterfaceC1338980kq5<V> {
    public final PropertyInitMode LIZ;
    public final List<AbstractC1338960kq3<V, ? extends V>> LIZIZ;

    public AbstractC1338940kq1() {
        this(0);
    }

    public final List<V> LIZLLL() {
        List<AbstractC1338960kq3<V, ? extends V>> list = this.LIZIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<AbstractC1338960kq3<V, ? extends V>> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().LIZ(this));
        }
        return arrayList;
    }

    public final int hashCode() {
        int iHashCode;
        List<AbstractC1338960kq3<V, ? extends V>> list = this.LIZIZ;
        Intrinsics.checkNotNullParameter(list, "<this>");
        int i = 1;
        for (AbstractC1338960kq3<V, ? extends V> abstractC1338960kq3 : list) {
            int i2 = i * 31;
            if (abstractC1338960kq3 != null) {
                iHashCode = abstractC1338960kq3.hashCode();
            } else {
                iHashCode = 0;
            }
            i = i2 + iHashCode;
        }
        return i;
    }

    public AbstractC1338940kq1(int i) {
        PropertyInitMode initMode = PropertyInitMode.APPEND;
        Intrinsics.checkNotNullParameter(initMode, "initMode");
        this.LIZ = initMode;
        this.LIZIZ = new ArrayList();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC1338940kq1)) {
            return false;
        }
        return C1074800dxz.LIZ(LIZLLL(), ((AbstractC1338940kq1) obj).LIZLLL());
    }
}
