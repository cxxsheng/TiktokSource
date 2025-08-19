package X;

import Y.ARunnableS346S0100000_10;
import android.app.Application;
import android.app.servertransaction.ClientTransaction;
import android.app.servertransaction.ClientTransactionItem;
import android.app.servertransaction.LaunchActivityItem;
import android.app.servertransaction.ResumeActivityItem;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.alliance.base.component.PreLoadMainProcessProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0HVd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446260HVd extends AbstractC447610Ha8 {
    public static volatile C446260HVd h;
    public boolean a;
    public boolean b;
    public boolean c;
    public int d;
    public String e;
    public List<String> f = new ArrayList();
    public boolean g = false;

    public static C446260HVd LIZJ() {
        if (h == null) {
            synchronized (C446260HVd.class) {
                if (h == null) {
                    h = new C446260HVd();
                }
            }
        }
        return h;
    }

    public final boolean LJII() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[processIsStartByPreLaunch]curProcessStartComponentName：");
        sb.append(this.e);
        sb.append(" ");
        sb.append(PreLoadMainProcessProvider.class.getCanonicalName());
        C0HZA.LJI("FakeDauFixHelper", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(this.e) && this.e.endsWith(PreLoadMainProcessProvider.class.getCanonicalName())) {
            return true;
        }
        return false;
    }

    public final String LIZLLL(Intent intent) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            return component.toShortString();
        }
        return intent.getAction();
    }

    public final void LJIIIIZZ(Message message) {
        Object obj = message.obj;
        try {
            if (message.what == 113) {
                Field declaredField = obj.getClass().getDeclaredField("intent");
                declaredField.setAccessible(true);
                Intent intent = (Intent) declaredField.get(obj);
                C0HZA.LIZIZ("FakeDauFixHelper", "[processReceiver]intent:" + intent);
                LJ(2, LIZLLL(intent));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ug.exp.h.fak", "prrec4", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("FakeDauFixHelper", "error when processReceiver", th);
        }
    }

    public final void LJI(Message message) {
        Object obj = message.obj;
        try {
            int i = message.what;
            if (i == 100) {
                Field declaredField = obj.getClass().getDeclaredField("intent");
                declaredField.setAccessible(true);
                Intent intent = (Intent) declaredField.get(obj);
                C0HZA.LIZIZ("FakeDauFixHelper", "[processActivity]intent:" + intent);
                LJ(3, LIZLLL(intent));
                return;
            }
            if (i == 159 && (obj instanceof ClientTransaction) && (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C02ZK.LJ(ClientTransaction.class, "getLifecycleStateRequest", new Class[0]), obj, new Object[0]) instanceof ResumeActivityItem)) {
                Method declaredMethod = ClientTransaction.class.getDeclaredMethod("getCallbacks", new Class[0]);
                declaredMethod.setAccessible(true);
                for (ClientTransactionItem clientTransactionItem : (List) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, obj, new Object[0])) {
                    if (TextUtils.equals(clientTransactionItem.getClass().getCanonicalName(), LaunchActivityItem.class.getCanonicalName())) {
                        C0HZA.LIZIZ("FakeDauFixHelper", "[processActivity]ClientTransactionItem:" + clientTransactionItem);
                        Field fieldLIZLLL = C02ZK.LIZLLL(LaunchActivityItem.class, "mIntent");
                        Field fieldLIZLLL2 = C02ZK.LIZLLL(LaunchActivityItem.class, "mInfo");
                        fieldLIZLLL.setAccessible(true);
                        fieldLIZLLL2.setAccessible(true);
                        Intent intent2 = (Intent) fieldLIZLLL.get(clientTransactionItem);
                        intent2.setExtrasClassLoader(C446260HVd.class.getClassLoader());
                        C0HZA.LIZIZ("FakeDauFixHelper", "[processActivity]intent:" + intent2);
                        LJ(3, LIZLLL(intent2));
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ug.exp.h.fak", "prac", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("FakeDauFixHelper", "error when processActivity ", th);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final void LJIIIZ(Message message) {
        try {
            Object obj = message.obj;
            int i = message.what;
            if (i == 114) {
                Field declaredField = obj.getClass().getDeclaredField("info");
                declaredField.setAccessible(true);
                ServiceInfo serviceInfo = (ServiceInfo) declaredField.get(obj);
                C0HZA.LIZIZ("FakeDauFixHelper", "[processService]ServiceInfo:" + serviceInfo);
                LJ(1, serviceInfo.name);
                return;
            }
            if (i == 115) {
                Field declaredField2 = obj.getClass().getDeclaredField("args");
                declaredField2.setAccessible(true);
                Intent intent = (Intent) declaredField2.get(obj);
                C0HZA.LIZIZ("FakeDauFixHelper", "[processService]intent:" + intent);
                LJ(1, LIZLLL(intent));
                return;
            }
            if (i == 121) {
                Field declaredField3 = obj.getClass().getDeclaredField("intent");
                declaredField3.setAccessible(true);
                Intent intent2 = (Intent) declaredField3.get(obj);
                C0HZA.LIZIZ("FakeDauFixHelper", "[processService]intent:" + intent2);
                LJ(1, LIZLLL(intent2));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ug.exp.h.fak", "prser", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("FakeDauFixHelper", "error when processService", th);
        }
    }

    /* JADX WARN: Not initialized variable reg: 13, insn: 0x01b0: IPUT (r2v0 ?? I:boolean), (r13 I:X.0HVd) (LINE:34013616) X.0HVd.a boolean, block:B:28:0x018b */
    public final void LJ(int i, String str) {
        C446260HVd c446260HVd;
        try {
            Application application = C0HAY.LIZ;
            String strLJIIJ = ToolUtils.LJIIJ(application);
            boolean z = C441410HCm.LIZLLL(application).LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[onComponentLaunch]processName:");
            sb.append(strLJIIJ);
            sb.append(" startType:");
            sb.append(i);
            sb.append(" componentName:");
            sb.append(str);
            sb.append(" isFirstProcess:");
            sb.append(z);
            C0HZA.LIZIZ("FakeDauFixHelper", StringBuilderCache.release(sb));
            if (TextUtils.isEmpty(this.e)) {
                this.d = i;
                this.e = str;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (TextUtils.equals(strLJIIJ, "main")) {
                    if (z) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[onComponentLaunch]find main process start reason:");
                        sb2.append(this.e);
                        sb2.append(" disableTerminateInterceptComponentList#size:");
                        sb2.append(this.f.size());
                        C0HZA.LJI("FakeDauFixHelper", StringBuilderCache.release(sb2));
                        if (LJII() && !this.f.isEmpty()) {
                            C0HZA.LJI("FakeDauFixHelper", "[onComponentLaunch]trigger monitorComponentLaunch");
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("[monitorComponentLaunch]hasMonitorProcessLaunch:");
                            sb3.append(this.a);
                            C0HZA.LJI("FakeDauFixHelper", StringBuilderCache.release(sb3));
                            this.b = true;
                        }
                        LJFF(1, this.d, -1, this.e, null, null);
                    } else {
                        C440770HAa.LIZJ().LJ(new ARunnableS346S0100000_10(this, 15), 5000L);
                    }
                } else if (z) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("process_name", strLJIIJ);
                    jSONObject.put("pid", Process.myPid());
                    jSONObject.put("start_type", i);
                    jSONObject.put("start_component", str);
                    jSONObject.put("time_stamp", System.currentTimeMillis());
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("[onComponentLaunch]write cur process start reason to keva:");
                    sb4.append(jSONObject);
                    C0HZA.LJI("FakeDauFixHelper", StringBuilderCache.release(sb4));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("FakeDauFix_ProcessLaunchInfo", 1).storeString("first_process_launch_reason", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
                C0HZA.LJI("FakeDauFixHelper", "[disableMonitorProcessLaunchReason]");
                this.a = false;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("[onComponentLaunch]find start process component:");
                sb5.append(str);
                sb5.append(" timeCost:");
                sb5.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
                C0HZA.LJI("FakeDauFixHelper", StringBuilderCache.release(sb5));
                return;
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("[onComponentLaunch]processName:");
            sb6.append(strLJIIJ);
            sb6.append(" startType:");
            sb6.append(i);
            sb6.append(" componentName:");
            sb6.append(str);
            C0HZA.LJI("FakeDauFixHelper", StringBuilderCache.release(sb6));
            if (TextUtils.equals(strLJIIJ, "main") && this.f.contains(str)) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("[onComponentLaunch]set disableTerminateIntercept to true because ");
                sb7.append(str);
                C0HZA.LJI("FakeDauFixHelper", StringBuilderCache.release(sb7));
                this.g = true;
                C0HZA.LJI("FakeDauFixHelper", "[disableMonitorComponentLaunch]");
                this.b = false;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ug.exp.h.fak", "ocom2lau", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("[onComponentLaunch]exception:");
            sb8.append(th.getLocalizedMessage());
            C0HZA.LJ("FakeDauFixHelper", StringBuilderCache.release(sb8));
            C0HZA.LJI("FakeDauFixHelper", "[disableMonitorProcessLaunchReason]");
            c446260HVd.a = false;
            C0HZA.LJI("FakeDauFixHelper", "[disableMonitorComponentLaunch]");
            c446260HVd.b = false;
        }
    }

    @Override // X.AbstractC447610Ha8
    public final C447650HaC LIZIZ(Object obj, Method method, Object[] objArr) {
        C447650HaC c447650HaC = new C447650HaC();
        try {
            if ((this.b || this.a) && TextUtils.equals(method.getName(), "handleMessage")) {
                Message message = (Message) objArr[0];
                int i = message.what;
                if (i != 100) {
                    if (i != 121) {
                        if (i != 159) {
                            switch (i) {
                                case 113:
                                    C0HZA.LIZIZ("FakeDauFixHelper", "handleMessage:RECEIVER");
                                    LJIIIIZZ(message);
                                    break;
                                case 114:
                                    C0HZA.LIZIZ("FakeDauFixHelper", "handleMessage:CREATE_SERVICE");
                                    LJIIIZ(message);
                                    break;
                                case 115:
                                    C0HZA.LIZIZ("FakeDauFixHelper", "handleMessage:SERVICE_ARGS");
                                    LJIIIZ(message);
                                    break;
                                default:
                                    C0HZA.LIZIZ("FakeDauFixHelper", String.format("handleMessage:%s", Integer.valueOf(i)));
                                    break;
                            }
                            return c447650HaC;
                        }
                        C0HZA.LIZIZ("FakeDauFixHelper", "handleMessage:EXECUTE_TRANSACTION");
                        try {
                            Method methodLJIIIIZZ = C02ZK.LJIIIIZZ(ClientTransaction.class, "getLifecycleStateRequest", new Class[0]);
                            methodLJIIIIZZ.setAccessible(true);
                            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLJIIIIZZ, message.obj, new Object[0]) instanceof ResumeActivityItem) {
                                C0HZA.LIZIZ("FakeDauFixHelper", "handleMessage:EXECUTE_TRANSACTION-->LAUNCH_ACTIVITY");
                                LJI(message);
                                return c447650HaC;
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.ug.exp.h.fak", "pro3metinv1", "java/lang/Throwable", ProfileManager.VERSION);
                            C0HZA.LJFF("FakeDauFixHelper", "handleMessage:error when parse EXECUTE_TRANSACTION", th);
                            return c447650HaC;
                        }
                    } else {
                        C0HZA.LIZIZ("FakeDauFixHelper", "handleMessage:BIND_SERVICE");
                        LJIIIZ(message);
                        return c447650HaC;
                    }
                } else {
                    C0HZA.LIZIZ("FakeDauFixHelper", "handleMessage:LAUNCH_ACTIVITY");
                    LJI(message);
                    return c447650HaC;
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.ug.exp.h.fak", "pro3metinv1", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("FakeDauFixHelper", "error when handleMessage ", th2);
        }
        return c447650HaC;
    }

    public final void LJFF(final int i, final int i2, final int i3, final String str, final String str2, final String str3) {
        C0HZA.LJI("FakeDauFixHelper", "[onMainProcessStartEvent]finished main process start reason detect,report event after 5000ms");
        C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0HVf
            @Override // java.lang.Runnable
            public final void run() {
                C446260HVd c446260HVd = this.a;
                int i4 = i;
                int i5 = i2;
                String str4 = str;
                String str5 = str2;
                int i6 = i3;
                String str6 = str3;
                c446260HVd.getClass();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("start_source", i4);
                    jSONObject.put("main_process_start_type", i5);
                    jSONObject.put("main_process_start_component", str4);
                    jSONObject.put("first_process_name", str5);
                    jSONObject.put("first_process_start_type", i6);
                    jSONObject.put("first_process_start_component", str6);
                    jSONObject.put("has_foreground", C0HBG.LIZ().c);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("bdpush_main_process_start_reason", jSONObject, "com.bytedance.android.ug.expore.helper.FakeDauFixHelper", "com.bytedance.android.ug.expore.helper.FakeDauFixHelper", "lambda$onMainProcessStartEvent$1", "(IILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "0");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ug.exp.h.fak", "lammaiprsteve4", "java/lang/Throwable", ProfileManager.VERSION);
                    C0HZA.LJ("FakeDauFixHelper", "[onMainProcessStartEvent]exception:" + th.getLocalizedMessage());
                }
                C0HZA.LJI("FakeDauFixHelper", "[onMainProcessStartEvent]params:" + jSONObject);
            }
        }, 5000L);
    }
}
