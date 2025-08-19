package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KWH, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KWH {
    public final List<String> LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final Boolean LIZLLL;
    public final Boolean LJ;
    public final String LJFF;
    public final boolean LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final C522080KSt LJIIIZ;
    public final C522140KSz LJIIJ;
    public boolean LJIIJJI;

    public C0KWH(List<String> list, String sourceType, int i, Boolean bool, Boolean bool2, String cameraType, boolean z, int i2, int i3, C522080KSt c522080KSt, C522140KSz c522140KSz) {
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        Intrinsics.checkNotNullParameter(cameraType, "cameraType");
        this.LIZ = list;
        this.LIZIZ = sourceType;
        this.LIZJ = i;
        this.LIZLLL = bool;
        this.LJ = bool2;
        this.LJFF = cameraType;
        this.LJI = z;
        this.LJII = i2;
        this.LJIIIIZZ = i3;
        this.LJIIIZ = c522080KSt;
        this.LJIIJ = c522140KSz;
    }

    public /* synthetic */ C0KWH(List list, String str, int i, Boolean bool, Boolean bool2, String str2, boolean z, int i2, int i3, C522080KSt c522080KSt, C522140KSz c522140KSz, int i4) {
        this(list, str, (i4 & 4) != 0 ? 1 : i, (i4 & 8) != 0 ? Boolean.FALSE : bool, (i4 & 16) != 0 ? Boolean.FALSE : bool2, (i4 & 32) != 0 ? "front" : str2, (i4 & 64) != 0 ? false : z, (i4 & 128) != 0 ? 0 : i2, (i4 & 256) != 0 ? 0 : i3, (i4 & 512) != 0 ? null : c522080KSt, (i4 & 1024) == 0 ? c522140KSz : null);
    }
}
