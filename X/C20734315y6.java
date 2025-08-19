package X;

import android.content.Context;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadScene;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15y6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20734315y6 implements InterfaceC20737215yZ {
    public static final C20734315y6 LIZ = new C20734315y6();
    public static final String LIZIZ = UGFileUtilsKt.getStorageDir("/share/multiImage", false);
    public static final Object LIZJ = new Object();

    public final Context LIZJ() {
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (appMonitor.getCurrentActivity() != null) {
            return appMonitor.getCurrentActivity();
        }
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    @Override // X.InterfaceC20737215yZ
    public final boolean LIZIZ(AbstractC20734715yA task) {
        boolean zCopyFile;
        Intrinsics.checkNotNullParameter(task, "task");
        if (!Intrinsics.areEqual(task.LJIIIIZZ.LIZIZ, C20737115yY.LIZ)) {
            return false;
        }
        String externalStorageDirectory = UGFileUtilsKt.getExternalStorageDirectory("/douyin", false);
        synchronized (LIZJ) {
            String str = task.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(externalStorageDirectory);
            sb.append(File.separator);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(System.currentTimeMillis());
            sb2.append(((C20734415y7) task).LJIIIZ);
            String strRelease = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("share_");
            sb3.append(DigestUtils.md5Hex(strRelease));
            sb3.append(".png");
            sb.append(StringBuilderCache.release(sb3));
            String strRelease2 = StringBuilderCache.release(sb);
            zCopyFile = UGFileUtilsKt.copyFile(str, strRelease2, UGPermissionsCert.LIZ.getProviderQrcodeCert());
            new File(str).setLastModified(System.currentTimeMillis());
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("copy isFinish: ");
            sb4.append(zCopyFile);
            sb4.append(" src file length: ");
            sb4.append(UGFileUtilsKt.fileLength(str, false));
            sb4.append(" dec file length: ");
            sb4.append(UGFileUtilsKt.fileLength(strRelease2, false));
            CrashlyticsWrapper.log(4, "DownLoadExecutor", StringBuilderCache.release(sb4));
        }
        return zCopyFile;
    }

    @Override // X.InterfaceC20737215yZ
    public final void LIZ(AbstractC20734715yA task, C20736215yP c20736215yP) {
        List<String> arrayList;
        Intrinsics.checkNotNullParameter(task, "task");
        ImageUrlStruct imageUrlStructLIZJ = task.LIZJ();
        String strLIZLLL = task.LIZLLL();
        if (Intrinsics.areEqual(strLIZLLL, "")) {
            c20736215yP.LJ(1, task);
            return;
        }
        AbsDownloadTask absDownloadTaskWith = DownloadServiceManager.INSTANCE.getDownloadService().with(strLIZLLL);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DigestUtils.md5Hex(strLIZLLL));
        sb.append(".temp");
        absDownloadTaskWith.name(StringBuilderCache.release(sb));
        absDownloadTaskWith.savePath(LIZIZ);
        absDownloadTaskWith.monitorScene("ug_image_share");
        absDownloadTaskWith.retryCount(task.LIZIZ);
        absDownloadTaskWith.subThreadListener(new C20735415yH(task, c20736215yP));
        absDownloadTaskWith.autoRemoveListener(true);
        if (imageUrlStructLIZJ != null) {
            List<String> list = imageUrlStructLIZJ.downloadUrlList;
            if (list == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
                arrayList = new ArrayList<>();
            }
            if (!arrayList.isEmpty()) {
                arrayList.remove(0);
            }
            absDownloadTaskWith.LIZJ(arrayList);
            absDownloadTaskWith.LJJIJIIJIL = task.LIZIZ;
        }
        absDownloadTaskWith.download(DownloadScene.IMAGE);
    }
}
