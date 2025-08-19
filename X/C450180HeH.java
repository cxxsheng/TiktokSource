package X;

import android.app.Application;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.event.sync.SmpSignalReceiver;
import com.bytedance.push.settings.LocalSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hmf.tasks.Task;
import com.huawei.hms.kit.awareness.Awareness;
import com.huawei.hms.kit.awareness.barrier.AwarenessBarrier;
import com.huawei.hms.kit.awareness.barrier.BarrierQueryRequest;
import com.huawei.hms.kit.awareness.barrier.BarrierQueryResponse;
import com.huawei.hms.kit.awareness.barrier.BarrierUpdateRequest;
import com.huawei.hms.kit.awareness.barrier.ScreenBarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0HeH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C450180HeH extends AbstractC450020He1 {
    public final String c = "screen.status.signal.screen_unlock";
    public final String d = "screen.status.signal.screen_on";
    public final String e = "screen.status.signal.screen_off";

    public static long LJJIIZ(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101325, packageInfo)) {
            return packageInfo.firstInstallTime;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101325, packageInfo, objArr)) {
            return packageInfo.firstInstallTime;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "J");
        extraInfo.setHashTokenValue(1305255022);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long j = packageInfo.firstInstallTime;
        heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, Long.valueOf(j), extraInfo, true);
        return j;
    }

    @Override // X.AbstractC450020He1
    public final String LJJ() {
        return "hw_screen_status";
    }

    public static C450090He8 LJJIJIIJIL() {
        List<C450090He8> listLIZ;
        C0HZB.LIZIZ().getClass();
        C448350HbK c448350HbKLJJJJLL = C0HZB.LIZLLL().LJJJJLL();
        if (c448350HbKLJJJJLL != null && (listLIZ = c448350HbKLJJJJLL.LIZ()) != null) {
            for (C450090He8 c450090He8 : listLIZ) {
                if (TextUtils.equals(c450090He8.LIZ, "hw_screen_status")) {
                    return c450090He8;
                }
            }
            return null;
        }
        return null;
    }

    @Override // X.AbstractC450020He1
    public final void LJJIII() {
        super.LJJIII();
        if (Build.VERSION.SDK_INT >= 24 && C0HI4.LJIIIIZZ()) {
            C0HZB.LIZIZ().getClass();
            LocalSettings localSettingsLIZJ = C0HZB.LIZJ();
            boolean zLLJJIII = localSettingsLIZJ.LLJJIII();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[unregisterBarrier]hasBarrierHwAwarenessSignal:");
            sb.append(zLLJJIII);
            C0HZA.LIZIZ("HwDeviceScreenStatusReporter", StringBuilderCache.release(sb));
            if (zLLJJIII) {
                LJJIIZI(C0HAY.LIZ, this.d);
                LJJIIZI(C0HAY.LIZ, this.e);
                LJJIIZI(C0HAY.LIZ, this.c);
                localSettingsLIZJ.LLJJIJI(false);
            }
        }
    }

    @Override // X.AbstractC450020He1
    public final void LJJI(final Intent intent) {
        super.LJJI(intent);
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HeJ
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:14:0x0083  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 389
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC450200HeJ.run():void");
            }
        });
    }

    public static long LJJIJ(C450220HeL c450220HeL) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0HZB.LIZIZ().getClass();
        long jLLJLILLLLZIIL = C0HZB.LIZJ().LLJLILLLLZIIL();
        long j = jCurrentTimeMillis - jLLJLILLLLZIIL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[allowAddAwarenessBarrier]lastUnlockAwarenessTime:");
        sb.append(jLLJLILLLLZIIL);
        sb.append(" actualInterval:");
        sb.append(j);
        sb.append(" minSignalIntervalInMill:");
        sb.append(c450220HeL.LJII);
        C0HZA.LIZIZ("HwDeviceScreenStatusReporter", StringBuilderCache.release(sb));
        return c450220HeL.LJII - j;
    }

    public static boolean LJJIIJZLJL(C450220HeL c450220HeL) {
        C0HZA.LIZIZ("HwDeviceScreenStatusReporter", "[allowAddAwarenessBarrier]");
        Application application = C0HAY.LIZ;
        try {
            C0HZB.LIZIZ().getClass();
            if (!(!C0HZB.LIZJ().LJJIIZ())) {
                C0HZA.LJIIIZ("HwDeviceScreenStatusReporter", "[allowAddAwarenessBarrier]return false because enableAwarenessBarrier is false");
                return false;
            }
            long jLJJIIZ = LJJIIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(application.getApplicationContext().getPackageManager(), application.getPackageName(), 0));
            long jCurrentTimeMillis = System.currentTimeMillis() - jLJJIIZ;
            C0HZA.LIZIZ("HwDeviceScreenStatusReporter", "[allowAddAwarenessBarrier]app install time:" + jLJJIIZ + " appInstallDuration:" + jCurrentTimeMillis + " minInstallTimeInMill:" + c450220HeL.LJI);
            if (jCurrentTimeMillis < c450220HeL.LJI) {
                C0HZA.LJIIIZ("HwDeviceScreenStatusReporter", "[allowAddAwarenessBarrier]return false because appInstallTime<minInstallTimeInMill");
                return false;
            }
            if (c450220HeL.LJFF && PushServiceManager.get().getIAllianceService().isRiskDevice(application, c450220HeL.LJIIIIZZ)) {
                C0HZA.LJIIIZ("HwDeviceScreenStatusReporter", "[allowAddAwarenessBarrier]return false because cur is risk Device");
                return false;
            }
            C0HZA.LIZIZ("HwDeviceScreenStatusReporter", "[allowAddAwarenessBarrier]return true");
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.ev.sy.ada.HwDeviceScreenStatusReporter", "allowAddAwarenessBarrier", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("HwDeviceScreenStatusReporter", "[allowAddAwarenessBarrier]exception ", th);
            C0HZA.LJIIIZ("HwDeviceScreenStatusReporter", "[allowAddAwarenessBarrier]backup return false");
            return false;
        }
    }

    public final void LJJIIZI(Context context, final String str) {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[deleteBarrier]barrierLabel:");
            sb.append(str);
            C0HZA.LIZIZ("HwDeviceScreenStatusReporter", StringBuilderCache.release(sb));
            BarrierUpdateRequest.Builder builder = new BarrierUpdateRequest.Builder();
            builder.deleteBarrier(str);
            BarrierUpdateRequest barrierUpdateRequestBuild = builder.build();
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            Task<Void> taskUpdateBarriers = Awareness.getBarrierClient(context).updateBarriers(barrierUpdateRequestBuild);
            taskUpdateBarriers.addOnSuccessListener(new OnSuccessListener<Void>() { // from class: X.0HeW
                @Override // com.huawei.hmf.tasks.OnSuccessListener
                public final void onSuccess(Void r3) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[deleteBarrier]delete barrier success,barrierLabel:");
                    sb2.append(str);
                    C0HZA.LIZIZ("HwDeviceScreenStatusReporter", StringBuilderCache.release(sb2));
                    countDownLatch.countDown();
                }
            });
            taskUpdateBarriers.addOnFailureListener(new OnFailureListener() { // from class: X.0HeU
                @Override // com.huawei.hmf.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[deleteBarrier]delete barrier failed for ");
                    sb2.append(str);
                    sb2.append(" ");
                    C0HZA.LJFF("HwDeviceScreenStatusReporter", StringBuilderCache.release(sb2), exc);
                    countDownLatch.countDown();
                }
            });
            countDownLatch.await(5000L, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.ev.sy.ada.HwDeviceScreenStatusReporter", "deleteBarrier", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("error when deleteBarrier for ");
            sb2.append(str);
            sb2.append(" ,reason ");
            C0HZA.LJFF("HwDeviceScreenStatusReporter", StringBuilderCache.release(sb2), th);
        }
    }

    @Override // X.AbstractC450020He1
    public final void LJJII(String str, C450090He8 c450090He8) {
        super.LJJII(str, c450090He8);
        try {
            if (Build.VERSION.SDK_INT >= 24 && C0HI4.LJIIIIZZ()) {
                C450220HeL c450220HeL = new C450220HeL(c450090He8.LJ);
                if (!TextUtils.isEmpty(c450220HeL.LIZ) && c450220HeL.LIZIZ != null) {
                    String str2 = c450220HeL.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[startSignalReport]callbackIntent:");
                    sb.append(str2);
                    C0HZA.LIZIZ("HwDeviceScreenStatusReporter", StringBuilderCache.release(sb));
                    if (!LJJIIJZLJL(c450220HeL)) {
                        C0HZA.LJIIIZ("HwDeviceScreenStatusReporter", "[startSignalReport]do nothing because allowAddAwarenessBarrier is false");
                        LJJIII();
                        return;
                    }
                    long jLJJIJ = LJJIJ(c450220HeL);
                    if (jLJJIJ > 0) {
                        LJJIII();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[allowAddAwarenessBarrier]startSignalReportFromSignalCallback because cur hasBeenFrequencyControl,nextRegisterInterval:");
                        sb2.append(jLJJIJ);
                        C0HZA.LIZIZ("HwDeviceScreenStatusReporter", StringBuilderCache.release(sb2));
                        LJJIJL(this.b, c450090He8, jLJJIJ);
                        return;
                    }
                    Application application = C0HAY.LIZ;
                    Intent uri = Intent.parseUri(str2, 0);
                    uri.setPackage(application.getPackageName());
                    uri.setComponent(new ComponentName(application, (Class<?>) SmpSignalReceiver.class));
                    uri.putExtra("signal_name", "hw_screen_status");
                    uri.putExtra("trigger_scene", this.b);
                    for (String str3 : c450220HeL.LIZIZ) {
                        if (TextUtils.equals(str3, "screen_on")) {
                            LJJIIJ(application, this.d, ScreenBarrier.screenOn(), uri);
                        }
                        if (TextUtils.equals(str3, "screen_off")) {
                            LJJIIJ(application, this.e, ScreenBarrier.screenOff(), uri);
                        }
                        if (TextUtils.equals(str3, "unlock")) {
                            LJJIIJ(application, this.c, ScreenBarrier.screenUnlock(), uri);
                        }
                    }
                    return;
                }
                C0HZA.LIZIZ("HwDeviceScreenStatusReporter", "[startSignalReport]hwScreenStatusSignalExtraConfig is invalid,unregister all");
                LJJIII();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.ev.sy.ada.HwDeviceScreenStatusReporter", "startSignalReport", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[startSignalReport]error:");
            sb3.append(th.getLocalizedMessage());
            C0HZA.LJ("HwDeviceScreenStatusReporter", StringBuilderCache.release(sb3));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final void LJJIJL(final String str, final C450090He8 c450090He8, long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[startSignalReportFromSignalCallback]triggerScene:");
        sb.append(str);
        C0HZA.LIZIZ("HwDeviceScreenStatusReporter", StringBuilderCache.release(sb));
        try {
            C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0HeG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.c.LJJII(str, c450090He8);
                }
            }, j);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.ev.sy.ada.HwDeviceScreenStatusReporter", "startSignalReportFromSignalCallback", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("HwDeviceScreenStatusReporter", "[startSignalReportFromSignalCallback]exception ", th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIL(java.lang.String r15, java.lang.String r16, boolean r17) {
        /*
            r14 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[reportScreenStatusSignal]action:"
            r1.append(r0)
            r7 = r15
            r1.append(r7)
            java.lang.String r0 = " triggerScene:"
            r1.append(r0)
            r9 = r16
            r1.append(r9)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r5 = "HwDeviceScreenStatusReporter"
            X.C0HZA.LIZIZ(r5, r0)
            X.0He8 r8 = LJJIJIIJIL()
            r6 = r14
            if (r8 != 0) goto L30
            java.lang.String r0 = "[reportScreenStatusSignal]do nothing because signalReportConfig is null"
            X.C0HZA.LJIIIZ(r5, r0)
            r6.LJJIII()
            return
        L30:
            X.0HeL r13 = new X.0HeL
            java.util.Map<java.lang.String, java.lang.String> r0 = r8.LJ
            r13.<init>(r0)
            android.app.Application r4 = X.C0HAY.LIZ
            X.0HGl r0 = X.C442440HGl.LIZIZ()
            boolean r3 = r0.LIZJ(r4)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[reportScreenStatusSignal]unregisterForUnRiskSignal:"
            r1.append(r0)
            boolean r0 = r13.LJIIIZ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C0HZA.LIZIZ(r5, r0)
            boolean r0 = r13.LJIIIZ
            r2 = 0
            if (r0 == 0) goto L89
            java.lang.Boolean r0 = com.ss.android.message.util.ToolUtils.LJJII(r4)
            if (r3 == 0) goto L6a
            if (r0 == 0) goto L69
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L6a
        L69:
            r2 = 1
        L6a:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[reportScreenStatusSignal]curIsRiskSignal:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = " unregisterForUnRiskSignal:"
            r1.append(r0)
            boolean r0 = r13.LJIIJ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C0HZA.LIZIZ(r5, r0)
            if (r2 != 0) goto L8d
        L89:
            boolean r0 = r13.LJIIJ
            if (r0 == 0) goto L90
        L8d:
            r6.LJJIII()
        L90:
            if (r3 == 0) goto Lc4
            long r0 = r13.LIZJ
        L94:
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r2 = "[reportScreenStatusSignal]report signal after :"
            r4.append(r2)
            r4.append(r0)
            java.lang.String r2 = " killSelfDelayInMill:"
            r4.append(r2)
            long r2 = r13.LIZLLL
            r4.append(r2)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            X.C0HZA.LIZIZ(r5, r2)
            long r11 = java.lang.System.currentTimeMillis()
            X.0HAa r2 = X.C440770HAa.LIZJ()
            X.0HeM r5 = new X.0HeM
            r10 = r17
            r5.<init>(r6, r7, r8, r9, r10, r11, r13)
            r2.LJ(r5, r0)
            return
        Lc4:
            r0 = 0
            goto L94
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C450180HeH.LJJIJIL(java.lang.String, java.lang.String, boolean):void");
    }

    public final void LJJIIJ(Context context, final String str, AwarenessBarrier awarenessBarrier, Intent intent) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        try {
            final boolean[] zArr = {false};
            Task<BarrierQueryResponse> taskQueryBarriers = Awareness.getBarrierClient(context).queryBarriers(BarrierQueryRequest.forBarriers(str));
            taskQueryBarriers.addOnSuccessListener(new OnSuccessListener<BarrierQueryResponse>() { // from class: X.0HeR
                @Override // com.huawei.hmf.tasks.OnSuccessListener
                public final void onSuccess(BarrierQueryResponse barrierQueryResponse) {
                    boolean z;
                    Set<String> barrierLabels = barrierQueryResponse.getBarrierStatusMap().getBarrierLabels();
                    boolean[] zArr2 = zArr;
                    if (barrierLabels != null && !barrierLabels.isEmpty() && barrierLabels.contains(this.LIZJ.c)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zArr2[0] = z;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("query barrier success,curHasUnLockBarrier:");
                    sb.append(zArr[0]);
                    C0HZA.LIZIZ("HwDeviceScreenStatusReporter", StringBuilderCache.release(sb));
                    countDownLatch.countDown();
                }
            });
            taskQueryBarriers.addOnFailureListener(new OnFailureListener() { // from class: X.0Heb
                @Override // com.huawei.hmf.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    C0HZA.LIZIZ("HwDeviceScreenStatusReporter", "query barrier failed");
                    countDownLatch.countDown();
                }
            });
            countDownLatch.await(5000L, TimeUnit.MILLISECONDS);
            if (zArr[0]) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("do nothing because cur has barrier:");
                sb.append(str);
                C0HZA.LIZIZ("HwDeviceScreenStatusReporter", StringBuilderCache.release(sb));
                return;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.ev.sy.ada.HwDeviceScreenStatusReporter", "curHasBarrier", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("HwDeviceScreenStatusReporter", "[curHasBarrier]exception ", th);
        }
        PendingIntent broadcast = PendingIntent.getBroadcast(context, (int) (System.currentTimeMillis() % 2147483647L), intent, 134217728);
        BarrierUpdateRequest.Builder builder = new BarrierUpdateRequest.Builder();
        builder.addBarrier(str, awarenessBarrier, broadcast);
        Task<Void> taskUpdateBarriers = Awareness.getBarrierClient(context).updateBarriers(builder.build());
        taskUpdateBarriers.addOnSuccessListener(new OnSuccessListener<Void>() { // from class: X.0Hea
            @Override // com.huawei.hmf.tasks.OnSuccessListener
            public final void onSuccess(Void r3) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[addAwarenessBarrier]add barrier success for ");
                sb2.append(str);
                C0HZA.LIZIZ("HwDeviceScreenStatusReporter", StringBuilderCache.release(sb2));
            }
        });
        taskUpdateBarriers.addOnFailureListener(new OnFailureListener() { // from class: X.0HeY
            @Override // com.huawei.hmf.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[addAwarenessBarrier]add barrier failed for ");
                sb2.append(str);
                sb2.append(" ");
                C0HZA.LJFF("HwDeviceScreenStatusReporter", StringBuilderCache.release(sb2), exc);
            }
        });
        C0HZB.LIZIZ().getClass();
        C0HZB.LIZJ().LLJJIJI(true);
    }
}
