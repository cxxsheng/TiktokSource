package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ffi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C400110Ffi {

    @SerializedName("aweme_type")
    public final Integer LIZ;

    @SerializedName("image_url")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C400110Ffi)) {
            return false;
        }
        C400110Ffi c400110Ffi = (C400110Ffi) obj;
        return Intrinsics.areEqual(this.LIZ, c400110Ffi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c400110Ffi.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverSettingItem(aweType=");
        sb.append(this.LIZ);
        sb.append(", imageUrl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C400110Ffi(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
