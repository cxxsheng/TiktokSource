package X;

import com.bytedance.android.ec.model.live.ECCustomizedElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A3C, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A3C {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final List<ECCustomizedElement> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0A3C) && Intrinsics.areEqual(this.LIZ, ((C0A3C) obj).LIZ);
    }

    public final int hashCode() {
        List<ECCustomizedElement> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECInteractionRow(content=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ECCustomizedElement> LIZ() {
        return this.LIZ;
    }

    public C0A3C() {
        this(null);
    }

    public C0A3C(List<ECCustomizedElement> list) {
        this.LIZ = list;
    }
}
