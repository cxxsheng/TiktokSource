package X;

import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeFeature;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeScene;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeSceneLevel;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.config.EnterRoomDurationFeatureLevel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rsx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1609840rsx extends AbstractC1609920rt5<C1604400rkB, EnterRoomDurationFeatureLevel> {
    public final long LJFF;
    public final DegradeFeature LJI;

    @Override // X.AbstractC1609920rt5
    public final DegradeFeature LIZLLL() {
        return this.LJI;
    }

    @Override // X.AbstractC1609920rt5
    public final Enum LJ() {
        EnterRoomDurationFeatureLevel enterRoomDurationFeatureLevel = EnterRoomDurationFeatureLevel.OutEnterRoomDuration;
        C1609900rt3 c1609900rt3 = this.LIZJ;
        DegradeScene degradeScene = DegradeScene.ENTER_ROOM_DURATION;
        DegradeSceneLevel degradeSceneLevelLIZIZ = c1609900rt3.LIZIZ(degradeScene);
        DegradeSceneLevel.EnterRoomDuration enterRoomDuration = DegradeSceneLevel.EnterRoomDuration.InEnterRoomDuration;
        if (degradeSceneLevelLIZIZ == enterRoomDuration) {
            enterRoomDurationFeatureLevel = EnterRoomDurationFeatureLevel.InEnterRoomDuration;
        }
        if (this.LIZJ.LIZIZ(DegradeScene.GAME) == DegradeSceneLevel.Game.HAPPEN && this.LIZJ.LIZIZ(degradeScene) == enterRoomDuration) {
            return EnterRoomDurationFeatureLevel.LEVEL_SMART;
        }
        return enterRoomDurationFeatureLevel;
    }

    @Override // X.AbstractC1609920rt5
    public final InterfaceC1591640rPb LIZJ(Enum r8) {
        EnterRoomDurationFeatureLevel level = (EnterRoomDurationFeatureLevel) r8;
        Intrinsics.checkNotNullParameter(level, "level");
        int i = C1609870rt0.LIZ[level.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return new C1604400rkB(0);
            }
            C1604300rk1 value = C1604240rjv.LIZ.getValue();
            if (value.LIZIZ() && value.LIZJ() > 0) {
                return new C1604400rkB(value.LIZJ());
            }
            return new C1604400rkB(0);
        }
        return new C1604400rkB(this.LJFF);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1609840rsx(EnterRoomDurationFeatureLevel curFeatureLevel, C1609900rt3 statusHolder) {
        super(curFeatureLevel, statusHolder);
        Intrinsics.checkNotNullParameter(curFeatureLevel, "curFeatureLevel");
        Intrinsics.checkNotNullParameter(statusHolder, "statusHolder");
        this.LJFF = C1604670rkc.LIZ().LIZJ();
        this.LJI = DegradeFeature.ENTER_ROOM_DURATION;
    }
}
