package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17jn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21155217jn {
    public static final C21155217jn LJIILL;
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final boolean LJ;
    public final int LJFF;
    public final int LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final C21150017ix LJIIIZ;
    public final C21181417o1 LJIIJ;
    public final String LJIIJJI;
    public final Map<String, String> LJIIL;
    public String LJIILIIL;
    public final String LJIILJJIL;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object[] objArr = 0 == true ? 1 : 0;
        Object[] objArr2 = 0 == true ? 1 : 0;
        Object[] objArr3 = 0 == true ? 1 : 0;
        Object[] objArr4 = 0 == true ? 1 : 0;
        Object[] objArr5 = 0 == true ? 1 : 0;
        Object[] objArr6 = 0 == true ? 1 : 0;
        LJIILL = new C21155217jn(true, "", null, 0L, false, 0 == true ? 1 : 0, 0 == true ? 1 : 0, objArr, objArr2, objArr3, objArr4, objArr5, objArr6, 32764);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C21155217jn(boolean z, String str, String str2, long j, boolean z2, int i, int i2, String str3, String str4, C21150017ix c21150017ix, C21181417o1 c21181417o1, String str5, String str6, int i3) {
        String str7 = str5;
        C21181417o1 c21181417o12 = c21181417o1;
        C21150017ix c21150017ix2 = c21150017ix;
        String str8 = str4;
        String str9 = str3;
        int i4 = i2;
        boolean z3 = z2;
        long j2 = j;
        int i5 = i;
        String str10 = (i3 & 4) != 0 ? "live_detail" : str2;
        j2 = (i3 & 8) != 0 ? 0L : j2;
        if ((i3 & 16) != 0) {
            if (j2 > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        this(z, str, str10, j2, z3, (i3 & 32) != 0 ? -1 : i5, (i3 & 64) != 0 ? -1 : i4, (i3 & 128) != 0 ? "" : str9, (i3 & 256) != 0 ? "" : str8, (i3 & 512) != 0 ? null : c21150017ix2, (i3 & 1024) != 0 ? null : c21181417o12, (i3 & 2048) != 0 ? null : str7, null, (i3 & 8192) != 0 ? "" : null, (i3 & 16384) == 0 ? str6 : "");
    }

    public C21155217jn(boolean z, String chargeReason, String requestPage, long j, boolean z2, int i, int i2, String chargeScene, String showType, C21150017ix c21150017ix, C21181417o1 c21181417o1, String str, Map<String, String> map, String str2, String couponIdV2) {
        Intrinsics.checkNotNullParameter(chargeReason, "chargeReason");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(chargeScene, "chargeScene");
        Intrinsics.checkNotNullParameter(showType, "showType");
        Intrinsics.checkNotNullParameter(couponIdV2, "couponIdV2");
        this.LIZ = z;
        this.LIZIZ = chargeReason;
        this.LIZJ = requestPage;
        this.LIZLLL = j;
        this.LJ = z2;
        this.LJFF = i;
        this.LJI = i2;
        this.LJII = chargeScene;
        this.LJIIIIZZ = showType;
        this.LJIIIZ = c21150017ix;
        this.LJIIJ = c21181417o1;
        this.LJIIJJI = str;
        this.LJIIL = map;
        this.LJIILIIL = str2;
        this.LJIILJJIL = couponIdV2;
    }
}
