package com.bytedance.android.gamecp.business.download.installstatus;

import X.C19545211Sd;
import X.C19547411Sz;
import X.C19719111yk;
import X.C19719211yl;
import X.InterfaceC19596711f0;
import X.RunnableC19719311ym;
import X.RunnableC19719511yo;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class InstallStatusMonitor implements InterfaceC19596711f0, Runnable, ByteXGenericLifecycleObserver {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f5397m = 0;
    public CallbackRunnable _d_p;
    public final FragmentActivity a;
    public final C19545211Sd b;
    public final C19719211yl c;
    public long d;
    public final TransmitHandler e;
    public boolean f;
    public volatile boolean g;
    public volatile boolean h;
    public int i;
    public final Lazy j;
    public final RunnableC19719511yo k;
    public volatile RunnableC19719311ym l;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            onForeground();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onBackground();
        }
    }

    public final void LJIIIIZZ() {
        if (this.h) {
            return;
        }
        GameCPLogger.LIZ("InstallStatusChecker", "stop check");
        this.h = true;
        cancelTask();
        this.a.getLifecycle().removeObserver(this);
    }

    public final void cancelTask() {
        if (this.c.LJI()) {
            RunnableC19719311ym runnableC19719311ym = this.l;
            if (runnableC19719311ym != null) {
                runnableC19719311ym.a = true;
                return;
            }
            return;
        }
        QmiHandler.removeCallbacks2(this.e, this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.h) {
            GameCPLogger.LIZ("InstallStatusChecker", "stop");
        } else {
            ((C19719111yk) this.j.getValue()).LIZIZ(this.f);
        }
    }

    public final boolean LJFF() {
        if (!this.c.LJII().isEmpty() && this.c.LJII().size() == this.c.LIZ().size() && this.c.LJ() > 0 && this.c.LIZLLL() > 0) {
            return false;
        }
        return true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onBackground() {
        this.g = false;
        this.f = false;
        GameCPLogger.LIZ("InstallStatusChecker", "应用退到后台");
        QmiHandler.removeCallbacks2(this.e, this.k);
        this.h = false;
        this.d = SystemClock.elapsedRealtime();
        cancelTask();
        if (LJFF()) {
            onError(0, "frequency config error", null, null);
        } else {
            ((C19719111yk) this.j.getValue()).LIZIZ(this.f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006f  */
    @androidx.lifecycle.OnLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_START)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onForeground() {
        /*
            r6 = this;
            r0 = 1
            r6.f = r0
            java.lang.String r1 = "InstallStatusChecker"
            java.lang.String r0 = "应用回到前台"
            com.bytedance.android.gamecp.base.log.GameCPLogger.LIZ(r1, r0)
            boolean r0 = r6.g
            if (r0 == 0) goto L24
            r0 = 0
            r6.g = r0
            java.lang.String r0 = "first "
            com.bytedance.android.gamecp.base.log.GameCPLogger.LIZ(r1, r0)
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r3 = r6.e
            X.11yo r2 = r6.k
            X.11yl r0 = r6.c
            long r0 = r0.LIZIZ()
            r3.postDelayed(r2, r0)
            return
        L24:
            boolean r0 = r6.h
            if (r0 == 0) goto L2e
            java.lang.String r0 = "stop onForeground"
            com.bytedance.android.gamecp.base.log.GameCPLogger.LIZ(r1, r0)
            return
        L2e:
            kotlin.Lazy r0 = r6.j
            java.lang.Object r5 = r0.getValue()
            X.11yk r5 = (X.C19719111yk) r5
            X.11ey r0 = r5.LJFF
            if (r0 == 0) goto L83
            java.lang.String r1 = r0.LIZ
        L3c:
            java.lang.String r0 = r5.LJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L6f
            android.content.Context r1 = r5.LIZLLL
            int r0 = r5.LIZJ
            X.11ey r4 = X.C19596411ex.LIZ(r0, r1)
            boolean r0 = r5.LIZJ(r4)
            if (r0 == 0) goto L57
            r5.LJFF = r4
            r5.LIZ(r4)
        L57:
            kotlin.Lazy r0 = r5.LJI
            java.lang.Object r3 = r0.getValue()
            X.11yp r3 = (X.InterfaceC19719611yp) r3
            java.lang.StringBuilder r2 = r5.LJII
            java.lang.StringBuilder r1 = r5.LJIIIIZZ
            int r0 = r5.LJIIJ
            boolean r0 = r3.LIZ(r4, r2, r1, r0)
            if (r0 == 0) goto L6f
        L6b:
            r6.LJIIIIZZ()
            return
        L6f:
            X.11f0 r3 = r5.LIZ
            java.lang.StringBuilder r0 = r5.LJII
            java.lang.String r2 = r0.toString()
            java.lang.StringBuilder r0 = r5.LJIIIIZZ
            java.lang.String r1 = r0.toString()
            int r0 = r5.LJIIJ
            r3.LIZLLL(r0, r2, r1)
            goto L6b
        L83:
            r1 = 0
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.download.installstatus.InstallStatusMonitor.onForeground():void");
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.11yo] */
    public InstallStatusMonitor(FragmentActivity activity, C19545211Sd downloadInfo) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        this.a = activity;
        this.b = downloadInfo;
        this.c = new SettingKey<C19719211yl>() { // from class: X.11yn
            {
                new C19719211yl(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, 5000L, 10, 140, CollectionsKt__CollectionsKt.listOf((Object[]) new Long[]{1000L, 15000L}), CollectionsKt__CollectionsKt.listOf((Object[]) new Long[]{120000L, Long.valueOf(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL)}), false);
                new C19719211yl(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, 5000L, 10, 140, CollectionsKt__CollectionsKt.listOf((Object[]) new Long[]{1000L, 15000L}), CollectionsKt__CollectionsKt.listOf((Object[]) new Long[]{120000L, Long.valueOf(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL)}), false);
            }
        }.getValue();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "InstallStatusMonitor_<init>_handler");
        this.e = transmitHandler;
        this.f = true;
        this.g = true;
        this.h = true;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 51));
        this.k = new Runnable() { // from class: X.11yo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.onError(0, "jump install fail", null, null);
            }
        };
    }

    @Override // X.InterfaceC19596711f0
    public final void LIZ(int i, String str, String str2) {
        GameCPLogger.LIZ("InstallStatusChecker", "触发了安装");
        LJIIIIZZ();
        LJI(i, "install_start", str, str2, null);
    }

    @Override // X.InterfaceC19596711f0
    public final void LIZIZ(int i, String str, String str2) {
        GameCPLogger.LIZ("InstallStatusChecker", "安装完成");
        LJIIIIZZ();
        LJI(i, "real_installed", str, str2, null);
    }

    @Override // X.InterfaceC19596711f0
    public final void LIZJ(int i, String str, String str2) {
        GameCPLogger.LIZ("InstallStatusChecker", "跳转去了应用商店");
        LJIIIIZZ();
        LJI(i, "appstore", str, str2, null);
    }

    @Override // X.InterfaceC19596711f0
    public final void LIZLLL(int i, String str, String str2) {
        GameCPLogger.LIZ("InstallStatusChecker", "回到了APP");
        LJIIIIZZ();
        LJI(i, "back_app", str, str2, null);
    }

    @Override // X.InterfaceC19596711f0
    public final void LJ(StringBuilder sb, StringBuilder sb2, int i) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        this.i++;
        cancelTask();
        String string6 = null;
        if (LJFF()) {
            if (sb != null) {
                string5 = sb.toString();
            } else {
                string5 = null;
            }
            if (sb2 != null) {
                string6 = sb2.toString();
            }
            onError(i, "frequency config error", string5, string6);
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.d;
        if (jElapsedRealtime < 0) {
            if (sb != null) {
                string4 = sb.toString();
            } else {
                string4 = null;
            }
            if (sb2 != null) {
                string6 = sb2.toString();
            }
            onError(i, "error time", string4, string6);
            return;
        }
        if (jElapsedRealtime > this.c.LJ()) {
            if (sb != null) {
                string3 = sb.toString();
            } else {
                string3 = null;
            }
            if (sb2 != null) {
                string6 = sb2.toString();
            }
            onError(i, "max time", string3, string6);
            return;
        }
        if (this.i > this.c.LIZJ()) {
            if (sb != null) {
                string2 = sb.toString();
            } else {
                string2 = null;
            }
            if (sb2 != null) {
                string6 = sb2.toString();
            }
            onError(i, "max scan cnt", string2, string6);
            return;
        }
        Iterator<T> it = this.c.LIZ().iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (jElapsedRealtime < ((Number) next).longValue()) {
                Long l = this.c.LJII().get(i2);
                if (l != null) {
                    long jLongValue = l.longValue();
                    if (this.c.LJI()) {
                        RunnableC19719311ym runnableC19719311ym = new RunnableC19719311ym(this);
                        this.l = runnableC19719311ym;
                        DownloadComponentManager.getInstance().submitScheduledTask(runnableC19719311ym, jLongValue);
                        return;
                    }
                    this.e.postDelayed(this, jLongValue);
                    return;
                }
            } else {
                i2 = i3;
            }
        }
        if (sb != null) {
            string = sb.toString();
        } else {
            string = null;
        }
        if (sb2 != null) {
            string6 = sb2.toString();
        }
        onError(i, "frequency time error", string, string6);
    }

    @Override // X.InterfaceC19596711f0
    public final void onError(int i, String str, String str2, String str3) {
        String str4 = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error: ");
        sb.append(str4);
        GameCPLogger.LIZ("InstallStatusChecker", StringBuilderCache.release(sb));
        LJIIIIZZ();
        if (str4 == null) {
            str4 = "unknown";
        }
        LJI(i, "error", str2, str3, str4);
    }

    public final void LJI(int i, String str, String str2, String str3, String str4) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str2 != null) {
            linkedHashMap.put("step_stay_stack", str2);
        }
        if (str3 != null) {
            linkedHashMap.put("step_stay_time", str3);
        }
        linkedHashMap.put("step_cnt", String.valueOf(i));
        if (str4 != null) {
            linkedHashMap.put("error_msg", str4);
        }
        linkedHashMap.put("time_spend", String.valueOf(SystemClock.elapsedRealtime() - this.d));
        C19547411Sz.LJIIJJI(this.b, str, linkedHashMap);
    }
}
