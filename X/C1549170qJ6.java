package X;

import android.net.Uri;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.setting.SourceHybridContainerTagSettings;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qJ6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1549170qJ6 {
    @JvmStatic
    public static final String LIZ(String str, C1549160qJ5 c1549160qJ5) {
        C1512440pLr c1512440pLr;
        Long value;
        if (!TextUtils.isEmpty(str) && SourceHybridContainerTagSettings.get() && c1549160qJ5 != null && (c1512440pLr = c1549160qJ5.LJJJJIZL) != null && (value = c1512440pLr.getValue()) != null) {
            long jLongValue = value.longValue();
            if (jLongValue > 0) {
                Uri uri = Uri.parse(str);
                if (uri.isOpaque() || !Intrinsics.areEqual("webview", uri.getHost())) {
                    return str;
                }
                String queryParameter = uri.getQueryParameter("url");
                if (TextUtils.isEmpty(queryParameter)) {
                    return str;
                }
                String string = Uri.parse(queryParameter).buildUpon().appendQueryParameter("source_container_id", String.valueOf(jLongValue)).build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Uri uriLIZJ = BulletUriBuilder.LIZJ(uri, string);
                if (uriLIZJ != null) {
                    return uriLIZJ.toString();
                }
                return null;
            }
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00ce  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZIZ(java.lang.String r15, java.lang.String r16, X.C1548470qHy r17) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1549170qJ6.LIZIZ(java.lang.String, java.lang.String, X.0qHy):boolean");
    }
}
