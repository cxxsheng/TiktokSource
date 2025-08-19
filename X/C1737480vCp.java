package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.depend.IDownloadDepend;

/* renamed from: X.0vCp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737480vCp {
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public boolean LJFF;
    public String LJI;
    public AbsDownloadListener LJII;
    public InterfaceC1737520vCt LJIIIIZZ;
    public IDownloadDepend LJIIIZ;
    public String LIZ = "scene-emoji";
    public int LJ = 3;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadInfo(downloadScene=");
        sb.append(this.LIZ);
        sb.append(", downloadUrl=");
        sb.append(this.LIZIZ);
        sb.append(", savePath=");
        sb.append(this.LIZJ);
        sb.append(", saveName=");
        sb.append(this.LIZLLL);
        sb.append(", retryCount=");
        sb.append(this.LJ);
        sb.append(", needZip=");
        sb.append(this.LJFF);
        sb.append(", unZipPath=");
        sb.append(this.LJI);
        sb.append(", downloadDependListener=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
