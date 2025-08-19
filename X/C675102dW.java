package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("player_setting_center_init_opt")
/* renamed from: X.02dW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C675102dW extends AbstractC392601Xt {
    public static final C675102dW LIZ = new C675102dW();

    @Group("开启优化-Lazy")
    public static final int LIZIZ = 1;

    @Group("开启优化-GetValue")
    public static final int LIZJ = 2;

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final String kevaKey() {
        return "player_setting_center_init_opt";
    }

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final Integer abValue() {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "player_setting_center_init_opt", 31744, 0));
    }

    public final void LIZ() {
        int iIntValue = getValue().intValue();
        int i = LIZJ;
        if ((iIntValue & i) == i) {
            C13R0.LIZ = true;
        }
        int iIntValue2 = getValue().intValue();
        int i2 = LIZIZ;
        if ((iIntValue2 & i2) == i2) {
            C13R0.LIZIZ = true;
        }
    }
}
