package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Q4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01Q4 {
    public Integer LIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZIZ;

    @SerializedName("descTextList")
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01Q4)) {
            return false;
        }
        C01Q4 c01q4 = (C01Q4) obj;
        return Intrinsics.areEqual(this.LIZ, c01q4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01q4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01q4.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingleStepVO(step=");
        sb.append(this.LIZ);
        sb.append(", content=");
        sb.append(this.LIZIZ);
        sb.append(", descTextList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public C01Q4() {
        this(0, null, null);
    }

    public C01Q4(Integer num, String str, List<String> list) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = list;
    }
}
