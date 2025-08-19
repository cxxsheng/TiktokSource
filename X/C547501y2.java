package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01y2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C547501y2 {

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C547501y2) && Intrinsics.areEqual(this.LIZ, ((C547501y2) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveMsgLeaveRoom(reason=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C547501y2() {
        this(null);
    }

    public C547501y2(String str) {
        this.LIZ = str;
    }
}
