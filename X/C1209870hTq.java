package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hTq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1209870hTq {

    @SerializedName("schema")
    public final String LIZ;

    @SerializedName("button_text")
    public final String LIZIZ;

    @SerializedName("bar_text")
    public final String LIZJ;

    @SerializedName("normal_image_url")
    public final String LIZLLL;

    @SerializedName("dark_image_url")
    public final String LJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1209870hTq)) {
            return false;
        }
        C1209870hTq c1209870hTq = (C1209870hTq) obj;
        return Intrinsics.areEqual(this.LIZ, c1209870hTq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1209870hTq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1209870hTq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1209870hTq.LIZLLL) && Intrinsics.areEqual(this.LJ, c1209870hTq.LJ) && Intrinsics.areEqual(this.LJFF, c1209870hTq.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        String str4 = this.LJFF;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DisplayInfo(schema=");
        sb.append(this.LIZ);
        sb.append(", buttonText=");
        sb.append(this.LIZIZ);
        sb.append(", barText=");
        sb.append(this.LIZJ);
        sb.append(", normalImageUrl=");
        sb.append(this.LIZLLL);
        sb.append(", darkImageUrl=");
        sb.append(this.LJ);
        sb.append(", extra=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public C1209870hTq() {
        this(null, null, null, "", "", null);
    }

    public C1209870hTq(String str, String str2, String str3, String normalImageUrl, String darkImageUrl, String str4) {
        Intrinsics.checkNotNullParameter(normalImageUrl, "normalImageUrl");
        Intrinsics.checkNotNullParameter(darkImageUrl, "darkImageUrl");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = normalImageUrl;
        this.LJ = darkImageUrl;
        this.LJFF = str4;
    }
}
