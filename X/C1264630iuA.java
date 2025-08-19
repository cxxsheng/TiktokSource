package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.mira.Mira;
import com.bytedance.mira.MiraPluginEventListener;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.IFdCheck;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* renamed from: X.0iuA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1264630iuA {
    public static C1264630iuA LIZ;

    public C1264630iuA(Context context, File file) {
        if (!new File(file, "crash").exists()) {
            C1265440ivT.LJIILIIL = true;
        }
        synchronized (C1265010ium.class) {
            if (C1265010ium.LJ == null) {
                C1265010ium.LJ = new C1265010ium(context, file);
            }
        }
        C1264650iuC.LIZIZ("Crash_Init");
        C1265070ius.LJ(context, file);
        C1264650iuC.LIZIZ("Anr_Init");
        HandlerThreadC1252510iac.LJ().LJFF(0L, new Runnable() { // from class: X.0iuG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1265440ivT.LIZJ();
            }
        });
        C1260270in8.LJI.LIZ = true;
        HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0ivO
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r1v1, types: [X.0ixg] */
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                final C1265320ivH c1265320ivHLJ = C1265320ivH.LJ();
                if (c1265320ivHLJ != null) {
                    c1265320ivHLJ.LJIIZILJ();
                    if (c1265320ivHLJ.LIZ.size() > 0) {
                        if (C1265320ivH.LJII) {
                            c1265320ivHLJ.LJIILIIL();
                        }
                        if (C442860HIb.LJ(C1264990iuk.LJ())) {
                            HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0ivf
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1265460ivV value;
                                    C1265320ivH c1265320ivH = c1265320ivHLJ;
                                    c1265320ivH.getClass();
                                    try {
                                        if (c1265320ivH.LIZ.size() > 0) {
                                            HashMap map = new HashMap();
                                            for (Map.Entry<String, C1265460ivV> entry : c1265320ivH.LIZ.entrySet()) {
                                                if (entry != null && (value = entry.getValue()) != null && c1265320ivH.LJIIIIZZ(value) <= 0) {
                                                    map.put(value.LIZIZ, value.LIZJ);
                                                }
                                            }
                                            for (Map.Entry entry2 : map.entrySet()) {
                                                c1265320ivH.LJIILLIIL((String) entry2.getKey(), (String) entry2.getValue());
                                            }
                                        }
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.cr.up.NetworkDisasterManager", "checkNetworkRestore", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                }
                            });
                        }
                    }
                    File file2 = c1265320ivHLJ.LIZIZ;
                    if (file2 != null && !file2.exists()) {
                        try {
                            file2.createNewFile();
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.b.cr.uti.FileSystemUtils", "createNewFile", "java/io/IOException", ProfileManager.VERSION);
                        }
                    }
                    FileObserverC1265890iwC fileObserverC1265890iwC = c1265320ivHLJ.LJ;
                    if (fileObserverC1265890iwC != null) {
                        fileObserverC1265890iwC.startWatching();
                    }
                }
                C1264620iu9.LIZ();
                HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0H0L
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (C0H0M.LIZIZ == null) {
                            synchronized (C0H0M.class) {
                                if (C0H0M.LIZIZ == null) {
                                    C0H0M.LIZIZ = new C0H0M();
                                }
                            }
                        }
                        final C0H0M c0h0m = C0H0M.LIZIZ;
                        c0h0m.getClass();
                        Context contextLJ = C1264990iuk.LJ();
                        if (contextLJ != null) {
                            try {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(contextLJ, new BroadcastReceiver() { // from class: X.0GzO
                                    public AsyncContext _async_context;

                                    @Override // android.content.BroadcastReceiver
                                    public final void onReceive(Context context2, Intent intent) {
                                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                        try {
                                            LIZ(intent);
                                        } finally {
                                            CallbackContextCarrier.restore(zReplay);
                                        }
                                    }

                                    public final void LIZ(Intent intent) {
                                        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                                        LocationManagerLancet.dealWithLocationEnableChanged(intent);
                                        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                            PlayerJatoHelper.onReceiverReceive();
                                        }
                                        try {
                                            if ("android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
                                                int intExtra = intent.getIntExtra("level", 0);
                                                c0h0m.LIZ = (intExtra * 100) / intent.getIntExtra("scale", 100);
                                            }
                                        } catch (Exception e2) {
                                            CatcherTrace.reportThrowable(e2, "c.b.cr.tra8.BatteryTracker$1", "com_bytedance_crash_tracker_BatteryTracker$1__onReceive$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    }
                                }, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.cr.tra8.BatteryTracker", "regrec4", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    }
                });
                NativeBridge.LJJJJZI();
                NativeBridge.LJIILLIIL();
                try {
                    C1096890eXc.LIZ.add(new Object() { // from class: X.0ixp
                    });
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.cr.NpthCore", "initAsyncForCrash", "java/lang/Throwable", ProfileManager.VERSION);
                }
                try {
                    C1283780jP3.LIZ();
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.cr.NpthCore", "initAsyncForCrash", "java/lang/Throwable", ProfileManager.VERSION);
                }
                try {
                    C1266500ixB.LIZ = new Runnable() { // from class: X.0ixK
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ALog.syncFlush();
                        }
                    };
                    C1266500ixB.LIZIZ = new InterfaceC1266830ixi() { // from class: X.0ixd
                    };
                    C1266500ixB.LIZJ = new InterfaceC1266840ixj() { // from class: X.0ixe
                    };
                    if (C1266500ixB.LIZIZ != null && C1266500ixB.LIZ != null) {
                        C1264940iuf.LIZ = new InterfaceC1264960iuh() { // from class: X.0ivw
                            @Override // X.InterfaceC1264960iuh
                            public final void flush() {
                                try {
                                    Runnable runnable = C1266500ixB.LIZ;
                                    if (runnable != null) {
                                        runnable.run();
                                    }
                                } catch (Throwable th3) {
                                    CatcherTrace.reportThrowable(th3, "c.b.cr.alo.AlogManager$ExternalController", "flu", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }

                            @Override // X.InterfaceC1264960iuh
                            public final boolean isInit() {
                                try {
                                    if (C1266500ixB.LIZJ == null) {
                                        return false;
                                    }
                                    if (!ALog.isInitSuccess()) {
                                        return false;
                                    }
                                    return true;
                                } catch (Throwable th3) {
                                    CatcherTrace.reportThrowable(th3, "c.b.cr.alo.AlogManager$ExternalController", "isInit", "java/lang/Throwable", ProfileManager.VERSION);
                                    return false;
                                }
                            }

                            @Override // X.InterfaceC1264960iuh
                            public final List<String> LIZ(long j, String str) {
                                List<String> aLogFiles = null;
                                try {
                                    if (C1266500ixB.LIZIZ == null) {
                                        return null;
                                    }
                                    long j2 = j / 1000;
                                    aLogFiles = ALog.getALogFiles(str, null, j2 - 3600, j2);
                                    return aLogFiles;
                                } catch (Throwable th3) {
                                    CatcherTrace.reportThrowable(th3, "c.b.cr.alo.AlogManager$ExternalController", "col1", "java/lang/Throwable", ProfileManager.VERSION);
                                    return aLogFiles;
                                }
                            }
                        };
                    }
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.b.cr.NpthCore", "initAsyncForCrash", "java/lang/Throwable", ProfileManager.VERSION);
                }
                try {
                    if (C1264990iuk.LJ() != null) {
                        C1264970iui.LIZ(new File(C1264990iuk.LJFF(), "custom_tags"));
                        C1264970iui.LIZ(new File(C1264990iuk.LJFF(), "tags"));
                    }
                } catch (Throwable th4) {
                    CatcherTrace.reportThrowable(th4, "c.b.cr.NpthCore", "initAsyncForCrash", "java/lang/Throwable", ProfileManager.VERSION);
                }
                Pattern pattern = C1265370ivM.LIZ;
                try {
                    C1266550ixG.LIZIZ = true;
                } catch (Throwable th5) {
                    CatcherTrace.reportThrowable(th5, "c.b.cr.plu.plu5", "in", "java/lang/Throwable", ProfileManager.VERSION);
                }
                try {
                    C1266550ixG.LIZ = new C459590HtS();
                    C1266550ixG.LIZJ = new InterfaceC1266850ixk() { // from class: X.0ixf
                    };
                } catch (Throwable th6) {
                    CatcherTrace.reportThrowable(th6, "c.b.cr.plu.plu5", "in", "java/lang/Throwable", ProfileManager.VERSION);
                }
                final ?? r1 = new C1266820ixh() { // from class: X.0ixg
                };
                if (C1266550ixG.LIZJ != null) {
                    try {
                        Mira.registerPluginEventListener(new MiraPluginEventListener() { // from class: X.0ixH
                            @Override // com.bytedance.mira.MiraPluginEventListener
                            public final void onPluginLoaded(String str) {
                                getClass();
                                C1265370ivM.LIZLLL();
                            }

                            @Override // com.bytedance.mira.MiraPluginEventListener
                            public final void onPluginInstallResult(String str, boolean z) {
                                getClass();
                                C1265370ivM.LIZLLL();
                            }
                        });
                    } catch (Throwable th7) {
                        CatcherTrace.reportThrowable(th7, "c.b.cr.mir.NpthMiraApi", "registerMiraCallback", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                HandlerThreadC1252510iac.postDelayed(new Runnable() { // from class: X.0iwG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            C1265370ivM.LIZ();
                        } catch (Throwable th8) {
                            CatcherTrace.reportThrowable(th8, "c.b.cr.plu.PluginInfoManager$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                }, 1000L);
                if (C442860HIb.LJ(C1264990iuk.LJ())) {
                    HandlerThreadC1252510iac.postDelayed(new RunnableC1264640iuB(), 0L);
                }
                ServiceManager.registerService((Class<IFdCheck>) IFdCheck.class, new IFdCheck() { // from class: com.bytedance.crash.NpthCore$1
                    @Override // com.bytedance.services.apm.api.IFdCheck
                    public List<String> getFdList() {
                        return new ArrayList();
                    }
                });
                HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0itj
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ C1264350iti a = C1264350iti.LIZ;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.getClass();
                        try {
                            File fileLJFF = C1264990iuk.LJFF();
                            if (!new File(fileLJFF, "crash.deleted").exists()) {
                                FileUtils.deleteFile(new File(fileLJFF, "RuntimeContext"));
                                FileUtils.deleteFile(new File(fileLJFF, "ProcessTrack"));
                                FileUtils.deleteFile(new File(fileLJFF, "TrackInfo"));
                                FileUtils.deleteFile(new File(fileLJFF, "CrashCommonLog"));
                                FileUtils.deleteFile(new File(fileLJFF, "CrashLogJava"));
                                FileUtils.deleteFile(new File(fileLJFF, "CrashLogNative"));
                                FileUtils.deleteFile(new File(fileLJFF, "procanr"));
                                FileUtils.deleteFile(new File(fileLJFF, "configCrash"));
                                new File(fileLJFF, "crash.deleted").createNewFile();
                            }
                        } catch (Throwable th8) {
                            CatcherTrace.reportThrowable(th8, "c.b.cr.uti.NpthDiskMonitor", "cleanOldDir", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                });
            }
        });
        C1264650iuC.LIZIZ("DefaultWorkThread_Init");
    }
}
