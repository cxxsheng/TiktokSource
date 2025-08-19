package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01ME, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01ME {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, Object> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01ME) && Intrinsics.areEqual(this.LIZ, ((C01ME) obj).LIZ);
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

    public C01ME() {
        this(null);
    }

    public C01ME(Map<String, ? extends Object> map) {
        this.LIZ = map;
    }
}
