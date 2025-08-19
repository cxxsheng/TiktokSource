package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttgame.warship.EnderManager;
import com.paraspace.together.bridge.wrap.GBridge;
import com.paraspace.together.bridge.wrap.IEngineCall;
import com.ss.android.ugc.aweme.hamlet.impl.test.WorldTestActivity;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.IRemoteCall;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeManager;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12RL, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12RL {
    public static boolean LIZ;

    public static void LIZ() {
        GBridge.updateTunnel("tunnel_ender", new GBridge() { // from class: X.12SU
        });
        VBridgeManager.initTunnel(VBridgeManager.TUNNEL_UNITY, new IRemoteCall() { // from class: X.12Re
            @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.IRemoteCall
            public final void callRemote(JSONObject jSONObject) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                IEngineCall currentEngineCall = GBridge.getCurrentEngineCall("tunnel_ender");
                if (currentEngineCall == null) {
                    Lazy lazy = LogUtil.LIZ;
                    LogUtil.LIZIZ("EnderUtil", "callRemote, enderEngineCall is null");
                } else {
                    if (jSONObject != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                    }
                    currentEngineCall.callEngine(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
            }
        });
    }

    public static void LIZIZ() {
        GBridge.updateTunnel("tunnel_ender", new GBridge("tunnel_ender"));
        VBridgeManager.initTunnel(VBridgeManager.TUNNEL_UNITY, C12R8.LJI);
    }

    public static boolean LIZJ(WorldTestActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LogUtil.LIZ("EnderUtil", "startEnder");
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ttgame.warship.EnderManager");
            LIZ = true;
            C12R8.LIZ.LJI();
            LIZ();
            try {
                EnderManager.startEnder(context);
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.uti.EnderUtil", "startEnder", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = LogUtil.LIZ;
                LogUtil.LIZJ("EnderUtil", "startEnder", th);
                return true;
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ham.im.uti.EnderUtil", "enderSupported", "java/lang/Throwable", ProfileManager.VERSION);
            LogUtil.LIZJ("EnderUtil", "enderSupported", th2);
            return false;
        }
    }
}
