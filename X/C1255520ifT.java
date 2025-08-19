package X;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ifT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1255520ifT extends C515900K4z implements InterfaceC1254220idN {
    public boolean a;
    public boolean b;
    public final boolean c = DeepLinkServiceImpl.LIZ().isEnableHookAMS();

    @Override // X.InterfaceC1254220idN
    public final boolean LIZ() {
        return this.c;
    }

    @Override // X.InterfaceC1254220idN
    public final void LJI() {
        C1255490ifQ c1255490ifQ = C1255490ifQ.LIZ;
        C1255540ifV c1255540ifV = C1255560ifX.LIZ;
        synchronized (c1255540ifV.LIZIZ) {
            ((ArrayList) c1255540ifV.LIZIZ).remove(c1255490ifQ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC1254220idN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            r6 = this;
            boolean r0 = r6.c
            if (r0 == 0) goto Ld7
            boolean r0 = r6.a
            if (r0 != 0) goto Ld7
            r0 = 1
            r6.a = r0
            java.lang.String r3 = "mInstance"
            java.lang.String r5 = "HookActivityManagerNew"
            r4 = 0
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> Lae
            r0 = 29
            if (r1 < r0) goto L57
            java.lang.String r0 = "android.app.ActivityTaskManager"
            java.lang.Class r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Throwable -> Lae
            com.bytedance.common.utility.reflect.Reflect r2 = com.bytedance.common.utility.reflect.Reflect.on(r0)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r1 = "IActivityTaskManagerSingleton"
            java.lang.Class[] r0 = new java.lang.Class[r4]     // Catch: java.lang.Throwable -> Lae
            com.bytedance.common.utility.reflect.Reflect r0 = r2.field(r1, r0)     // Catch: java.lang.Throwable -> Lae
            java.lang.Object r2 = r0.get()     // Catch: java.lang.Throwable -> Lae
        L2c:
            java.lang.String r0 = "android.util.Singleton"
            java.lang.Class r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Throwable -> Lae
            boolean r0 = r0.isInstance(r2)     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto Lab
            com.bytedance.common.utility.reflect.Reflect r1 = com.bytedance.common.utility.reflect.Reflect.on(r2)     // Catch: java.lang.Throwable -> Lae
            java.lang.Class[] r0 = new java.lang.Class[r4]     // Catch: java.lang.Throwable -> Lae
            com.bytedance.common.utility.reflect.Reflect r0 = r1.field(r3, r0)     // Catch: java.lang.Throwable -> Lae
            java.lang.Object r1 = r0.get()     // Catch: java.lang.Throwable -> Lae
            if (r1 != 0) goto L94
            com.bytedance.common.utility.reflect.Reflect r1 = com.bytedance.common.utility.reflect.Reflect.on(r2)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r0 = "get"
            com.bytedance.common.utility.reflect.Reflect r0 = r1.call(r0)     // Catch: java.lang.Throwable -> Lae
            java.lang.Object r1 = r0.get()     // Catch: java.lang.Throwable -> Lae
            goto L8f
        L57:
            r0 = 25
            if (r1 > r0) goto L61
            if (r1 != r0) goto L78
            int r0 = android.os.Build.VERSION.PREVIEW_SDK_INT     // Catch: java.lang.Throwable -> Lae
            if (r0 <= 0) goto L78
        L61:
            java.lang.String r0 = "android.app.ActivityManager"
            java.lang.Class r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Throwable -> Lae
            com.bytedance.common.utility.reflect.Reflect r2 = com.bytedance.common.utility.reflect.Reflect.on(r0)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r1 = "IActivityManagerSingleton"
            java.lang.Class[] r0 = new java.lang.Class[r4]     // Catch: java.lang.Throwable -> Lae
            com.bytedance.common.utility.reflect.Reflect r0 = r2.field(r1, r0)     // Catch: java.lang.Throwable -> Lae
            java.lang.Object r2 = r0.get()     // Catch: java.lang.Throwable -> Lae
            goto L2c
        L78:
            java.lang.String r0 = "android.app.ActivityManagerNative"
            java.lang.Class r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Throwable -> Lae
            com.bytedance.common.utility.reflect.Reflect r2 = com.bytedance.common.utility.reflect.Reflect.on(r0)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r1 = "gDefault"
            java.lang.Class[] r0 = new java.lang.Class[r4]     // Catch: java.lang.Throwable -> Lae
            com.bytedance.common.utility.reflect.Reflect r0 = r2.field(r1, r0)     // Catch: java.lang.Throwable -> Lae
            java.lang.Object r2 = r0.get()     // Catch: java.lang.Throwable -> Lae
            goto L2c
        L8f:
            if (r1 != 0) goto L94
            java.lang.String r2 = "got mInstance is null"
            goto Lc7
        L94:
            X.0ifU r0 = new X.0ifU     // Catch: java.lang.Throwable -> Lae
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Lae
            java.lang.Object r1 = X.C621902Ny.LIZ(r1, r0)     // Catch: java.lang.Throwable -> Lae
            com.bytedance.common.utility.reflect.Reflect r0 = com.bytedance.common.utility.reflect.Reflect.on(r2)     // Catch: java.lang.Throwable -> Lae
            r0.set(r3, r1)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r1 = "Hook proxy ${gDefault} success!!!"
            r0 = 4
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r5, r1)     // Catch: java.lang.Throwable -> Lae
            goto Lca
        Lab:
            java.lang.String r2 = "gDefault is not instance of android.util.Singleton"
            goto Lc7
        Lae:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.hoo.act3.hoo1"
            java.lang.String r0 = "dohoams"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r2 = r4.getMessage()
            r1 = 6
            java.lang.String r0 = "Hook proxy ${gDefault} failed!!!"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r5, r0)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.logException(r4)
        Lc7:
            LJII(r2)
        Lca:
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 31
            if (r1 < r0) goto Ld7
            android.app.Application r0 = com.bytedance.ies.ugc.appcontext.ApplicationHolder.getApplication()
            r0.registerActivityLifecycleCallbacks(r6)
        Ld7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1255520ifT.LIZIZ():void");
    }

    @Override // X.InterfaceC1254220idN
    public final void LIZLLL(InterfaceC1255550ifW interfaceC1255550ifW) {
        C1255540ifV c1255540ifV = C1255560ifX.LIZ;
        synchronized (c1255540ifV.LIZIZ) {
            if (!((ArrayList) c1255540ifV.LIZIZ).contains(interfaceC1255550ifW)) {
                ((ArrayList) c1255540ifV.LIZIZ).add(interfaceC1255550ifW);
            }
        }
    }

    @Override // X.InterfaceC1254220idN
    public final void LJFF(C1255410ifI c1255410ifI) {
        List<AbstractC1254960ieZ> list = C1255560ifX.LIZ.LIZ.get("finishActivity");
        if (list != null) {
            if (c1255410ifI == null) {
                list.clear();
            }
            synchronized (list) {
                list.remove(c1255410ifI);
            }
        }
    }

    public static void LJII(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_succeed", false);
            jSONObject.put("msg", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("hook_ams_result", jSONObject, "com.ss.android.ugc.aweme.hook.activitymanager.HookActivityManagerNew", "com.ss.android.ugc.aweme.hook.activitymanager.HookActivityManagerNew", "reportHookResult", "(ZLjava/lang/String;)V", "0");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hoo.act3.hoo1", "rhores", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.log(6, "HookActivityManagerNew", "reportHookResult hook result failed");
            CrashlyticsWrapper.logException(th);
        }
    }

    @Override // X.InterfaceC1254220idN
    public final void LIZJ(String str, AbstractC1254960ieZ abstractC1254960ieZ) {
        C1255540ifV c1255540ifV = C1255560ifX.LIZ;
        List<AbstractC1254960ieZ> arrayList = c1255540ifV.LIZ.get(str);
        synchronized (c1255540ifV.LIZ) {
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                c1255540ifV.LIZ.put(str, arrayList);
            }
        }
        synchronized (arrayList) {
            if (!arrayList.contains(abstractC1254960ieZ)) {
                arrayList.add(abstractC1254960ieZ);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        String message;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (Build.VERSION.SDK_INT >= 31 && !this.b) {
            try {
                Object obj = Reflect.on((Class<?>) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityClient")).field("INTERFACE_SINGLETON", new Class[0]).get();
                if (obj != null && GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.util.Singleton").isInstance(obj)) {
                    Object obj2 = Reflect.on(obj).field("mKnownInstance", new Class[0]).get();
                    if (obj2 == null) {
                        obj2 = Reflect.on(obj).call(FetchV3Method.METHOD_GET).get();
                    }
                    CrashlyticsWrapper.log(4, "HookActivityManagerNew", "hookAMS, AndroidS31AndAbove, got mKnownInstance field = " + obj2);
                    if (obj2 != null) {
                        Reflect.on(obj).set("mKnownInstance", C621902Ny.LIZ(obj2, new C1255530ifU(obj2)));
                        CrashlyticsWrapper.log(4, "HookActivityManagerNew", "doHookActivityClient success!!!");
                        ApplicationHolder.getApplication().unregisterActivityLifecycleCallbacks(this);
                        this.b = true;
                        return;
                    }
                    message = "doHookActivityClient, got mInstance is null";
                } else {
                    message = "doHookActivityClient, gDefault is not instance of android.util.Singleton";
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hoo.act3.hoo1", "dohoaccliabos31", "java/lang/Throwable", ProfileManager.VERSION);
                message = th.getMessage();
                CrashlyticsWrapper.log(6, "HookActivityManagerNew", "doHookActivityClient failed!!!");
                CrashlyticsWrapper.logException(th);
            }
            LJII(message);
        }
    }
}
