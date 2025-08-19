package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b6x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965040b6x implements InterfaceC807002yn {

    @SerializedName("dialog_config")
    public final Map<String, C2243471Ckg> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C965040b6x) && Intrinsics.areEqual(this.LIZ, ((C965040b6x) obj).LIZ);
    }

    public final int hashCode() {
        Map<String, C2243471Ckg> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageReachConfig(dialogConfigs=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, C2243471Ckg> LIZ() {
        return this.LIZ;
    }

    public C965040b6x() {
        this(null);
    }

    public C965040b6x(Map<String, C2243471Ckg> map) {
        this.LIZ = map;
    }
}
