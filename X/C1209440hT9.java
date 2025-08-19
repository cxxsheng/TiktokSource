package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hT9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1209440hT9 {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("ref_url")
    public final String LIZIZ;

    @SerializedName("ref_id")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1209440hT9)) {
            return false;
        }
        C1209440hT9 c1209440hT9 = (C1209440hT9) obj;
        return Intrinsics.areEqual(this.LIZ, c1209440hT9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1209440hT9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1209440hT9.LIZJ);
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
        sb.append("ReferenceInline(title=");
        sb.append(this.LIZ);
        sb.append(", refUrl=");
        sb.append(this.LIZIZ);
        sb.append(", refId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1209440hT9() {
        this(null, null, null);
    }

    public C1209440hT9(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
