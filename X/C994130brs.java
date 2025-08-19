package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0brs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994130brs {

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LIZ;

    @SerializedName("lynx_url")
    public final String LIZIZ;

    @SerializedName("negative_feedback_options")
    public final List<C01X6> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C994130brs)) {
            return false;
        }
        C994130brs c994130brs = (C994130brs) obj;
        return Intrinsics.areEqual(this.LIZ, c994130brs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c994130brs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c994130brs.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<C01X6> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NegativeFeedbackSetting(scene=");
        sb.append(this.LIZ);
        sb.append(", lynxUrl=");
        sb.append(this.LIZIZ);
        sb.append(", options=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final List<C01X6> LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C994130brs() {
        this(null, null, null);
    }

    public C994130brs(String str, String str2, List<C01X6> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
    }
}
