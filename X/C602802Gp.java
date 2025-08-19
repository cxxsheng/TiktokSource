package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@Deprecated(message = "已废弃", replaceWith = @ReplaceWith(expression = "com.bytedance.android.ad.sdk.api.IAdNetworkDepend", imports = {}))
/* renamed from: X.02Gp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C602802Gp {
    public final HashMap<String, String> LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final String toString() {
        return LIZIZ();
    }

    public final String LIZIZ() throws UnsupportedEncodingException {
        String strLIZ;
        if (this.LIZ.isEmpty()) {
            return this.LIZIZ;
        }
        HashMap<String, String> map = this.LIZ;
        String str = this.LIZJ;
        StringBuilder sb = new StringBuilder();
        Set<String> setKeySet = map.keySet();
        String string = "";
        if (setKeySet != null && !setKeySet.isEmpty()) {
            for (String str2 : setKeySet) {
                String strLIZ2 = C02GF.LIZ(str2, str);
                String str3 = map.get(str2);
                if (str3 == null || (strLIZ = C02GF.LIZ(str3, str)) == null) {
                    strLIZ = "";
                }
                if (sb.length() > 0) {
                    sb.append("&");
                }
                sb.append(strLIZ2);
                sb.append("=");
                sb.append(strLIZ);
            }
            string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "result.toString()");
        }
        String str4 = this.LIZIZ;
        if (str4 != null && str4.length() != 0) {
            if (StringsKt__StringsKt.indexOf$default((CharSequence) this.LIZIZ, '?', 0, false, 6, (Object) null) >= 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LIZIZ);
                sb2.append('&');
                sb2.append(string);
                return StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.LIZIZ);
            sb3.append('?');
            sb3.append(string);
            return StringBuilderCache.release(sb3);
        }
        return string;
    }

    public C602802Gp(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = new HashMap<>();
        this.LIZJ = "UTF-8";
        this.LIZIZ = url;
    }

    public final void LIZ(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.put(name, value);
    }
}
