package X;

import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CXG, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CXG {

    @SerializedName("action_list")
    public final Map<String, IAction> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0CXG) && Intrinsics.areEqual(this.LIZ, ((C0CXG) obj).LIZ);
    }

    public final int hashCode() {
        Map<String, IAction> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionList(list=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, IAction> LIZ() {
        return this.LIZ;
    }

    public C0CXG() {
        this(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0CXG(Map<String, ? extends IAction> map) {
        this.LIZ = map;
    }
}
