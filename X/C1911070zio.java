package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zio, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1911070zio {
    public final int LIZ;
    public final C1910990zig LIZIZ;
    public final C1911170ziy LIZJ;
    public final Map<String, String> LIZLLL;

    public C1911070zio(int i) {
        C1910990zig halfPageParams;
        C1911170ziy bounceParams;
        if ((i & 2) != 0) {
            halfPageParams = new C1910990zig();
        } else {
            halfPageParams = null;
        }
        if ((i & 4) != 0) {
            bounceParams = new C1911170ziy();
        } else {
            bounceParams = null;
        }
        Intrinsics.checkNotNullParameter(halfPageParams, "halfPageParams");
        Intrinsics.checkNotNullParameter(bounceParams, "bounceParams");
        this.LIZ = 0;
        this.LIZIZ = halfPageParams;
        this.LIZJ = bounceParams;
        this.LIZLLL = null;
    }
}
