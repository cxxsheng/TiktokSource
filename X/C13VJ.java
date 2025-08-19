package X;

import com.ss.android.ugc.aweme.video.PlayInfoCallback;
import com.ss.android.ugc.aweme.video.config.SimPlayerConfigCenter;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.PlayerConfig;

/* renamed from: X.13VJ, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13VJ extends PlayInfoCallback {
    @Override // com.ss.android.ugc.aweme.video.PlayInfoCallback, com.ss.android.ugc.aweme.player.sdk.api.IPlayInfoCallback
    public final void LIZIZ() {
        PlayerSettingCenter.isEnableOddOptpt2().booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.video.PlayInfoCallback, com.ss.android.ugc.aweme.player.sdk.api.IPlayInfoCallback
    public final void LJ() {
        PlayerSettingCenter.isEnableOddOptpt2().booleanValue();
    }

    public C13VJ(boolean z) {
        super(z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayInfoCallback
    public final C20066913Wu LIZ(PlayerConfig.Type type) {
        PlayerConfig playerConfig = SimPlayerConfigCenter.instance().playerConfig().getPlayerConfig(type, false, this.mIsUseSuperResolution);
        boolean z = playerConfig.LIZJ;
        if (playerConfig.LIZIZ == PlayerConfig.Type.TT_HARDWARE) {
            z = true;
        }
        return new C20066913Wu(playerConfig.getContext(), z, playerConfig.getOptions(), playerConfig.LJI, playerConfig);
    }

    @Override // com.ss.android.ugc.aweme.video.PlayInfoCallback, com.ss.android.ugc.aweme.player.sdk.api.IPlayInfoCallback
    public final void LIZJ(String str, long j, PlayerConfig.Type type, boolean z, int i) {
        if (!PlayerSettingCenter.isEnableOddOptpt2().booleanValue()) {
            super.LIZJ(str, j, type, z, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.video.PlayInfoCallback, com.ss.android.ugc.aweme.player.sdk.api.IPlayInfoCallback
    public final void LIZLLL(String str, long j, PlayerConfig.Type type, boolean z, int i) {
        if (!PlayerSettingCenter.isEnableOddOptpt2().booleanValue()) {
            super.LIZLLL(str, j, type, z, i);
        }
    }
}
