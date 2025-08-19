package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Y1, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12Y1 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    public C12Y1() {
        String str = null;
        this(str, str, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12Y1)) {
            return false;
        }
        C12Y1 c12y1 = (C12Y1) obj;
        return Intrinsics.areEqual(this.LIZ, c12y1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c12y1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c12y1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c12y1.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideUseLunaDialogDownLoadButtonConfig(oldUserText=");
        sb.append(this.LIZ);
        sb.append(", newUserText=");
        sb.append(this.LIZIZ);
        sb.append(", oldUserTextShort=");
        sb.append(this.LIZJ);
        sb.append(", newUserTextShort=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C12Y1(String str, String str2, int i) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, null, null);
    }

    public C12Y1(String oldUserText, String newUserText, String str, String str2) {
        Intrinsics.checkNotNullParameter(oldUserText, "oldUserText");
        Intrinsics.checkNotNullParameter(newUserText, "newUserText");
        this.LIZ = oldUserText;
        this.LIZIZ = newUserText;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
