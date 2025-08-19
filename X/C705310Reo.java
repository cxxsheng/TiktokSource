package X;

import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.vesdk.VEDisplaySettings;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Reo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C705310Reo {
    public final HashMap<RecordRatioApiComponent.StrategyTag, C705320Rep> LIZ;
    public RecordRatioApiComponent.StrategyTag LIZIZ;
    public final int LIZJ;
    public final C705320Rep LIZLLL;

    public final VEDisplaySettings.VEDisplayFitMode LIZIZ() {
        C705320Rep c705320Rep = this.LIZ.get(this.LIZIZ);
        if (c705320Rep == null) {
            c705320Rep = this.LIZLLL;
        }
        return c705320Rep.LIZIZ;
    }

    public final int LIZJ() {
        C705320Rep c705320Rep = this.LIZ.get(this.LIZIZ);
        if (c705320Rep == null) {
            c705320Rep = this.LIZLLL;
        }
        return (int) (this.LIZJ / c705320Rep.LIZ);
    }

    public C705310Reo() {
        HashMap<RecordRatioApiComponent.StrategyTag, C705320Rep> map = new HashMap<>();
        this.LIZ = map;
        RecordRatioApiComponent.StrategyTag strategyTag = RecordRatioApiComponent.StrategyTag.OTHER;
        this.LIZIZ = strategyTag;
        this.LIZJ = OpenOptimizeTakePhotoMaxW.OPTION_W;
        VEDisplaySettings.VEDisplayFitMode vEDisplayFitMode = VEDisplaySettings.VEDisplayFitMode.SCALE_MODE_CENTER_CROP;
        this.LIZLLL = new C705320Rep(0.5625f, vEDisplayFitMode);
        int[] iArrLJIIJJI = C704590Rde.LJIIJJI();
        if (iArrLJIIJJI != null && iArrLJIIJJI.length >= 2) {
            this.LIZJ = iArrLJIIJJI[0];
            RecordRatioApiComponent.StrategyTag strategyTag2 = RecordRatioApiComponent.StrategyTag.PHOTO;
            VEDisplaySettings.VEDisplayFitMode vEDisplayFitMode2 = VEDisplaySettings.VEDisplayFitMode.SCALE_MODE_CENTER_INSIDE;
            map.put(strategyTag2, new C705320Rep(0.75f, vEDisplayFitMode2));
            map.put(strategyTag, new C705320Rep(0.5625f, vEDisplayFitMode));
            map.put(RecordRatioApiComponent.StrategyTag.ONE_TO_ONE, new C705320Rep(1.0f, vEDisplayFitMode2));
        }
    }

    public final void LIZ(RecordRatioApiComponent.StrategyTag strategyTag) {
        Intrinsics.checkNotNullParameter(strategyTag, "strategyTag");
        this.LIZIZ = strategyTag;
    }
}
