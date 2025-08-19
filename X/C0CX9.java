package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CX9, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CX9 {

    @SerializedName("enter_from_list")
    public final List<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0CX9) && Intrinsics.areEqual(this.LIZ, ((C0CX9) obj).LIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetailPageSourceFromCommodityCenterScene(enterFromList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C0CX9() {
        this(null);
    }

    public C0CX9(List<String> list) {
        this.LIZ = list;
    }
}
