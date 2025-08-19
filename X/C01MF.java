package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01MF, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01MF {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, Object> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01MF) && Intrinsics.areEqual(this.LIZ, ((C01MF) obj).LIZ);
    }

    public final int hashCode() {
        Map<String, Object> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShelfParams(extra=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> LIZ() {
        return this.LIZ;
    }

    public C01MF() {
        this(null);
    }

    public C01MF(Map<String, ? extends Object> map) {
        this.LIZ = map;
    }
}
