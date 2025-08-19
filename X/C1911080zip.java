package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1911080zip {
    public final int LIZ;
    public final C1911000zih LIZIZ;
    public final C1911180ziz LIZJ;
    public final Map<String, String> LIZLLL;

    public C1911080zip(int i, C1911000zih c1911000zih, C1911180ziz bounceParams, int i2) {
        C1911000zih halfPageParams = c1911000zih;
        i = (i2 & 1) != 0 ? 0 : i;
        halfPageParams = (i2 & 2) != 0 ? new C1911000zih(false, false, 0, 0, false, false, false, false, false, 65535) : halfPageParams;
        bounceParams = (i2 & 4) != 0 ? new C1911180ziz() : bounceParams;
        Intrinsics.checkNotNullParameter(halfPageParams, "halfPageParams");
        Intrinsics.checkNotNullParameter(bounceParams, "bounceParams");
        this.LIZ = i;
        this.LIZIZ = halfPageParams;
        this.LIZJ = bounceParams;
        this.LIZLLL = null;
    }
}
