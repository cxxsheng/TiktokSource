package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UZW, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UZW {

    @SerializedName("trigger_type")
    public final String LIZ;

    @SerializedName("trigger_source")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UZW)) {
            return false;
        }
        C0UZW c0uzw = (C0UZW) obj;
        return Intrinsics.areEqual(this.LIZ, c0uzw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0uzw.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TriggerExpressionData(triggerType=");
        sb.append(this.LIZ);
        sb.append(", triggerSource=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C0UZW() {
        this("", null);
    }

    public C0UZW(String str, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
