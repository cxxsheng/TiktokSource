package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15um, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20713715um {
    public final String LIZ;
    public int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public IDownloadListener LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20713715um)) {
            return false;
        }
        C20713715um c20713715um = (C20713715um) obj;
        return Intrinsics.areEqual(this.LIZ, c20713715um.LIZ) && this.LIZIZ == c20713715um.LIZIZ && Intrinsics.areEqual(this.LIZJ, c20713715um.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20713715um.LIZLLL) && this.LJ == c20713715um.LJ && Intrinsics.areEqual(this.LJFF, c20713715um.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        IDownloadListener iDownloadListener = this.LJFF;
        return iHashCode3 + (iDownloadListener != null ? iDownloadListener.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadData(url=");
        sb.append(this.LIZ);
        sb.append(", scene=");
        sb.append(this.LIZIZ);
        sb.append(", saveDir=");
        sb.append(this.LIZJ);
        sb.append(", fileName=");
        sb.append(this.LIZLLL);
        sb.append(", callbackOnMainThread=");
        sb.append(this.LJ);
        sb.append(", listener=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20713715um(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
        this.LIZIZ = 0;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = false;
        this.LJFF = null;
    }
}
