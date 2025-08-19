package X;

import Y.AComparatorS72S0000000_19;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.xtab.newtab.revisitarea.skylight.model.LiveSkyLightBizType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aF9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C931680aF9 implements InterfaceC931710aFC {
    public final List<InterfaceC931710aFC> LIZ = new ArrayList();

    @Override // X.InterfaceC931710aFC
    public final void priority() {
    }

    @Override // X.InterfaceC931710aFC
    public final LiveSkyLightBizType LLJLLIL() {
        return LiveSkyLightBizType.UNKNOWN;
    }

    public final void LIZIZ(InterfaceC931710aFC interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        ArrayList arrayList = (ArrayList) this.LIZ;
        if (!arrayList.contains(interceptor)) {
            arrayList.add(interceptor);
        }
        ArrayList arrayList2 = (ArrayList) this.LIZ;
        if (arrayList2.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList2, new AComparatorS72S0000000_19(73));
        }
    }

    @Override // X.InterfaceC931710aFC
    public final AbstractC931660aF7 LIZ(int i, ViewGroup parent) {
        InterfaceC931710aFC next;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Iterator<InterfaceC931710aFC> it = this.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.LLJLLIL().getType() == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC931710aFC interfaceC931710aFC = next;
        if (interfaceC931710aFC == null) {
            return null;
        }
        return interfaceC931710aFC.LIZ(i, parent);
    }
}
