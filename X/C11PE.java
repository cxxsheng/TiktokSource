package X;

import com.ss.android.download.api.model.DownloadShortInfo;
import kotlin.jvm.JvmStatic;

/* renamed from: X.11PE, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11PE {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(int i, DownloadShortInfo downloadShortInfo, C11PG c11pg) {
        long j;
        int i2;
        String str;
        boolean z;
        long j2 = -1;
        if (downloadShortInfo != null) {
            j = downloadShortInfo.currentBytes;
            j2 = downloadShortInfo.totalBytes;
        } else {
            j = -1;
        }
        if (downloadShortInfo != null) {
            i2 = downloadShortInfo.failStatus;
            str = downloadShortInfo.fileName;
            z = downloadShortInfo.onlyWifi;
        } else {
            i2 = 0;
            str = null;
            z = false;
        }
        c11pg.LIZ(new C11QX(i, j2, j, 0L, 0L, str, i2, z, null, null, 1816));
    }
}
