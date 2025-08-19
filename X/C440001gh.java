package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01gh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C440001gh {

    @SerializedName("event_name")
    public final String LIZ;

    @SerializedName("params")
    public final Map<String, String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C440001gh)) {
            return false;
        }
        C440001gh c440001gh = (C440001gh) obj;
        return Intrinsics.areEqual(this.LIZ, c440001gh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c440001gh.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, String> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateExtraClickEvent(eventName=");
        sb.append(this.LIZ);
        sb.append(", params=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Map<String, String> LIZIZ() {
        return this.LIZIZ;
    }

    public C440001gh() {
        this(null, null);
    }

    public C440001gh(String str, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = map;
    }
}
