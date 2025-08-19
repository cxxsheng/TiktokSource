package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Evc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301211Evc {
    public View LIZ;
    public C20199513u2 LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    public C2301211Evc() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2301211Evc)) {
            return false;
        }
        C2301211Evc c2301211Evc = (C2301211Evc) obj;
        return Intrinsics.areEqual(this.LIZ, c2301211Evc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2301211Evc.LIZIZ) && this.LIZJ == c2301211Evc.LIZJ && this.LIZLLL == c2301211Evc.LIZLLL;
    }

    public final int hashCode() {
        View view = this.LIZ;
        int iHashCode = (view == null ? 0 : view.hashCode()) * 31;
        C20199513u2 c20199513u2 = this.LIZIZ;
        return ((((iHashCode + (c20199513u2 != null ? c20199513u2.hashCode() : 0)) * 31) + this.LIZJ) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BubbleProperties(anchor=");
        sb.append(this.LIZ);
        sb.append(", tabLocation=");
        sb.append(this.LIZIZ);
        sb.append(", direction=");
        sb.append(this.LIZJ);
        sb.append(", bubbleTabSpacing=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2301211Evc(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = 80;
        this.LIZLLL = -5;
    }
}
