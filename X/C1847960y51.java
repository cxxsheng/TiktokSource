package X;

import com.ss.android.ugc.aweme.im.search.utils.SearchUtils;
import java.util.Iterator;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0y51, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847960y51 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str, String str2) {
        if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
            return true;
        }
        Iterator it = StringsKt__StringsKt.split$default((CharSequence) SearchUtils.LIZ.LIZIZ(str, false), new String[]{" "}, false, 0, 6, (Object) null).iterator();
        while (it.hasNext()) {
            if (StringsKt__StringsJVMKt.startsWith((String) it.next(), str2, true)) {
                return true;
            }
        }
        return false;
    }
}
