package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DGG, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DGG {

    @SerializedName("avatar_url")
    public final String LIZ;

    @SerializedName("user_name")
    public final String LIZIZ;

    @SerializedName("lamp_message")
    public final String LIZJ;

    @SerializedName("lamp_type")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DGG)) {
            return false;
        }
        C0DGG c0dgg = (C0DGG) obj;
        return Intrinsics.areEqual(this.LIZ, c0dgg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0dgg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0dgg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0dgg.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Lamp(avatarURL=");
        sb.append(this.LIZ);
        sb.append(", userName=");
        sb.append(this.LIZIZ);
        sb.append(", lampMessage=");
        sb.append(this.LIZJ);
        sb.append(", lampType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C0DGG() {
        this(null, null, null, null);
    }

    public C0DGG(String str, String str2, String str3, Integer num) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = num;
    }
}
