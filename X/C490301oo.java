package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "辐条系统对照组")
/* renamed from: X.01oo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C490301oo {

    @SerializedName("floating_bar_type")
    public final int LIZ;

    @SerializedName("version")
    public final long LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C490301oo)) {
            return false;
        }
        C490301oo c490301oo = (C490301oo) obj;
        return this.LIZ == c490301oo.LIZ && this.LIZIZ == c490301oo.LIZIZ && Intrinsics.areEqual(this.LIZJ, c490301oo.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        Map<String, String> map = this.LIZJ;
        return i2 + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FloatingBarExtModel(type=");
        sb.append(this.LIZ);
        sb.append(", version=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZ() {
        Map<String, String> map = this.LIZJ;
        if (map != null) {
            return map.get("live_user_id");
        }
        return null;
    }

    public C490301oo(int i, long j, Map<String, String> map) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = map;
    }
}
