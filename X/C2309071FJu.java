package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FJu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2309071FJu {

    @SerializedName("first_config")
    public C2309111FJy LIZ;

    @SerializedName("normal_config")
    public C2309111FJy LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2309071FJu)) {
            return false;
        }
        C2309071FJu c2309071FJu = (C2309071FJu) obj;
        return Intrinsics.areEqual(this.LIZ, c2309071FJu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2309071FJu.LIZIZ);
    }

    public final int hashCode() {
        C2309111FJy c2309111FJy = this.LIZ;
        int iHashCode = (c2309111FJy == null ? 0 : c2309111FJy.hashCode()) * 31;
        C2309111FJy c2309111FJy2 = this.LIZIZ;
        return iHashCode + (c2309111FJy2 != null ? c2309111FJy2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BadgePositionConfig(firstConfig=");
        sb.append(this.LIZ);
        sb.append(", normalConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C2309111FJy LIZ() {
        return this.LIZ;
    }

    public final C2309111FJy LIZIZ() {
        return this.LIZIZ;
    }

    public C2309071FJu() {
        this(null, null);
    }

    public C2309071FJu(C2309111FJy c2309111FJy, C2309111FJy c2309111FJy2) {
        this.LIZ = c2309111FJy;
        this.LIZIZ = c2309111FJy2;
    }
}
