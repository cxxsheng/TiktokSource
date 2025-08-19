package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08xH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2326408xH {

    @SerializedName("wechat_ca_id")
    public final String LIZ;

    @SerializedName("to_sec_uid")
    public final String LIZIZ;

    @SerializedName("ext")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2326408xH)) {
            return false;
        }
        C2326408xH c2326408xH = (C2326408xH) obj;
        return Intrinsics.areEqual(this.LIZ, c2326408xH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2326408xH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2326408xH.LIZJ);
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
        sb.append("InviteWechatRequest(wechatId=");
        sb.append(this.LIZ);
        sb.append(", toSecUid=");
        sb.append(this.LIZIZ);
        sb.append(", ext=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2326408xH() {
        this(null, null, null);
    }

    public C2326408xH(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
