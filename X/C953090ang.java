package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ang, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C953090ang {

    @SerializedName("type")
    public final Integer LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("prefix_icon_url")
    public final String LIZJ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZLLL;

    @SerializedName("color")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C953090ang)) {
            return false;
        }
        C953090ang c953090ang = (C953090ang) obj;
        return Intrinsics.areEqual(this.LIZ, c953090ang.LIZ) && Intrinsics.areEqual(this.LIZIZ, c953090ang.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c953090ang.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c953090ang.LIZLLL) && Intrinsics.areEqual(this.LJ, c953090ang.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BizAttrInfo(type=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", prefixIconUrl=");
        sb.append(this.LIZJ);
        sb.append(", content=");
        sb.append(this.LIZLLL);
        sb.append(", color=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C953090ang() {
        this(null, null, null, null, null);
    }

    public C953090ang(Integer num, String str, String str2, String str3, String str4) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
    }
}
