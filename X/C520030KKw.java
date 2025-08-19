package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KKw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C520030KKw {
    public final DownloadInfo LIZ;
    public final String LIZIZ;
    public final BaseException LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C520030KKw() {
        this((DownloadInfo) null, (String) (0 == true ? 1 : 0), 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C520030KKw)) {
            return false;
        }
        C520030KKw c520030KKw = (C520030KKw) obj;
        return Intrinsics.areEqual(this.LIZ, c520030KKw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c520030KKw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c520030KKw.LIZJ);
    }

    public final int hashCode() {
        DownloadInfo downloadInfo = this.LIZ;
        int iHashCode = (downloadInfo == null ? 0 : downloadInfo.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        BaseException baseException = this.LIZJ;
        return iHashCode2 + (baseException != null ? baseException.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentImageDownloadEntity(entity=");
        sb.append(this.LIZ);
        sb.append(", path=");
        sb.append(this.LIZIZ);
        sb.append(", e=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C520030KKw(DownloadInfo downloadInfo, String str, int i) {
        this((i & 1) != 0 ? null : downloadInfo, (BaseException) null, (i & 2) != 0 ? null : str);
    }

    public C520030KKw(DownloadInfo downloadInfo, BaseException baseException, String str) {
        this.LIZ = downloadInfo;
        this.LIZIZ = str;
        this.LIZJ = baseException;
    }
}
