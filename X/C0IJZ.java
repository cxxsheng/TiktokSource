package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0IJZ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IJZ {
    public long LIZ;
    public String LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public String LJ;
    public long LJFF;
    public long LJI;
    public int LJII;
    public int LJIIIIZZ;
    public Uri LJIIIZ;
    public String LJIIJ;
    public long LJIIJJI;
    public int LJIIL;
    public String LJIILIIL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdMediaItem{id=");
        sb.append(this.LIZ);
        sb.append(", name='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", modify=");
        sb.append(this.LIZJ);
        sb.append(", dateAdded=");
        sb.append(this.LIZLLL);
        sb.append(", mimeType='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append(", duration=");
        sb.append(this.LJFF);
        sb.append(", fileSize=");
        sb.append(this.LJI);
        sb.append(", width=");
        sb.append(this.LJII);
        sb.append(", height=");
        sb.append(this.LJIIIIZZ);
        sb.append(", musicType=");
        sb.append(0);
        sb.append(", uri=");
        sb.append(this.LJIIIZ);
        sb.append(", relativePath='");
        sb.append(this.LJIIJ);
        sb.append('\'');
        sb.append(", dateToken=");
        sb.append(this.LJIIJJI);
        sb.append(", orientation=");
        sb.append(this.LJIIL);
        sb.append(", resolution='");
        sb.append(this.LJIILIIL);
        sb.append('\'');
        sb.append(", album='");
        sb.append((String) null);
        sb.append('\'');
        sb.append(", artist='");
        sb.append((String) null);
        sb.append('\'');
        sb.append(", title='");
        sb.append((String) null);
        sb.append('\'');
        sb.append(", albumId=");
        sb.append(0L);
        sb.append(", bucketId=");
        sb.append(0L);
        sb.append(", bucketName=");
        sb.append((String) null);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
