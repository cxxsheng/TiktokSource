package Y;

import X.C010D;
import X.C1396410mKi;
import X.C1G59;
import X.C21444718pO;
import X.C21445318pU;
import X.C349801Hh;
import X.C530450KkS;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadSettingConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadVideoConfig;
import com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.ClientUploadRouterModel;
import com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe;
import com.ss.bduploader.BDNetworkRouter;
import com.ss.bduploader.BDNetworkRouterListener;
import com.ss.bduploader.BDNetworkSpeedTest;
import com.ss.bduploader.BDNetworkSpeedTestListener;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class AOSubscribeS378S0200000_44 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<C21444718pO> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS378S0200000_44 aOSubscribeS378S0200000_44, final ObservableEmitter it) {
        int mode;
        Intrinsics.checkNotNullParameter(it, "it");
        BDNetworkRouter bDNetworkRouter = ((UploadSpeedProbe.StateMachine) aOSubscribeS378S0200000_44.l0).LIZLLL;
        if (bDNetworkRouter != null) {
            UploadSpeedProbe.LJ("restart speedProbe, may close anr");
            bDNetworkRouter.close();
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        UploadSpeedProbe.StateMachine stateMachine = (UploadSpeedProbe.StateMachine) aOSubscribeS378S0200000_44.l0;
        UploadAuthKeyConfig config = (UploadAuthKeyConfig) aOSubscribeS378S0200000_44.l1;
        Intrinsics.checkNotNullParameter(config, "config");
        ClientUploadRouterModel clientUploadRouterModelLIZ = C349801Hh.LIZ();
        if (clientUploadRouterModelLIZ != null) {
            mode = clientUploadRouterModelLIZ.getMode();
        } else {
            mode = 0;
        }
        int i = C1396410mKi.LIZ;
        BDNetworkRouter bDNetworkRouter2 = new BDNetworkRouter(mode);
        UploadVideoConfig uploadVideoConfig = config.a;
        bDNetworkRouter2.setTopAccessKey(uploadVideoConfig.c.getAccessKeyId());
        bDNetworkRouter2.setTopSecretKey(uploadVideoConfig.c.getSecretAccessKey());
        bDNetworkRouter2.setTopSessionToken(uploadVideoConfig.c.getSessionToken());
        bDNetworkRouter2.setSpaceName(uploadVideoConfig.c.getSpaceName());
        bDNetworkRouter2.setUploadDomain(uploadVideoConfig.d);
        bDNetworkRouter2.setFileRetryCount(uploadVideoConfig.k);
        bDNetworkRouter2.setMaxFailTime(uploadVideoConfig.l);
        bDNetworkRouter2.setRWTimeout(uploadVideoConfig.h);
        bDNetworkRouter2.setTcpOpenTimeOutMilliSec(uploadVideoConfig.q);
        bDNetworkRouter2.setEnableExternDNS(uploadVideoConfig.f12364m);
        C1396410mKi.LIZ(config);
        Intrinsics.checkNotNull(uploadVideoConfig);
        C21445318pU c21445318pU = new C21445318pU();
        c21445318pU.LIZIZ();
        c21445318pU.LIZ(uploadVideoConfig);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c21445318pU.LIZLLL());
        sb.append(C010D.LIZ());
        bDNetworkRouter2.setServerParameter(StringBuilderCache.release(sb));
        bDNetworkRouter2.setEnableHttps(uploadVideoConfig.g);
        UploadSettingConfig uploadSettingConfig = config.b;
        Intrinsics.checkNotNullExpressionValue(uploadSettingConfig, "uploadSettingConfig");
        int i2 = uploadSettingConfig.q;
        int i3 = uploadSettingConfig.r;
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("mainNetworkType=");
        sb2.append(i2);
        sb2.append(", backupNetworkType=");
        sb2.append(i3);
        C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb2));
        bDNetworkRouter2.setNetworkType(403, i2);
        bDNetworkRouter2.setNetworkType(404, i3);
        if (uploadVideoConfig.s == 1) {
            bDNetworkRouter2.setDataTransportProtocol(2);
        } else {
            bDNetworkRouter2.setDataTransportProtocol(0);
        }
        stateMachine.LIZLLL = bDNetworkRouter2;
        BDNetworkRouter bDNetworkRouter3 = ((UploadSpeedProbe.StateMachine) aOSubscribeS378S0200000_44.l0).LIZLLL;
        if (bDNetworkRouter3 != null) {
            final UploadAuthKeyConfig uploadAuthKeyConfig = (UploadAuthKeyConfig) aOSubscribeS378S0200000_44.l1;
            bDNetworkRouter3.setListener(new BDNetworkRouterListener() { // from class: X.18pM
                @Override // com.ss.bduploader.BDNetworkRouterListener
                public final int networkRouteCheckNetState(int i4, int i5) {
                    UploadVideoConfig uploadVideoConfig2 = uploadAuthKeyConfig.a;
                    if (uploadVideoConfig2 != null) {
                        return C532740Ko9.LIZ(uploadVideoConfig2, "UploadSpeedProbe");
                    }
                    throw new IllegalArgumentException("upload video config is null");
                }

                @Override // com.ss.bduploader.BDNetworkRouterListener
                public final void onRouteContext(int i4, int i5, String info) {
                    boolean z;
                    Intrinsics.checkNotNullParameter(info, "info");
                    boolean z2 = false;
                    if (i4 != 0 && i4 != 1) {
                        if (i4 != 2 && i4 != 3) {
                            z = false;
                            if (i4 == 5 || i4 == 4) {
                                z2 = true;
                            }
                        } else {
                            z = true;
                        }
                        if (0 == 0) {
                            if (z2) {
                                it.onNext(new C21444718pO(i5, jCurrentTimeMillis, info, System.currentTimeMillis(), false));
                                return;
                            } else if (z) {
                                it.tryOnError(new UploadSpeedProbe.UploadSpeedProbeFailException());
                                return;
                            } else {
                                UploadSpeedProbe.LJ("error vidContextType onSpeedVidContext");
                                return;
                            }
                        }
                    }
                    it.onNext(new C21444718pO(i5, jCurrentTimeMillis, info, System.currentTimeMillis(), true));
                    it.onComplete();
                }
            });
        }
        ClientUploadRouterModel clientUploadRouterModelLIZ2 = C349801Hh.LIZ();
        if (clientUploadRouterModelLIZ2 != null) {
            UploadSpeedProbe.StateMachine stateMachine2 = (UploadSpeedProbe.StateMachine) aOSubscribeS378S0200000_44.l0;
            UploadSpeedProbe.StateMachine stateMachine3 = UploadSpeedProbe.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("setNetworkRoutMode mode:");
            sb3.append(clientUploadRouterModelLIZ2.getMode());
            sb3.append(" weight:");
            sb3.append(clientUploadRouterModelLIZ2.getWeight());
            UploadSpeedProbe.LIZLLL(StringBuilderCache.release(sb3), true);
            BDNetworkRouter bDNetworkRouter4 = stateMachine2.LIZLLL;
            if (bDNetworkRouter4 != null) {
                bDNetworkRouter4.setRouteWeight(clientUploadRouterModelLIZ2.getWeight());
            }
        }
        BDNetworkRouter bDNetworkRouter5 = ((UploadSpeedProbe.StateMachine) aOSubscribeS378S0200000_44.l0).LIZLLL;
        if (bDNetworkRouter5 != null) {
            bDNetworkRouter5.start();
        }
    }

    public static final void subscribe$1(AOSubscribeS378S0200000_44 aOSubscribeS378S0200000_44, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BDNetworkSpeedTest bDNetworkSpeedTest = ((UploadSpeedProbe.StateMachine) aOSubscribeS378S0200000_44.l0).LIZJ;
        if (bDNetworkSpeedTest != null) {
            UploadSpeedProbe.LJ("restart speedProbe, may close anr");
            bDNetworkSpeedTest.close();
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        UploadSpeedProbe.StateMachine stateMachine = (UploadSpeedProbe.StateMachine) aOSubscribeS378S0200000_44.l0;
        UploadAuthKeyConfig config = (UploadAuthKeyConfig) aOSubscribeS378S0200000_44.l1;
        Intrinsics.checkNotNullParameter(config, "config");
        int i = C1396410mKi.LIZ;
        BDNetworkSpeedTest bDNetworkSpeedTest2 = new BDNetworkSpeedTest();
        int intValue = SettingsManager.getInstance().getIntValue("enable_smart_upload_probe_speed", 0);
        String stringValue = SettingsManager.getInstance().getStringValue("smart_upload_probe_speed_model_url", "https://lf6-cdn-tos.douyinstatic.com/obj/ies-model/smart_upload_probe_speed_model_v1.zip");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        bDNetworkSpeedTest2.setIntelligentSpeedTestInfo(intValue, stringValue);
        UploadVideoConfig uploadVideoConfig = config.a;
        bDNetworkSpeedTest2.setTopAccessKey(uploadVideoConfig.c.getAccessKeyId());
        bDNetworkSpeedTest2.setTopSecretKey(uploadVideoConfig.c.getSecretAccessKey());
        bDNetworkSpeedTest2.setTopSessionToken(uploadVideoConfig.c.getSessionToken());
        bDNetworkSpeedTest2.setSpaceName(uploadVideoConfig.c.getSpaceName());
        bDNetworkSpeedTest2.setUploadDomain(uploadVideoConfig.d);
        bDNetworkSpeedTest2.setFileRetryCount(uploadVideoConfig.k);
        bDNetworkSpeedTest2.setMaxFailTime(uploadVideoConfig.l);
        bDNetworkSpeedTest2.setRWTimeout(uploadVideoConfig.h);
        bDNetworkSpeedTest2.setTcpOpenTimeOutMilliSec(uploadVideoConfig.q);
        bDNetworkSpeedTest2.setEnableExternDNS(uploadVideoConfig.f12364m);
        C1396410mKi.LIZ(config);
        Intrinsics.checkNotNull(uploadVideoConfig);
        C21445318pU c21445318pU = new C21445318pU();
        c21445318pU.LIZIZ();
        c21445318pU.LIZ(uploadVideoConfig);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c21445318pU.LIZLLL());
        sb.append(C010D.LIZ());
        bDNetworkSpeedTest2.setServerParameter(StringBuilderCache.release(sb));
        bDNetworkSpeedTest2.setEnableHttps(uploadVideoConfig.g);
        UploadSettingConfig uploadSettingConfig = config.b;
        Intrinsics.checkNotNullExpressionValue(uploadSettingConfig, "uploadSettingConfig");
        int i2 = uploadSettingConfig.q;
        int i3 = uploadSettingConfig.r;
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("mainNetworkType=");
        sb2.append(i2);
        sb2.append(", backupNetworkType=");
        sb2.append(i3);
        C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb2));
        bDNetworkSpeedTest2.setNetworkType(403, i2);
        bDNetworkSpeedTest2.setNetworkType(404, i3);
        if (uploadVideoConfig.s == 1) {
            bDNetworkSpeedTest2.setDataTransportProtocol(2);
        } else {
            bDNetworkSpeedTest2.setDataTransportProtocol(0);
        }
        stateMachine.LIZJ = bDNetworkSpeedTest2;
        BDNetworkSpeedTest bDNetworkSpeedTest3 = ((UploadSpeedProbe.StateMachine) aOSubscribeS378S0200000_44.l0).LIZJ;
        if (bDNetworkSpeedTest3 != null) {
            final UploadAuthKeyConfig uploadAuthKeyConfig = (UploadAuthKeyConfig) aOSubscribeS378S0200000_44.l1;
            bDNetworkSpeedTest3.setListener(new BDNetworkSpeedTestListener() { // from class: X.18pN
                @Override // com.ss.bduploader.BDNetworkSpeedTestListener
                public final int speedTestCheckNetState(int i4, int i5) {
                    UploadVideoConfig uploadVideoConfig2 = uploadAuthKeyConfig.a;
                    if (uploadVideoConfig2 != null) {
                        return C532740Ko9.LIZ(uploadVideoConfig2, "UploadSpeedProbe");
                    }
                    throw new IllegalArgumentException("upload video config is null");
                }

                @Override // com.ss.bduploader.BDNetworkSpeedTestListener
                public final void onSpeedTestContext(int i4, int i5, String info) {
                    boolean z;
                    Intrinsics.checkNotNullParameter(info, "info");
                    boolean z2 = false;
                    if (i4 != 0 && i4 != 1) {
                        if (i4 != 2 && i4 != 3) {
                            z = false;
                            if (i4 == 5 || i4 == 4) {
                                z2 = true;
                            }
                        } else {
                            z = true;
                        }
                        if (0 == 0) {
                            if (z2) {
                                it.onNext(new C21444718pO(i5, jCurrentTimeMillis, info, System.currentTimeMillis(), false));
                                return;
                            } else if (z) {
                                it.tryOnError(new UploadSpeedProbe.UploadSpeedProbeFailException());
                                return;
                            } else {
                                UploadSpeedProbe.LJ("error vidContextType onSpeedVidContext");
                                return;
                            }
                        }
                    }
                    it.onNext(new C21444718pO(i5, jCurrentTimeMillis, info, System.currentTimeMillis(), true));
                    it.onComplete();
                }
            });
        }
        BDNetworkSpeedTest bDNetworkSpeedTest4 = ((UploadSpeedProbe.StateMachine) aOSubscribeS378S0200000_44.l0).LIZJ;
        if (bDNetworkSpeedTest4 != null) {
            bDNetworkSpeedTest4.start();
        }
    }

    public AOSubscribeS378S0200000_44(UploadSpeedProbe.StateMachine stateMachine, UploadAuthKeyConfig uploadAuthKeyConfig, int i) {
        this.$t = i;
        this.l0 = stateMachine;
        this.l1 = uploadAuthKeyConfig;
    }
}
