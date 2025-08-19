package X;

import X.C12K2;
import X.C12S9;
import android.os.Bundle;
import android.util.ArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.appdownloader.listener.BdpDownloadResponse;
import com.bytedance.bdp.app.miniapp.appdownloader.task.BdpDownloadTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.12K3, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12K3 {
    public static volatile C19812312Ww LIZ;
    public static volatile C19778712Jy LIZIZ;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.12Jy] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.12Ww] */
    public static C12K7 LIZ(boolean z) {
        if (z) {
            if (LIZ == null) {
                synchronized (C12K3.class) {
                    if (LIZ == null) {
                        LIZ = new C12K7() { // from class: X.12Ww
                            public final ArrayMap<Integer, C12K5> LIZ = new ArrayMap<>();

                            @Override // X.InterfaceC19778512Jw
                            public final void cancel(final BdpDownloadTask bdpDownloadTask) {
                                BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.12Wz
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C12S9.LIZ().cancel(bdpDownloadTask);
                                    }
                                });
                            }

                            @Override // X.InterfaceC19778512Jw
                            public final void download(final BdpDownloadTask bdpDownloadTask) {
                                BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.12Wu
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C12S9.LIZ().download(bdpDownloadTask);
                                    }
                                });
                            }

                            @Override // X.InterfaceC19778512Jw
                            public final void onAppDestroy(final String str) {
                                BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.12X3
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C12S9.LIZ().onAppDestroy(str);
                                    }
                                });
                            }

                            @Override // X.InterfaceC19778512Jw
                            public final void onAppPause(final String str) {
                                BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.12X2
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C12S9.LIZ().onAppPause(str);
                                    }
                                });
                            }

                            @Override // X.InterfaceC19778512Jw
                            public final void onAppResume(final String str) {
                                BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.12X1
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C12S9.LIZ().onAppResume(str);
                                    }
                                });
                            }

                            @Override // X.InterfaceC19778512Jw
                            public final void onProcessDestroy(final String str) {
                                BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.12X0
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C12S9.LIZ().onProcessDestroy(str);
                                    }
                                });
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_clear(this.LIZ);
                            }

                            @Override // X.InterfaceC19778512Jw
                            public final void pause(final BdpDownloadTask bdpDownloadTask) {
                                BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.12Wx
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C12S9.LIZ().pause(bdpDownloadTask);
                                    }
                                });
                            }

                            @Override // X.InterfaceC19778512Jw
                            public final void resume(final BdpDownloadTask bdpDownloadTask) {
                                BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.12Wy
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C12S9.LIZ().resume(bdpDownloadTask);
                                    }
                                });
                            }

                            @Override // X.InterfaceC19778512Jw
                            public final void unsubscribe(final BdpDownloadTask bdpDownloadTask) {
                                BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.12Wv
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C12S9.LIZ().unsubscribe(bdpDownloadTask);
                                    }
                                });
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_remove(this.LIZ, Integer.valueOf(bdpDownloadTask.LIZ()));
                            }

                            @Override // X.InterfaceC19778512Jw
                            public final BdpDownloadResponse getDownloadResponse(BdpDownloadTask bdpDownloadTask) {
                                try {
                                    return C12S9.LIZ().getDownloadResponse(bdpDownloadTask);
                                } catch (IpcException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.app16.ip.dow34", "gdowres1", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
                                    BdpLogger.e("DownloadIpcBridge", "getDownloadResponse IPC fail", e);
                                    return null;
                                }
                            }

                            @Override // X.InterfaceC19778512Jw
                            public final String getDownloadStatus(String str) {
                                try {
                                    return C12S9.LIZ().getDownloadStatus(str);
                                } catch (IpcException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.app16.ip.dow34", "gdowsta", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
                                    BdpLogger.e("DownloadIpcBridge", "getDownloadResponse IPC fail", e);
                                    return "";
                                }
                            }

                            @Override // X.InterfaceC19778512Jw
                            public final void LIZ(final BdpDownloadTask bdpDownloadTask, final C12K0 c12k0) {
                                if (this.LIZ.containsKey(Integer.valueOf(bdpDownloadTask.LIZ()))) {
                                    unsubscribe(bdpDownloadTask);
                                }
                                final C12K2 c12k2 = new C12K2();
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.LIZ, Integer.valueOf(bdpDownloadTask.LIZ()), c12k2);
                                BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.bytedance.bdp.app.miniapp.appdownloader.ipc.DownloadIpcBridge$2
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C12S9.LIZ().subscribe(bdpDownloadTask, new IpcBaseCallback<Bundle>() { // from class: com.bytedance.bdp.app.miniapp.appdownloader.ipc.DownloadIpcBridge$2.1
                                            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                                            public void onResponse(int i, String str, Bundle bundle) {
                                                if (i == 0) {
                                                    C12K2 c12k22 = (C12K2) c12k2;
                                                    synchronized (c12k22.LIZ) {
                                                        c12k22.LIZ.notifyAll();
                                                    }
                                                    return;
                                                }
                                                if (i == 104) {
                                                    ((C12K2) c12k2).LIZ();
                                                    return;
                                                }
                                                if (bundle != null) {
                                                    bundle.setClassLoader(BdpDownloadResponse.class.getClassLoader());
                                                    switch (i) {
                                                        case 1:
                                                            c12k0.LIZLLL((BdpDownloadResponse) bundle.getParcelable("response"));
                                                            return;
                                                        case 2:
                                                            c12k0.LJ((BdpDownloadResponse) bundle.getParcelable("response"));
                                                            return;
                                                        case 3:
                                                            c12k0.LJIIIIZZ((BdpDownloadResponse) bundle.getParcelable("response"));
                                                            return;
                                                        case 4:
                                                            c12k0.LIZIZ((BdpDownloadResponse) bundle.getParcelable("response"));
                                                            return;
                                                        case 5:
                                                            c12k0.LJFF((BdpDownloadResponse) bundle.getParcelable("response"));
                                                            return;
                                                        case 6:
                                                            c12k0.LJII((BdpDownloadResponse) bundle.getParcelable("response"), bundle.getInt("errorCode"), bundle.getString("errorMessage"));
                                                            return;
                                                        case 7:
                                                            c12k0.LIZJ((BdpDownloadResponse) bundle.getParcelable("response"));
                                                            return;
                                                        case 8:
                                                            c12k0.LIZ(bundle.getString("package"));
                                                            return;
                                                        case 9:
                                                            c12k0.LJI(bundle.getString("originPackage"), bundle.getString("filePackage"), bundle.getString(MiPushMessage.KEY_EXTRA));
                                                            return;
                                                        default:
                                                            return;
                                                    }
                                                }
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("ipc fail, message=");
                                                sb.append(str);
                                                BdpLogger.e("DownloadIpcBridge", StringBuilderCache.release(sb));
                                            }
                                        });
                                    }
                                });
                                try {
                                    synchronized (c12k2.LIZ) {
                                        c12k2.LIZ.wait(1000L);
                                    }
                                } catch (InterruptedException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.app16.ip.syn15", "wasub1su", "java/lang/InterruptedException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                            }
                        };
                    }
                }
            }
            return LIZ;
        }
        if (LIZIZ == null) {
            synchronized (C12K3.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C12K7() { // from class: X.12Jy
                        @Override // X.InterfaceC19778512Jw
                        public final String getDownloadStatus(String str) {
                            return C12K4.LIZ.getDownloadStatus(str);
                        }

                        @Override // X.InterfaceC19778512Jw
                        public final void onAppDestroy(String str) {
                            C12K4.LIZ.onAppDestroy(str);
                        }

                        @Override // X.InterfaceC19778512Jw
                        public final void onAppPause(String str) {
                            C12K4.LIZ.onAppPause(str);
                        }

                        @Override // X.InterfaceC19778512Jw
                        public final void onAppResume(String str) {
                            C12K4.LIZ.onAppResume(str);
                        }

                        @Override // X.InterfaceC19778512Jw
                        public final void onProcessDestroy(String str) {
                            C12K4.LIZ.onProcessDestroy(str);
                        }

                        @Override // X.InterfaceC19778512Jw
                        public final void cancel(BdpDownloadTask bdpDownloadTask) {
                            C12K4.LIZ.LIZJ(bdpDownloadTask).cancel(bdpDownloadTask);
                        }

                        @Override // X.InterfaceC19778512Jw
                        public final void download(BdpDownloadTask bdpDownloadTask) {
                            C12K4.LIZ.LIZJ(bdpDownloadTask).download(bdpDownloadTask);
                        }

                        @Override // X.InterfaceC19778512Jw
                        public final BdpDownloadResponse getDownloadResponse(BdpDownloadTask bdpDownloadTask) {
                            return C12K4.LIZ.LIZJ(bdpDownloadTask).getDownloadResponse(bdpDownloadTask);
                        }

                        @Override // X.InterfaceC19778512Jw
                        public final void pause(BdpDownloadTask bdpDownloadTask) {
                            C12K4.LIZ.LIZJ(bdpDownloadTask).pause(bdpDownloadTask);
                        }

                        @Override // X.InterfaceC19778512Jw
                        public final void resume(BdpDownloadTask bdpDownloadTask) {
                            C12K4.LIZ.LIZJ(bdpDownloadTask).resume(bdpDownloadTask);
                        }

                        @Override // X.InterfaceC19778512Jw
                        public final void unsubscribe(BdpDownloadTask bdpDownloadTask) {
                            C12K4.LIZ.LIZJ(bdpDownloadTask).unsubscribe(bdpDownloadTask);
                        }

                        @Override // X.InterfaceC19778512Jw
                        public final void LIZ(BdpDownloadTask bdpDownloadTask, C12K0 c12k0) {
                            C12K4.LIZ.LIZJ(bdpDownloadTask).LIZ(bdpDownloadTask, c12k0);
                        }
                    };
                }
            }
        }
        return LIZIZ;
    }
}
