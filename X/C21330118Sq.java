package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Sq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21330118Sq {

    @SerializedName("monitor_type")
    public final int LIZ;

    @SerializedName("log_max_size")
    public final int LIZIZ;

    @SerializedName("scene_blacklist")
    public final List<String> LIZJ;

    @SerializedName("left_slide_threshold")
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21330118Sq)) {
            return false;
        }
        C21330118Sq c21330118Sq = (C21330118Sq) obj;
        return this.LIZ == c21330118Sq.LIZ && this.LIZIZ == c21330118Sq.LIZIZ && Intrinsics.areEqual(this.LIZJ, c21330118Sq.LIZJ) && this.LIZLLL == c21330118Sq.LIZLLL;
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        List<String> list = this.LIZJ;
        return ((i + (list == null ? 0 : list.hashCode())) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomeScrollMonitorConfig(monitorType=");
        sb.append(this.LIZ);
        sb.append(", logMaxSize=");
        sb.append(this.LIZIZ);
        sb.append(", sceneBlackList=");
        sb.append(this.LIZJ);
        sb.append(", leftSlideThreshold=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final List<String> LIZLLL() {
        return this.LIZJ;
    }

    public C21330118Sq() {
        this(1, 300, null, 3);
    }

    public C21330118Sq(int i, int i2, List<String> list, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = list;
        this.LIZLLL = i3;
    }
}
