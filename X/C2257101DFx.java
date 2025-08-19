package X;

import android.content.Context;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.live.ILiveMessageBridge;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.retrofit2.Retrofit;
import com.ss.android.common.applog.AppLog;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import com.ss.ugc.live.sdk.message.interfaces.ILogger;
import com.ss.ugc.live.sdk.message.interfaces.IMonitor;
import com.ss.ugc.live.sdk.platform.MessagePlatform;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1DFx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2257101DFx extends AbstractC2257061DFt implements IAccountService.ILoginOrLogoutListener {
    public final C784670UjW a;
    public final C937380aOL b;

    @Override // X.AbstractC2257061DFt
    public final void LJFF() {
    }

    @Override // X.AbstractC2257061DFt
    public final void LJII() {
    }

    @Override // X.AbstractC2257061DFt
    public final void LJIILIIL() {
    }

    @Override // X.AbstractC2257061DFt
    public final void LJIILL() {
    }

    @Override // X.AbstractC2257061DFt
    public final void LJIILLIIL() {
    }

    @Override // X.AbstractC2257061DFt
    public final void LJIIZILJ() {
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final String getListenerTag() {
        return "MessagePlatformDepend";
    }

    @Override // X.AbstractC2257061DFt
    public final ILogger LJIIIIZZ() {
        return this.a;
    }

    @Override // X.AbstractC2257061DFt
    public final IMonitor LJIIIZ() {
        return this.b;
    }

    @Override // X.AbstractC2257061DFt
    public final int LJIJ() {
        return C468020IGv.LIZ;
    }

    @Override // X.AbstractC2257061DFt
    public final int LIZ() {
        return AppContextManager.INSTANCE.getAppId();
    }

    @Override // X.AbstractC2257061DFt
    public final Context LIZIZ() {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    @Override // X.AbstractC2257061DFt
    public final int LJIILJJIL() {
        return (int) AppContextManager.INSTANCE.getBussinessVersionCode();
    }

    @Override // X.AbstractC2257061DFt
    public final String LIZJ() {
        return LocalTest.get().getBoeLane();
    }

    @Override // X.AbstractC2257061DFt
    public final String LIZLLL() {
        return AccountProxyService.userService().getCurUserId();
    }

    @Override // X.AbstractC2257061DFt
    public final String LJ() {
        String serverDeviceId = AppLog.getServerDeviceId();
        if (serverDeviceId == null) {
            return "";
        }
        return serverDeviceId;
    }

    @Override // X.AbstractC2257061DFt
    public final String LJI() {
        String installId = AppLog.getInstallId();
        Intrinsics.checkNotNullExpressionValue(installId, "getInstallId(...)");
        return installId;
    }

    @Override // X.AbstractC2257061DFt
    public final String LJIIJJI() {
        return LocalTest.get().getPpeLane();
    }

    @Override // X.AbstractC2257061DFt
    public final String LJIIL() {
        String sessionKey = AccountProxyService.userService().getSessionKey();
        if (sessionKey == null) {
            return "";
        }
        return sessionKey;
    }

    @Override // X.AbstractC2257061DFt
    public final Map<String, String> LJIJI() {
        Map<String, String> mapAddRequestHeader = TTTokenManager.addRequestHeader("https://webcast.amemv.com/");
        if (mapAddRequestHeader == null) {
            return new HashMap();
        }
        return mapAddRequestHeader;
    }

    @Override // X.AbstractC2257061DFt
    public final Boolean LJIJJ() {
        return Boolean.valueOf(ActivityStack.isAppBackGround());
    }

    @Override // X.AbstractC2257061DFt
    public final boolean LJIJJLI() {
        return LocalTest.get().enableBoe();
    }

    @Override // X.AbstractC2257061DFt
    public final boolean LJIL() {
        return LocalTest.get().enablePpe();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0UjW] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0aOL] */
    public C2257101DFx() {
        AccountProxyService.get().addLoginOrLogoutListener(this);
        this.a = new ILogger() { // from class: X.0UjW
            @Override // com.ss.ugc.live.sdk.message.interfaces.ILogger
            public final boolean supportDebugInfo() {
                return false;
            }

            @Override // com.ss.ugc.live.sdk.message.interfaces.ILogger
            public final void log(String str, final String str2) {
                if (str2 == null) {
                    return;
                }
                if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                    ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.0UjX
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1EWD.LIZJ(4, "MessagePlatform", str2);
                        }
                    });
                } else {
                    C1EWD.LIZJ(4, "MessagePlatform", str2);
                }
            }
        };
        this.b = new IMonitor() { // from class: X.0aOL
            @Override // com.ss.ugc.live.sdk.message.interfaces.IMonitor
            public final void monitorException(String str, Throwable th) {
                if (str == null) {
                    return;
                }
                Ensure.ensureNotReachHere(new RuntimeException(str, th));
            }

            @Override // com.ss.ugc.live.sdk.message.interfaces.IMonitor
            public final void monitor(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
                InterfaceC936920aNb interfaceC936920aNbLJIIIZ;
                if (str != null && (interfaceC936920aNbLJIIIZ = C936980aNh.LJIIIZ()) != null) {
                    interfaceC936920aNbLJIIIZ.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
                }
            }

            @Override // com.ss.ugc.live.sdk.message.interfaces.IMonitor
            public final void monitorLatency(String str, long j, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
                InterfaceC936920aNb interfaceC936920aNbLJIIIZ;
                if (str != null && (interfaceC936920aNbLJIIIZ = C936980aNh.LJIIIZ()) != null) {
                    interfaceC936920aNbLJIIIZ.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
                }
            }
        };
    }

    @Override // X.AbstractC2257061DFt
    public final IInterceptor LJIIJ() {
        ILiveMessageBridge liveMessageBridge;
        Lazy lazy = ServiceCache.LIZ;
        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService();
        if (liveService != null && (liveMessageBridge = liveService.getLiveMessageBridge()) != null) {
            return liveMessageBridge.getDebugInterceptor();
        }
        return null;
    }

    @Override // X.AbstractC2257061DFt
    public final void LJJ(C1413940mmz onLiveWsMessageReceiveListener) {
        Intrinsics.checkNotNullParameter(onLiveWsMessageReceiveListener, "onLiveWsMessageReceiveListener");
        C2257111DFy.LIZ().LIZ.add(onLiveWsMessageReceiveListener);
    }

    @Override // X.AbstractC2257061DFt
    public final void LJJI(C1413940mmz onLiveWsMessageReceiveListener) {
        Intrinsics.checkNotNullParameter(onLiveWsMessageReceiveListener, "onLiveWsMessageReceiveListener");
        C2257111DFy.LIZ().LIZ.remove(onLiveWsMessageReceiveListener);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final void onAccountResult(int i, boolean z, int i2, User user) {
        if (z) {
            if (i != 1 && i != 2 && i != 3) {
                return;
            }
            Retrofit retrofit = MessagePlatform.LIZ;
            C1DGQ.LIZ.LIZ.LIZ("login status changed");
        }
    }
}
