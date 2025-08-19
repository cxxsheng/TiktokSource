package X;

import android.view.MotionEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.o.oplayer.modules.physical.OPhysicalEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Aty, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C281550Aty {
    public final OPhysicalEvent LIZ;
    public final MotionEvent LIZIZ;
    public final MotionEvent LIZJ;
    public final float LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C281550Aty)) {
            return false;
        }
        C281550Aty c281550Aty = (C281550Aty) obj;
        return this.LIZ == c281550Aty.LIZ && Intrinsics.areEqual(this.LIZIZ, c281550Aty.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c281550Aty.LIZJ) && Float.compare(this.LIZLLL, c281550Aty.LIZLLL) == 0;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        MotionEvent motionEvent = this.LIZIZ;
        int iHashCode2 = (iHashCode + (motionEvent == null ? 0 : motionEvent.hashCode())) * 31;
        MotionEvent motionEvent2 = this.LIZJ;
        return ((iHashCode2 + (motionEvent2 != null ? motionEvent2.hashCode() : 0)) * 31) + Float.floatToIntBits(this.LIZLLL);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OPhysicalScrollEvent(type=");
        sb.append(this.LIZ);
        sb.append(", e1=");
        sb.append(this.LIZIZ);
        sb.append(", e2=");
        sb.append(this.LIZJ);
        sb.append(", offsetY=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C281550Aty(OPhysicalEvent type, MotionEvent motionEvent, MotionEvent motionEvent2, float f) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = motionEvent;
        this.LIZJ = motionEvent2;
        this.LIZLLL = f;
    }
}
