package X;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.appdownloader.listener.BdpDownloadResponse;
import com.bytedance.bdp.app.miniapp.appdownloader.task.BdpDownloadTask;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.AppTaskBuilder;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener;
import com.ss.android.socialbase.appdownloader.notification.DownloadNotificationListener;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.tt.miniapp.util.ProcessUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11dH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19586011dH implements InterfaceC19778512Jw {
    public final ConcurrentHashMap<BdpDownloadTask, C19577911by> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<BdpDownloadTask, C19577911by> LIZIZ = new ConcurrentHashMap<>();
    public final Object LIZJ = new Object();

    public IDownloadListener LIZIZ(BdpDownloadTask bdpDownloadTask, C12K0 c12k0) {
        throw null;
    }

    public AppTaskBuilder LIZLLL(BdpDownloadTask bdpDownloadTask, String str, String str2, String str3, JSONObject jSONObject, IDownloadListener iDownloadListener) {
        throw null;
    }

    @Override // X.InterfaceC19778512Jw
    public final void onAppPause(String str) {
    }

    @Override // X.InterfaceC19778512Jw
    public final void onAppResume(String str) {
    }

    public C19586011dH() {
        String fileProvider = BdpAppInfoUtil.getInstance().getFileProvider();
        if (!TextUtils.isEmpty(fileProvider)) {
            AppDownloader.getInstance().init(BdpBaseApp.getApplication(), fileProvider);
        }
        if (ProcessUtils.isMainProcess(BdpBaseApp.getApplication())) {
            Downloader.getInstance(BdpBaseApp.getApplication()).setDownloadInMultiProcess();
        }
    }

    @Override // X.InterfaceC19778512Jw
    public final void unsubscribe(BdpDownloadTask bdpDownloadTask) {
        LJFF(BdpBaseApp.getApplication(), bdpDownloadTask);
    }

    @Override // X.InterfaceC19778512Jw
    public final void cancel(BdpDownloadTask bdpDownloadTask) {
        Downloader.getInstance(BdpBaseApp.getApplication()).cancel(LJ(bdpDownloadTask));
    }

    @Override // X.InterfaceC19778512Jw
    public final void pause(BdpDownloadTask bdpDownloadTask) {
        Downloader.getInstance(BdpBaseApp.getApplication()).pause(LJ(bdpDownloadTask));
    }

    @Override // X.InterfaceC19778512Jw
    public final void resume(BdpDownloadTask bdpDownloadTask) {
        Downloader.getInstance(BdpBaseApp.getApplication()).resume(LJ(bdpDownloadTask));
    }

    public static int LJ(BdpDownloadTask bdpDownloadTask) {
        if (bdpDownloadTask == null) {
            return -1;
        }
        return AppDownloader.getInstance().getDownloadId(BdpBaseApp.getApplication(), bdpDownloadTask.c);
    }

    @Override // X.InterfaceC19778512Jw
    public final BdpDownloadResponse getDownloadResponse(BdpDownloadTask bdpDownloadTask) {
        DownloadInfo downloadInfo = Downloader.getInstance(BdpBaseApp.getApplication()).getDownloadInfo(LJ(bdpDownloadTask));
        if (downloadInfo != null) {
            return LIZJ(bdpDownloadTask, downloadInfo);
        }
        return null;
    }

    @Override // X.InterfaceC19778512Jw
    public final void onAppDestroy(String str) {
        ArrayList arrayList = new ArrayList();
        for (BdpDownloadTask bdpDownloadTask : this.LIZ.keySet()) {
            if (TextUtils.equals(bdpDownloadTask.n, str)) {
                arrayList.add(bdpDownloadTask);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            LJFF(BdpBaseApp.getApplication(), (BdpDownloadTask) it.next());
        }
    }

    @Override // X.InterfaceC19778512Jw
    public final void onProcessDestroy(String str) {
        ArrayList arrayList = new ArrayList();
        for (BdpDownloadTask bdpDownloadTask : this.LIZ.keySet()) {
            if (TextUtils.equals(bdpDownloadTask.o, str)) {
                arrayList.add(bdpDownloadTask);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            LJFF(BdpBaseApp.getApplication(), (BdpDownloadTask) it.next());
        }
    }

    @Override // X.InterfaceC19778512Jw
    public final String getDownloadStatus(String str) {
        if (TextUtils.isEmpty(str)) {
            return "unCreate";
        }
        switch (Downloader.getInstance(BdpBaseApp.getApplication()).getStatus(AppDownloader.getInstance().getDownloadId(BdpBaseApp.getApplication(), str))) {
        }
        return "unCreate";
    }

    @Override // X.InterfaceC19778512Jw
    public final void download(BdpDownloadTask bdpDownloadTask) throws JSONException {
        String str = bdpDownloadTask.c;
        final String str2 = bdpDownloadTask.d;
        String str3 = bdpDownloadTask.e;
        final int iLJ = LJ(bdpDownloadTask);
        final String appDownloadPath = AppDownloadUtils.getAppDownloadPath(BdpBaseApp.getApplication());
        final String validName = AppDownloadUtils.getValidName(str, str2, "application/vnd.android.package-archive");
        final Application application = BdpBaseApp.getApplication();
        DownloadNotificationListener downloadNotificationListener = new DownloadNotificationListener(application, iLJ, str2, appDownloadPath, validName) { // from class: X.11bw
            @Override // com.ss.android.socialbase.appdownloader.notification.DownloadNotificationListener, com.ss.android.socialbase.downloader.depend.AbsNotificationListener, com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                synchronized (DownloadComponentManager.getDownloadEngine()) {
                    super.onSuccessed(downloadInfo);
                }
            }
        };
        if (Downloader.getInstance(BdpBaseApp.getApplication()).canResume(iLJ)) {
            Downloader.getInstance(BdpBaseApp.getApplication()).resume(iLJ);
            C19577911by c19577911byRemove = this.LIZIZ.remove(bdpDownloadTask);
            if (c19577911byRemove != null) {
                Application application2 = BdpBaseApp.getApplication();
                if (this.LIZ.get(bdpDownloadTask) != c19577911byRemove) {
                    LJFF(application2, bdpDownloadTask);
                    int iLJ2 = LJ(bdpDownloadTask);
                    AppDownloader.getInstance().setAppDownloadEventListener(iLJ2, c19577911byRemove.LIZIZ);
                    Downloader.getInstance(application2).addMainThreadListener(iLJ2, c19577911byRemove.LIZ);
                    this.LIZ.put(bdpDownloadTask, c19577911byRemove);
                }
            }
            Downloader.getInstance(BdpBaseApp.getApplication()).addNotificationListener(iLJ, downloadNotificationListener);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("downloadUrl", str);
            jSONObject.put("isMiniApp", true);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.app16.dow.def56", "dow", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("BdpDownloaderImpl", e);
        }
        AppDownloader.getInstance().addDownloadTask(LIZLLL(bdpDownloadTask, str, str2, str3, jSONObject, downloadNotificationListener));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.11dI] */
    @Override // X.InterfaceC19778512Jw
    public final void LIZ(BdpDownloadTask bdpDownloadTask, final C12K0 c12k0) {
        C19577911by c19577911by = new C19577911by(LIZIZ(bdpDownloadTask, c12k0), new IAppDownloadEventListener() { // from class: X.11dI
            @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public final boolean installIntercept(boolean z) {
                return false;
            }

            @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public final void onAppDownloadCancel(DownloadInfo downloadInfo) {
            }

            @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public void onAppDownloadEvent(int i, String str, int i2, long j) {
            }

            @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public final String getNotifyProcessName() {
                this.b.getClass();
                return ProcessUtils.getCurProcessName(BdpBaseApp.getApplication());
            }

            @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public final void onAppInstalled(Context context, String str) {
                C12K0 c12k02 = c12k0;
                if (c12k02 != null) {
                    c12k02.LIZ(str);
                }
            }

            @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public final void onAppInstallError(int i, String str, String str2, String str3) {
                C12K0 c12k02 = c12k0;
                if (c12k02 != null) {
                    c12k02.LJI(str, str2, str3);
                }
            }
        });
        synchronized (this.LIZJ) {
            this.LIZIZ.put(bdpDownloadTask, c19577911by);
        }
    }

    public static BdpDownloadResponse LIZJ(BdpDownloadTask bdpDownloadTask, DownloadInfo downloadInfo) {
        if (bdpDownloadTask != null && downloadInfo != null) {
            BdpDownloadResponse bdpDownloadResponse = new BdpDownloadResponse();
            bdpDownloadResponse.a = bdpDownloadTask;
            bdpDownloadResponse.b = downloadInfo.getTotalBytes();
            bdpDownloadResponse.c = downloadInfo.getCurBytes();
            bdpDownloadResponse.d = downloadInfo.getDownloadProcess();
            JSONObject jSONObject = new JSONObject();
            JsonUtils.safePutObj(jSONObject, "real_downloader_name", "BdpDownloaderImpl");
            bdpDownloadResponse.e = jSONObject;
            return bdpDownloadResponse;
        }
        return null;
    }

    public final void LJFF(Context context, BdpDownloadTask bdpDownloadTask) {
        int iLJ = LJ(bdpDownloadTask);
        AppDownloader.getInstance().setAppDownloadEventListener(iLJ, null);
        C19577911by c19577911by = this.LIZ.get(bdpDownloadTask);
        if (c19577911by != null) {
            synchronized (this.LIZJ) {
                this.LIZ.remove(bdpDownloadTask);
            }
            Downloader.getInstance(context).removeMainThreadListener(iLJ, c19577911by.LIZ);
        }
    }
}
