package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01Xz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C393201Xz {
    public static final boolean LIZ(int i, int i2, String str) throws NumberFormatException {
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SERVER}, false, 0, 6, (Object) null);
        List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) listSplit$default.get(0), new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
        int i3 = Integer.parseInt((String) listSplit$default2.get(0));
        int i4 = Integer.parseInt((String) listSplit$default2.get(1));
        List listSplit$default3 = StringsKt__StringsKt.split$default((CharSequence) listSplit$default.get(1), new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
        int i5 = Integer.parseInt((String) listSplit$default3.get(0));
        int i6 = Integer.parseInt((String) listSplit$default3.get(1));
        if (i < i3 || ((i == i3 && i2 < i4) || i > i5)) {
            return false;
        }
        if (i == i5 && i2 > i6) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isCurrent: ");
        sb.append(str);
        sb.append("  ");
        sb.append(i);
        sb.append("  ");
        sb.append(i2);
        StringBuilderCache.release(sb);
        return true;
    }
}
