package X;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j98, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1273910j98 extends C1275150jB8 {
    public final CopyOnWriteArrayList<InterfaceC1273920j99> LIZ = new CopyOnWriteArrayList<>();

    @Override // X.C1275150jB8
    public final void LIZ(String str) {
        Iterator<InterfaceC1273920j99> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(str);
        }
    }

    public final void LIZLLL(InterfaceC1273920j99 consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        if (this.LIZ.contains(consumer)) {
            return;
        }
        this.LIZ.add(consumer);
    }

    @Override // X.C1275150jB8
    public final void LIZJ(String str, long j, long j2) {
        Iterator<InterfaceC1273920j99> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZJ(j, j2, str);
        }
    }

    @Override // X.C1275150jB8
    public final void LIZIZ(long j, long j2, long j3, long j4, boolean z) {
        Iterator<InterfaceC1273920j99> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(j, j2, j3, j4);
        }
    }
}
