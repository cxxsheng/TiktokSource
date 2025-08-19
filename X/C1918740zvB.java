package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zvB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1918740zvB {

    @SerializedName("scene_data")
    public final C083F LIZ;

    @SerializedName("pass_through_params")
    public final Map<String, String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1918740zvB)) {
            return false;
        }
        C1918740zvB c1918740zvB = (C1918740zvB) obj;
        return Intrinsics.areEqual(this.LIZ, c1918740zvB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1918740zvB.LIZIZ);
    }

    public final int hashCode() {
        C083F c083f = this.LIZ;
        int iHashCode = (c083f == null ? 0 : c083f.hashCode()) * 31;
        Map<String, String> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatProcessInfo(saveData=");
        sb.append(this.LIZ);
        sb.append(", passThroughParams=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> LIZ() {
        return this.LIZIZ;
    }

    public final C083F LIZIZ() {
        return this.LIZ;
    }

    public C1918740zvB() {
        this(null, null);
    }

    public C1918740zvB(C083F c083f, Map<String, String> map) {
        this.LIZ = c083f;
        this.LIZIZ = map;
    }
}
