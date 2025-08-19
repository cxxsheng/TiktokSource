package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ptw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1533570ptw {
    public static final /* synthetic */ int LJIILIIL = 0;
    public final byte[] LIZ;
    public final boolean LIZIZ;
    public boolean LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public String LJFF;
    public String LJI;
    public long LJII;
    public String LJIIIIZZ;
    public Map<String, Long> LJIIIZ;
    public final long LJIIJ;
    public String LJIIJJI;
    public Map<String, String> LJIIL;

    public C1533570ptw(String errorInfo, boolean z, String version, byte[] bArr) {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        Intrinsics.checkNotNullParameter(version, "version");
        this.LIZ = bArr;
        this.LIZIZ = z;
        this.LIZJ = false;
        this.LIZLLL = errorInfo;
        this.LJ = version;
        this.LJFF = "";
        this.LJI = "";
        this.LJII = -1L;
        this.LJIIIIZZ = "";
        this.LJIIJ = System.currentTimeMillis();
    }
}
