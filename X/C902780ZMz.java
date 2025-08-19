package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZMz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C902780ZMz {

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C902780ZMz) && Intrinsics.areEqual(this.LIZ, ((C902780ZMz) obj).LIZ);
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
        sb.append("Record(reason=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C902780ZMz() {
        this(null);
    }

    public C902780ZMz(String str) {
        this.LIZ = str;
    }
}
