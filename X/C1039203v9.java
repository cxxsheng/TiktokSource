package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03v9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1039203v9 {

    @SerializedName("text_config")
    public final List<C319270CWs> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1039203v9) && Intrinsics.areEqual(this.LIZ, ((C1039203v9) obj).LIZ);
    }

    public final int hashCode() {
        List<C319270CWs> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DayTimeTipDataBean(textConfig=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C319270CWs> LIZ() {
        return this.LIZ;
    }

    public C1039203v9() {
        this(null);
    }

    public C1039203v9(List<C319270CWs> list) {
        this.LIZ = list;
    }
}
