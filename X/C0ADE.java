package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ADE, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ADE {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("text_color")
    public final String LIZIZ;

    @SerializedName("text_size")
    public final int LIZJ;

    @SerializedName("count_down")
    public final C0ADF LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ADE)) {
            return false;
        }
        C0ADE c0ade = (C0ADE) obj;
        return Intrinsics.areEqual(this.LIZ, c0ade.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ade.LIZIZ) && this.LIZJ == c0ade.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0ade.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZJ) * 31;
        C0ADF c0adf = this.LIZLLL;
        return iHashCode2 + (c0adf != null ? c0adf.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TitleInfo(text=");
        sb.append(this.LIZ);
        sb.append(", textColor=");
        sb.append(this.LIZIZ);
        sb.append(", textSize=");
        sb.append(this.LIZJ);
        sb.append(", countDown=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0ADE() {
        this(null, null, 0, null);
    }

    public C0ADE(String str, String str2, int i, C0ADF c0adf) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = c0adf;
    }
}
