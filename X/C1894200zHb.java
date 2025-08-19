package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zHb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1894200zHb {

    @SerializedName("im_normal_image_cache_config")
    public final C1893850zH2 LIZ;

    @SerializedName("im_avatar_cache_config_android")
    public final C1893850zH2 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1894200zHb)) {
            return false;
        }
        C1894200zHb c1894200zHb = (C1894200zHb) obj;
        return Intrinsics.areEqual(this.LIZ, c1894200zHb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1894200zHb.LIZIZ);
    }

    public final int hashCode() {
        C1893850zH2 c1893850zH2 = this.LIZ;
        int iHashCode = (c1893850zH2 == null ? 0 : c1893850zH2.hashCode()) * 31;
        C1893850zH2 c1893850zH22 = this.LIZIZ;
        return iHashCode + (c1893850zH22 != null ? c1893850zH22.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OptLevel(imNormalImageCacheConfig=");
        sb.append(this.LIZ);
        sb.append(", imAvatarCacheConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1893850zH2 LIZ() {
        return this.LIZIZ;
    }

    public final C1893850zH2 LIZIZ() {
        return this.LIZ;
    }

    public C1894200zHb() {
        this(null, null);
    }

    public C1894200zHb(C1893850zH2 c1893850zH2, C1893850zH2 c1893850zH22) {
        this.LIZ = c1893850zH2;
        this.LIZIZ = c1893850zH22;
    }
}
