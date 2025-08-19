package X;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.AuthorBox;
import com.ss.android.ugc.aweme.networkopt.ABConfig;
import com.ss.android.ugc.aweme.networkopt.NetworkDancer;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import org.json.JSONException;

/* renamed from: X.13mM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20151913mM implements C13WV {
    public static InterfaceC20151613mJ LIZIZ;
    public final Messenger LIZ;

    @Override // X.C13WV
    public final void LIZIZ(boolean z) {
    }

    @Override // X.C13WV
    public final void LJI() {
    }

    @Override // X.C13WV
    public final void LIZ() throws JSONException {
        if (ABConfig.LIZLLL() != 0) {
            C20123313hk.LIZLLL(30);
        }
    }

    @Override // X.C13WV
    public final void LIZJ() throws JSONException {
        if (ABConfig.LIZLLL() != 0) {
            C20123313hk.LIZLLL(53);
        }
    }

    @Override // X.C13WV
    public final void LJFF() throws JSONException {
        if (ABConfig.LIZLLL() != 0) {
            C20123313hk.LIZLLL(3);
        }
    }

    @Override // X.C13WV
    public final void LJII() throws JSONException {
        if (ABConfig.LIZLLL() != 0) {
            C20123313hk.LIZJ(3);
        }
    }

    public C20151913mM() {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.13mK
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message message) {
                boolean z;
                super.handleMessage(message);
                int i = message.getData().getInt("result_code");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("oppo authMessenger result_code:");
                sb.append(i);
                C20123313hk.LIZIZ(StringBuilderCache.release(sb));
                C20151913mM c20151913mM = this.r;
                if (i == 1001) {
                    z = true;
                } else {
                    z = false;
                }
                c20151913mM.getClass();
                if (z) {
                    final Application application = ApplicationHolder.getApplication();
                    final C20151513mI c20151513mI = new C20151513mI();
                    TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler2, "OpWeakNetKit_registerCb");
                    transmitHandler2.post(new Runnable() { // from class: X.13mL
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException, NoSuchMethodException, SecurityException {
                            try {
                                C20151913mM.LIZIZ = c20151513mI;
                                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.oplus.network.OlkManager");
                                Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.oplus.network.OlkManager$IOlkCallback");
                                Method method = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getInstance", Context.class);
                                method.setAccessible(true);
                                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{application});
                                Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getClassLoader(), new Class[]{clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2}, new InvocationHandler() { // from class: X.13mN
                                    @Override // java.lang.reflect.InvocationHandler
                                    public final Object invoke(Object obj, Method method2, Object[] objArr) {
                                        try {
                                            boolean z2 = true;
                                            if (method2.getName().equals("onChanged") && objArr != null && objArr.length >= 1) {
                                                Bundle bundle = (Bundle) objArr[0];
                                                String string = bundle.getString("function");
                                                if ("network_score".equals(string)) {
                                                    bundle.getInt("score");
                                                    bundle.getBoolean("better");
                                                    C20151913mM.LIZIZ.getClass();
                                                    return null;
                                                }
                                                if (!"preload".equals(string)) {
                                                    return null;
                                                }
                                                boolean z3 = bundle.getBoolean("enable");
                                                ((C20151513mI) C20151913mM.LIZIZ).LIZ(bundle.getInt("before_enter"), bundle.getInt("before_exit"), z3);
                                                return null;
                                            }
                                            if (method2.getName().equals("equals") && objArr != null && objArr.length >= 1) {
                                                if (objArr[0] == null) {
                                                    return Boolean.FALSE;
                                                }
                                                if (objArr.hashCode() != objArr[0].hashCode()) {
                                                    z2 = false;
                                                }
                                                return Boolean.valueOf(z2);
                                            }
                                            if (method2.getName().equals("hashCode")) {
                                                return Integer.valueOf(hashCode());
                                            }
                                            if (String.class == method2.getReturnType()) {
                                                return "";
                                            }
                                            if (Integer.class != method2.getReturnType() && Integer.TYPE != method2.getReturnType()) {
                                                if (Boolean.class == method2.getReturnType()) {
                                                    return Boolean.FALSE;
                                                }
                                                if (Boolean.TYPE != method2.getReturnType()) {
                                                    return null;
                                                }
                                                return Boolean.FALSE;
                                            }
                                            return 0;
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.net.pla.opw1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                            return null;
                                        }
                                    }
                                });
                                Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("registerCallback", Integer.TYPE, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2);
                                declaredMethod.setAccessible(true);
                                ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new Object[]{3, objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance})).intValue();
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.net.pla.OpWeakNetKit$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                C20123313hk.LJ(3404);
                            }
                        }
                    });
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "OpWeakNetKit_<init>");
        this.LIZ = new Messenger(transmitHandler);
    }

    @Override // X.C13WV
    public final void LIZLLL() {
        if (ABConfig.LIZLLL() != 0) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            Messenger messenger = this.LIZ;
            Bundle bundle = new Bundle();
            bundle.putBinder("callback", messenger.getBinder());
            try {
                GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(applicationContext.getContentResolver(), Uri.parse("content://com.oplus.ocs.out.OpenCapabilityThirdProvider/oplus"), AuthorBox.TYPE, "OLK_CLIENT", bundle);
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.net.pla.opw", "aut1", "java/lang/RuntimeException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("oppo waek net auth error:");
                sb.append(e);
                C20123313hk.LIZIZ(StringBuilderCache.release(sb));
            }
        }
    }

    @Override // X.C13WV
    public final void LJIIIIZZ() throws JSONException, NoSuchMethodException, SecurityException {
        int i;
        Bundle bundle;
        if (ABConfig.LIZLLL() != 0) {
            Application application = ApplicationHolder.getApplication();
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.oplus.network.OlkManager");
                Method method = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getInstance", Context.class);
                method.setAccessible(true);
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{application});
                Method method2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("request", Bundle.class);
                method2.setAccessible(true);
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("delay", true);
                bundle2.putString("function", "setApState");
                bundle = (Bundle) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new Object[]{bundle2});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.net.pla.opw", "calappsta1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (bundle != null) {
                i = bundle.getInt("result");
                if (i == 0) {
                    C20123313hk.LJ(301);
                    return;
                }
            } else {
                i = -1;
            }
            C20123313hk.LJ(i + 3000);
        }
    }

    @Override // X.C13WV
    public final void LJIIIZ(Bundle bundle) {
        if (ABConfig.LIZLLL() == 0 || !((Boolean) ABConfig.LJFF.getValue()).booleanValue()) {
            return;
        }
        NetworkDancer.LIZIZ().LJ(bundle);
    }
}
