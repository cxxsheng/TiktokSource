package X;

import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.networkopt.ABConfig;
import com.ss.android.ugc.aweme.networkopt.NetworkDancer;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.lang.reflect.Method;
import org.json.JSONException;

/* renamed from: X.13mB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20150813mB implements C13WV, InterfaceC1280800jKF {
    public int LIZ = -1;
    public HandlerC20150913mC LIZIZ;

    @Override // X.C13WV
    public final void LIZ() {
    }

    @Override // X.C13WV
    public final void LJIIIIZZ() {
    }

    @Override // X.C13WV
    public final void LIZJ() throws JSONException {
        if (ABConfig.LIZIZ() != 0) {
            C20123313hk.LIZLLL(5);
        }
    }

    @Override // X.C13WV
    public final void LJFF() throws NoSuchMethodException, SecurityException {
        if (ABConfig.LIZIZ() != 0) {
            LJIIJJI(5);
        }
    }

    @Override // X.C13WV
    public final void LJI() throws NoSuchMethodException, SecurityException {
        if (ABConfig.LIZIZ() != 0) {
            LJIIJJI(6);
        }
    }

    @Override // X.C13WV
    public final void LJII() throws JSONException, NoSuchMethodException, SecurityException {
        if (ABConfig.LIZIZ() != 0) {
            C20123313hk.LIZJ(5);
            LJIIJJI(7);
        }
    }

    @Override // X.C13WV
    public final void LIZLLL() {
        if (ABConfig.LIZIZ() != 0) {
            LJIIJ();
            if (this.LIZ != 0) {
                this.LIZ = LJIIL();
            }
        }
    }

    @Override // X.InterfaceC1280800jKF
    public final void LJ() {
        CrashlyticsWrapper.log(4, "Honor-dns", "before register");
        LJIIJ();
        if (this.LIZ != 0) {
            this.LIZ = LJIIL();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("after register res = ");
        sb.append(this.LIZ);
        CrashlyticsWrapper.log(4, "Honor-dns", StringBuilderCache.release(sb));
    }

    public final void LJIIJ() {
        if (this.LIZIZ == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("COM_HIHONOR_LINKTURBO_TEST");
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            if (pthreadHandlerThreadV2.getLooper() != null) {
                final Looper looper = pthreadHandlerThreadV2.getLooper();
                TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.13mC
                    @Override // android.os.Handler
                    public final void handleMessage(Message message) {
                        try {
                            StackCarrier.replay(message);
                            LJI(message);
                        } finally {
                            StackCarrier.restore();
                        }
                    }

                    public static void LJI(Message message) {
                        if (message != null && message.what == 1) {
                            Bundle bundle = new Bundle();
                            int i = message.arg1;
                            int i2 = ((BaseBundle) message.obj).getInt("action");
                            if ("com.ss.android.ugc.aweme".equalsIgnoreCase(ToolUtils.getCurProcessName(AppContextManager.INSTANCE.getApplicationContext())) && ((Boolean) ABConfig.LJIIL.getValue()).booleanValue()) {
                                if (i == 101 || i == 102 || i == 103 || i == 105 || i == 104) {
                                    if (i2 == 1 || (i == 102 && i2 == 0)) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("弱网信息更改信号接收：enterType：");
                                        sb.append(i);
                                        sb.append("msg.obj：");
                                        sb.append(i2);
                                        C20123313hk.LJI(StringBuilderCache.release(sb));
                                        bundle.putInt("type", i);
                                        bundle.putInt("enteringTime", 0);
                                        bundle.putInt("leavingTime", 0);
                                        NetworkDancer.LIZIZ().LJ(bundle);
                                    }
                                }
                            }
                        }
                    }
                };
                QmiHandler.setName2(transmitHandler, "HnWeakNetKit_init_mHandler");
                this.LIZIZ = (HandlerC20150913mC) transmitHandler;
            }
        }
    }

    public final int LJIIL() {
        int iIntValue = -1;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.hihonor.android.emcom.EmcomManagerEx");
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.hihonor.android.emcom.LinkTurboKitConstants");
            Class<?> cls = Integer.TYPE;
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("registerApp", cls, cls, cls, Handler.class), null, new Object[]{17, 3, 16, this.LIZIZ});
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Integer) {
                iIntValue = ((Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).intValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("registerApp return：");
                sb.append(iIntValue);
                C20123313hk.LJI(StringBuilderCache.release(sb));
                return iIntValue;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.net.pla.hn", "regapp", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return iIntValue;
    }

    @Override // X.C13WV
    public final void LIZIZ(boolean z) {
        if (ABConfig.LIZIZ() != 0) {
            LJIIJ();
            if (this.LIZ != 0) {
                this.LIZ = LJIIL();
            }
        }
    }

    @Override // X.C13WV
    public final void LJIIIZ(Bundle bundle) {
        if (ABConfig.LIZIZ() == 0 || !((Boolean) ABConfig.LJIIL.getValue()).booleanValue()) {
            return;
        }
        NetworkDancer.LIZIZ().LJ(bundle);
    }

    public final void LJIIJJI(int i) throws NoSuchMethodException, SecurityException {
        try {
            Method method = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.hihonor.android.emcom.EmcomManagerEx").getMethod("notifyAppInfo", Bundle.class);
            Bundle bundle = new Bundle();
            bundle.putInt("action", i);
            bundle.putInt(Scene.SCENE_SERVICE, 16);
            bundle.putInt("msgType", 1);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{bundle});
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Integer) {
                ((Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).intValue();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.net.pla.hn", "nocareli", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
