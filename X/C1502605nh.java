package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05nh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1502605nh {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public /* synthetic */ C1502605nh() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1502605nh)) {
            return false;
        }
        C1502605nh c1502605nh = (C1502605nh) obj;
        return Intrinsics.areEqual(this.LIZ, c1502605nh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1502605nh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1502605nh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1502605nh.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JumpDialogParams(title=");
        sb.append(this.LIZ);
        sb.append(", positiveText=");
        sb.append(this.LIZIZ);
        sb.append(", negativeText=");
        sb.append(this.LIZJ);
        sb.append(", message=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1502605nh(String title, String positiveText, String negativeText, String str) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(positiveText, "positiveText");
        Intrinsics.checkNotNullParameter(negativeText, "negativeText");
        this.LIZ = title;
        this.LIZIZ = positiveText;
        this.LIZJ = negativeText;
        this.LIZLLL = str;
    }
}
