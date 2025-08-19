package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fRr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1131760fRr {

    @SerializedName("scale")
    public final float LIZ;

    @SerializedName("lottie_url")
    public final String LIZIZ;

    @SerializedName("need_store")
    public final boolean LIZJ;

    @SerializedName("lottie_md5")
    public final String LIZLLL;

    @SerializedName("lottie_type")
    public final int LJ;

    @SerializedName("json_file_name")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1131760fRr)) {
            return false;
        }
        C1131760fRr c1131760fRr = (C1131760fRr) obj;
        return Float.compare(this.LIZ, c1131760fRr.LIZ) == 0 && Intrinsics.areEqual(this.LIZIZ, c1131760fRr.LIZIZ) && this.LIZJ == c1131760fRr.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1131760fRr.LIZLLL) && this.LJ == c1131760fRr.LJ && Intrinsics.areEqual(this.LJFF, c1131760fRr.LJFF);
    }

    public final int hashCode() {
        int iFloatToIntBits = Float.floatToIntBits(this.LIZ) * 31;
        String str = this.LIZIZ;
        int iHashCode = (((iFloatToIntBits + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LJ) * 31;
        String str3 = this.LJFF;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GiftLottieConfig(scale=");
        sb.append(this.LIZ);
        sb.append(", lottieUrl=");
        sb.append(this.LIZIZ);
        sb.append(", needStore=");
        sb.append(this.LIZJ);
        sb.append(", lottieMd5=");
        sb.append(this.LIZLLL);
        sb.append(", lottieType=");
        sb.append(this.LJ);
        sb.append(", jsonFileName=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final float LIZLLL() {
        return this.LIZ;
    }

    public C1131760fRr() {
        this(1.0f, "", false, "", 0, "");
    }

    public C1131760fRr(float f, String str, boolean z, String str2, int i, String str3) {
        this.LIZ = f;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = str2;
        this.LJ = i;
        this.LJFF = str3;
    }
}
