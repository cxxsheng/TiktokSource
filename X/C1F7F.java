package X;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.format.OffsetFields;
import kotlinx.datetime.format.Padding;
import kotlinx.datetime.internal.format.UnsignedIntFieldFormatDirective;

/* renamed from: X.1F7F, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F7F extends UnsignedIntFieldFormatDirective<C1F7A> {
    public final Padding LJ;

    public final int hashCode() {
        return this.LJ.hashCode();
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof C1F7F) && this.LJ == ((C1F7F) obj).LJ) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1F7F(Padding padding) {
        int i;
        Integer num;
        Intrinsics.checkNotNullParameter(padding, "padding");
        C1F4U<C1F7A> c1f4u = OffsetFields.LIZ;
        C1F4U<C1F7A> c1f4u2 = OffsetFields.LIZIZ;
        if (padding == Padding.ZERO) {
            i = 2;
        } else {
            i = 1;
        }
        if (padding == Padding.SPACE) {
            num = 2;
        } else {
            num = null;
        }
        super(c1f4u2, i, num);
        this.LJ = padding;
    }
}
