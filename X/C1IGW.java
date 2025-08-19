package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.aweme.creative.CoverClipParams;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IGW, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IGW {
    public final CoverClipParams LIZ;
    public final Bitmap LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C1IGW() {
        int i = 0;
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, i, i, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1IGW)) {
            return false;
        }
        C1IGW c1igw = (C1IGW) obj;
        return Intrinsics.areEqual(this.LIZ, c1igw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1igw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1igw.LIZJ) && this.LIZLLL == c1igw.LIZLLL && this.LJ == c1igw.LJ;
    }

    public final int hashCode() {
        CoverClipParams coverClipParams = this.LIZ;
        int iHashCode = (coverClipParams == null ? 0 : coverClipParams.hashCode()) * 31;
        Bitmap bitmap = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        String str = this.LIZJ;
        return ((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.LIZLLL) * 31) + this.LJ;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NlePreviewDataModel(bitmap=");
        sb.append(this.LIZIZ);
        sb.append(", filePath=");
        sb.append(this.LIZJ);
        sb.append(", resourceWidth=");
        sb.append(this.LIZLLL);
        sb.append(", resourceHeight=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C1IGW LIZ(C1IGW c1igw, CoverClipParams coverClipParams, String str, int i) {
        Bitmap bitmap;
        int i2;
        int i3;
        String str2 = str;
        CoverClipParams coverClipParams2 = coverClipParams;
        if ((i & 1) != 0) {
            coverClipParams2 = c1igw.LIZ;
        }
        if ((i & 2) != 0) {
            bitmap = c1igw.LIZIZ;
        } else {
            bitmap = null;
        }
        if ((i & 4) != 0) {
            str2 = c1igw.LIZJ;
        }
        if ((i & 8) != 0) {
            i2 = c1igw.LIZLLL;
        } else {
            i2 = 0;
        }
        if ((i & 16) != 0) {
            i3 = c1igw.LJ;
        } else {
            i3 = 0;
        }
        return new C1IGW(coverClipParams2, bitmap, str2, i2, i3);
    }

    public C1IGW(CoverClipParams coverClipParams, Bitmap bitmap, String str, int i, int i2) {
        this.LIZ = coverClipParams;
        this.LIZIZ = bitmap;
        this.LIZJ = str;
        this.LIZLLL = i;
        this.LJ = i2;
    }

    public /* synthetic */ C1IGW(CoverClipParams coverClipParams, Bitmap bitmap, String str, int i, int i2, int i3) {
        this((i3 & 1) != 0 ? new CoverClipParams(0L, false, null, 0, 0, 0, null, 0, 0, new ArrayList(), new ArrayList()) : coverClipParams, (i3 & 2) != 0 ? null : bitmap, (i3 & 4) == 0 ? str : null, (i3 & 8) != 0 ? 0 : i, (i3 & 16) == 0 ? i2 : 0);
    }
}
