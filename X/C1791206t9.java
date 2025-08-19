package X;

import X.InterfaceC1792606tN;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06t9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1791206t9<T extends InterfaceC1792606tN> extends AbstractC1792006tH<InterfaceC1772306q6<T>, T> {
    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(List<T> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            InterfaceC1792606tN interfaceC1792606tN = (InterfaceC1792606tN) it.next();
            Iterator it2 = this.LIZ.iterator();
            boolean zLIZJ = false;
            while (it2.hasNext()) {
                InterfaceC1772306q6 interfaceC1772306q6 = (InterfaceC1772306q6) it2.next();
                zLIZJ = interfaceC1772306q6.LIZJ(interfaceC1792606tN);
                if (zLIZJ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Delete by ");
                    sb.append(interfaceC1772306q6.debugName());
                    sb.append(" :");
                    C1791406tB.LIZ(StringBuilderCache.release(sb), CollectionsKt__CollectionsKt.arrayListOf(interfaceC1792606tN));
                }
            }
            if (zLIZJ) {
                it.remove();
            }
        }
    }
}
