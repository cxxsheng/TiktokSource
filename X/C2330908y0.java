package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.o.oplayer.modules.physical.OPhysicalEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08y0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2330908y0 {
    public final OPhysicalEvent LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final Integer LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2330908y0)) {
            return false;
        }
        C2330908y0 c2330908y0 = (C2330908y0) obj;
        return this.LIZ == c2330908y0.LIZ && Float.compare(this.LIZIZ, c2330908y0.LIZIZ) == 0 && Float.compare(this.LIZJ, c2330908y0.LIZJ) == 0 && Intrinsics.areEqual(this.LIZLLL, c2330908y0.LIZLLL) && this.LJ == c2330908y0.LJ;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31;
        Integer num = this.LIZLLL;
        return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OPhysicalChangeEvent(event=");
        sb.append(this.LIZ);
        sb.append(", value=");
        sb.append(this.LIZIZ);
        sb.append(", yRadio=");
        sb.append(this.LIZJ);
        sb.append(", keyCode=");
        sb.append(this.LIZLLL);
        sb.append(", handleByBiz=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C2330908y0(OPhysicalEvent oPhysicalEvent, float f, float f2, int i) {
        Integer num;
        boolean z;
        float f3 = (i & 4) != 0 ? 0.0f : f2;
        if ((i & 8) != 0) {
            num = -1;
        } else {
            num = null;
        }
        if ((i & 16) != 0) {
            z = true;
        } else {
            z = false;
        }
        this(oPhysicalEvent, f, f3, num, z);
    }

    public C2330908y0(OPhysicalEvent event, float f, float f2, Integer num, boolean z) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ = event;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = num;
        this.LJ = z;
    }
}
