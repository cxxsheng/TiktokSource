package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.032s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8215032s {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("dep_ratio")
    public final float LIZIZ;

    @SerializedName("ext_ratio")
    public final float LIZJ;

    @SerializedName("map")
    public final Map<String, Integer> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8215032s)) {
            return false;
        }
        C8215032s c8215032s = (C8215032s) obj;
        return this.LIZ == c8215032s.LIZ && Float.compare(this.LIZIZ, c8215032s.LIZIZ) == 0 && Float.compare(this.LIZJ, c8215032s.LIZJ) == 0 && Intrinsics.areEqual(this.LIZLLL, c8215032s.LIZLLL);
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((this.LIZ * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31;
        Map<String, Integer> map = this.LIZLLL;
        return iFloatToIntBits + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedTagScoreConfigBean(enable=");
        sb.append(this.LIZ);
        sb.append(", depRatio=");
        sb.append(this.LIZIZ);
        sb.append(", extRatio=");
        sb.append(this.LIZJ);
        sb.append(", map=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final float LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final float LIZJ() {
        return this.LIZJ;
    }

    public final Map<String, Integer> LIZLLL() {
        return this.LIZLLL;
    }

    public C8215032s() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("video_play", 0);
        this(0, 0.5f, 0.99f, linkedHashMap);
    }

    public C8215032s(int i, float f, float f2, Map<String, Integer> map) {
        this.LIZ = i;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = map;
    }
}
