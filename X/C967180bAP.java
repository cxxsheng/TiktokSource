package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bAP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967180bAP {

    @SerializedName("msg_content")
    public String LIZ;

    @SerializedName("msg_type")
    public Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967180bAP)) {
            return false;
        }
        C967180bAP c967180bAP = (C967180bAP) obj;
        return Intrinsics.areEqual(this.LIZ, c967180bAP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c967180bAP.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMInfo(msgContent=");
        sb.append(this.LIZ);
        sb.append(", msgType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public C967180bAP(String str, Integer num) {
        this.LIZ = str;
        this.LIZIZ = num;
    }
}
