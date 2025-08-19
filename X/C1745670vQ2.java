package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vQ2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1745670vQ2 {
    public final Message LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final int LJFF;
    public final InterfaceC581950MlK LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1745670vQ2)) {
            return false;
        }
        C1745670vQ2 c1745670vQ2 = (C1745670vQ2) obj;
        return Intrinsics.areEqual(this.LIZ, c1745670vQ2.LIZ) && this.LIZIZ == c1745670vQ2.LIZIZ && this.LIZJ == c1745670vQ2.LIZJ && this.LIZLLL == c1745670vQ2.LIZLLL && this.LJ == c1745670vQ2.LJ && this.LJFF == c1745670vQ2.LJFF && Intrinsics.areEqual(this.LJI, c1745670vQ2.LJI);
    }

    public final int hashCode() {
        Message message = this.LIZ;
        return ((((((((((((message == null ? 0 : message.hashCode()) * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF) * 31) + this.LJI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlogCellData(msg=");
        sb.append(this.LIZ);
        sb.append(", index=");
        sb.append(this.LIZIZ);
        sb.append(", canShowLongWindow=");
        sb.append(this.LIZJ);
        sb.append(", isLast=");
        sb.append(this.LIZLLL);
        sb.append(", isStreamFinished=");
        sb.append(this.LJ);
        sb.append(", vhMaxWidth=");
        sb.append(this.LJFF);
        sb.append(", holderContext=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1745670vQ2(Message message, int i, boolean z, boolean z2, boolean z3, int i2, InterfaceC581950MlK holderContext) {
        Intrinsics.checkNotNullParameter(holderContext, "holderContext");
        this.LIZ = message;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = i2;
        this.LJI = holderContext;
    }
}
