package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0V58, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V58 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String mail) {
        Intrinsics.checkNotNullParameter(mail, "mail");
        if (StringsKt__StringsKt.contains$default((CharSequence) mail, (CharSequence) "@", false, 2, (Object) null)) {
            String strSubstring = mail.substring(StringsKt__StringsKt.indexOf$default((CharSequence) mail, "@", 0, false, 6, (Object) null), mail.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return "";
    }
}
