package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ffk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1140370ffk {

    @SerializedName("btn_text")
    public final String LIZ;

    @SerializedName("btn_url")
    public final String LIZIZ;

    @SerializedName("icon_url")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1140370ffk)) {
            return false;
        }
        C1140370ffk c1140370ffk = (C1140370ffk) obj;
        return Intrinsics.areEqual(this.LIZ, c1140370ffk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1140370ffk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1140370ffk.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomButtonModel(btnText=");
        sb.append(this.LIZ);
        sb.append(", btnUrl=");
        sb.append(this.LIZIZ);
        sb.append(", iconUrl=");
        sb.append(this.LIZJ);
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

    public C1140370ffk() {
        this(null, null, null);
    }

    public C1140370ffk(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
