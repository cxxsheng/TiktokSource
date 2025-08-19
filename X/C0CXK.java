package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CXK, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CXK {

    @SerializedName("webview_cache_urls")
    public final List<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0CXK) && Intrinsics.areEqual(this.LIZ, ((C0CXK) obj).LIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BulletOldWebSetting(cacheUrls=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C0CXK() {
        this(null);
    }

    public C0CXK(List<String> list) {
        this.LIZ = list;
    }
}
