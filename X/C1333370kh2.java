package X;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kh2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1333370kh2 {
    public static final C1333410kh6 LIZ = new C1333410kh6();

    public static C1333330kgy LIZ(Uri input) {
        Intrinsics.checkNotNullParameter(input, "input");
        C1333410kh6 c1333410kh6 = LIZ;
        c1333410kh6.getClass();
        Iterator it = ((ArrayList) c1333410kh6.LIZ).iterator();
        while (it.hasNext()) {
            C1333380kh3 c1333380kh3 = (C1333380kh3) it.next();
            if (Intrinsics.areEqual(c1333380kh3.LIZ, input)) {
                it.remove();
                return c1333380kh3.LIZIZ;
            }
        }
        return null;
    }
}
