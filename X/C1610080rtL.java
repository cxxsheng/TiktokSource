package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeFeature;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeScene;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeSceneLevel;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.config.TapLikeFeatureLevel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rtL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1610080rtL extends AbstractC1609920rt5<C1608700rr7, TapLikeFeatureLevel> {
    public final DegradeFeature LJFF;

    @Override // X.AbstractC1609920rt5
    public final DegradeFeature LIZLLL() {
        return this.LJFF;
    }

    @Override // X.AbstractC1609920rt5
    public final Enum LJ() {
        TapLikeFeatureLevel tapLikeFeatureLevel = TapLikeFeatureLevel.LEVEL_DEFAULT;
        if (this.LIZJ.LIZ() && this.LIZJ.LIZIZ(DegradeScene.ECOM) == DegradeSceneLevel.Ecom.HAPPEN && C1610280rtf.LIZ.getTapLikeDegradeLevel() == 2) {
            return TapLikeFeatureLevel.LEVEL_THREE;
        }
        if (this.LIZJ.LIZIZ(DegradeScene.ECOM) == DegradeSceneLevel.Ecom.HAPPEN && C1610280rtf.LIZ.getTapLikeDegradeLevel() == 2) {
            return TapLikeFeatureLevel.LEVEL_TWO;
        }
        if (this.LIZJ.LIZ()) {
            return TapLikeFeatureLevel.LEVEL_ONE;
        }
        if (this.LIZJ.LIZIZ(DegradeScene.GAME) != DegradeSceneLevel.Game.HAPPEN) {
            return tapLikeFeatureLevel;
        }
        return TapLikeFeatureLevel.LEVEL_SMART;
    }

    @Override // X.AbstractC1609920rt5
    public final InterfaceC1591640rPb LIZJ(Enum r9) {
        TapLikeFeatureLevel level = (TapLikeFeatureLevel) r9;
        Intrinsics.checkNotNullParameter(level, "level");
        int i = C1610120rtP.LIZ[level.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return new C1608700rr7(0L, false, false, false, false, 63);
                    }
                    C1610250rtc value = new SSettingKey<C1610250rtc>() { // from class: X.0rte
                        {
                            new C1610250rtc(0L, false, false, false, false, false);
                            new C1610250rtc(0L, false, false, false, false, false);
                        }
                    }.getValue();
                    long jLJFF = value.LJFF();
                    boolean zLIZJ = value.LIZJ();
                    boolean zLIZIZ = value.LIZIZ();
                    return new C1608700rr7(jLJFF, value.LIZ(), value.LJ(), value.LIZLLL(), zLIZJ, zLIZIZ);
                }
                return new C1608700rr7(500L, true, true, true, true, 8);
            }
            return new C1608700rr7(500L, true, false, true, true, 12);
        }
        return new C1608700rr7(0L, false, true, false, false, 59);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1610080rtL(TapLikeFeatureLevel curFeatureLevel, C1609900rt3 statusHolder) {
        super(curFeatureLevel, statusHolder);
        Intrinsics.checkNotNullParameter(curFeatureLevel, "curFeatureLevel");
        Intrinsics.checkNotNullParameter(statusHolder, "statusHolder");
        this.LJFF = DegradeFeature.TAP_LIKE;
    }
}
