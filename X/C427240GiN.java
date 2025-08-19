package X;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GiN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C427240GiN {
    public static String LIZ(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        if (file.length() > 524288) {
            return C0HJ5.LIZIZ(C757900ThR.LIZLLL(C757900ThR.LIZJ(file)));
        }
        return C0HJ5.LIZ(file);
    }
}
