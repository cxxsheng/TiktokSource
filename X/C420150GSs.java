package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.gamora.recorder.aicreation.AICategory;
import com.ss.android.ugc.gamora.recorder.aicreation.AICreationScene;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GSs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C420150GSs {
    public final int LIZ;
    public final Pair<AICreationScene.TabDataStatus, List<AICategory>> LIZIZ;
    public final Integer LIZJ;
    public final Boolean LIZLLL;
    public final AiProfileModelResponse LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C420150GSs)) {
            return false;
        }
        C420150GSs c420150GSs = (C420150GSs) obj;
        return this.LIZ == c420150GSs.LIZ && Intrinsics.areEqual(this.LIZIZ, c420150GSs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c420150GSs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c420150GSs.LIZLLL) && Intrinsics.areEqual(this.LJ, c420150GSs.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        Integer num = this.LIZJ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        AiProfileModelResponse aiProfileModelResponse = this.LJ;
        return iHashCode3 + (aiProfileModelResponse != null ? aiProfileModelResponse.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AICreationStates(topMargin=");
        sb.append(this.LIZ);
        sb.append(", tabs=");
        sb.append(this.LIZIZ);
        sb.append(", screenWidth=");
        sb.append(this.LIZJ);
        sb.append(", hidePortraitEvent=");
        sb.append(this.LIZLLL);
        sb.append(", showLoraPortraitEvent=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C420150GSs(int i, Pair<? extends AICreationScene.TabDataStatus, ? extends List<? extends AICategory>> tabs, Integer num, Boolean bool, AiProfileModelResponse aiProfileModelResponse) {
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        this.LIZ = i;
        this.LIZIZ = tabs;
        this.LIZJ = num;
        this.LIZLLL = bool;
        this.LJ = aiProfileModelResponse;
    }

    public static C420150GSs LIZ(C420150GSs c420150GSs, Pair pair, Integer num, Boolean bool, AiProfileModelResponse aiProfileModelResponse, int i) {
        int i2;
        AiProfileModelResponse aiProfileModelResponse2 = aiProfileModelResponse;
        Boolean bool2 = bool;
        Integer num2 = num;
        Pair tabs = pair;
        if ((i & 1) != 0) {
            i2 = c420150GSs.LIZ;
        } else {
            i2 = 0;
        }
        if ((i & 2) != 0) {
            tabs = c420150GSs.LIZIZ;
        }
        if ((i & 4) != 0) {
            num2 = c420150GSs.LIZJ;
        }
        if ((i & 8) != 0) {
            bool2 = c420150GSs.LIZLLL;
        }
        if ((i & 16) != 0) {
            aiProfileModelResponse2 = c420150GSs.LJ;
        }
        c420150GSs.getClass();
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        return new C420150GSs(i2, tabs, num2, bool2, aiProfileModelResponse2);
    }
}
