package X;

import O.O;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P9j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C644440P9j {
    public int LIZJ;
    public byte[] LJ;
    public int LJIIIZ;
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZLLL = "";
    public String LJFF = "";
    public String LJI = "";
    public String LJII = "";
    public String LJIIIIZZ = "";
    public String LJIIJ = "";

    public final String toString() {
        String string;
        String str = this.LIZ;
        String str2 = this.LIZIZ;
        Integer numValueOf = Integer.valueOf(this.LIZJ);
        String str3 = this.LIZLLL;
        byte[] bArr = this.LJ;
        if (bArr != null) {
            string = Arrays.toString(bArr);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = null;
        }
        return O.C("AdventureLinkEngineConfig(rtcExtInfo='", str, "', appId='", str2, "', vendor=", numValueOf, ", vendorName='", str3, "', appSignature=", string, ", channelId='", this.LJFF, "', token='", this.LJI, "', userId='", this.LJII, "', interactId='", this.LJIIIIZZ, "', interactIdMode=", Integer.valueOf(this.LJIIIZ), ", businessId='", this.LJIIJ, "')");
    }
}
