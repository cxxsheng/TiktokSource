package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b9s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966850b9s {

    @SerializedName("ban_subpage_size_9")
    public final Integer LIZ;

    @SerializedName("ban_subpage_size_7")
    public final Integer LIZIZ;

    @SerializedName("ban_first_pull_scene_array")
    public final Integer[] LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C966850b9s)) {
            return false;
        }
        C966850b9s c966850b9s = (C966850b9s) obj;
        return Intrinsics.areEqual(this.LIZ, c966850b9s.LIZ) && Intrinsics.areEqual(this.LIZIZ, c966850b9s.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c966850b9s.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer[] numArr = this.LIZJ;
        return iHashCode2 + (numArr != null ? Arrays.hashCode(numArr) : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(banSubpageSize9=");
        sb.append(this.LIZ);
        sb.append(", banSubpageSize7=");
        sb.append(this.LIZIZ);
        sb.append(", banFirstPullSceneArray=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer[] LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public C966850b9s() {
        this(0, 0, null);
    }

    public C966850b9s(Integer num, Integer num2, Integer[] numArr) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = numArr;
    }
}
