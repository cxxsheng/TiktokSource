package X;

import java.io.File;

/* renamed from: X.0T4X, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T4X {
    public static final long LIZ(InterfaceC744940T3x interfaceC744940T3x) {
        File file = new File(interfaceC744940T3x.Uo());
        if (file.exists()) {
            return file.length();
        }
        return 0L;
    }
}
