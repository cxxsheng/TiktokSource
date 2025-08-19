package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.028X, reason: invalid class name */
/* loaded from: classes.dex */
public final class C028X {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String url, String value) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(value, "value");
        if (!TextUtils.isEmpty(url) && !TextUtils.isEmpty("entrance_info")) {
            if (StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "entrance_info", false, 2, (Object) null)) {
                String strEncode = Uri.encode("entrance_info");
                String strEncode2 = Uri.encode(value);
                if (!TextUtils.isEmpty(url) && !TextUtils.isEmpty(strEncode)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('(');
                    sb.append(strEncode);
                    sb.append("=[^&]*)");
                    Regex regex = new Regex(StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strEncode);
                    sb2.append('=');
                    sb2.append(strEncode2);
                    return regex.replace(url, StringBuilderCache.release(sb2));
                }
                return url;
            }
            if (TextUtils.isEmpty(url) || TextUtils.isEmpty("entrance_info")) {
                return url;
            }
            String string = Uri.parse(url).buildUpon().appendQueryParameter("entrance_info", value).toString();
            Intrinsics.checkNotNull(string);
            return string;
        }
        return url;
    }
}
