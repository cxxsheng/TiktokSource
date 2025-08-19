package X;

import android.text.Layout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FPs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C393890FPs {
    public static final Layout.Alignment LIZ;
    public static final Layout.Alignment LIZIZ;

    static {
        Layout.Alignment[] alignmentArrValues = Layout.Alignment.values();
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        Layout.Alignment alignment2 = alignment;
        for (Layout.Alignment alignment3 : alignmentArrValues) {
            if (Intrinsics.areEqual(alignment3.name(), "ALIGN_LEFT")) {
                alignment = alignment3;
            } else if (Intrinsics.areEqual(alignment3.name(), "ALIGN_RIGHT")) {
                alignment2 = alignment3;
            }
        }
        LIZ = alignment;
        LIZIZ = alignment2;
    }
}
