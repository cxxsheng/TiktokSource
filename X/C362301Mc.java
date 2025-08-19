package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Mc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C362301Mc {

    @SerializedName("close_key")
    public final List<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C362301Mc) && Intrinsics.areEqual(this.LIZ, ((C362301Mc) obj).LIZ);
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
        sb.append("PluginRecoveryConf(closeKey=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C362301Mc() {
        this(null);
    }

    public C362301Mc(List<String> list) {
        this.LIZ = list;
    }
}
