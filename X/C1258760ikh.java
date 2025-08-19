package X;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jarvis.core.scene.SceneMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ikh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1258760ikh extends SceneMonitor {
    public static final C1258760ikh k = new C1258760ikh();
    public volatile String g;
    public volatile String h;
    public volatile String i;
    public Map<String, long[]> j;

    @Override // com.bytedance.jarvis.core.scene.SceneMonitor
    public final int LIZLLL() {
        return 100;
    }

    @Override // com.bytedance.jarvis.core.scene.SceneMonitor
    public final int LJ() {
        return 10000;
    }

    @Override // com.bytedance.jarvis.core.scene.SceneMonitor
    public final List<String> LIZIZ() {
        return Collections.singletonList("cprf_jarvis_sampling");
    }

    @Override // com.bytedance.jarvis.core.scene.SceneMonitor
    public final void LJIIIIZZ() {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread");
            Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("sCurrentActivityThread");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
            Field declaredField2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mH");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            Class<? super Object> superclass = obj2.getClass().getSuperclass();
            if (superclass != null) {
                Field declaredField3 = superclass.getDeclaredField("mCallback");
                declaredField3.setAccessible(true);
                final Handler.Callback callback = (Handler.Callback) declaredField3.get(obj2);
                declaredField3.set(obj2, new Handler.Callback(callback) { // from class: X.02Zw
                    public static boolean c;
                    public final Handler.Callback a;
                    public Method b;

                    {
                        this.a = callback;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:25:0x006b  */
                    /* JADX WARN: Removed duplicated region for block: B:36:0x0080  */
                    @Override // android.os.Handler.Callback
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean handleMessage(android.os.Message r9) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
                        /*
                            r8 = this;
                            int r1 = android.os.Build.VERSION.SDK_INT
                            r5 = 0
                            r6 = 1
                            r0 = 27
                            r7 = 100
                            if (r1 <= r0) goto L63
                            int r1 = r9.what
                            r0 = 159(0x9f, float:2.23E-43)
                            if (r1 != r0) goto L5e
                            java.lang.Object r0 = r9.obj
                            if (r0 == 0) goto L5e
                            java.lang.reflect.Method r0 = r8.b     // Catch: java.lang.Exception -> L52
                            if (r0 != 0) goto L2b
                            java.lang.String r0 = "android.app.servertransaction.ClientTransaction"
                            java.lang.Class r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Exception -> L52
                            java.lang.String r1 = "getCallbacks"
                            java.lang.Class[] r0 = new java.lang.Class[r5]     // Catch: java.lang.Exception -> L52
                            java.lang.reflect.Method r0 = r2.getDeclaredMethod(r1, r0)     // Catch: java.lang.Exception -> L52
                            r8.b = r0     // Catch: java.lang.Exception -> L52
                            r0.setAccessible(r6)     // Catch: java.lang.Exception -> L52
                        L2b:
                            java.lang.reflect.Method r2 = r8.b     // Catch: java.lang.Exception -> L52
                            java.lang.Object r1 = r9.obj     // Catch: java.lang.Exception -> L52
                            java.lang.Object[] r0 = new java.lang.Object[r5]     // Catch: java.lang.Exception -> L52
                            java.lang.Object r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r2, r1, r0)     // Catch: java.lang.Exception -> L52
                            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Exception -> L52
                            if (r1 == 0) goto L5e
                            boolean r0 = r1.isEmpty()     // Catch: java.lang.Exception -> L52
                            if (r0 != 0) goto L5e
                            java.lang.Object r0 = r1.get(r5)     // Catch: java.lang.Exception -> L52
                            java.lang.Class r0 = r0.getClass()     // Catch: java.lang.Exception -> L52
                            java.lang.String r1 = r0.getName()     // Catch: java.lang.Exception -> L52
                            java.lang.String r0 = ".LaunchActivityItem"
                            boolean r1 = r1.endsWith(r0)     // Catch: java.lang.Exception -> L52
                            goto L6c
                        L52:
                            r4 = move-exception
                            java.lang.String r3 = "c.b.ja.co.sce.mon.AppStartMonitor$HackCallback"
                            java.lang.String r2 = "isLaunchActivity"
                            java.lang.String r1 = "java/lang/Exception"
                            java.lang.String r0 = "1"
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                        L5e:
                            int r0 = r9.what
                            if (r0 != r7) goto L80
                            goto L6b
                        L63:
                            int r1 = r9.what
                            if (r1 == r7) goto L6b
                            r0 = 126(0x7e, float:1.77E-43)
                            if (r1 != r0) goto L80
                        L6b:
                            r1 = 1
                        L6c:
                            boolean r0 = X.C652902Zw.c
                            if (r0 != 0) goto L74
                            if (r1 == 0) goto L74
                            X.C652902Zw.c = r6
                        L74:
                            android.os.Handler$Callback r0 = r8.a
                            if (r0 == 0) goto L7f
                            boolean r0 = r0.handleMessage(r9)
                            if (r0 == 0) goto L7f
                            r5 = 1
                        L7f:
                            return r5
                        L80:
                            r1 = 0
                            goto L6c
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C652902Zw.handleMessage(android.os.Message):boolean");
                    }
                });
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ja.co.sce.mon.AppStartMonitor", "hackSystemHandlerCallback", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.jarvis.core.scene.SceneMonitor
    public final JSONObject LJII(String str) throws JSONException {
        try {
            if ("cprf_jarvis_sampling".equals(str)) {
                JSONObject jSONObject = new JSONObject();
                if (this.g != null) {
                    jSONObject.put("bizEvent", this.g);
                }
                if (this.h != null) {
                    jSONObject.put("isNewUser", this.h);
                }
                if (this.i != null) {
                    jSONObject.put("useCache", this.i);
                }
                if (this.j != null) {
                    jSONObject.put("phase", new JSONObject(this.j));
                }
                jSONObject.put("allocationListenerType", C1258770iki.LIZ);
                return jSONObject;
            }
            return null;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.co.sce.mon.AppStartMonitor", "onDeliveryExtra", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
