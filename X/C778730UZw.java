package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UZw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778730UZw {

    @SerializedName("ocr_interval")
    public final Float LIZ;

    @SerializedName("ocr_timeout")
    public final Integer LIZIZ;

    @SerializedName("max_image_size")
    public final Integer LIZJ;

    @SerializedName("ttnet_max_image_size")
    public final Integer LIZLLL;

    @SerializedName("card_config")
    public final List<C1780960wKx> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C778730UZw)) {
            return false;
        }
        C778730UZw c778730UZw = (C778730UZw) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c778730UZw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c778730UZw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c778730UZw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c778730UZw.LIZLLL) && Intrinsics.areEqual(this.LJ, c778730UZw.LJ);
    }

    public final int hashCode() {
        Float f = this.LIZ;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        List<C1780960wKx> list = this.LJ;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OCRConfig(ocrInterval=");
        sb.append(this.LIZ);
        sb.append(", ocrTimeout=");
        sb.append(this.LIZIZ);
        sb.append(", maxImageSize=");
        sb.append(this.LIZJ);
        sb.append(", ttnetMaxImageSize=");
        sb.append(this.LIZLLL);
        sb.append(", cardConfig=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1780960wKx> LIZ() {
        return this.LJ;
    }

    public final Integer LIZIZ() {
        return this.LIZJ;
    }

    public final Float LIZJ() {
        return this.LIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZIZ;
    }

    public final Integer LJ() {
        return this.LIZLLL;
    }

    public C778730UZw() {
        this(Float.valueOf(0.0f), 0, 0, 0, null);
    }

    public C778730UZw(Float f, Integer num, Integer num2, Integer num3, List<C1780960wKx> list) {
        this.LIZ = f;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = num3;
        this.LJ = list;
    }
}
