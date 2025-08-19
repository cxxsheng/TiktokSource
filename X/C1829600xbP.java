package X;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xbP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1829600xbP {
    public static final C0E77 LIZ(RecyclerView.ViewHolder viewHolder) {
        if (!(viewHolder instanceof C1829620xbR)) {
            viewHolder = null;
        }
        C1829620xbR c1829620xbR = (C1829620xbR) viewHolder;
        if (c1829620xbR != null) {
            InterfaceC1829780xbh interfaceC1829780xbh = c1829620xbR.a;
            if (interfaceC1829780xbh == null) {
                Intrinsics.throwUninitializedPropertyAccessException("innerHolder");
            } else {
                return interfaceC1829780xbh.LIZJ();
            }
        }
        return null;
    }

    public static final String LIZIZ(RecyclerView.ViewHolder viewHolder) {
        C0E5Z c0e5zLJIILJJIL;
        if (!(viewHolder instanceof C1829620xbR)) {
            viewHolder = null;
        }
        C1829620xbR c1829620xbR = (C1829620xbR) viewHolder;
        if (c1829620xbR != null) {
            InterfaceC1829780xbh interfaceC1829780xbh = c1829620xbR.a;
            if (interfaceC1829780xbh == null) {
                Intrinsics.throwUninitializedPropertyAccessException("innerHolder");
            } else {
                C0E77 c0e77LIZJ = interfaceC1829780xbh.LIZJ();
                if (c0e77LIZJ != null && (c0e5zLJIILJJIL = c0e77LIZJ.LJIILJJIL()) != null) {
                    return c0e5zLJIILJJIL.LJFF();
                }
            }
        }
        return null;
    }
}
