package X;

import com.ss.android.ugc.aweme.o.oplayer.client.player.provider.DPlayBaseProvider;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.DashPlayInfo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0txQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1689490txQ extends DPlayBaseProvider implements InterfaceC1689670txi {
    @Override // X.InterfaceC1689670txi
    public final ManualResolution LJI() {
        return LJJJLZIJ().getVideoInfoProvider().LJI();
    }

    @Override // X.InterfaceC1689670txi
    public final float LJIJI() {
        return LJJJLZIJ().getVideoInfoProvider().LJIJI();
    }

    @Override // X.InterfaceC1689670txi
    public final SimVideoUrlModel LJJII() {
        return ((C1312000k8Z) LJJJLZIJ().getLegacy()).LIZ.LIZLLL;
    }

    @Override // X.InterfaceC1689670txi
    public final int LJJIIZI() {
        return LJJJLZIJ().getVideoInfoProvider().LJJIIZI();
    }

    public final int LJJLIIIJILLIZJL() {
        return LJJJLZIJ().getVideoInfoProvider().getWatchedDuration();
    }

    @Override // X.InterfaceC1689670txi
    public final DashPlayInfo LJLJJLL() {
        return ((C1312000k8Z) LJJJLZIJ().getLegacy()).LIZ.LJFF;
    }

    @Override // X.InterfaceC1689670txi
    public final long getCurrentPosition() {
        return LJJJLZIJ().getVideoInfoProvider().getCurrentPosition();
    }

    @Override // X.InterfaceC1689670txi
    public final IResolution getCurrentResolution() {
        return LJJJLZIJ().getVideoInfoProvider().getCurrentResolution();
    }

    @Override // X.InterfaceC1689670txi
    public final String getPlayerVersion() {
        return LJJJLZIJ().getVideoInfoProvider().getPlayerVersion();
    }

    @Override // X.InterfaceC1689670txi
    public final float getSpeed() {
        return LJJJLZIJ().getVideoInfoProvider().getSpeed();
    }

    @Override // X.InterfaceC1689670txi
    public final ISimPlayer.IVideoInfoProvider getVideoInfoProvider() {
        ISimPlayer.IVideoInfoProvider videoInfoProvider = LJJJLZIJ().getVideoInfoProvider();
        Intrinsics.checkNotNullExpressionValue(videoInfoProvider, "getVideoInfoProvider(...)");
        return videoInfoProvider;
    }

    @Override // X.InterfaceC1689670txi
    public final boolean isMute() {
        return LJJJLZIJ().getVideoInfoProvider().isMute();
    }

    @Override // X.InterfaceC1689670txi
    public final int LJIILJJIL() {
        return ((C1312000k8Z) LJJJLZIJ().getLegacy()).LIZ.mPlayer.LJIILJJIL();
    }

    @Override // X.InterfaceC1689670txi
    public final boolean LJJLIIIIJ() {
        return Intrinsics.areEqual(LJJJLZIJ().getOnUIPlayListener(), LJJJLL().getOnUIPlayListener());
    }

    @Override // X.InterfaceC1689670txi
    public final boolean LJJLL() {
        Boolean bool = (Boolean) LJJJLZIJ().execCommand(new C13QC());
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    @Override // X.InterfaceC1689670txi
    public final String LJZI() {
        SimVideoUrlModel simVideoUrlModelLJJIII;
        ISimPlayer.IVideoInfoProvider videoInfoProvider = LJJJLZIJ().getVideoInfoProvider();
        if (videoInfoProvider != null && (simVideoUrlModelLJJIII = videoInfoProvider.LJJIII()) != null) {
            return simVideoUrlModelLJJIII.getSourceId();
        }
        return null;
    }

    @Override // X.InterfaceC1689670txi
    public final long LLIILZL() {
        return (long) ((C1312000k8Z) LJJJLZIJ().getLegacy()).LIZ.mPlayer.LJJI(4);
    }

    @Override // X.InterfaceC1689670txi
    public final String getTraceId() {
        IPlayer.VideoInfo videoInfo = LJJJLZIJ().getVideoInfoProvider().getVideoInfo();
        if (videoInfo != null) {
            return videoInfo.LJIIIZ;
        }
        return null;
    }

    @Override // X.InterfaceC1689670txi
    public final boolean isLoop() {
        Boolean bool = (Boolean) LJJJLZIJ().execCommand(C13QB.e);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1689490txQ(DClientConfig clientConfig) {
        super(clientConfig);
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
    }

    @Override // X.InterfaceC1689670txi
    public final boolean LLIZLLLIL(String str) {
        if (str == null) {
            return false;
        }
        return Intrinsics.areEqual(str, LJZI());
    }

    @Override // X.InterfaceC1689670txi
    public final boolean LJJIIJ(String str, String str2) {
        return ((C1312000k8Z) LJJJLZIJ().getLegacy()).LIZ.mPlayer.LJJIIJ(str, str2);
    }
}
