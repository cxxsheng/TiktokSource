package Y;

import X.C0J9P;
import X.C1765510vw2;
import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.TTLiveFileProvider;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.nativePort.TEImageInterface;
import com.ss.android.ugc.aweme.effectplatforn.EffectPlatformFactory;
import com.ss.android.ugc.aweme.minigame.merge.MiniGameService;
import com.ss.android.ugc.aweme.minigame_api.merge.listener.MiniGameECAdCallbackWrapper;
import com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameServiceProxy;
import com.ss.android.ugc.aweme.minigame_api.merge.utils.ECAdCallbackManager;
import com.ss.android.ugc.aweme.services.effectplatform.EffectPlatformBuilder;
import com.ss.android.ugc.aweme.services.effectplatform.IEffectPlatformFactory;
import com.tt.miniapp.util.ProcessUtils;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class AObjectS41S0000000_35 implements Function0 {
    public final int $t;

    public static final Object invoke$0(AObjectS41S0000000_35 aObjectS41S0000000_35) {
        return TTLiveFileProvider.lambda$getUri$2();
    }

    public static final Object invoke$1(AObjectS41S0000000_35 aObjectS41S0000000_35) {
        return "com.ss.android.yumme.video.fileprovider";
    }

    public static final Object invoke$2(AObjectS41S0000000_35 aObjectS41S0000000_35) {
        return "com.ss.android.ugc.aweme.hubble.fileprovider";
    }

    public static final Object invoke$3(AObjectS41S0000000_35 aObjectS41S0000000_35) {
        return "";
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            default:
                return null;
        }
    }

    public static final Object invoke$5(AObjectS41S0000000_35 aObjectS41S0000000_35) {
        return Boolean.TRUE;
    }

    public static final Object invoke$6(AObjectS41S0000000_35 aObjectS41S0000000_35) {
        return Boolean.FALSE;
    }

    public AObjectS41S0000000_35(int i) {
        this.$t = i;
    }

    public static final Object invoke$7(AObjectS41S0000000_35 aObjectS41S0000000_35) {
        return new C0J9P() { // from class: X.0x6U
            @Override // X.C0J9P
            public final void LIZIZ() {
            }

            @Override // X.C0J9P
            public final boolean LIZ(Context context, String str, final C0J9Q c0j9q) {
                try {
                    String str2 = C12XN.LIZ;
                    if (context != null) {
                        MiniGameServiceProxy.inst().getService();
                        MiniGameService.inst().getRouterDepend().openAdWebUrl(context, C12XN.LIZ(context, str), null);
                    }
                    ECAdCallbackManager.INSTANCE.setCallback(new MiniGameECAdCallbackWrapper() { // from class: X.0J9R
                        @Override // com.ss.android.ugc.aweme.minigame_api.merge.listener.MiniGameECAdCallbackWrapper
                        public final void onLandingPageClosed() {
                            C0J9T c0j9t = c0j9q;
                            if (c0j9t != null) {
                                C0J9Q c0j9q2 = (C0J9Q) c0j9t;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onLandingPageClosed+isMainProgress:");
                                sb.append(ProcessUtils.isMainProcess(c0j9q2.LIZIZ.getBaseContext()));
                                BdpLogger.d("OpenSchemaHostStackRelayActivity", StringBuilderCache.release(sb));
                                if (c0j9q2.LIZ != null) {
                                    Bundle bundle = new Bundle();
                                    bundle.putBoolean("closeECLandingPage", true);
                                    c0j9q2.LIZ.callback(bundle);
                                }
                            }
                            getClass();
                        }

                        @Override // com.ss.android.ugc.aweme.minigame_api.merge.listener.MiniGameECAdCallbackWrapper
                        public final void onReward(JSONObject jSONObject) {
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                            C0J9T c0j9t = c0j9q;
                            if (c0j9t != null) {
                                C0J9Q c0j9q2 = (C0J9Q) c0j9t;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onReward+isMainProgress:");
                                sb.append(ProcessUtils.isMainProcess(c0j9q2.LIZIZ.getBaseContext()));
                                BdpLogger.d("OpenSchemaHostStackRelayActivity", StringBuilderCache.release(sb));
                                if (c0j9q2.LIZ != null) {
                                    Bundle bundle = new Bundle();
                                    if (jSONObject == null) {
                                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                                    } else {
                                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                    }
                                    bundle.putString("jsbRewardTypeResult", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                    c0j9q2.LIZ.callback(bundle);
                                }
                            }
                        }
                    });
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.ad.ecl22", "steclan7pag", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return false;
                }
            }
        };
    }

    public static final Object invoke$4(AObjectS41S0000000_35 aObjectS41S0000000_35) {
        TEImageInterface.queryMediadata(false, false, "", Boolean.TRUE);
        return null;
    }

    public static final Object invoke$8(AObjectS41S0000000_35 aObjectS41S0000000_35) {
        C1765510vw2 c1765510vw2 = C1765510vw2.LIZ;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        c1765510vw2.getClass();
        IEffectPlatformFactory iEffectPlatformFactoryLIZ = EffectPlatformFactory.LIZ();
        EffectPlatformBuilder effectPlatformBuilder = new EffectPlatformBuilder();
        effectPlatformBuilder.setContext(applicationContext);
        return iEffectPlatformFactoryLIZ.create(effectPlatformBuilder, true);
    }
}
