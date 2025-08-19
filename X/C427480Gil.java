package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.io.File;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Gil, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C427480Gil {
    public static final String LIZ(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return "";
        }
        String savePath = downloadInfo.getSavePath();
        if (savePath != null && StringsKt__StringsJVMKt.endsWith$default(savePath, "/", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(downloadInfo.getSavePath());
            sb.append(downloadInfo.getName());
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(downloadInfo.getSavePath());
        sb2.append(File.separator);
        sb2.append(downloadInfo.getName());
        return StringBuilderCache.release(sb2);
    }
}
