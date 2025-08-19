package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VDA, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VDA {

    @SerializedName("enable_full_scene")
    public final boolean LIZ;

    @SerializedName("enable_scene_list")
    public final List<String> LIZIZ;

    @SerializedName("text_data")
    public final C0VD9 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VDA)) {
            return false;
        }
        C0VDA c0vda = (C0VDA) obj;
        return this.LIZ == c0vda.LIZ && Intrinsics.areEqual(this.LIZIZ, c0vda.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0vda.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        C0VD9 c0vd9 = this.LIZJ;
        return iHashCode + (c0vd9 != null ? c0vd9.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataConfigBean(enableFullScene=");
        sb.append(this.LIZ);
        sb.append(", enableSceneList=");
        sb.append(this.LIZIZ);
        sb.append(", textData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final C0VD9 LIZJ() {
        return this.LIZJ;
    }

    public C0VDA() {
        this(false, null, null);
    }

    public C0VDA(boolean z, List<String> list, C0VD9 c0vd9) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = c0vd9;
    }
}
