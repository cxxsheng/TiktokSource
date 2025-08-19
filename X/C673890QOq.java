package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QOq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C673890QOq {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ = "media_tray";
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C673890QOq)) {
            return false;
        }
        C673890QOq c673890QOq = (C673890QOq) obj;
        return Intrinsics.areEqual(this.LIZ, c673890QOq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c673890QOq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c673890QOq.LIZJ) && this.LIZLLL == c673890QOq.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SelectParam(giphyId=");
        sb.append(this.LIZ);
        sb.append(", stickerId=");
        sb.append(this.LIZIZ);
        sb.append(", tabName=");
        sb.append(this.LIZJ);
        sb.append(", isImage=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C673890QOq(String str, String str2, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZLLL = z;
    }
}
