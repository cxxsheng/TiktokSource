package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F6z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public abstract class AbstractC389020F6z {
    public static final C0F7P LIZ = new C0F7P(new C0F70(null, null, false, null, 63));
    public static final C0F7P LIZIZ = new C0F7P(new C0F70(null, null, true, null, 47));

    public abstract C0F70 LIZ();

    public final int hashCode() {
        return LIZ().hashCode();
    }

    public final String toString() {
        String string;
        if (Intrinsics.areEqual(this, LIZ)) {
            return "ExitTransition.None";
        }
        if (Intrinsics.areEqual(this, LIZIZ)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        C0F70 c0f70LIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExitTransition: \nFade - ");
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
        sb.append(",\nKeepUntilTransitionsFinished - ");
        sb.append(c0f70LIZ.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof AbstractC389020F6z) && Intrinsics.areEqual(((AbstractC389020F6z) obj).LIZ(), LIZ())) {
            return true;
        }
        return false;
    }

    public final C0F7P LIZIZ(AbstractC389020F6z abstractC389020F6z) {
        boolean z;
        C389010F6y c389010F6y = LIZ().LIZ;
        if (c389010F6y == null) {
            c389010F6y = abstractC389020F6z.LIZ().LIZ;
        }
        LIZ().getClass();
        abstractC389020F6z.LIZ().getClass();
        LIZ().getClass();
        abstractC389020F6z.LIZ().getClass();
        C0F72 c0f72 = LIZ().LIZIZ;
        if (c0f72 == null) {
            c0f72 = abstractC389020F6z.LIZ().LIZIZ;
        }
        if (!LIZ().LIZJ && !abstractC389020F6z.LIZ().LIZJ) {
            z = false;
        } else {
            z = true;
        }
        return new C0F7P(new C0F70(c389010F6y, c0f72, z, MapsKt__MapsKt.plus(LIZ().LIZLLL, abstractC389020F6z.LIZ().LIZLLL)));
    }
}
