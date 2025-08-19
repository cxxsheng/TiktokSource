package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bZv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983000bZv {

    @SerializedName("multi_dual_forward_bottom_page")
    public final String LIZ;

    @SerializedName("multi_dual_forward_card")
    public final String LIZIZ;

    @SerializedName("multi_dual_forward_success_page")
    public final String LIZJ;

    @SerializedName("tab_forward_frequency_control")
    public final C363301Mm LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C983000bZv)) {
            return false;
        }
        C983000bZv c983000bZv = (C983000bZv) obj;
        return Intrinsics.areEqual(this.LIZ, c983000bZv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c983000bZv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c983000bZv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c983000bZv.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C363301Mm c363301Mm = this.LIZLLL;
        return iHashCode3 + (c363301Mm != null ? c363301Mm.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyGrouponTabForwardGuidesBean(bottomDialogSchema=");
        sb.append(this.LIZ);
        sb.append(", forwardCardSchema=");
        sb.append(this.LIZIZ);
        sb.append(", forwardSuccessSchema=");
        sb.append(this.LIZJ);
        sb.append(", frequencyControl=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C983000bZv() {
        this(null, null, null, null);
    }

    public C983000bZv(String str, String str2, String str3, C363301Mm c363301Mm) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = c363301Mm;
    }
}
