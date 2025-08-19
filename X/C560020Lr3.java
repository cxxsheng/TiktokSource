package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lr3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C560020Lr3 {

    @SerializedName("conv_type")
    public final Integer LIZ;

    @SerializedName("uid")
    public final String LIZIZ;

    @SerializedName("sec_uid")
    public final String LIZJ;

    @SerializedName("conv_id")
    public final String LIZLLL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, String> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C560020Lr3)) {
            return false;
        }
        C560020Lr3 c560020Lr3 = (C560020Lr3) obj;
        return Intrinsics.areEqual(this.LIZ, c560020Lr3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c560020Lr3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c560020Lr3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c560020Lr3.LIZLLL) && Intrinsics.areEqual(this.LJ, c560020Lr3.LJ);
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
        Map<String, String> map = this.LJ;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareMember(convType=");
        sb.append(this.LIZ);
        sb.append(", uid=");
        sb.append(this.LIZIZ);
        sb.append(", secUid=");
        sb.append(this.LIZJ);
        sb.append(", convId=");
        sb.append(this.LIZLLL);
        sb.append(", extra=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C560020Lr3(Integer num, String str, String str2, String str3, Map<String, String> map) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = map;
    }
}
