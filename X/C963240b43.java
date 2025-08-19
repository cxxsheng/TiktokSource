package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b43, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963240b43 {

    @SerializedName("use_white_list")
    public final boolean LIZ;

    @SerializedName("device_list")
    public final List<C19548211Th> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963240b43)) {
            return false;
        }
        C963240b43 c963240b43 = (C963240b43) obj;
        return this.LIZ == c963240b43.LIZ && Intrinsics.areEqual(this.LIZIZ, c963240b43.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<C19548211Th> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Target34DeviceRule(useWhiteList=");
        sb.append(this.LIZ);
        sb.append(", deviceList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C19548211Th> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C963240b43() {
        this(true, null);
    }

    public C963240b43(boolean z, List<C19548211Th> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
