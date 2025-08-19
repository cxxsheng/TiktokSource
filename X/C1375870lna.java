package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lna, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1375870lna {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final Bitmap LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final HashMap<String, Object> LJI;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C1375870lna() {
        int i = 0;
        this(i, i, null, 0 == true ? 1 : 0, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1375870lna)) {
            return false;
        }
        C1375870lna c1375870lna = (C1375870lna) obj;
        return this.LIZ == c1375870lna.LIZ && this.LIZIZ == c1375870lna.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1375870lna.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1375870lna.LIZLLL) && Intrinsics.areEqual(this.LJ, c1375870lna.LJ) && Intrinsics.areEqual(this.LJFF, c1375870lna.LJFF) && Intrinsics.areEqual(this.LJI, c1375870lna.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31;
        Bitmap bitmap = this.LIZLLL;
        return ((((((iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcEraseResult(width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", filePath=");
        sb.append(this.LIZJ);
        sb.append(", bitmap=");
        sb.append(this.LIZLLL);
        sb.append(", tosUri=");
        sb.append(this.LJ);
        sb.append(", httpUrl=");
        sb.append(this.LJFF);
        sb.append(", perfParams=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public static C1375870lna LIZ(C1375870lna c1375870lna, HashMap perfParams) {
        int i = c1375870lna.LIZ;
        int i2 = c1375870lna.LIZIZ;
        String filePath = c1375870lna.LIZJ;
        Bitmap bitmap = c1375870lna.LIZLLL;
        String tosUri = c1375870lna.LJ;
        String httpUrl = c1375870lna.LJFF;
        c1375870lna.getClass();
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(tosUri, "tosUri");
        Intrinsics.checkNotNullParameter(httpUrl, "httpUrl");
        Intrinsics.checkNotNullParameter(perfParams, "perfParams");
        return new C1375870lna(i, i2, filePath, bitmap, tosUri, httpUrl, perfParams);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1375870lna(int i, int i2, String str, Bitmap bitmap, int i3) {
        String str2;
        Bitmap bitmap2 = bitmap;
        String str3 = str;
        int i4 = i2;
        int i5 = (i3 & 1) != 0 ? 0 : i;
        i4 = (i3 & 2) != 0 ? 0 : i4;
        str3 = (i3 & 4) != 0 ? "" : str3;
        bitmap2 = (i3 & 8) != 0 ? null : bitmap2;
        if ((i3 & 16) != 0) {
            str2 = "";
        } else {
            str2 = null;
        }
        this(i5, i4, str3, bitmap2, str2, (i3 & 32) == 0 ? null : "", (i3 & 64) != 0 ? new HashMap() : null);
    }

    public C1375870lna(int i, int i2, String filePath, Bitmap bitmap, String tosUri, String httpUrl, HashMap<String, Object> perfParams) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(tosUri, "tosUri");
        Intrinsics.checkNotNullParameter(httpUrl, "httpUrl");
        Intrinsics.checkNotNullParameter(perfParams, "perfParams");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = filePath;
        this.LIZLLL = bitmap;
        this.LJ = tosUri;
        this.LJFF = httpUrl;
        this.LJI = perfParams;
    }
}
