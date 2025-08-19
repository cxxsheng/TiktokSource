package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eSm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1093890eSm {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1093890eSm)) {
            return false;
        }
        C1093890eSm c1093890eSm = (C1093890eSm) obj;
        return Intrinsics.areEqual(this.LIZ, c1093890eSm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1093890eSm.LIZIZ) && this.LIZJ == c1093890eSm.LIZJ && this.LIZLLL == c1093890eSm.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileTabLongPressConfig(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", tabName=");
        sb.append(this.LIZIZ);
        sb.append(", enableBatchManage=");
        sb.append(this.LIZJ);
        sb.append(", enableBatchDownload=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1093890eSm(String str, String tabName, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        this.LIZ = str;
        this.LIZIZ = tabName;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
