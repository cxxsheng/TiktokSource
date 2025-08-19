package X;

import android.app.ActivityThread;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.lang.reflect.InvocationHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0ifS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1255510ifS implements InterfaceC1254220idN, InvocationHandler {
    public boolean a;
    public Object b;
    public final Map<String, List<AbstractC1254960ieZ>> c = new HashMap();
    public final List<InterfaceC1255550ifW> d = new ArrayList();
    public final boolean e = DeepLinkServiceImpl.LIZ().isEnableHookAMS();

    @Override // X.InterfaceC1254220idN
    public final boolean LIZ() {
        return this.e;
    }

    @Override // X.InterfaceC1254220idN
    public final void LJI() {
        ((ArrayList) this.d).remove(C1255490ifQ.LIZ);
    }

    @Override // X.InterfaceC1254220idN
    public final void LIZIZ() {
        Object obj;
        if (this.e && !this.a) {
            this.a = true;
            try {
                ActivityThread.currentActivityThread();
                int i = Build.VERSION.SDK_INT;
                if (i >= 29) {
                    obj = Reflect.on((Class<?>) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityTaskManager")).field("IActivityTaskManagerSingleton", new Class[0]).get();
                } else if (i > 25 || (i == 25 && Build.VERSION.PREVIEW_SDK_INT > 0)) {
                    obj = Reflect.on((Class<?>) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityManager")).field("IActivityManagerSingleton", new Class[0]).get();
                } else {
                    obj = Reflect.on((Class<?>) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityManagerNative")).field("gDefault", new Class[0]).get();
                }
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.util.Singleton").isInstance(obj)) {
                    Object obj2 = Reflect.on(obj).field("mInstance", new Class[0]).get();
                    if (obj2 != null || (obj2 = Reflect.on(obj).call(FetchV3Method.METHOD_GET).get()) != null) {
                        this.b = obj2;
                        Reflect.on(obj).set("mInstance", C621902Ny.LIZ(obj2, this));
                        CrashlyticsWrapper.log(4, "HookActivityManager", "Hook proxy ${gDefault} success!!!");
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hoo.act3.hoo2", "hoams", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.log(4, "HookActivityManager", "Hook proxy ${gDefault} failed!!!");
                CrashlyticsWrapper.logException(th);
            }
        }
    }

    @Override // X.InterfaceC1254220idN
    public final void LIZLLL(InterfaceC1255550ifW interfaceC1255550ifW) {
        ((ArrayList) this.d).add(interfaceC1255550ifW);
    }

    @Override // X.InterfaceC1254220idN
    public final void LJFF(C1255410ifI c1255410ifI) {
        List list = (List) ((HashMap) this.c).get("finishActivity");
        if (list == null) {
            return;
        }
        if (c1255410ifI == null) {
            list.clear();
        }
        list.remove(c1255410ifI);
    }

    @Override // X.InterfaceC1254220idN
    public final void LIZJ(String str, AbstractC1254960ieZ abstractC1254960ieZ) {
        List arrayList = (List) ((HashMap) this.c).get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            ((HashMap) this.c).put(str, arrayList);
        }
        arrayList.add(abstractC1254960ieZ);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x007f, code lost:
    
        r2 = r9.LIZIZ;
        r14 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009a A[Catch: all -> 0x0129, TRY_ENTER, TryCatch #3 {all -> 0x0129, blocks: (B:3:0x000b, B:5:0x0014, B:6:0x0017, B:8:0x0029, B:17:0x0048, B:18:0x0053, B:32:0x0088, B:36:0x009a, B:38:0x00ce, B:47:0x00ed, B:48:0x00f8, B:10:0x002f, B:11:0x0033, B:13:0x0039, B:15:0x0041, B:40:0x00d4, B:41:0x00d8, B:43:0x00de, B:45:0x00e6), top: B:59:0x000b, inners: #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00de A[Catch: all -> 0x00ec, TryCatch #4 {all -> 0x00ec, blocks: (B:40:0x00d4, B:41:0x00d8, B:43:0x00de, B:45:0x00e6), top: B:61:0x00d4, outer: #3 }] */
    @Override // java.lang.reflect.InvocationHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r16, java.lang.reflect.Method r17, java.lang.Object[] r18) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1255510ifS.invoke(java.lang.Object, java.lang.reflect.Method, java.lang.Object[]):java.lang.Object");
    }
}
