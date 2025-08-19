package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.02Gd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C601602Gd {
    public static final boolean LIZJ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public static final void LIZLLL(List list, Function1 predicate) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((Boolean) predicate.invoke(it.next())).booleanValue()) {
                it.remove();
            }
        }
    }

    public static final String LIZIZ(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (Uri.parse(str).isRelative()) {
            Uri uri = Uri.parse(str2);
            Uri.Builder builderAuthority = new Uri.Builder().scheme(uri.getScheme()).authority(uri.getAuthority());
            if (StringsKt__StringsJVMKt.startsWith$default(str, "/", false, 2, null)) {
                str = str.substring(1);
                Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
            }
            String string = builderAuthority.appendEncodedPath(str).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return str;
    }

    public static final String LJ(String str, List<String> list) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (list != null && !list.isEmpty()) {
            Uri uri = Uri.parse(str);
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            Set<String> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(queryParameterNames);
            mutableSet.removeAll(list);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableSet, 10));
            for (String str2 : mutableSet) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append('=');
                sb.append(uri.getQueryParameter(str2));
                arrayList.add(StringBuilderCache.release(sb));
            }
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, "&", null, null, 0, null, null, 62, null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(uri.buildUpon().clearQuery().build());
            sb2.append('?');
            sb2.append(strJoinToString$default);
            return StringBuilderCache.release(sb2);
        }
        return str;
    }

    public static final String LIZ(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        boolean z = false;
        if (str2.length() != 0 && str3 != null && str3.length() != 0) {
            int length = str.length();
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (str.charAt(i) == '?') {
                    if (i > 0) {
                        z = true;
                    }
                } else {
                    i++;
                }
            }
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('&');
                sb.append(str2);
                sb.append('=');
                sb.append(str3);
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append('?');
            sb2.append(str2);
            sb2.append('=');
            sb2.append(str3);
            return StringBuilderCache.release(sb2);
        }
        return str;
    }
}
