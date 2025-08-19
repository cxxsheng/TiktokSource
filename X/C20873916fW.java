package X;

import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16fW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20873916fW implements InterfaceC20873716fU {
    public final int[] LIZ;

    @Override // X.InterfaceC20873716fU
    public final boolean LIZ(int i) {
        return ArraysKt___ArraysKt.contains(this.LIZ, i);
    }

    public C20873916fW(int... modes) {
        Intrinsics.checkNotNullParameter(modes, "modes");
        this.LIZ = modes;
    }
}
