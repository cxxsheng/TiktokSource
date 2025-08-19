package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18S8, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18S8 {
    public static C18S9 LIZ() {
        if (C18S9.LIZIZ == null) {
            synchronized (C18S9.class) {
                if (C18S9.LIZIZ == null) {
                    C18S9.LIZIZ = new C18S9();
                }
            }
        }
        C18S9 c18s9 = C18S9.LIZIZ;
        Intrinsics.checkNotNull(c18s9);
        return c18s9;
    }
}
