package com.bytedance.android.ec.base.router;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class ECUriUtil {
    public static final ECUriUtil INSTANCE = new ECUriUtil();

    public final String genUriKey(String str) {
        if (str == null) {
            return null;
        }
        return genUriKey(Uri.parse(str));
    }

    public final String genUriKey(Uri uri) {
        if (uri == null) {
            return null;
        }
        return genUriKey(uri.getHost(), uri.getPath());
    }

    public final String getUriStringBeforeQuery(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return (String) CollectionsKt___CollectionsKt.getOrNull(StringsKt__StringsKt.split$default((CharSequence) string, new String[]{"?"}, false, 0, 6, (Object) null), 0);
    }

    public final Map<String, String> getQueryParams(Uri uri) {
        String query;
        int length;
        if (uri != null && (query = uri.getQuery()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int i = 0;
            while (true) {
                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) query, '&', i, false, 4, (Object) null);
                if (iIndexOf$default != -1) {
                    length = iIndexOf$default;
                } else {
                    length = query.length();
                }
                int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) query, '=', i, false, 4, (Object) null);
                if (iIndexOf$default2 > length || iIndexOf$default2 == -1) {
                    iIndexOf$default2 = length;
                }
                String strSubstring = query.substring(i, iIndexOf$default2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String strSubstring2 = query.substring(iIndexOf$default2 + 1, length);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                linkedHashMap.put(strSubstring, strSubstring2);
                if (iIndexOf$default != -1) {
                    i = iIndexOf$default + 1;
                } else {
                    return linkedHashMap;
                }
            }
        } else {
            return MapsKt__MapsKt.emptyMap();
        }
    }

    public final String genUriKey(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        if (str == null) {
            str = "";
        }
        sb.append(str);
        if (str2 == null) {
            str2 = "";
        }
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        if (StringsKt__StringsJVMKt.endsWith$default(strRelease, "/", false, 2, null) && strRelease.length() > 1) {
            strRelease = strRelease.substring(0, strRelease.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strRelease, "substring(...)");
        }
        if (strRelease.length() <= 0) {
            return null;
        }
        return strRelease;
    }
}
