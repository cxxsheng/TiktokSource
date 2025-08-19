package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PCa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C645130PCa {
    public final boolean LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;

    public C645130PCa() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C645130PCa)) {
            return false;
        }
        C645130PCa c645130PCa = (C645130PCa) obj;
        return this.LIZ == c645130PCa.LIZ && this.LIZIZ == c645130PCa.LIZIZ && Intrinsics.areEqual(this.LIZJ, c645130PCa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c645130PCa.LIZLLL) && this.LJ == c645130PCa.LJ;
    }

    public final int hashCode() {
        return ((((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtraData(isSinger=");
        sb.append(this.LIZ);
        sb.append(", uiLayout=");
        sb.append(this.LIZIZ);
        sb.append(", idStr='");
        sb.append(this.LIZJ);
        sb.append("', lyricUrl='");
        sb.append(this.LIZLLL);
        sb.append("', lyricType=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C645130PCa(int i) {
        this(false, 0, "", "", 3);
    }

    public C645130PCa(boolean z, int i, String idStr, String lyricUrl, int i2) {
        Intrinsics.checkNotNullParameter(idStr, "idStr");
        Intrinsics.checkNotNullParameter(lyricUrl, "lyricUrl");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = idStr;
        this.LIZLLL = lyricUrl;
        this.LJ = i2;
    }
}
