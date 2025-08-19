package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.gamora.recorder.inspire.InspireScene;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GT8, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GT8 {
    public final int LIZ;
    public final Pair<InspireScene.TabDataStatus, List<InspireCategory>> LIZIZ;
    public final Integer LIZJ;
    public final boolean LIZLLL;
    public final Pair<AiPortraitTaskStatusEnum, AiProfileModelResponse> LJ;
    public final AiPortraitModelListResponse LJFF;
    public final C2024007pb LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GT8)) {
            return false;
        }
        C0GT8 c0gt8 = (C0GT8) obj;
        return this.LIZ == c0gt8.LIZ && Intrinsics.areEqual(this.LIZIZ, c0gt8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0gt8.LIZJ) && this.LIZLLL == c0gt8.LIZLLL && Intrinsics.areEqual(this.LJ, c0gt8.LJ) && Intrinsics.areEqual(this.LJFF, c0gt8.LJFF) && Intrinsics.areEqual(this.LJI, c0gt8.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        Integer num = this.LIZJ;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Pair<AiPortraitTaskStatusEnum, AiProfileModelResponse> pair = this.LJ;
        int iHashCode3 = (iHashCode2 + (pair == null ? 0 : pair.hashCode())) * 31;
        AiPortraitModelListResponse aiPortraitModelListResponse = this.LJFF;
        return ((iHashCode3 + (aiPortraitModelListResponse != null ? aiPortraitModelListResponse.hashCode() : 0)) * 31) + this.LJI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InspireSceneStates(topMargin=");
        sb.append(this.LIZ);
        sb.append(", tabs=");
        sb.append(this.LIZIZ);
        sb.append(", screenWidth=");
        sb.append(this.LIZJ);
        sb.append(", enterLoraPortrait=");
        sb.append(this.LIZLLL);
        sb.append(", aiLoraPortraitModel=");
        sb.append(this.LJ);
        sb.append(", multiPortraitModelList=");
        sb.append(this.LJFF);
        sb.append(", ugcFusionBannerTipInfo=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0GT8(int i, Pair<? extends InspireScene.TabDataStatus, ? extends List<InspireCategory>> tabs, Integer num, boolean z, Pair<? extends AiPortraitTaskStatusEnum, AiProfileModelResponse> pair, AiPortraitModelListResponse aiPortraitModelListResponse, C2024007pb ugcFusionBannerTipInfo) {
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        Intrinsics.checkNotNullParameter(ugcFusionBannerTipInfo, "ugcFusionBannerTipInfo");
        this.LIZ = i;
        this.LIZIZ = tabs;
        this.LIZJ = num;
        this.LIZLLL = z;
        this.LJ = pair;
        this.LJFF = aiPortraitModelListResponse;
        this.LJI = ugcFusionBannerTipInfo;
    }

    public static C0GT8 LIZ(C0GT8 c0gt8, Pair pair, Integer num, boolean z, Pair pair2, AiPortraitModelListResponse aiPortraitModelListResponse, C2024007pb c2024007pb, int i) {
        int i2;
        C2024007pb ugcFusionBannerTipInfo = c2024007pb;
        AiPortraitModelListResponse aiPortraitModelListResponse2 = aiPortraitModelListResponse;
        Pair pair3 = pair2;
        boolean z2 = z;
        Integer num2 = num;
        Pair tabs = pair;
        if ((i & 1) != 0) {
            i2 = c0gt8.LIZ;
        } else {
            i2 = 0;
        }
        if ((i & 2) != 0) {
            tabs = c0gt8.LIZIZ;
        }
        if ((i & 4) != 0) {
            num2 = c0gt8.LIZJ;
        }
        if ((i & 8) != 0) {
            z2 = c0gt8.LIZLLL;
        }
        if ((i & 16) != 0) {
            pair3 = c0gt8.LJ;
        }
        if ((i & 32) != 0) {
            aiPortraitModelListResponse2 = c0gt8.LJFF;
        }
        if ((i & 64) != 0) {
            ugcFusionBannerTipInfo = c0gt8.LJI;
        }
        c0gt8.getClass();
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        Intrinsics.checkNotNullParameter(ugcFusionBannerTipInfo, "ugcFusionBannerTipInfo");
        return new C0GT8(i2, tabs, num2, z2, pair3, aiPortraitModelListResponse2, ugcFusionBannerTipInfo);
    }
}
