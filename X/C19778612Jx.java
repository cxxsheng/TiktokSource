package X;

import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.appdownloader.downloader.BdpDownloaderService;
import com.bytedance.bdp.app.miniapp.appdownloader.listener.BdpDownloadResponse;
import com.bytedance.bdp.app.miniapp.appdownloader.task.BdpDownloadTask;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.12Jx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19778612Jx implements InterfaceC19778512Jw {
    public InterfaceC19778512Jw LIZIZ;
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public final Map<Integer, InterfaceC19778512Jw> LIZJ = new ConcurrentHashMap();
    public final List<C12K6> LIZLLL = new CopyOnWriteArrayList();

    public final InterfaceC19778512Jw LIZIZ() {
        if (!this.LIZ.getAndSet(true)) {
            this.LIZIZ = ((BdpDownloaderService) BdpManager.getInst().getService(BdpDownloaderService.class)).createDefaultDownloader();
        }
        return this.LIZIZ;
    }

    @Override // X.InterfaceC19778512Jw
    public final void cancel(BdpDownloadTask bdpDownloadTask) {
        LIZJ(bdpDownloadTask).cancel(bdpDownloadTask);
    }

    @Override // X.InterfaceC19778512Jw
    public final void download(BdpDownloadTask bdpDownloadTask) {
        LIZJ(bdpDownloadTask).download(bdpDownloadTask);
    }

    @Override // X.InterfaceC19778512Jw
    public final void pause(BdpDownloadTask bdpDownloadTask) {
        LIZJ(bdpDownloadTask).pause(bdpDownloadTask);
    }

    @Override // X.InterfaceC19778512Jw
    public final void resume(BdpDownloadTask bdpDownloadTask) {
        LIZJ(bdpDownloadTask).resume(bdpDownloadTask);
    }

    @Override // X.InterfaceC19778512Jw
    public final void unsubscribe(BdpDownloadTask bdpDownloadTask) {
        LIZJ(bdpDownloadTask).unsubscribe(bdpDownloadTask);
    }

    @Override // X.InterfaceC19778512Jw
    public final BdpDownloadResponse getDownloadResponse(BdpDownloadTask bdpDownloadTask) {
        return LIZJ(bdpDownloadTask).getDownloadResponse(bdpDownloadTask);
    }

    @Override // X.InterfaceC19778512Jw
    public final void onAppDestroy(String str) {
        Iterator it = ((CopyOnWriteArrayList) this.LIZLLL).iterator();
        while (it.hasNext()) {
            InterfaceC19778512Jw interfaceC19778512Jw = (InterfaceC19778512Jw) it.next();
            if (interfaceC19778512Jw != null) {
                interfaceC19778512Jw.onAppDestroy(str);
            }
        }
        InterfaceC19778512Jw interfaceC19778512JwLIZIZ = LIZIZ();
        if (interfaceC19778512JwLIZIZ != null) {
            interfaceC19778512JwLIZIZ.onAppDestroy(str);
        }
    }

    @Override // X.InterfaceC19778512Jw
    public final void onAppPause(String str) {
        Iterator it = ((CopyOnWriteArrayList) this.LIZLLL).iterator();
        while (it.hasNext()) {
            InterfaceC19778512Jw interfaceC19778512Jw = (InterfaceC19778512Jw) it.next();
            if (interfaceC19778512Jw != null) {
                interfaceC19778512Jw.onAppPause(str);
            }
        }
        InterfaceC19778512Jw interfaceC19778512JwLIZIZ = LIZIZ();
        if (interfaceC19778512JwLIZIZ != null) {
            interfaceC19778512JwLIZIZ.onAppPause(str);
        }
    }

    @Override // X.InterfaceC19778512Jw
    public final void onAppResume(String str) {
        Iterator it = ((CopyOnWriteArrayList) this.LIZLLL).iterator();
        while (it.hasNext()) {
            InterfaceC19778512Jw interfaceC19778512Jw = (InterfaceC19778512Jw) it.next();
            if (interfaceC19778512Jw != null) {
                interfaceC19778512Jw.onAppResume(str);
            }
        }
        InterfaceC19778512Jw interfaceC19778512JwLIZIZ = LIZIZ();
        if (interfaceC19778512JwLIZIZ != null) {
            interfaceC19778512JwLIZIZ.onAppResume(str);
        }
    }

    @Override // X.InterfaceC19778512Jw
    public final void onProcessDestroy(String str) {
        Iterator it = ((CopyOnWriteArrayList) this.LIZLLL).iterator();
        while (it.hasNext()) {
            InterfaceC19778512Jw interfaceC19778512Jw = (InterfaceC19778512Jw) it.next();
            if (interfaceC19778512Jw != null) {
                interfaceC19778512Jw.onProcessDestroy(str);
            }
        }
        InterfaceC19778512Jw interfaceC19778512JwLIZIZ = LIZIZ();
        if (interfaceC19778512JwLIZIZ != null) {
            interfaceC19778512JwLIZIZ.onProcessDestroy(str);
        }
    }

    public final InterfaceC19778512Jw LIZJ(BdpDownloadTask bdpDownloadTask) {
        InterfaceC19778512Jw interfaceC19778512Jw = (InterfaceC19778512Jw) ((ConcurrentHashMap) this.LIZJ).get(Integer.valueOf(bdpDownloadTask.LIZ()));
        InterfaceC19778512Jw interfaceC19778512Jw2 = interfaceC19778512Jw;
        if (interfaceC19778512Jw == null) {
            Iterator it = ((CopyOnWriteArrayList) this.LIZLLL).iterator();
            while (it.hasNext()) {
                C12K6 c12k6 = (C12K6) it.next();
                if (c12k6.intercept()) {
                    ((ConcurrentHashMap) this.LIZJ).put(Integer.valueOf(bdpDownloadTask.LIZ()), c12k6);
                    interfaceC19778512Jw2 = c12k6;
                }
            }
            return LIZIZ();
        }
        return interfaceC19778512Jw2;
    }

    @Override // X.InterfaceC19778512Jw
    public final String getDownloadStatus(String str) {
        if (!TextUtils.isEmpty(str)) {
            int iLIZIZ = C19778412Jv.LIZIZ(str);
            InterfaceC19778512Jw interfaceC19778512Jw = (InterfaceC19778512Jw) ((ConcurrentHashMap) this.LIZJ).get(Integer.valueOf(iLIZIZ));
            if (interfaceC19778512Jw != null) {
                return interfaceC19778512Jw.getDownloadStatus(str);
            }
        }
        if (!((CopyOnWriteArrayList) this.LIZLLL).isEmpty()) {
            Iterator it = ((CopyOnWriteArrayList) this.LIZLLL).iterator();
            while (it.hasNext()) {
                InterfaceC19778512Jw interfaceC19778512Jw2 = (InterfaceC19778512Jw) it.next();
                if (interfaceC19778512Jw2 != null) {
                    String downloadStatus = interfaceC19778512Jw2.getDownloadStatus(str);
                    if (!TextUtils.isEmpty(downloadStatus)) {
                        return downloadStatus;
                    }
                }
            }
        }
        InterfaceC19778512Jw interfaceC19778512JwLIZIZ = LIZIZ();
        if (interfaceC19778512JwLIZIZ != null) {
            return interfaceC19778512JwLIZIZ.getDownloadStatus(str);
        }
        return "";
    }

    @Override // X.InterfaceC19778512Jw
    public final void LIZ(BdpDownloadTask bdpDownloadTask, C12K0 c12k0) {
        LIZJ(bdpDownloadTask).LIZ(bdpDownloadTask, c12k0);
    }
}
