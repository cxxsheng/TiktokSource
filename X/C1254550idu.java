package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* renamed from: X.0idu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254550idu {
    public final String LIZ;
    public final String LIZIZ;
    public C1253720icZ LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Uri LJFF;
    public final long LJI;
    public final boolean LJII;
    public final Map<String, Object> LJIIIIZZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{jumpCertPair=");
        sb.append(this.LIZJ);
        sb.append(", fromScene=");
        sb.append(this.LIZLLL);
        sb.append(", targetPackageName=");
        sb.append(this.LJ);
        sb.append(", versionCode=");
        sb.append(this.LJI);
        sb.append(", os=");
        sb.append("android");
        sb.append(", bizData=");
        sb.append(this.LJIIIIZZ);
        sb.append(", productDiversion=");
        sb.append(this.LJII);
        sb.append(", androidIntentAction=");
        sb.append(this.LIZ);
        sb.append(", scheme=");
        sb.append(this.LIZIZ);
        sb.append(", openUrl=");
        sb.append(this.LJFF);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1254550idu(String str, String str2, C1253720icZ c1253720icZ, String str3, String str4, Uri uri, long j, boolean z, Map map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c1253720icZ;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = uri;
        this.LJI = j;
        this.LJII = z;
        this.LJIIIIZZ = map;
    }
}
