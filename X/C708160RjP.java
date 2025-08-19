package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0RjP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C708160RjP {
    public static final /* synthetic */ int LJIIJJI = 0;
    public int LIZ = 0;
    public int LIZIZ = 0;
    public int LIZJ = 0;
    public int LIZLLL = 0;
    public int LJ = 0;
    public int LJFF = 0;
    public String LJI = "";
    public final String LJII = null;
    public int LJIIIIZZ = 0;
    public String LJIIIZ = "";
    public int LJIIJ = 1;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhotoMvDownloadResult(mvTemplateListDownloadTime=");
        sb.append(this.LIZ);
        sb.append(", mvTemplateDownloadTime=");
        sb.append(this.LIZIZ);
        sb.append(", mvTemplateUsePreDownload=");
        sb.append(this.LIZJ);
        sb.append(", hotMusicListDownloadTime=");
        sb.append(this.LIZLLL);
        sb.append(", hotMusicListListSize=");
        sb.append(this.LJ);
        sb.append(", musicDownloadTime=");
        sb.append(this.LJFF);
        sb.append(", failedStep=");
        sb.append(this.LJIIIIZZ);
        sb.append(", failedReason=");
        sb.append(this.LJIIIZ);
        sb.append(", curStep=");
        sb.append(this.LJIIJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
