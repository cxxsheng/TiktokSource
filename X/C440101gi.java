package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01gi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C440101gi {

    @SerializedName("common")
    public final Map<String, String> LIZ;

    @SerializedName("extra_click_event")
    public final C440001gh LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C440101gi)) {
            return false;
        }
        C440101gi c440101gi = (C440101gi) obj;
        return Intrinsics.areEqual(this.LIZ, c440101gi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c440101gi.LIZIZ);
    }

    public final int hashCode() {
        Map<String, String> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        C440001gh c440001gh = this.LIZIZ;
        return iHashCode + (c440001gh != null ? c440001gh.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateTrackInfo(common=");
        sb.append(this.LIZ);
        sb.append(", extraClickEvent=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> LIZ() {
        return this.LIZ;
    }

    public final C440001gh LIZIZ() {
        return this.LIZIZ;
    }

    public C440101gi() {
        this(null, null);
    }

    public C440101gi(Map<String, String> map, C440001gh c440001gh) {
        this.LIZ = map;
        this.LIZIZ = c440001gh;
    }
}
