package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yWR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1864960yWR {

    @SerializedName("fold_priority_arr")
    public final int[] LIZ;

    @SerializedName("anime_time")
    public final int LIZIZ;

    @SerializedName("flash_text")
    public final String LIZJ;

    @SerializedName("colorring_text")
    public final String LIZLLL;

    @SerializedName("online_text")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1864960yWR)) {
            return false;
        }
        C1864960yWR c1864960yWR = (C1864960yWR) obj;
        return Intrinsics.areEqual(this.LIZ, c1864960yWR.LIZ) && this.LIZIZ == c1864960yWR.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1864960yWR.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1864960yWR.LIZLLL) && Intrinsics.areEqual(this.LJ, c1864960yWR.LJ);
    }

    public final int hashCode() {
        int[] iArr = this.LIZ;
        int iHashCode = (((iArr == null ? 0 : Arrays.hashCode(iArr)) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSkylightFoldSettingConfig(foldPriorityArr=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(", animateTime=");
        sb.append(this.LIZIZ);
        sb.append(", flashText=");
        sb.append(this.LIZJ);
        sb.append(", colorRingText=");
        sb.append(this.LIZLLL);
        sb.append(", onlineText=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final int[] LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public C1864960yWR() {
        this(new int[]{0, 1, 2, 3}, CameraPositionSearchWaitTime.DEFAULT, "新的回忆", "{count} 个新{social_brand}", "{count} 人在线");
    }

    public C1864960yWR(int[] iArr, int i, String str, String str2, String str3) {
        this.LIZ = iArr;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
    }
}
