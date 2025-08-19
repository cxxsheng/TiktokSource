package X;

import bytekn.foundation.io.file.FileManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0m2l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1385280m2l {
    public static final String LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        FileManager.LIZ.getClass();
        String str2 = FileManager.LJFF;
        if (!StringsKt__StringsJVMKt.endsWith$default(str, str2, false, 2, null)) {
            return Intrinsics.stringPlus(str, str2);
        }
        return str;
    }
}
