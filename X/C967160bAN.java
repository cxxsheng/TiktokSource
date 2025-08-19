package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bAN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967160bAN {

    @SerializedName("msg_type")
    public final int LIZ;

    @SerializedName("awe_type")
    public final int LIZIZ;

    @SerializedName("params")
    public final Map<String, Object> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967160bAN)) {
            return false;
        }
        C967160bAN c967160bAN = (C967160bAN) obj;
        return this.LIZ == c967160bAN.LIZ && this.LIZIZ == c967160bAN.LIZIZ && Intrinsics.areEqual(this.LIZJ, c967160bAN.LIZJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        Map<String, Object> map = this.LIZJ;
        return i + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BulletParams(msgType=");
        sb.append(this.LIZ);
        sb.append(", aweType=");
        sb.append(this.LIZIZ);
        sb.append(", params=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C967160bAN() {
        this(0, 0, null);
    }

    public C967160bAN(int i, int i2, Map<String, ? extends Object> map) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = map;
    }
}
