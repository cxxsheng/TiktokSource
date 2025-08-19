package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OJZ, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OJZ {

    @SerializedName("track_event")
    public String LIZ;

    @SerializedName("track_params")
    public Map<String, String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OJZ)) {
            return false;
        }
        C0OJZ c0ojz = (C0OJZ) obj;
        return Intrinsics.areEqual(this.LIZ, c0ojz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ojz.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, String> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrackInfo(trackName=");
        sb.append(this.LIZ);
        sb.append(", trackParams=");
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

    public C0OJZ() {
        this(null, null);
    }

    public C0OJZ(String str, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = map;
    }
}
