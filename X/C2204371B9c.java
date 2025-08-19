package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1B9c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2204371B9c {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(long j, String str) {
        Intrinsics.checkNotNullParameter(str, "default");
        if (j <= 0) {
            return str;
        }
        String strLIZ = C1HGI.LIZ(j);
        Intrinsics.checkNotNull(strLIZ);
        StringsKt__StringsJVMKt.replace$default(strLIZ, "w", "万", false, 4, (Object) null);
        return strLIZ;
    }
}
