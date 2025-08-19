package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kiy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529530Kiy {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("signature")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C529530Kiy)) {
            return false;
        }
        C529530Kiy c529530Kiy = (C529530Kiy) obj;
        return Intrinsics.areEqual(this.LIZ, c529530Kiy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c529530Kiy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c529530Kiy.LIZJ);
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
        sb.append("TopicData(id=");
        sb.append(this.LIZ);
        sb.append(", signature=");
        sb.append(this.LIZIZ);
        sb.append(", content=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C529530Kiy() {
        this(null, null, null);
    }

    public C529530Kiy(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
