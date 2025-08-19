package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ayX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959820ayX {

    @SerializedName("activity")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TOPIC)
    public final String LIZIZ;

    @SerializedName("body")
    public final C1105670elm LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C959820ayX)) {
            return false;
        }
        C959820ayX c959820ayX = (C959820ayX) obj;
        return Intrinsics.areEqual(this.LIZ, c959820ayX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c959820ayX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c959820ayX.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1105670elm c1105670elm = this.LIZJ;
        return iHashCode2 + (c1105670elm != null ? c1105670elm.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReqBody(activityId=");
        sb.append(this.LIZ);
        sb.append(", topic=");
        sb.append(this.LIZIZ);
        sb.append(", body=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C959820ayX() {
        this(null, null, null);
    }

    public C959820ayX(String str, String str2, C1105670elm c1105670elm) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c1105670elm;
    }
}
