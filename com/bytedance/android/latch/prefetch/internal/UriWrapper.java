package com.bytedance.android.latch.prefetch.internal;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class UriWrapper {
    public final String LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    public final Uri LIZ() {
        Object value = this.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-uri>(...)");
        return (Uri) value;
    }

    public UriWrapper(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new Function0<Uri>() { // from class: com.bytedance.android.latch.prefetch.internal.UriWrapper$uri$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Uri invoke() {
                return Uri.parse(this.this$0.LIZ);
            }
        });
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.bytedance.android.latch.prefetch.internal.UriWrapper$host$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                String host = this.this$0.LIZ().getHost();
                if (host == null) {
                    return "";
                }
                return host;
            }
        });
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new Function0<SortedMap<String, String>>() { // from class: com.bytedance.android.latch.prefetch.internal.UriWrapper$queryMap$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ SortedMap<String, String> invoke() throws UnsupportedEncodingException {
                String query;
                List<String> listSplit$default;
                Uri uriLIZ = this.this$0.LIZ();
                Intrinsics.checkNotNullParameter(uriLIZ, "<this>");
                TreeMap treeMap = new TreeMap();
                String fragment = uriLIZ.getFragment();
                if (fragment != null && StringsKt__StringsKt.contains$default((CharSequence) fragment, (CharSequence) "?", false, 2, (Object) null)) {
                    for (String str : StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsKt.split$default((CharSequence) fragment, new String[]{"?"}, false, 0, 6, (Object) null).get(1), new String[]{"&"}, false, 0, 6, (Object) null)) {
                        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, "=", 0, false, 6, (Object) null);
                        if (iIndexOf$default >= 0) {
                            String strSubstring = str.substring(0, iIndexOf$default);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            String strDecode = URLDecoder.decode(strSubstring, "UTF-8");
                            Intrinsics.checkNotNullExpressionValue(strDecode, "decode(pair.substring(0, index), \"UTF-8\")");
                            String strSubstring2 = str.substring(iIndexOf$default + 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                            String strDecode2 = URLDecoder.decode(strSubstring2, "UTF-8");
                            Intrinsics.checkNotNullExpressionValue(strDecode2, "decode(pair.substring(index + 1), \"UTF-8\")");
                            treeMap.put(strDecode, strDecode2);
                        }
                    }
                }
                String query2 = uriLIZ.getQuery();
                if (query2 != null && query2.length() != 0 && (query = uriLIZ.getQuery()) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) query, new String[]{"&"}, false, 0, 6, (Object) null)) != null) {
                    for (String str2 : listSplit$default) {
                        int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) str2, "=", 0, false, 6, (Object) null);
                        if (iIndexOf$default2 >= 0) {
                            String strSubstring3 = str2.substring(0, iIndexOf$default2);
                            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                            String strDecode3 = URLDecoder.decode(strSubstring3, "UTF-8");
                            Intrinsics.checkNotNullExpressionValue(strDecode3, "decode(pair.substring(0, index), \"UTF-8\")");
                            String strSubstring4 = str2.substring(iIndexOf$default2 + 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                            String strDecode4 = URLDecoder.decode(strSubstring4, "UTF-8");
                            Intrinsics.checkNotNullExpressionValue(strDecode4, "decode(pair.substring(index + 1), \"UTF-8\")");
                            treeMap.put(strDecode3, strDecode4);
                        }
                    }
                }
                return treeMap;
            }
        });
        this.LJ = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.bytedance.android.latch.prefetch.internal.UriWrapper$path$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                String path = this.this$0.LIZ().getPath();
                if (path == null) {
                    return "";
                }
                return path;
            }
        });
        this.LJFF = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.bytedance.android.latch.prefetch.internal.UriWrapper$hash$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() throws UnsupportedEncodingException {
                String fragment = this.this$0.LIZ().getFragment();
                if (fragment == null) {
                    fragment = "";
                }
                if (StringsKt__StringsKt.contains$default((CharSequence) fragment, (CharSequence) "?", false, 2, (Object) null)) {
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) fragment, new String[]{"?"}, false, 0, 6, (Object) null);
                    UriWrapper uriWrapper = this.this$0;
                    String str = (String) listSplit$default.get(1);
                    if (str.length() > 0) {
                        for (String str2 : StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"&"}, false, 0, 6, (Object) null)) {
                            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str2, "=", 0, false, 6, (Object) null);
                            if (iIndexOf$default > 0) {
                                Map map = (Map) uriWrapper.LIZLLL.getValue();
                                String strSubstring = str2.substring(0, iIndexOf$default);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                String strDecode = URLDecoder.decode(strSubstring, "UTF-8");
                                String strSubstring2 = str2.substring(iIndexOf$default + 1);
                                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                map.put(strDecode, URLDecoder.decode(strSubstring2, "UTF-8"));
                            }
                        }
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('#');
                    sb.append((String) listSplit$default.get(0));
                    return StringBuilderCache.release(sb);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('#');
                sb2.append(fragment);
                return StringBuilderCache.release(sb2);
            }
        });
    }
}
