package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G03, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G03 {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName("enter_from")
    public final String LIZIZ;

    @SerializedName("enter_from_type")
    public final Integer LIZJ;

    @SerializedName("style")
    public final int LIZLLL;

    @SerializedName("enable_publish_video")
    public final int LJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, String> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0G03)) {
            return false;
        }
        C0G03 c0g03 = (C0G03) obj;
        return Intrinsics.areEqual(this.LIZ, c0g03.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0g03.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0g03.LIZJ) && this.LIZLLL == c0g03.LIZLLL && this.LJ == c0g03.LJ && Intrinsics.areEqual(this.LJFF, c0g03.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Integer num = this.LIZJ;
        int iHashCode2 = (((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        Map<String, String> map = this.LJFF;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Param(type=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", enterFromType=");
        sb.append(this.LIZJ);
        sb.append(", style=");
        sb.append(this.LIZLLL);
        sb.append(", enablePublishVideo=");
        sb.append(this.LJ);
        sb.append(", extra=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public final Map<String, String> LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public C0G03(String type, String enterFrom, Integer num, int i, int i2, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = type;
        this.LIZIZ = enterFrom;
        this.LIZJ = num;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = map;
    }
}
