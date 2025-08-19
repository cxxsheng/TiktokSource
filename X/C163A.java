package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.163A, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C163A {

    @SerializedName("tag_name")
    public String LIZ;

    @SerializedName("tag_description")
    public String LIZIZ;

    @SerializedName("update_freq")
    public final String LIZJ;

    @SerializedName("button_text")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C163A)) {
            return false;
        }
        C163A c163a = (C163A) obj;
        return Intrinsics.areEqual(this.LIZ, c163a.LIZ) && Intrinsics.areEqual(this.LIZIZ, c163a.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c163a.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c163a.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagPopUpWindow(title=");
        sb.append(this.LIZ);
        sb.append(", desc=");
        sb.append(this.LIZIZ);
        sb.append(", fredDesc=");
        sb.append(this.LIZJ);
        sb.append(", buttonText=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C163A() {
        this(null, null, "", "");
    }

    public C163A(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
