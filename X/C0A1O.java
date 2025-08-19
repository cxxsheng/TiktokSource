package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A1O, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A1O {

    @SerializedName("switch")
    public final int LIZ;

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0A1O)) {
            return false;
        }
        C0A1O c0a1o = (C0A1O) obj;
        return this.LIZ == c0a1o.LIZ && Intrinsics.areEqual(this.LIZIZ, c0a1o.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlaylistVideoButton(switch=");
        sb.append(this.LIZ);
        sb.append(", reason=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C0A1O(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
