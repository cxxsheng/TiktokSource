package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11ot, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19658011ot {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_ALIAS)
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;

    @SerializedName("jump_target")
    public final String LIZLLL;

    @SerializedName("jump_type")
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19658011ot)) {
            return false;
        }
        C19658011ot c19658011ot = (C19658011ot) obj;
        return Intrinsics.areEqual(this.LIZ, c19658011ot.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19658011ot.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19658011ot.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19658011ot.LIZLLL) && Intrinsics.areEqual(this.LJ, c19658011ot.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.LJ;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameNavInfo(navId=");
        sb.append(this.LIZ);
        sb.append(", navName=");
        sb.append(this.LIZIZ);
        sb.append(", navTitle=");
        sb.append(this.LIZJ);
        sb.append(", navTargetId=");
        sb.append(this.LIZLLL);
        sb.append(", navType=");
        sb.append(this.LJ);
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
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final Integer LJ() {
        return this.LJ;
    }

    public C19658011ot() {
        this(null, null, null, null, null);
    }

    public C19658011ot(String str, String str2, String str3, String str4, Integer num) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = num;
    }
}
