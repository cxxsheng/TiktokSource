package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01eM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C425501eM {

    @SerializedName("not_use_disk_cache")
    public C425401eL LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C425501eM) && Intrinsics.areEqual(this.LIZ, ((C425501eM) obj).LIZ);
    }

    public final int hashCode() {
        C425401eL c425401eL = this.LIZ;
        if (c425401eL == null) {
            return 0;
        }
        return c425401eL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CacheSettingStruct(useCacheConfig=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C425401eL LIZ() {
        return this.LIZ;
    }

    public C425501eM() {
        this(null);
    }

    public C425501eM(C425401eL c425401eL) {
        this.LIZ = c425401eL;
    }
}
