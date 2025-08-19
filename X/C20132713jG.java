package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.13jG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20132713jG {
    public static String LIZ(Aweme aweme) {
        String strReplace$default;
        String strTake;
        String desc = aweme.getDesc();
        if (desc != null && (strTake = StringsKt___StringsKt.take(desc, 10)) != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(strTake, "\n", " ", false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        return String.valueOf(strReplace$default);
    }
}
