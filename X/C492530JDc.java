package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0JDc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C492530JDc {
    public final String LIZ;
    public final String LIZIZ;

    public C492530JDc(String description) {
        String strReplace$default;
        Intrinsics.checkNotNullParameter(description, "description");
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) description, new String[]{"（"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() == 2) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default((String) listSplit$default.get(1), "）", "", false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        this.LIZ = (String) listSplit$default.get(0);
        this.LIZIZ = strReplace$default;
    }
}
