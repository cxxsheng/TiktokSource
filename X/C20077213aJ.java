package X;

import com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer;
import com.ss.android.ugc.aweme.player.sdk.impl.SimplifyAsyncPlayer;
import com.ss.android.ugc.aweme.player.sdk.impl.SimplifyPlayerImpl;
import com.ss.android.ugc.aweme.player.sdk.v3.PlaySessionConfig;
import com.ss.android.ugc.aweme.video.config.SimPlayerConfigCenter;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13aJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20077213aJ {
    public static final /* synthetic */ int LIZ = 0;

    public static ISimplifyPlayer LIZ(PlayerConfig.Type playerType) {
        Intrinsics.checkNotNullParameter(playerType, "playerType");
        if (PlayerSettingCenter.INSTANCE.getSIM_PLAYER_ARCH_VERSION() == 3) {
            PlaySessionConfig iSimPlayerPlaySessionConfig = SimPlayerConfigCenter.instance().playerConfig().getISimPlayerPlaySessionConfig(false);
            Intrinsics.checkNotNullExpressionValue(iSimPlayerPlaySessionConfig, "getISimPlayerPlaySessionConfig(...)");
            return new C20072713Za(playerType, iSimPlayerPlaySessionConfig, null);
        }
        return new SimplifyAsyncPlayer(new SimplifyPlayerImpl(playerType));
    }
}
