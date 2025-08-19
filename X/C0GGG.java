package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GGG, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GGG {

    @SerializedName("aigc_type")
    public final int LIZ;

    @SerializedName("task_id")
    public final String LIZIZ;

    @SerializedName("query_scene")
    public final int LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GGG)) {
            return false;
        }
        C0GGG c0ggg = (C0GGG) obj;
        return this.LIZ == c0ggg.LIZ && Intrinsics.areEqual(this.LIZIZ, c0ggg.LIZIZ) && this.LIZJ == c0ggg.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0ggg.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskQueryStruct(aigcType=");
        sb.append(this.LIZ);
        sb.append(", taskId=");
        sb.append(this.LIZIZ);
        sb.append(", queryScene=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0GGG(Integer num, String str, String str2) {
        int iIntValue;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        this(iIntValue, str == null ? "" : str, 0, str2);
    }

    public C0GGG(int i, String taskId, int i2, String str) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        this.LIZ = i;
        this.LIZIZ = taskId;
        this.LIZJ = i2;
        this.LIZLLL = str;
    }
}
