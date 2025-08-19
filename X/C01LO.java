package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01LO, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01LO {

    @SerializedName("preload_resource_urls")
    public final String[] LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01LO) && Intrinsics.areEqual(this.LIZ, ((C01LO) obj).LIZ);
    }

    public final int hashCode() {
        String[] strArr = this.LIZ;
        if (strArr == null) {
            return 0;
        }
        return Arrays.hashCode(strArr);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiTempoSettingEntity(preloadUrls=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String[] LIZ() {
        return this.LIZ;
    }

    public C01LO() {
        this(null);
    }

    public C01LO(String[] strArr) {
        this.LIZ = strArr;
    }
}
