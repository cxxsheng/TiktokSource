package X;

import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TnS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C761630TnS {
    public final String LIZ;
    public final boolean LIZIZ;
    public final Drawable LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C761630TnS)) {
            return false;
        }
        C761630TnS c761630TnS = (C761630TnS) obj;
        return Intrinsics.areEqual(this.LIZ, c761630TnS.LIZ) && this.LIZIZ == c761630TnS.LIZIZ && Intrinsics.areEqual(this.LIZJ, c761630TnS.LIZJ) && this.LIZLLL == c761630TnS.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        Drawable drawable = this.LIZJ;
        return ((iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniBottomBarNextStates(name=");
        sb.append(this.LIZ);
        sb.append(", shouldHideNextStep=");
        sb.append(this.LIZIZ);
        sb.append(", nextStepBackground=");
        sb.append(this.LIZJ);
        sb.append(", nextStepTextColor=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C761630TnS(int i, Drawable drawable, String name, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = z;
        this.LIZJ = drawable;
        this.LIZLLL = i;
    }
}
