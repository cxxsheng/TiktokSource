package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Nzo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C616410Nzo {
    public static AbstractC616440Nzr LIZ(String uniqueIdDescription) {
        Intrinsics.checkNotNullParameter(uniqueIdDescription, "uniqueIdDescription");
        if (StringsKt__StringsKt.contains$default((CharSequence) uniqueIdDescription, (CharSequence) ".", false, 2, (Object) null)) {
            return new C616420Nzp(StringsKt__StringsKt.split$default((CharSequence) uniqueIdDescription, new String[]{"."}, false, 0, 6, (Object) null));
        }
        return new C616430Nzq(uniqueIdDescription);
    }
}
