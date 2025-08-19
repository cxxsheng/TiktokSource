package X;

import com.bytedance.android.live.platformplayer.effect.IPlayerEffectHelper;
import com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.revenue.service.effect.LivePlayerEffectLogLevel;
import com.bytedance.android.livesdkapi.roomplayer.ComposerResult;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.PlayerEffectLogLevel;
import com.bytedance.android.livesdkapi.roomplayer.PlayerError;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectCallback;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectInitConfig;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectInitConfigBuilder;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectMessageListener;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectResourceFinder;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ZaG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C906330ZaG implements C0QHE {
    public final ILivePlayerClient LIZ;

    @Override // X.C0QHD
    public final boolean C() {
        return this.LIZ.isEffectUsed(1);
    }

    public final String LIZJ() {
        return this.LIZ.getCurrentResolution();
    }

    public final boolean LJ() {
        return this.LIZ.getHasFirstFrame();
    }

    public final JSONObject LJFF() {
        return this.LIZ.getStatsLog();
    }

    public final void LJI() {
        this.LIZ.releaseEffect();
    }

    @Override // X.C0QHF
    public final int getVoiceDB() {
        return this.LIZ.getVoiceDB();
    }

    @Override // X.C0QHD
    public final boolean isEffectInited() {
        return this.LIZ.isEffectInited();
    }

    public final C906350ZaI LIZIZ() {
        return new C906350ZaI(this.LIZ.context());
    }

    public final C906370ZaK LIZLLL() {
        return new C906370ZaK(this.LIZ.getEventHub());
    }

    public final void LJIIIIZZ(boolean z) {
        this.LIZ.setEnable(z, 1);
    }

    public final void LJIIIZ(String str) {
        this.LIZ.setRenderCacheStringValue("LiveGrids", str);
    }

    public C906330ZaG(ILivePlayerClient real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.LIZ = real;
    }

    public final void LJIIJJI(String resolution) {
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        this.LIZ.smoothSwitchResolution(resolution, 2, true);
    }

    public final void LJIIJ(final C906390ZaM config) {
        IPlayerEffectHelper iPlayerEffectHelperEffectHelper;
        PlayerEffectLogLevel playerEffectLogLevel;
        Intrinsics.checkNotNullParameter(config, "config");
        ILivePlatformPlayerService iLivePlatformPlayerService = (ILivePlatformPlayerService) ServiceManager.getService(ILivePlatformPlayerService.class);
        if (iLivePlatformPlayerService != null && (iPlayerEffectHelperEffectHelper = iLivePlatformPlayerService.effectHelper()) != null) {
            String str = config.LIZIZ;
            boolean z = config.LIZJ;
            String str2 = config.LIZLLL;
            String str3 = config.LJ;
            LivePlayerEffectLogLevel livePlayerEffectLogLevel = config.LJFF;
            Intrinsics.checkNotNullParameter(livePlayerEffectLogLevel, "<this>");
            int i = C906340ZaH.LIZ[livePlayerEffectLogLevel.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                playerEffectLogLevel = PlayerEffectLogLevel.LevelNone;
                            } else {
                                playerEffectLogLevel = PlayerEffectLogLevel.LevelError;
                            }
                        } else {
                            playerEffectLogLevel = PlayerEffectLogLevel.LevelWarn;
                        }
                    } else {
                        playerEffectLogLevel = PlayerEffectLogLevel.LevelInfo;
                    }
                } else {
                    playerEffectLogLevel = PlayerEffectLogLevel.LevelDebug;
                }
            } else {
                playerEffectLogLevel = PlayerEffectLogLevel.LevelVerbose;
            }
            VideoEffectInitConfigBuilder videoEffectInitConfigBuilderObtainBuilder$default = IPlayerEffectHelper.DefaultImpls.obtainBuilder$default(iPlayerEffectHelperEffectHelper, str, z, str2, str3, playerEffectLogLevel, new VideoEffectMessageListener() { // from class: X.0QHY
                @Override // com.bytedance.android.livesdkapi.roomplayer.VideoEffectMessageListener
                public final void onMessage(int i2, long j, long j2, String str4) {
                    C0P75 c0p75 = config.LIZ;
                    if (c0p75 != null) {
                        c0p75.LIZIZ(i2, j, j2, str4);
                    }
                }
            }, new VideoEffectCallback() { // from class: X.0ZaL
                @Override // com.bytedance.android.livesdkapi.roomplayer.VideoEffectCallback
                public final void onResult(PlayerError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    C0QHZ c0qhz = config.LJI;
                    if (c0qhz != null) {
                        c0qhz.LIZ(new C906480ZaV(error.getErrorCode(), error.getErrorMsg()));
                    }
                }
            }, null, 128, null);
            if (videoEffectInitConfigBuilderObtainBuilder$default != null) {
                videoEffectInitConfigBuilderObtainBuilder$default.videoEffectResourceFinder(new VideoEffectResourceFinder() { // from class: X.0ZaP
                    @Override // com.bytedance.android.livesdkapi.roomplayer.VideoEffectResourceFinder
                    public final long createNativeResourceFinder(long j) {
                        InterfaceC906460ZaT interfaceC906460ZaT = config.LJII;
                        if (interfaceC906460ZaT != null) {
                            return interfaceC906460ZaT.createNativeResourceFinder(j);
                        }
                        return -1L;
                    }

                    @Override // com.bytedance.android.livesdkapi.roomplayer.VideoEffectResourceFinder
                    public final void release(long j) {
                        InterfaceC906460ZaT interfaceC906460ZaT = config.LJII;
                        if (interfaceC906460ZaT != null) {
                            interfaceC906460ZaT.release(j);
                        }
                    }
                });
                VideoEffectInitConfig videoEffectInitConfigBuild = videoEffectInitConfigBuilderObtainBuilder$default.build();
                if (videoEffectInitConfigBuild != null) {
                    this.LIZ.setupWithConfig(videoEffectInitConfigBuild);
                }
            }
        }
    }

    public final void LJII(String[] strArr, final InterfaceC906470ZaU composerResult) {
        Intrinsics.checkNotNullParameter(composerResult, "composerResult");
        this.LIZ.removeComposerNodes(strArr, new ComposerResult() { // from class: X.0ZaR
            @Override // com.bytedance.android.livesdkapi.roomplayer.ComposerResult
            public final void onResult(int i) {
                composerResult.onResult(i);
            }
        });
    }

    public final void LIZ(String[] strArr, String[] strArr2, final InterfaceC906470ZaU composerResult) {
        Intrinsics.checkNotNullParameter(composerResult, "composerResult");
        this.LIZ.appendComposerNodes(strArr, strArr2, new ComposerResult() { // from class: X.0ZaQ
            @Override // com.bytedance.android.livesdkapi.roomplayer.ComposerResult
            public final void onResult(int i) {
                composerResult.onResult(i);
            }
        });
    }

    @Override // X.C0QHD
    public final void sendMessage(int i, int i2, int i3, String str) {
        this.LIZ.sendMessage(i, i2, i3, str);
    }
}
