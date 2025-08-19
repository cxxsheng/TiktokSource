package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MhX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C579600MhX {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C579600MhX)) {
            return false;
        }
        C579600MhX c579600MhX = (C579600MhX) obj;
        return Intrinsics.areEqual(this.LIZ, c579600MhX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c579600MhX.LIZIZ) && this.LIZJ == c579600MhX.LIZJ && Intrinsics.areEqual(this.LIZLLL, c579600MhX.LIZLLL) && Intrinsics.areEqual(this.LJ, c579600MhX.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        int iHashCode2 = (((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZLLL.hashCode()) * 31;
        String str = this.LJ;
        return iHashCode2 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FileItem(name=");
        sb.append(this.LIZ);
        sb.append(", format=");
        sb.append(this.LIZIZ);
        sb.append(", size=");
        sb.append(this.LIZJ);
        sb.append(", externalStorageUri=");
        sb.append(this.LIZLLL);
        sb.append(", md5=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C579600MhX(String name, String format, long j, String externalStorageUri, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(externalStorageUri, "externalStorageUri");
        this.LIZ = name;
        this.LIZIZ = format;
        this.LIZJ = j;
        this.LIZLLL = externalStorageUri;
        this.LJ = str;
    }
}
