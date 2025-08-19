package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W5I, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W5I {

    @SerializedName("im_private_push")
    public final Integer LIZ;

    @SerializedName("im_group_push")
    public final Integer LIZIZ;

    @SerializedName("im_kefu_push")
    public final Integer LIZJ;

    @SerializedName("im_voip_push")
    public final Integer LIZLLL;

    @SerializedName("im_urge_reply_push")
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0W5I)) {
            return false;
        }
        C0W5I c0w5i = (C0W5I) obj;
        return Intrinsics.areEqual(this.LIZ, c0w5i.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0w5i.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0w5i.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0w5i.LIZLLL) && Intrinsics.areEqual(this.LJ, c0w5i.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJ;
        return iHashCode4 + (num5 != null ? num5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMPushSettingModel(imPushPrivate=");
        sb.append(this.LIZ);
        sb.append(", imPushGroup=");
        sb.append(this.LIZIZ);
        sb.append(", imPushWaiter=");
        sb.append(this.LIZJ);
        sb.append(", imVoidPush=");
        sb.append(this.LIZLLL);
        sb.append(", imUrgeReplyPush=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public final Integer LIZLLL() {
        return this.LJ;
    }

    public final Integer LJ() {
        return this.LIZLLL;
    }

    public C0W5I() {
        this(null, null, null, null, null);
    }

    public C0W5I(Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = num5;
    }
}
