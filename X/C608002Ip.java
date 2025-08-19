package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Ip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C608002Ip {

    @SerializedName("black_key_config")
    public C607902Io LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C608002Ip) && Intrinsics.areEqual(this.LIZ, ((C608002Ip) obj).LIZ);
    }

    public final int hashCode() {
        C607902Io c607902Io = this.LIZ;
        if (c607902Io == null) {
            return 0;
        }
        return c607902Io.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NativePrefetchReuseConfig(blackKeyConfig=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C607902Io LIZ() {
        return this.LIZ;
    }

    public C608002Ip() {
        this(null);
    }

    public C608002Ip(C607902Io c607902Io) {
        this.LIZ = c607902Io;
    }
}
