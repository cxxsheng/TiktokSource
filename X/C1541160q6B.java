package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q6B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1541160q6B {

    @SerializedName("webview_settings")
    public final C1541140q69 LIZ;

    @SerializedName("bullet_settings")
    public final C1541150q6A LIZIZ;

    @SerializedName("bridge_settings")
    public final C2003707mK LIZJ;

    @SerializedName("gecko_settings")
    public final C2078007yJ LIZLLL;

    @SerializedName("sif_self_settings")
    public final C1541020q5x LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1541160q6B)) {
            return false;
        }
        C1541160q6B c1541160q6B = (C1541160q6B) obj;
        return Intrinsics.areEqual(this.LIZ, c1541160q6B.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1541160q6B.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1541160q6B.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1541160q6B.LIZLLL) && Intrinsics.areEqual(this.LJ, c1541160q6B.LJ);
    }

    public final int hashCode() {
        C1541140q69 c1541140q69 = this.LIZ;
        int iHashCode = (c1541140q69 == null ? 0 : c1541140q69.hashCode()) * 31;
        C1541150q6A c1541150q6A = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1541150q6A == null ? 0 : c1541150q6A.hashCode())) * 31;
        C2003707mK c2003707mK = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c2003707mK == null ? 0 : c2003707mK.hashCode())) * 31;
        C2078007yJ c2078007yJ = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c2078007yJ == null ? 0 : c2078007yJ.hashCode())) * 31;
        C1541020q5x c1541020q5x = this.LJ;
        return iHashCode4 + (c1541020q5x != null ? c1541020q5x.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SifSettingsModel(sifWebViewSettings=");
        sb.append(this.LIZ);
        sb.append(", bulletSettings=");
        sb.append(this.LIZIZ);
        sb.append(", bridgeSettings=");
        sb.append(this.LIZJ);
        sb.append(", geckoSettings=");
        sb.append(this.LIZLLL);
        sb.append(", sifSelfSettings=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1541150q6A LIZ() {
        return this.LIZIZ;
    }

    public final C2078007yJ LIZIZ() {
        return this.LIZLLL;
    }

    public final C1541020q5x LIZJ() {
        return this.LJ;
    }

    public final C1541140q69 LIZLLL() {
        return this.LIZ;
    }

    public C1541160q6B() {
        this(new C1541140q69(false, null, false, 7, null), new C1541150q6A(new C1540870q5i(false, false, true, false, true, true, false, false, false, true, true, true, true, true, true, true), new C0CXK(null)), new C2003707mK(null), new C2078007yJ(null), new C1541020q5x(false, true, true, false, false, false, 0, false));
    }

    public C1541160q6B(C1541140q69 c1541140q69, C1541150q6A c1541150q6A, C2003707mK c2003707mK, C2078007yJ c2078007yJ, C1541020q5x c1541020q5x) {
        this.LIZ = c1541140q69;
        this.LIZIZ = c1541150q6A;
        this.LIZJ = c2003707mK;
        this.LIZLLL = c2078007yJ;
        this.LJ = c1541020q5x;
    }
}
