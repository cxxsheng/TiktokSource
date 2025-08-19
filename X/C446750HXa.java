package X;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.alliance.settings.AllianceMultiProcessLocalSetting;
import com.bytedance.alliance.settings.AllianceOnlineSettings;
import com.bytedance.alliance.utils.Utils;
import com.bytedance.common.model.ProcessEnum;
import com.bytedance.common.process.cross.CrossProcessHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HXa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446750HXa implements WeakHandler.IHandler, InterfaceC447150HYo {

    /* renamed from: m, reason: collision with root package name */
    public static volatile C446750HXa f1590m;
    public List<String> a;
    public AllianceMultiProcessLocalSetting b;
    public boolean c;
    public boolean d;
    public Context e;
    public List<C446770HXc> f;
    public Map<String, String> g;
    public boolean h;
    public WeakHandler i;
    public boolean k;
    public final AtomicBoolean j = new AtomicBoolean(false);
    public final boolean l = true;

    public static C446750HXa LIZJ() {
        if (f1590m == null) {
            synchronized (C446750HXa.class) {
                if (f1590m == null) {
                    f1590m = new C446750HXa();
                }
            }
        }
        return f1590m;
    }

    public final void LJIIIZ() {
        String strLLLFF = this.b.LLLFF();
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(strLLLFF)) {
            for (String str : strLLLFF.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                String[] strArrSplit = str.split(Constants.COLON_SEPARATOR);
                if (strArrSplit.length == 2) {
                    map.put(strArrSplit[0], String.valueOf(strArrSplit[1]));
                }
            }
        }
        this.g = map;
        LJII();
    }

    public final void LJII() throws NumberFormatException {
        long jElapsedRealtime;
        C0HTH.LIZ("ActivityWakeUpHelper", "refreshExpiredAid");
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((HashMap) this.g).entrySet()) {
            long j = Long.parseLong((String) entry.getValue());
            C443700HLh.LIZ.LIZLLL().getClass();
            if (PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mIsDebugMode) {
                jElapsedRealtime = ToolUtils.LJFF();
            } else {
                jElapsedRealtime = SystemClock.elapsedRealtime();
            }
            if (jElapsedRealtime - j > 86400000) {
                arrayList.add(entry.getKey());
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((HashMap) this.g).remove(it.next());
        }
    }

    public final void LJIIIIZZ() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        String strLLIIJI = this.b.LLIIJI();
        this.f = new ArrayList();
        if (!TextUtils.isEmpty(strLLIIJI)) {
            try {
                JSONArray jSONArray = new JSONArray(strLLIIJI);
                for (int i = 0; i < jSONArray.length(); i++) {
                    C446770HXc c446770HXc = new C446770HXc(jSONArray.optJSONObject(i));
                    if (c446770HXc.LIZJ != null) {
                        ((ArrayList) this.f).add(c446770HXc);
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.all.h.ActivityWakeUpHelper", "syncFromCache", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        LJIIIZ();
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[syncFromCache] cost：");
        sb.append(jUptimeMillis2 - jUptimeMillis);
        C0HTH.LIZ("ActivityWakeUpHelper", StringBuilderCache.release(sb));
    }

    public final void LJIIJ() throws NumberFormatException {
        LJII();
        Map<String, String> map = this.g;
        StringBuilder sb = new StringBuilder();
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb.append(entry.getKey());
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(entry.getValue());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        String string = sb.toString();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("sync data to cache: hasWakeUpPartnerMapStr is ");
        sb2.append(string);
        C0HTH.LIZ("ActivityWakeUpHelper", StringBuilderCache.release(sb2));
        this.b.LLLLL(string);
    }

    public final void LJIIJJI() throws JSONException, NumberFormatException {
        Intent intent;
        long jUptimeMillis = SystemClock.uptimeMillis();
        JSONArray jSONArray = new JSONArray();
        Iterator it = ((ArrayList) this.f).iterator();
        while (it.hasNext()) {
            C446770HXc c446770HXc = (C446770HXc) it.next();
            c446770HXc.getClass();
            JSONObject jSONObject = new JSONObject();
            if (TextUtils.isEmpty(c446770HXc.LIZIZ) && (intent = c446770HXc.LIZJ) != null) {
                c446770HXc.LIZIZ = intent.toUri(0);
            }
            try {
                jSONObject.put("pkg_name", c446770HXc.LIZ);
                jSONObject.put("uri", c446770HXc.LIZIZ);
                jSONObject.put("partner_name", c446770HXc.LIZLLL);
                jSONObject.put("strategy", c446770HXc.LJ);
                jSONObject.put("extraJson", c446770HXc.LJFF);
                jSONObject.put("is_installed_sdk", c446770HXc.LJI);
                jSONObject.put("type", c446770HXc.LJIIIZ);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.all.be.ActivityPartner", "tjob", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            jSONArray.put(jSONObject);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sync data to cache: toWakeupListStr is ");
        sb.append(jSONArray.toString());
        C0HTH.LIZ("ActivityWakeUpHelper", StringBuilderCache.release(sb));
        this.b.LLJJJ(jSONArray.toString());
        LJIIJ();
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[syncToCache] cost：");
        sb2.append(jUptimeMillis2 - jUptimeMillis);
        C0HTH.LIZ("ActivityWakeUpHelper", StringBuilderCache.release(sb2));
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message.what == 11031652) {
            LJ(((Integer) message.obj).intValue());
        }
    }

    public static IBinder LIZLLL(String str) {
        try {
            return (IBinder) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.ServiceManager").getDeclaredMethod("getService", String.class), null, new Object[]{str});
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.h.ActivityWakeUpHelper", "gser", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public final void LJI(final C446770HXc c446770HXc) throws NumberFormatException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onWakeUpSuccess:");
        sb.append(c446770HXc.LIZ);
        C0HTH.LIZ("ActivityWakeUpHelper", StringBuilderCache.release(sb));
        List<C446770HXc> list = this.f;
        if (list != null) {
            ((ArrayList) list).remove(c446770HXc);
        }
        LIZ(c446770HXc.LIZ, false);
        this.i.postDelayed(new Runnable() { // from class: X.0HXd
            public CallbackRunnable _d_p;
            public final /* synthetic */ String b = "dynamicHookStartActivity";
            public final /* synthetic */ String c = "";

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    this.d.LJIIJJI();
                    C446690HWu c446690HWu = new C446690HWu();
                    C446770HXc c446770HXc2 = c446770HXc;
                    c446690HWu.LIZ = c446770HXc2.LIZ;
                    c446690HWu.LIZLLL = c446770HXc2.LIZLLL;
                    JSONObject jSONObject = c446770HXc2.LJFF;
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                    }
                    jSONObject.put("wakeup_type", this.b);
                    jSONObject.put("cur_activity_name", this.c);
                    c446690HWu.LJIILLIIL = "hook_start_activity";
                    C0HLL c0hllLJII = C443700HLh.LIZ.LJII();
                    C446770HXc c446770HXc3 = c446770HXc;
                    ((C0HWL) c0hllLJII).LJIILLIIL(C0HWN.LIZJ(c446690HWu, c446770HXc3.LJ, "start_activity", c446770HXc3.LJII, c446770HXc3.LJIIIIZZ, c446770HXc3.LJI, jSONObject));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.all.h.ActivityWakeUpHelper$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    C0HTH.LIZIZ("ActivityWakeUpHelper", th.getMessage());
                }
            }
        }, 500L);
    }

    public final void LIZIZ(C446770HXc c446770HXc) throws JSONException, NumberFormatException {
        if (c446770HXc.LIZJ != null) {
            if (TextUtils.equals(c446770HXc.LJIIIZ, "static")) {
                if (!this.c) {
                    this.c = true;
                    this.b.LLLII();
                    CrossProcessHelper.getInstance().callMethod(ProcessEnum.MAIN, "hookStartActivity", null);
                }
            } else if (TextUtils.equals(c446770HXc.LJIIIZ, "dynamic") && !this.d) {
                this.d = true;
                this.b.LJJLJLI();
                CrossProcessHelper.getInstance().callMethod(ProcessEnum.MAIN, "hookStartActivity", null);
            }
            LJIIIIZZ();
            if (((ArrayList) this.f).contains(c446770HXc)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[addNewActivity]  mToWakeUpActivityPartnerList already exists");
                sb.append(c446770HXc.LIZ);
                sb.append("  not add");
                C0HTH.LIZ("ActivityWakeUpHelper", StringBuilderCache.release(sb));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("addNewActivity: ");
                sb2.append(c446770HXc.LIZ);
                sb2.append(" ");
                sb2.append(c446770HXc.LIZIZ);
                C0HTH.LIZ("ActivityWakeUpHelper", StringBuilderCache.release(sb2));
                ((ArrayList) this.f).add(c446770HXc);
            }
            LJIIJJI();
        }
    }

    public final void LJ(int i) {
        try {
            if (this.j.get()) {
                return;
            }
            if (i == 5) {
                C0HTH.LIZIZ("ActivityWakeUpHelper", "hook ActivityTaskManager timeout");
                return;
            }
            Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityTaskManager").getDeclaredField("IActivityTaskManagerSingleton");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            Field declaredField2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.util.Singleton").getDeclaredField("mInstance");
            declaredField2.setAccessible(true);
            final Object obj2 = declaredField2.get(obj);
            if (obj2 == null) {
                WeakHandler weakHandler = this.i;
                weakHandler.sendMessageDelayed(weakHandler.obtainMessage(11031652, Integer.valueOf(i + 1)), 1000L);
            } else {
                declaredField2.set(obj, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(ThreadMethodProxy.currentThread().getContextClassLoader(), new Class[]{GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.IActivityTaskManager")}, new InvocationHandler(obj2, this) { // from class: X.0HXb
                    public final Object a;
                    public final InterfaceC447150HYo b;

                    {
                        this.a = obj2;
                        this.b = this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
                    /* JADX WARN: Removed duplicated region for block: B:33:0x00ce  */
                    @Override // java.lang.reflect.InvocationHandler
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object invoke(java.lang.Object r18, java.lang.reflect.Method r19, java.lang.Object[] r20) {
                        /*
                            Method dump skipped, instructions count: 447
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C446760HXb.invoke(java.lang.Object, java.lang.reflect.Method, java.lang.Object[]):java.lang.Object");
                    }
                }));
                this.j.set(true);
                C0HTH.LIZ("ActivityWakeUpHelper", "success hook ActivityTaskManager");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.h.ActivityWakeUpHelper", "hookActivityTaskManager", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error when hook IActivityTaskManager for AssociationStartMonitor:");
            sb.append(th.getMessage());
            C0HTH.LIZIZ("ActivityWakeUpHelper", StringBuilderCache.release(sb));
        }
    }

    public final void LIZ(String str, boolean z) throws NumberFormatException {
        long jElapsedRealtime;
        if (this.g == null) {
            this.g = new HashMap();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Map<String, String> map = this.g;
        C443700HLh.LIZ.LIZLLL().getClass();
        if (PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mIsDebugMode) {
            jElapsedRealtime = ToolUtils.LJFF();
        } else {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        ((HashMap) map).put(str, String.valueOf(jElapsedRealtime));
        if (z) {
            LJIIJ();
        }
    }

    public final void LJFF(Context context, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[init] isMainProcess :");
        sb.append(z);
        C0HTH.LIZ("ActivityWakeUpHelper", StringBuilderCache.release(sb));
        if (ToolUtils.LJJIIZ(context)) {
            C0HTH.LIZ("ActivityWakeUpHelper", "[init] init on smp process , do nothing");
            return;
        }
        this.e = context;
        this.h = z;
        if (this.i == null) {
            WeakHandler weakHandler = new WeakHandler(C440770HAa.LIZJ().LIZIZ(), this);
            QmiHandler.setName2(weakHandler, "ActivityWakeUpHelper_init_mHandler");
            this.i = weakHandler;
        }
        if (this.b == null) {
            C0HLS c0hlsLJIIJJI = C443700HLh.LIZ.LJIIJJI();
            Context context2 = this.e;
            C0HWM c0hwm = (C0HWM) c0hlsLJIIJJI;
            if (context2 != null) {
                c0hwm.LIZ = context2;
            }
            this.b = (AllianceMultiProcessLocalSetting) C0HTK.LIZ(c0hwm.LIZ, AllianceMultiProcessLocalSetting.class);
        }
        if (this.h) {
            this.c = this.b.LLIIJLIL();
            this.d = this.b.LLFII();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[init] mEnableHookActivityTaskManager :");
            sb2.append(this.d);
            sb2.append(" mEnableHookStartActivity:");
            sb2.append(this.c);
            C0HTH.LIZ("ActivityWakeUpHelper", StringBuilderCache.release(sb2));
            if (this.d) {
                LJ(0);
            }
            if (!this.k) {
                AllianceOnlineSettings allianceOnlineSettingsLIZLLL = ((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZLLL(this.e);
                allianceOnlineSettingsLIZLLL.LJLLLL();
                this.a = Utils.LJIJI(allianceOnlineSettingsLIZLLL.LJZ());
            }
        }
        if (this.f == null || this.g == null) {
            LJIIIIZZ();
        }
        this.k = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0HXZ LJIIL(android.content.Context r18, java.util.Iterator<java.lang.String> r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 661
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C446750HXa.LJIIL(android.content.Context, java.util.Iterator):X.0HXZ");
    }
}
