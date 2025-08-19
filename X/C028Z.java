package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.028Z, reason: invalid class name */
/* loaded from: classes.dex */
public final class C028Z {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String url, String originKey, String originValue) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(originKey, "originKey");
        Intrinsics.checkNotNullParameter(originValue, "originValue");
        String strEncode = Uri.encode(originKey);
        String strEncode2 = Uri.encode(originValue);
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

    public static String LIZIZ(String url, String key, String value) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (!TextUtils.isEmpty(url) && !TextUtils.isEmpty(key)) {
            if (StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) key, false, 2, (Object) null)) {
                return LIZ(url, key, value);
            }
            if (TextUtils.isEmpty(url) || TextUtils.isEmpty(key)) {
                return url;
            }
            String string = Uri.parse(url).buildUpon().appendQueryParameter(key, value).toString();
            Intrinsics.checkNotNull(string);
            return string;
        }
        return url;
    }

    public static String LIZJ(String url, String str, String str2) {
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uriBuild = Uri.parse(url);
        Intrinsics.checkNotNull(uriBuild);
        if (str2 != null) {
            Uri.Builder builderBuildUpon = uriBuild.buildUpon();
            if (TextUtils.isEmpty(uriBuild.getQueryParameter(str))) {
                builderBuildUpon.appendQueryParameter(str, str2);
            } else {
                builderBuildUpon.clearQuery();
                for (String str3 : uriBuild.getQueryParameterNames()) {
                    if (!Intrinsics.areEqual(str3, str)) {
                        Iterator<String> it = uriBuild.getQueryParameters(str3).iterator();
                        while (it.hasNext()) {
                            builderBuildUpon.appendQueryParameter(str3, it.next());
                        }
                    } else {
                        builderBuildUpon.appendQueryParameter(str3, str2);
                    }
                }
            }
            uriBuild = builderBuildUpon.build();
        }
        return String.valueOf(uriBuild);
    }
}
