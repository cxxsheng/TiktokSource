package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AbA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269890AbA {

    @SerializedName("action")
    public String LIZ;

    @SerializedName("source")
    public String LIZIZ;

    @SerializedName("biz_params")
    public String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C269890AbA)) {
            return false;
        }
        C269890AbA c269890AbA = (C269890AbA) obj;
        return Intrinsics.areEqual(this.LIZ, c269890AbA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c269890AbA.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c269890AbA.LIZJ);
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
        sb.append("UploadTaskRequestBody(action=");
        sb.append(this.LIZ);
        sb.append(", source=");
        sb.append(this.LIZIZ);
        sb.append(", biz_params=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C269890AbA() {
        this("", "", "");
    }

    public C269890AbA(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
