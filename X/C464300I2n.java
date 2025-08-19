package X;

import android.app.Application;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.android.ManifestData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.Npth;
import com.bytedance.ies.safemode.SmartProtected.utils.logger.LLog;
import com.bytedance.ies.safemode.v3.LaunchInfo;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.reparo.IReparoConfig;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.legoImp.task.CleanCacheTask;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I2n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464300I2n implements C0HU8 {
    public static boolean LIZIZ;
    public static final Keva LIZJ;
    public static int LIZLLL;
    public final Application LIZ;

    static {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("fastboot", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        LIZJ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    public final void LIZLLL() {
        if (ToolUtils.isMainProcess(this.LIZ)) {
            Npth.registerCrashCallback(new ICrashCallback() { // from class: X.0I2l
                /* JADX WARN: Can't wrap try/catch for region: R(15:(3:73|12|(2:14|15))|18|(4:20|(1:22)|23|(3:25|(1:27)|28)(1:85))|29|(2:77|30)|(10:35|(2:37|(1:39)(1:80))|79|44|(2:46|(2:75|48))|69|51|(2:53|66)(7:54|71|55|(1:57)|58|(1:60)|61)|67|68)|40|43|44|(0)|69|51|(0)(0)|67|68) */
                /* JADX WARN: Code restructure failed: missing block: B:62:0x01b2, code lost:
                
                    r2 = th;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:63:0x01b3, code lost:
                
                    r9 = null;
                 */
                /* JADX WARN: Removed duplicated region for block: B:46:0x0157  */
                /* JADX WARN: Removed duplicated region for block: B:53:0x0172  */
                /* JADX WARN: Removed duplicated region for block: B:54:0x0173 A[Catch: all -> 0x01b2, TRY_LEAVE, TryCatch #0 {all -> 0x01b2, blocks: (B:51:0x016c, B:54:0x0173), top: B:69:0x016c }] */
                @Override // com.bytedance.crash.ICrashCallback
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onCrash(com.bytedance.crash.CrashType r19, java.lang.String r20, java.lang.Thread r21) {
                    /*
                        Method dump skipped, instructions count: 505
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C464280I2l.onCrash(com.bytedance.crash.CrashType, java.lang.String, java.lang.Thread):void");
                }
            }, CrashType.ALL);
        }
    }

    @Override // X.C0HU8
    public final void LIZJ() {
        C1G7A.LIZ().getClass();
        C1G7A.LJIIJ = 0L;
        C1G7A c1g7aLIZ = C1G7A.LIZ();
        final Application application = this.LIZ;
        c1g7aLIZ.LIZIZ(new IReparoConfig(application) { // from class: X.0Hjg
            public final Application LIZ;

            @Override // com.bytedance.reparo.IReparoConfig
            public final boolean enable() {
                return true;
            }

            @Override // com.bytedance.reparo.IReparoConfig
            public final Application getApplication() {
                return this.LIZ;
            }

            @Override // com.bytedance.reparo.IReparoConfig
            public final String getChannel() {
                return AppContextManager.INSTANCE.getChannel();
            }

            @Override // com.bytedance.reparo.IReparoConfig
            public final boolean isMainProcess() {
                return C452150HhS.LIZLLL(this.LIZ);
            }

            @Override // com.bytedance.reparo.IReparoConfig
            public final String getAppId() {
                return String.valueOf(AppContextManager.INSTANCE.getAppId());
            }

            @Override // com.bytedance.reparo.IReparoConfig
            public final String getDeviceId() {
                String serverDeviceId = AppLog.getServerDeviceId();
                Intrinsics.checkNotNullExpressionValue(serverDeviceId, "getServerDeviceId(...)");
                return serverDeviceId;
            }

            @Override // com.bytedance.reparo.IReparoConfig
            public final String getUpdateVersionCode() {
                try {
                    return String.valueOf(ManifestData.getInt(this.LIZ, "UPDATE_VERSION_CODE"));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fas.fas21", "guvecod", "java/lang/Exception", ProfileManager.VERSION);
                    LLog.LIZJ("FastBootReparoConfig", e, "getUpdateVersionCode failed:", new Object[0]);
                    return "";
                }
            }

            {
                Intrinsics.checkNotNullParameter(application, "mApplication");
                this.LIZ = application;
            }

            @Override // com.bytedance.reparo.IReparoConfig
            public final String executePatchRequest(int i, String url, byte[] localPatchInfoBytes, String contentType) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(localPatchInfoBytes, "localPatchInfoBytes");
                Intrinsics.checkNotNullParameter(contentType, "contentType");
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("deviceId is ");
                    sb.append(AppLog.getServerDeviceId());
                    LLog.LIZ("FastBootReparoConfig", StringBuilderCache.release(sb), new Object[0]);
                    if (!TextUtils.isEmpty(AppLog.getServerDeviceId())) {
                        String strExecutePost = NetworkUtils.executePost(i, url, localPatchInfoBytes, NetworkUtils.CompressType.GZIP, contentType);
                        if (C464300I2n.LIZIZ) {
                            HashMap<String, Long> mapLIZ = C464330I2q.LIZ(this.LIZ);
                            C0HU8 c0hu8 = C464250I2i.LJFF;
                            if (c0hu8 != null) {
                                c0hu8.LIZ(mapLIZ);
                            }
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            if (jCurrentTimeMillis2 <= 3500) {
                                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                QmiHandler.setName2(transmitHandler, "FastBootReparoConfig_executePatchRequest");
                                transmitHandler.postDelayed(new Runnable() { // from class: X.0Hjf
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_exit(0);
                                        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
                                    }
                                }, 3500 - jCurrentTimeMillis2);
                            } else {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_exit(0);
                                throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
                            }
                        }
                        return strExecutePost;
                    }
                    if (C464300I2n.LIZIZ) {
                        HashMap<String, Long> mapLIZ2 = C464330I2q.LIZ(this.LIZ);
                        C0HU8 c0hu82 = C464250I2i.LJFF;
                        if (c0hu82 != null) {
                            c0hu82.LIZ(mapLIZ2);
                        }
                        long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                        if (jCurrentTimeMillis3 <= 3500) {
                            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler2, "FastBootReparoConfig_executePatchRequest");
                            transmitHandler2.postDelayed(new Runnable() { // from class: X.0Hjf
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_exit(0);
                                    throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
                                }
                            }, 3500 - jCurrentTimeMillis3);
                            return null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_exit(0);
                        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
                    }
                    return null;
                } catch (Throwable th) {
                    if (C464300I2n.LIZIZ) {
                        HashMap<String, Long> mapLIZ3 = C464330I2q.LIZ(this.LIZ);
                        C0HU8 c0hu83 = C464250I2i.LJFF;
                        if (c0hu83 != null) {
                            c0hu83.LIZ(mapLIZ3);
                        }
                        long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis;
                        if (jCurrentTimeMillis4 <= 3500) {
                            TransmitHandler transmitHandler3 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler3, "FastBootReparoConfig_executePatchRequest");
                            transmitHandler3.postDelayed(new Runnable() { // from class: X.0Hjf
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_exit(0);
                                    throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
                                }
                            }, 3500 - jCurrentTimeMillis4);
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_exit(0);
                            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
                        }
                    }
                    throw th;
                }
            }
        });
        LLog.LIZ("FastBootCallback", "applyForPatch...", new Object[0]);
        C1G7A.LIZ().LJ();
        LIZIZ = true;
        LuckyDogSDK.clearLocalStorage();
    }

    public C464300I2n(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.LIZ = application;
    }

    @Override // X.C0HU8
    public final void LIZ(HashMap<String, Long> map) {
        try {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
            if (map != null) {
                for (Map.Entry<String, Long> entry : map.entrySet()) {
                    String key = entry.getKey();
                    long jLongValue = entry.getValue().longValue();
                    LLog.LIZ("FastBootCallback", key + " = " + jLongValue, new Object[0]);
                    eventMapBuilderNewBuilder.appendParam(key, jLongValue);
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("fastboot_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.fastboot.FastBootCallback", "com.ss.android.ugc.aweme.fastboot.FastBootCallback", "onCostTime", "(Ljava/util/HashMap;)V", "0");
            MobClickHelper.flush();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fas.fas26", "onCostTime", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.LIZJ("FastBootCallback", th, "MobClickHelper onCostTime fastboot_event", new Object[0]);
        }
    }

    @Override // X.C0HU8
    public final void LIZIZ(List<LaunchInfo> list) {
        Integer numValueOf;
        try {
            LLog.LIZ("FastBootCallback", "onLaunchCrash: " + list, new Object[0]);
            if (list != null && (numValueOf = Integer.valueOf(list.size())) != null) {
                if (numValueOf.intValue() == 2) {
                    CleanCacheTask.a = true;
                } else if (numValueOf.intValue() != 3) {
                    numValueOf.intValue();
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fas.fas26", "onLaunchCrash", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.LIZJ("FastBootCallback", th, "MobClickHelper onLaunchCrash fastboot_event", new Object[0]);
        }
    }

    @Override // X.C0HU8
    public void onMobEvent(int i, int i2, Integer num, int i3, Integer num2, Integer num3, int i4, String str, String str2) {
        try {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_fastboot", i);
            eventMapBuilderNewBuilder.appendParam("enter_fast_boot_fix_success", i2);
            eventMapBuilderNewBuilder.appendParam("click_opt", num);
            eventMapBuilderNewBuilder.appendParam("click_opt_fix_success", i3);
            eventMapBuilderNewBuilder.appendParam("click_download", num2);
            eventMapBuilderNewBuilder.appendParam("click_download_fix_success", num3);
            eventMapBuilderNewBuilder.appendParam("fix_failed", i4);
            eventMapBuilderNewBuilder.appendParam("fix_failed_type", str);
            eventMapBuilderNewBuilder.appendParam("crash_stack", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("fastboot_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.fastboot.FastBootCallback", "com.ss.android.ugc.aweme.fastboot.FastBootCallback", "onMobEvent", "(IILjava/lang/Integer;ILjava/lang/Integer;Ljava/lang/Integer;ILjava/lang/String;Ljava/lang/String;)V", "0");
            MobClickHelper.flush();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fas.fas26", "ome", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.LIZJ("FastBootCallback", th, "MobClickHelper upload fastboot_event", new Object[0]);
        }
    }
}
