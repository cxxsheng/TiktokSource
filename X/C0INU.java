package X;

import O.O;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ttvideoengine.net.TTHTTPNetwork;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.xiaomi.push.BuildConfig;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0INU, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0INU {
    public Class<?> LIZ;
    public Object LIZIZ;
    public Object LIZJ;
    public Object LIZLLL;
    public final TTHTTPNetwork LJ = new TTHTTPNetwork();
    public InterfaceC469460IMj LJFF;
    public HandlerC469450IMi LJI;

    public final void LIZLLL() {
        TTVideoEngineLog.d("IntertrustDrmHelper", "release enter");
        if (this.LIZIZ == null) {
            return;
        }
        try {
            if (this.LIZ == null) {
                this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.ttm.drm.intertrust.IntertrustDrmProxy");
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LIZ.getDeclaredMethod(BuildConfig.BUILD_TYPE, new Class[0]), this.LIZIZ, new Object[0]);
            this.LIZIZ = null;
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.mo.int6", "rel", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.e("IntertrustDrmHelper", O.C("class not found:", e.getLocalizedMessage()));
            }
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.tt.mo.int6", "rel", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.e("IntertrustDrmHelper", O.C("method invoke failied:", e2.getLocalizedMessage()));
            }
        } catch (NoSuchMethodException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.tt.mo.int6", "rel", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.e("IntertrustDrmHelper", O.C("method not found:", e3.getLocalizedMessage()));
            }
        } catch (InvocationTargetException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.tt.mo.int6", "rel", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.e("IntertrustDrmHelper", O.C("method invoke failied:", e4.getLocalizedMessage()));
            }
        }
    }

    public final int LJFF() {
        TTVideoEngineLog.d("IntertrustDrmHelper", "start enter");
        if (this.LIZIZ == null) {
            return -1;
        }
        try {
            if (this.LIZ == null) {
                this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.ttm.drm.intertrust.IntertrustDrmProxy");
            }
            return ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LIZ.getDeclaredMethod("start", new Class[0]), this.LIZIZ, new Object[0])).intValue();
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.mo.int6", "st", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.e("IntertrustDrmHelper", O.C("class not found:", e.getLocalizedMessage()));
            }
            return -1;
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.tt.mo.int6", "st", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.e("IntertrustDrmHelper", O.C("method invoke failied:", e2.getLocalizedMessage()));
            }
            return -1;
        } catch (NoSuchMethodException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.tt.mo.int6", "st", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.e("IntertrustDrmHelper", O.C("method not found:", e3.getLocalizedMessage()));
            }
            return -1;
        } catch (InvocationTargetException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.tt.mo.int6", "st", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.e("IntertrustDrmHelper", O.C("method invoke failied:", e4.getLocalizedMessage()));
            }
            return -1;
        }
    }

    public final void LJI() {
        TTVideoEngineLog.d("IntertrustDrmHelper", "stop enter");
        if (this.LIZIZ == null) {
            return;
        }
        try {
            if (this.LIZ == null) {
                this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.ttm.drm.intertrust.IntertrustDrmProxy");
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LIZ.getDeclaredMethod("stop", new Class[0]), this.LIZIZ, new Object[0]);
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.mo.int6", "sto", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.e("IntertrustDrmHelper", O.C("class not found:", e.getLocalizedMessage()));
            }
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.tt.mo.int6", "sto", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.e("IntertrustDrmHelper", O.C("method invoke failied:", e2.getLocalizedMessage()));
            }
        } catch (NoSuchMethodException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.tt.mo.int6", "sto", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.e("IntertrustDrmHelper", O.C("method not found:", e3.getLocalizedMessage()));
            }
        } catch (InvocationTargetException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.tt.mo.int6", "sto", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.e("IntertrustDrmHelper", O.C("method invoke failied:", e4.getLocalizedMessage()));
            }
        }
    }

    public final void LJ(String str) {
        TTVideoEngineLog.d("IntertrustDrmHelper", "setTokenUrlTemplate enter");
        if (this.LIZIZ == null) {
            return;
        }
        try {
            if (this.LIZ == null) {
                this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.ttm.drm.intertrust.IntertrustDrmProxy");
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LIZ.getDeclaredMethod("setTokenUrlTemplate", String.class), this.LIZIZ, new Object[]{str});
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.mo.int6", "setokurtem", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("class not found:");
                sb.append(e.getLocalizedMessage());
                TTVideoEngineLog.e("IntertrustDrmHelper", StringBuilderCache.release(sb));
            }
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.tt.mo.int6", "setokurtem", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("method invoke failied:");
                sb2.append(e2.getLocalizedMessage());
                TTVideoEngineLog.e("IntertrustDrmHelper", StringBuilderCache.release(sb2));
            }
        } catch (NoSuchMethodException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.tt.mo.int6", "setokurtem", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("method not found:");
                sb3.append(e3.getLocalizedMessage());
                TTVideoEngineLog.e("IntertrustDrmHelper", StringBuilderCache.release(sb3));
            }
        } catch (InvocationTargetException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.tt.mo.int6", "setokurtem", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("method invoke failied:");
                sb4.append(e4.getLocalizedMessage());
                TTVideoEngineLog.e("IntertrustDrmHelper", StringBuilderCache.release(sb4));
            }
        }
    }

    public final String LIZIZ(int i, String str) {
        TTVideoEngineLog.d("IntertrustDrmHelper", "makeUrl enter");
        if (this.LIZIZ == null) {
            return null;
        }
        try {
            if (this.LIZ == null) {
                this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.ttm.drm.intertrust.IntertrustDrmProxy");
            }
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LIZ.getDeclaredMethod("makeUrl", String.class, Integer.TYPE), this.LIZIZ, new Object[]{str, Integer.valueOf(i)});
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.mo.int6", "makur", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("class not found:");
                sb.append(e.getLocalizedMessage());
                TTVideoEngineLog.e("IntertrustDrmHelper", StringBuilderCache.release(sb));
            }
            return null;
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.tt.mo.int6", "makur", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("method invoke failied:");
                sb2.append(e2.getLocalizedMessage());
                TTVideoEngineLog.e("IntertrustDrmHelper", StringBuilderCache.release(sb2));
            }
            return null;
        } catch (NoSuchMethodException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.tt.mo.int6", "makur", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("method not found:");
                sb3.append(e3.getLocalizedMessage());
                TTVideoEngineLog.e("IntertrustDrmHelper", StringBuilderCache.release(sb3));
            }
            return null;
        } catch (InvocationTargetException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.tt.mo.int6", "makur", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("method invoke failied:");
                sb4.append(e4.getLocalizedMessage());
                TTVideoEngineLog.e("IntertrustDrmHelper", StringBuilderCache.release(sb4));
            }
            return null;
        }
    }

    public final int LIZ(int i, Context context) {
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        TTVideoEngineLog.d("IntertrustDrmHelper", "init enter");
        try {
            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.ttm.drm.intertrust.IntertrustDrmProxy");
            this.LIZ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
            this.LIZIZ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.ttm.drm.intertrust.IntertrustDrmProxy$IntertrustDrmProxyListener");
            this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(C0INU.class.getClassLoader(), new Class[]{clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2}, new InvocationHandler() { // from class: X.0INS
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    int iIntValue;
                    String string;
                    TTVideoEngineLog.d("IntertrustDrmHelper", "intertrust listener invoke");
                    String name = method.getName();
                    if (name.equals("onTokenProcessed")) {
                        C0INU c0inu = this.a;
                        c0inu.LJI.sendMessage(c0inu.LJI.obtainMessage(0));
                        return null;
                    }
                    if (name.equals("onError")) {
                        Object obj2 = objArr[0];
                        int iIntValue2 = -1;
                        if (obj2 != null) {
                            iIntValue = ((Integer) obj2).intValue();
                        } else {
                            iIntValue = -1;
                        }
                        Object obj3 = objArr[1];
                        if (obj3 != null) {
                            iIntValue2 = ((Integer) obj3).intValue();
                        }
                        Object obj4 = objArr[2];
                        if (obj4 != null) {
                            string = obj4.toString();
                        } else {
                            string = "";
                        }
                        if (iIntValue == -600000) {
                            iIntValue = -9935;
                        } else if (iIntValue == -600001) {
                            iIntValue = -9934;
                        }
                        C0INU c0inu2 = this.a;
                        c0inu2.LJI.sendMessage(c0inu2.LJI.obtainMessage(1, new Error("kTTVideoErrorDomainIntertrustDRM", iIntValue, iIntValue2, string)));
                        return null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("invalid method name:");
                    sb.append(name);
                    TTVideoEngineLog.w("IntertrustDrmHelper", StringBuilderCache.release(sb));
                    return null;
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LIZ.getDeclaredMethod("setListener", clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2), this.LIZIZ, new Object[]{this.LIZJ});
            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.ttm.drm.intertrust.IntertrustDrmProxy$IntertrustDrmProxyNetworkClient");
            this.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(C0INU.class.getClassLoader(), new Class[]{clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3}, new InvocationHandler() { // from class: X.0INT
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    String string;
                    Map<String, String> map;
                    JSONObject jSONObject;
                    TTVideoEngineLog.d("IntertrustDrmHelper", "network listener invoke");
                    String name = method.getName();
                    if (name.equals("startTask")) {
                        Object obj2 = objArr[0];
                        if (obj2 != null) {
                            string = obj2.toString();
                        } else {
                            string = "";
                        }
                        Object obj3 = objArr[1];
                        if (obj3 != null) {
                            map = (Map) obj3;
                        } else {
                            map = null;
                        }
                        Object obj4 = objArr[2];
                        if (obj4 != null) {
                            jSONObject = (JSONObject) obj4;
                        } else {
                            jSONObject = null;
                        }
                        C0INU c0inu = this.a;
                        c0inu.LJ.startTask(string, map, jSONObject, 0, new C0INV(c0inu));
                        return null;
                    }
                    if (name.equals("cancel")) {
                        this.a.LJ.cancel();
                        return null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("invalid method name:");
                    sb.append(name);
                    TTVideoEngineLog.w("IntertrustDrmHelper", StringBuilderCache.release(sb));
                    return null;
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LIZ.getDeclaredMethod("setNetworkClient", clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3), this.LIZIZ, new Object[]{this.LIZLLL});
            if (i == 0) {
                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LIZ.getDeclaredMethod("init", Context.class), this.LIZIZ, new Object[]{context});
            } else {
                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LIZ.getDeclaredMethod("init", Context.class, Integer.TYPE), this.LIZIZ, new Object[]{context, Integer.valueOf(i)});
            }
            final Looper looperLJIIJJI = TTHelper.LJIIJJI();
            TransmitHandler transmitHandler = new TransmitHandler(this, looperLJIIJJI) { // from class: X.0IMi
                public final WeakReference<C0INU> r;

                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    InterfaceC469460IMj interfaceC469460IMj;
                    try {
                        StackCarrier.replay(message);
                        C0INU c0inu = this.r.get();
                        if (c0inu != null && (interfaceC469460IMj = c0inu.LJFF) != null) {
                            int i2 = message.what;
                            if (i2 != 0) {
                                if (i2 == 1) {
                                    interfaceC469460IMj.onError((Error) message.obj);
                                }
                            } else {
                                interfaceC469460IMj.LIZ();
                            }
                        }
                    } finally {
                        StackCarrier.restore();
                    }
                }

                {
                    this.r = new WeakReference<>(this);
                }
            };
            QmiHandler.setName2(transmitHandler, "IntertrustDrmHelper_init_mHandler");
            this.LJI = (HandlerC469450IMi) transmitHandler;
            return ((Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).intValue();
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.mo.int6", "in", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("class not found:");
                sb.append(e.getLocalizedMessage());
                TTVideoEngineLog.e("IntertrustDrmHelper", StringBuilderCache.release(sb));
                return -1002;
            }
            return -1002;
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.tt.mo.int6", "in", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("illegal access exception:");
                sb2.append(e2.getLocalizedMessage());
                TTVideoEngineLog.e("IntertrustDrmHelper", StringBuilderCache.release(sb2));
            }
            return -1;
        } catch (InstantiationException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.tt.mo.int6", "in", "java/lang/InstantiationException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("instance failed+");
                sb3.append(e3.getLocalizedMessage());
                TTVideoEngineLog.e("IntertrustDrmHelper", StringBuilderCache.release(sb3));
            }
            return -1;
        } catch (NoSuchMethodException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.tt.mo.int6", "in", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("method not found:");
                sb4.append(e4.getLocalizedMessage());
                TTVideoEngineLog.e("IntertrustDrmHelper", StringBuilderCache.release(sb4));
            }
            return -1;
        } catch (InvocationTargetException e5) {
            CatcherTrace.reportThrowable(e5, "c.s.tt.mo.int6", "in", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("invoke failed:");
                sb5.append(e5.getLocalizedMessage());
                TTVideoEngineLog.e("IntertrustDrmHelper", StringBuilderCache.release(sb5));
            }
            return -1;
        }
    }

    public final int LIZJ(int i, String str, String str2) {
        TTVideoEngineLog.d("IntertrustDrmHelper", "processToken enter");
        if (this.LIZIZ == null) {
            return -1;
        }
        try {
            if (this.LIZ == null) {
                this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.ttm.drm.intertrust.IntertrustDrmProxy");
            }
            return ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LIZ.getDeclaredMethod("processToken", Integer.TYPE, String.class, String.class), this.LIZIZ, new Object[]{Integer.valueOf(i), str, str2})).intValue();
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.mo.int6", "prtok", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("class not found:");
                sb.append(e.getLocalizedMessage());
                TTVideoEngineLog.e("IntertrustDrmHelper", StringBuilderCache.release(sb));
            }
            return -1;
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.tt.mo.int6", "prtok", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("method invoke failied:");
                sb2.append(e2.getLocalizedMessage());
                TTVideoEngineLog.e("IntertrustDrmHelper", StringBuilderCache.release(sb2));
            }
            return -1;
        } catch (NoSuchMethodException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.tt.mo.int6", "prtok", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("method not found:");
                sb3.append(e3.getLocalizedMessage());
                TTVideoEngineLog.e("IntertrustDrmHelper", StringBuilderCache.release(sb3));
            }
            return -1;
        } catch (InvocationTargetException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.tt.mo.int6", "prtok", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("method invoke failied:");
                sb4.append(e4.getLocalizedMessage());
                TTVideoEngineLog.e("IntertrustDrmHelper", StringBuilderCache.release(sb4));
            }
            return -1;
        }
    }
}
