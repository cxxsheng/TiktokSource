package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01NG, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01NG {

    @SerializedName("f_plan.share_video.action")
    public final List<Object> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01NG) && Intrinsics.areEqual(this.LIZ, ((C01NG) obj).LIZ);
    }

    public final int hashCode() {
        List<Object> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RewardedActionRecordList(actionList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01NG() {
        this(null);
    }

    public C01NG(List<Object> list) {
        this.LIZ = list;
    }
}
