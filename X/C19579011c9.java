package X;

import android.app.Application;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.appdownload.api.service.IAppDownloadService;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService;
import com.ss.android.ugc.aweme.ad.download.depend.DownloadConfigDepend;
import com.ss.android.ugc.aweme.download.component_api.service.IDownloadService;
import com.ss.android.ugc.aweme.download.impl.component_impl.DownloadServiceImpl;

/* renamed from: X.11c9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19579011c9 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0iFh] */
    public static void LIZ(Application application) {
        IDownloadService iDownloadServiceLJIIL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDownloadService.class, false);
        if (serviceFromMap != null) {
            iDownloadServiceLJIIL = (IDownloadService) serviceFromMap;
        } else {
            iDownloadServiceLJIIL = DownloadServiceImpl.LJIIL();
        }
        IAdAppDownloadService iAdAppDownloadServiceLJIIL = AppDownloadServiceDelegate.LJIIL();
        IAppDownloadService iAppDownloadServiceLJIIL = com.ss.android.ugc.appdownload.impl.AppDownloadServiceDelegate.LJIIL();
        if (iDownloadServiceLJIIL != 0) {
            iDownloadServiceLJIIL.LJI(application.getApplicationContext(), iAppDownloadServiceLJIIL.LJIIJJI(), new DownloadConfigDepend());
            if (ToolUtils.isMainProcess(application)) {
                iDownloadServiceLJIIL.LIZ(new InterfaceC1239550iFi() { // from class: X.0iFh
                });
            }
        }
        if (iAdAppDownloadServiceLJIIL != null) {
            iAdAppDownloadServiceLJIIL.init(application.getApplicationContext());
        }
        if (iAppDownloadServiceLJIIL != null) {
            iAppDownloadServiceLJIIL.init(application.getApplicationContext());
        }
    }
}
