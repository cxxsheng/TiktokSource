package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pm6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1528710pm6 {
    public String LIZ;
    public String LIZIZ;
    public long LIZJ;
    public String LIZLLL;
    public Map<String, Long> LJ;
    public final long LJFF;
    public final byte[] LJI;
    public final boolean LJII;
    public boolean LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;

    public C1528710pm6(String exceptionReason, boolean z, boolean z2, String version, byte[] bArr) {
        Intrinsics.checkNotNullParameter(exceptionReason, "exceptionReason");
        Intrinsics.checkNotNullParameter(version, "version");
        this.LJI = bArr;
        this.LJII = z;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = exceptionReason;
        this.LJIIJ = version;
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = -1L;
        this.LIZLLL = "";
        this.LJFF = System.currentTimeMillis();
    }
}
