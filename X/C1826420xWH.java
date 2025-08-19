package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xWH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1826420xWH implements C0RO6 {
    public final List<InterfaceC1826580xWX> a = new ArrayList();
    public final List<InterfaceC1826580xWX> b = new ArrayList();

    @Override // X.C0RO6
    public final List<InterfaceC1826580xWX> LIZJ() {
        return this.a;
    }

    @Override // X.C0RO6
    public final void LIZIZ(InterfaceC1826580xWX stickerBarView) {
        Intrinsics.checkNotNullParameter(stickerBarView, "stickerBarView");
        if (!((ArrayList) this.a).contains(stickerBarView)) {
            ((ArrayList) this.a).add(stickerBarView);
        }
    }

    public final void rb(boolean z) {
        if (z) {
            if (((ArrayList) this.a).isEmpty()) {
                return;
            }
            Iterator it = ((ArrayList) this.a).iterator();
            while (it.hasNext()) {
                InterfaceC1826580xWX interfaceC1826580xWX = (InterfaceC1826580xWX) it.next();
                if (interfaceC1826580xWX.isShow()) {
                    interfaceC1826580xWX.LJJIIZ();
                    ((ArrayList) this.b).add(interfaceC1826580xWX);
                }
            }
            return;
        }
        if (!this.b.isEmpty()) {
            Iterator it2 = ((ArrayList) this.b).iterator();
            while (it2.hasNext()) {
                ((InterfaceC1826580xWX) it2.next()).LJIL();
            }
            ((ArrayList) this.b).clear();
        }
    }
}
