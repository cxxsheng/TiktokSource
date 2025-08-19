package X;

import android.graphics.Typeface;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.047h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10882047h {
    public final Integer LIZ;
    public final Float LIZIZ;
    public final Typeface LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10882047h)) {
            return false;
        }
        C10882047h c10882047h = (C10882047h) obj;
        return Intrinsics.areEqual(this.LIZ, c10882047h.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c10882047h.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c10882047h.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Float f = this.LIZIZ;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        Typeface typeface = this.LIZJ;
        return iHashCode2 + (typeface != null ? typeface.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlipTextAttr(textColor=");
        sb.append(this.LIZ);
        sb.append(", textSizePx=");
        sb.append(this.LIZIZ);
        sb.append(", typeFace=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C10882047h() {
        this(null, null, null);
    }

    public C10882047h(Integer num, Float f, Typeface typeface) {
        this.LIZ = num;
        this.LIZIZ = f;
        this.LIZJ = typeface;
    }
}
