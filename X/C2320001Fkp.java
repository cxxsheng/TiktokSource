package X;

import android.app.PendingIntent;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Fkp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2320001Fkp {
    public final String LIZ;
    public int LIZIZ;
    public int LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public int LJI;
    public PendingIntent LJII;
    public Exception LJIIIIZZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MorpheusState{packageName='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", versionCode=");
        sb.append(this.LIZIZ);
        sb.append(", status=");
        sb.append(this.LIZJ);
        sb.append(", totalBytesToDownload=");
        sb.append(this.LIZLLL);
        sb.append(", bytesDownloaded=");
        sb.append(this.LJ);
        sb.append(", downloadTime=");
        sb.append(this.LJFF);
        sb.append(", errorCode=");
        sb.append(this.LJI);
        sb.append(", resolutionIntent=");
        sb.append(this.LJII);
        sb.append(", exception=");
        sb.append(this.LJIIIIZZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C2320001Fkp(String str, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
