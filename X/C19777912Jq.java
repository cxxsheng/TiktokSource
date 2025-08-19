package X;

import android.util.SparseArray;
import com.bytedance.bdp.app.miniapp.appdownloader.task.BdpDownloadTask;
import com.bytedance.bdp.appbase.service.protocol.download.DownloadModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.12Jq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19777912Jq {
    public static final SparseArray<BdpDownloadTask> LIZ = new SparseArray<>();

    public static BdpDownloadTask LIZ(DownloadModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        String str = model.downloadUrl;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            int iLIZIZ = C19778412Jv.LIZIZ(model.downloadUrl);
            SparseArray<BdpDownloadTask> sparseArray = LIZ;
            BdpDownloadTask bdpDownloadTask = sparseArray.get(iLIZIZ);
            if (bdpDownloadTask == null) {
                BdpDownloadTask bdpDownloadTask2 = new BdpDownloadTask(model);
                sparseArray.put(iLIZIZ, bdpDownloadTask2);
                return bdpDownloadTask2;
            }
            return bdpDownloadTask;
        }
        return null;
    }
}
