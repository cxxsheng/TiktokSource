package X;

import com.bytedance.android.livesdk.link.model.IBreakthroughInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16uJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20965616uJ {

    @SerializedName("score_list")
    public final List<InterfaceC20899116ja> LIZ;

    @SerializedName("pve_data")
    public final IBreakthroughInfo LIZIZ;

    @SerializedName("source")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20965616uJ)) {
            return false;
        }
        C20965616uJ c20965616uJ = (C20965616uJ) obj;
        return Intrinsics.areEqual(this.LIZ, c20965616uJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20965616uJ.LIZIZ) && this.LIZJ == c20965616uJ.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        IBreakthroughInfo iBreakthroughInfo = this.LIZIZ;
        return ((iHashCode + (iBreakthroughInfo == null ? 0 : iBreakthroughInfo.hashCode())) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BattleScoreData(scoreList=");
        sb.append(this.LIZ);
        sb.append(", breakthroughInfo=");
        sb.append(this.LIZIZ);
        sb.append(", source=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final IBreakthroughInfo LIZ() {
        return this.LIZIZ;
    }

    public final List<InterfaceC20899116ja> LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C20965616uJ(List<? extends InterfaceC20899116ja> scoreList, IBreakthroughInfo iBreakthroughInfo, int i) {
        Intrinsics.checkNotNullParameter(scoreList, "scoreList");
        this.LIZ = scoreList;
        this.LIZIZ = iBreakthroughInfo;
        this.LIZJ = i;
    }
}
