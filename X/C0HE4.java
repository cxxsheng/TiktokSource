package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0HE4, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HE4 {
    public long LIZ;
    public String LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public String LJ;
    public long LJFF;
    public int LJI;
    public int LJII;
    public Uri LJIIIIZZ;
    public String LJIIIZ;
    public long LJIIJ;
    public int LJIIJJI;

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
        sb.append(0L);
        sb.append(", fileSize=");
        sb.append(this.LJFF);
        sb.append(", width=");
        sb.append(this.LJI);
        sb.append(", height=");
        sb.append(this.LJII);
        sb.append(", musicType=");
        sb.append(0);
        sb.append(", uri=");
        sb.append(this.LJIIIIZZ);
        sb.append(", relativePath='");
        sb.append(this.LJIIIZ);
        sb.append('\'');
        sb.append(", dateToken=");
        sb.append(this.LJIIJ);
        sb.append(", orientation=");
        sb.append(this.LJIIJJI);
        sb.append(", resolution='");
        sb.append((String) null);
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
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
