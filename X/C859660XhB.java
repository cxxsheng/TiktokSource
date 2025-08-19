package X;

import android.graphics.Typeface;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XhB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C859660XhB {
    public final Integer LIZ;
    public final Float LIZIZ;
    public final int[] LIZJ;
    public final Typeface LIZLLL;

    public C859660XhB() {
        this(null, null, null, 15);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextSpec(textColor=");
        sb.append(this.LIZ);
        sb.append(", textSizeDp=");
        sb.append(this.LIZIZ);
        sb.append(", paddingDp=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(", fontTypedFace=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        int iIntValue;
        Integer num = this.LIZ;
        int iHashCode = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        int i = iIntValue * 31;
        Float f = this.LIZIZ;
        if (f != null) {
            iHashCode = f.hashCode();
        }
        return ((i + iHashCode) * 31) + Arrays.hashCode(this.LIZJ);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C859660XhB.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.dux.textswitcher.TextSpec");
        C859660XhB c859660XhB = (C859660XhB) obj;
        if (Intrinsics.areEqual(this.LIZ, c859660XhB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c859660XhB.LIZIZ) && Arrays.equals(this.LIZJ, c859660XhB.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c859660XhB.LIZLLL)) {
            return true;
        }
        return false;
    }

    public C859660XhB(Integer num, Float f, Typeface typeface, int i) {
        int[] paddingDp;
        num = (i & 1) != 0 ? null : num;
        f = (i & 2) != 0 ? null : f;
        if ((i & 4) != 0) {
            paddingDp = new int[]{0, 0, 0, 0};
        } else {
            paddingDp = null;
        }
        typeface = (i & 8) != 0 ? null : typeface;
        Intrinsics.checkNotNullParameter(paddingDp, "paddingDp");
        this.LIZ = num;
        this.LIZIZ = f;
        this.LIZJ = paddingDp;
        this.LIZLLL = typeface;
    }
}
