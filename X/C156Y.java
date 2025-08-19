package X;

import com.bytedance.common.utility.collection.WeakContainer;
import com.bytedance.mt.dataguard.cacheinvalidate.BusinessType;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.156Y, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C156Y implements InterfaceC1056670dUk {
    public static final C156Y a;
    public static final WeakContainer<InterfaceC1623550sF4> b;

    static {
        C156Y c156y = new C156Y();
        a = c156y;
        C1056660dUj.LIZIZ(BusinessType.LIVE_BANNER, c156y);
        b = new WeakContainer<>();
    }

    @Override // X.InterfaceC1056670dUk
    public final void LLJJJJJIL(BusinessType businessType, String str) {
        if (businessType == null || str == null) {
            return;
        }
        Iterator<InterfaceC1623550sF4> it = b.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC1623550sF4 next = it.next();
            if (next != null) {
                next.LIZ(businessType, str);
            }
        }
    }
}
