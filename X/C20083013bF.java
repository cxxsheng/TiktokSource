package X;

import com.ss.android.ugc.aweme.player.sdk.v3.PlaySessionConfig;
import com.ss.android.ugc.aweme.video.config.SimPlayerConfigCenter;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.video.simplayer.PlayerCreateConfig;
import com.ss.android.ugc.aweme.video.simplayer.SimPlayerBuilder;
import com.ss.android.ugc.aweme.video.simplayer.tt.TTAsyncSimPlayer;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.exp.model.SimBUConfig;
import com.ss.android.ugc.playerkit.model.PlayerConfig;

/* renamed from: X.13bF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20083013bF extends SimPlayerBuilder {
    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayerBuilder
    public final ISimPlayer build() {
        C20089413cH c20089413cH = this.LIZ;
        if (c20089413cH == null) {
            PlaySessionConfig iSimPlayerPlaySessionConfig = SimPlayerConfigCenter.instance().playerConfig().getISimPlayerPlaySessionConfig(this.singleThreadMode);
            PlayerCreateConfig.Builder builder = new PlayerCreateConfig.Builder();
            builder.isUseSuperResolution(true);
            PlayerCreateConfig playerCreateConfigBuild = builder.build();
            if (PlayerSettingCenter.INSTANCE.getSIM_PLAYER_ASYNC_MODE()) {
                return new TTAsyncSimPlayer(iSimPlayerPlaySessionConfig, this.isKeepState, playerCreateConfigBuild);
            }
            return new C13ZL(new C20072713Za(PlayerConfig.Type.TT, iSimPlayerPlaySessionConfig, null), this.isKeepState, playerCreateConfigBuild);
        }
        SimBUConfig simBUConfig = c20089413cH.LIZ;
        PlaySessionConfig iSimPlayerPlaySessionConfig2 = SimPlayerConfigCenter.instance().playerConfig().getISimPlayerPlaySessionConfig(false);
        iSimPlayerPlaySessionConfig2.LJIILIIL = simBUConfig.getPsmv3();
        iSimPlayerPlaySessionConfig2.LJIILJJIL = simBUConfig.getRecyclerType();
        iSimPlayerPlaySessionConfig2.LJIILL = simBUConfig.getThreadPoolInitStrategy();
        PlayerCreateConfig.Builder builder2 = new PlayerCreateConfig.Builder();
        builder2.isUseSuperResolution(true);
        PlayerCreateConfig playerCreateConfigBuild2 = builder2.build();
        if (simBUConfig.getAsyncMode()) {
            return new TTAsyncSimPlayer(iSimPlayerPlaySessionConfig2, this.isKeepState, playerCreateConfigBuild2);
        }
        return new C13ZL(new C20072713Za(PlayerConfig.Type.TT, iSimPlayerPlaySessionConfig2, null), this.isKeepState, playerCreateConfigBuild2);
    }
}
