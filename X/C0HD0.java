package X;

import android.app.servertransaction.ClientTransaction;
import android.app.servertransaction.ClientTransactionItem;
import android.app.servertransaction.LaunchActivityItem;
import android.app.servertransaction.ResumeActivityItem;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.model.PushCommonConfiguration;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.lancet.ProcessNameLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.camera.sdk.BuildConfig;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0HD0, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HD0 {
    public static int LJIIJ;
    public final C441420HCn LIZ;
    public final Context LIZIZ;
    public int LIZJ;
    public boolean LJ;
    public final List<Integer> LJII;
    public boolean LJIIIIZZ;
    public final Object LJIIIZ;
    public boolean LIZLLL = true;
    public String LJFF = "";
    public final C0HD1 LJI = new C0HD1();

    public final void LIZLLL() {
        this.LJ = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processLogEnd,mProcessStartInfo is ");
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LJI.LIZ()));
        C0HZA.LIZIZ("ActivityThreadHandler", StringBuilderCache.release(sb));
        if (!C441470HCs.LIZ(this.LIZIZ).LIZIZ().LIZ || !C441410HCm.LIZLLL(this.LIZIZ).LIZJ) {
            return;
        }
        final String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LJI.LIZ());
        if (C0HZA.LIZ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("processLogEnd: ");
            sb2.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            C0HZA.LJ("ActivityThreadHandler", StringBuilderCache.release(sb2));
        }
        ThreadPlus.submitRunnable(new Runnable() { // from class: X.0HCk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    synchronized (this.b.LJIIIZ) {
                        C441370HCi c441370HCi = new C441370HCi();
                        c441370HCi.LIZIZ = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                        c441370HCi.LIZJ = ToolUtils.LJFF();
                        C441360HCh.LIZIZ(this.b.LIZIZ).LIZLLL(c441370HCi);
                        this.b.LJIIIIZZ = true;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.ali19.mon.ActivityThreadHandler$3", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        });
    }

    public static int LIZIZ(Object obj) {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.ali19.mon.ActivityThreadHandler", "parseTransaction", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (!(obj instanceof ClientTransaction)) {
            return 0;
        }
        if (!(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C02OB.LIZIZ(ClientTransaction.class, new Class[0]), obj, new Object[0]) instanceof ResumeActivityItem)) {
            return 0;
        }
        return 3;
    }

    public final void LJ(Message message) {
        if (LJIIJ != 2) {
            return;
        }
        Object obj = message.obj;
        try {
            if (message.what == 113) {
                Field declaredField = obj.getClass().getDeclaredField("intent");
                declaredField.setAccessible(true);
                Intent intent = (Intent) declaredField.get(obj);
                C0HD1 c0hd1 = this.LJI;
                c0hd1.LJ = 3;
                c0hd1.LJFF = intent;
                LIZLLL();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.ali19.mon.ActivityThreadHandler", "prrec4", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LJFF(Message message) {
        if (LJIIJ != 1) {
            return;
        }
        try {
            Object obj = message.obj;
            int i = message.what;
            if (i == 114) {
                Field declaredField = obj.getClass().getDeclaredField("info");
                declaredField.setAccessible(true);
                this.LJI.LIZLLL = (ServiceInfo) declaredField.get(obj);
                return;
            }
            if (i == 115) {
                Field declaredField2 = obj.getClass().getDeclaredField("args");
                declaredField2.setAccessible(true);
                Intent intent = (Intent) declaredField2.get(obj);
                C0HD1 c0hd1 = this.LJI;
                c0hd1.LJFF = intent;
                c0hd1.LJ = 1;
                LIZLLL();
                return;
            }
            if (i == 121) {
                Field declaredField3 = obj.getClass().getDeclaredField("intent");
                declaredField3.setAccessible(true);
                Intent intent2 = (Intent) declaredField3.get(obj);
                C0HD1 c0hd12 = this.LJI;
                c0hd12.LJFF = intent2;
                c0hd12.LJ = 2;
                LIZLLL();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.ali19.mon.ActivityThreadHandler", "prser", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            LIZLLL();
        }
    }

    public final void LIZJ(Message message) {
        if (LJIIJ != 3) {
            return;
        }
        Object obj = message.obj;
        try {
            int i = message.what;
            if (i == 100) {
                Field declaredField = obj.getClass().getDeclaredField("intent");
                declaredField.setAccessible(true);
                Intent intent = (Intent) declaredField.get(obj);
                C0HD1 c0hd1 = this.LJI;
                c0hd1.LJ = 4;
                c0hd1.LJFF = intent;
                LIZLLL();
                return;
            }
            if (i == 159 && (obj instanceof ClientTransaction) && (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C02OB.LIZIZ(ClientTransaction.class, new Class[0]), obj, new Object[0]) instanceof ResumeActivityItem)) {
                Method declaredMethod = ClientTransaction.class.getDeclaredMethod("getCallbacks", new Class[0]);
                declaredMethod.setAccessible(true);
                for (ClientTransactionItem clientTransactionItem : (List) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, obj, new Object[0])) {
                    if (TextUtils.equals(clientTransactionItem.getClass().getCanonicalName(), LaunchActivityItem.class.getCanonicalName())) {
                        Field fieldLIZ = C02OA.LIZ(LaunchActivityItem.class, "mIntent");
                        Field fieldLIZ2 = C02OA.LIZ(LaunchActivityItem.class, "mInfo");
                        fieldLIZ.setAccessible(true);
                        fieldLIZ2.setAccessible(true);
                        Intent intent2 = (Intent) fieldLIZ.get(clientTransactionItem);
                        intent2.setExtrasClassLoader(C0HD0.class.getClassLoader());
                        C0HD1 c0hd12 = this.LJI;
                        c0hd12.LJ = 4;
                        c0hd12.LJFF = intent2;
                        LIZLLL();
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.ali19.mon.ActivityThreadHandler", "prac", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final void LIZ(Message message) {
        try {
            if (C0HZA.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleMessage:  ");
                sb.append(message.what);
                C0HZA.LIZIZ("ActivityThreadHandler", StringBuilderCache.release(sb));
            }
            if (this.LJ) {
                return;
            }
            if (this.LIZLLL) {
                if (!((ArrayList) this.LJII).contains(Integer.valueOf(message.what)) && ((ArrayList) this.LJI.LIZJ).size() < 10) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("handleMessage: ignore ");
                    sb2.append(message.what);
                    C0HZA.LIZIZ("ActivityThreadHandler", StringBuilderCache.release(sb2));
                    return;
                }
            }
            if (this.LIZLLL) {
                this.LIZLLL = false;
                this.LJI.LIZ = ToolUtils.LJFF();
                int i = message.what;
                if (i == 114) {
                    LJIIJ = 1;
                } else if (i == 113) {
                    LJIIJ = 2;
                } else if (i == 100) {
                    LJIIJ = 3;
                } else if (i == 159) {
                    LJIIJ = LIZIZ(message.obj);
                }
            }
            int i2 = this.LIZJ;
            if (i2 > 3) {
                C0HZA.LIZIZ("ActivityThreadHandler", "handleMessage: out LogNum");
                LIZLLL();
                return;
            }
            this.LIZJ = i2 + 1;
            if (TextUtils.isEmpty(this.LJFF)) {
                Context context = this.LIZIZ;
                String curProcessNameWithCache = ProcessNameLancet.getCurProcessNameWithCache();
                if (TextUtils.isEmpty(curProcessNameWithCache)) {
                    curProcessNameWithCache = ToolUtils.LJIIIIZZ(context);
                }
                this.LJFF = curProcessNameWithCache;
            }
            C0HD1 c0hd1 = this.LJI;
            c0hd1.LIZIZ = this.LJFF;
            ((ArrayList) c0hd1.LIZJ).add(message.toString());
            PushCommonConfiguration pushCommonConfiguration = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration();
            if (pushCommonConfiguration != null && !pushCommonConfiguration.mIPushCommonConfiguration.optActivityThreadHandlerGetScreenState()) {
                this.LJI.LJII = C0HD4.LIZ(this.LIZIZ);
            } else {
                this.LJI.LJII = 0;
            }
            int i3 = LJIIJ;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        this.LJI.LJ = 5;
                        return;
                    }
                    LIZJ(message);
                    C441420HCn c441420HCn = this.LIZ;
                    C0HD1 c0hd12 = this.LJI;
                    C0HD2 c0hd2 = new C0HD2(this);
                    if (c0hd12 == null) {
                        c441420HCn.getClass();
                        return;
                    } else {
                        c441420HCn.LIZIZ.b = c0hd2;
                        return;
                    }
                }
                LJ(message);
                return;
            }
            LJFF(message);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.ali19.mon.ActivityThreadHandler", "hme", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public C0HD0(Context context, C441420HCn c441420HCn) {
        ArrayList arrayList = new ArrayList();
        this.LJII = arrayList;
        this.LJIIIIZZ = false;
        this.LJIIIZ = new Object();
        this.LIZIZ = context;
        this.LIZ = c441420HCn;
        arrayList.add(100);
        arrayList.add(113);
        arrayList.add(114);
        arrayList.add(115);
        arrayList.add(Integer.valueOf(BuildConfig.VERSION_CODE));
        if (Build.VERSION.SDK_INT >= 28) {
            arrayList.add(159);
        }
    }
}
