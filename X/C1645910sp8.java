package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sp8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1645910sp8 {
    public static final InterfaceC21215417tV LIZ = C21201217rD.LJIIIZ();

    public static InterfaceC1645930spA LIZ() {
        if (LIZ.getEnable()) {
            return C21215517tW.j;
        }
        C21215617tX c21215617tX = C21215617tX.h;
        if (c21215617tX != null) {
            Intrinsics.checkNotNull(c21215617tX);
            return c21215617tX;
        }
        throw new IllegalStateException("GiftResourceManager is not initialized");
    }
}
