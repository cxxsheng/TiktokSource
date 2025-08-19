package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F71, reason: invalid class name */
/* loaded from: classes54.dex */
public abstract class C0F71 {
    public static final C0F7O LIZ = new C0F7O(new C0F70(null, null, false, null, 63));

    public abstract C0F70 LIZ();

    public final int hashCode() {
        return LIZ().hashCode();
    }

    public final String toString() {
        String string;
        if (Intrinsics.areEqual(this, LIZ)) {
            return "EnterTransition.None";
        }
        C0F70 c0f70LIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterTransition: \nFade - ");
        C389010F6y c389010F6y = c0f70LIZ.LIZ;
        String string2 = null;
        if (c389010F6y != null) {
            string = c389010F6y.toString();
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(",\nSlide - ");
        sb.append((String) null);
        sb.append(",\nShrink - ");
        sb.append((String) null);
        sb.append(",\nScale - ");
        C0F72 c0f72 = c0f70LIZ.LIZIZ;
        if (c0f72 != null) {
            string2 = c0f72.toString();
        }
        sb.append(string2);
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof C0F71) && Intrinsics.areEqual(((C0F71) obj).LIZ(), LIZ())) {
            return true;
        }
        return false;
    }

    public final C0F7O LIZIZ(C0F71 c0f71) {
        C389010F6y c389010F6y = LIZ().LIZ;
        if (c389010F6y == null) {
            c389010F6y = c0f71.LIZ().LIZ;
        }
        LIZ().getClass();
        c0f71.LIZ().getClass();
        LIZ().getClass();
        c0f71.LIZ().getClass();
        C0F72 c0f72 = LIZ().LIZIZ;
        if (c0f72 == null) {
            c0f72 = c0f71.LIZ().LIZIZ;
        }
        return new C0F7O(new C0F70(c389010F6y, c0f72, false, MapsKt__MapsKt.plus(LIZ().LIZLLL, c0f71.LIZ().LIZLLL), 16));
    }
}
