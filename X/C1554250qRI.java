package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.AdRouterHandlerDepend;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0qRI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554250qRI {
    public static final String LIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AdRouterHandlerDepend.INSTANCE.LJIL());
        sb.append("://adx");
        LIZ = StringBuilderCache.release(sb);
    }

    public final String LIZ(String str, String str2) {
        String string = str;
        if (string != null && StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "__back_url__", false, 2, (Object) null)) {
            if (str2 != null && str2.length() > 0) {
                string = Uri.parse(string).buildUpon().appendQueryParameter("tag", str2).build().toString();
            }
            if (string == null) {
                return null;
            }
            String strEncode = Uri.encode(LIZ);
            Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
            return StringsKt__StringsJVMKt.replace$default(string, "__back_url__", strEncode, false, 4, (Object) null);
        }
        return string;
    }
}
