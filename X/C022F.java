package X;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.022F, reason: invalid class name */
/* loaded from: classes.dex */
public class C022F {
    public final List<String> LIZ;
    public final List<String> LIZIZ;

    public static C022F LIZ(Uri uri) {
        List listEmptyList;
        List<String> listEmptyList2;
        String host;
        if (uri == null || (host = uri.getHost()) == null || (listEmptyList = StringsKt__StringsKt.split$default((CharSequence) host, new char[]{'.'}, false, 0, 6, (Object) null)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listEmptyList) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        arrayList.add("/");
        if (uri == null || (listEmptyList2 = uri.getPathSegments()) == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList2 = new ArrayList();
        for (String it : listEmptyList2) {
            Intrinsics.checkNotNullExpressionValue(it, "it");
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) it, new char[]{'.'}, false, 0, 6, (Object) null);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : listSplit$default) {
                if (((String) obj2).length() > 0) {
                    arrayList3.add(obj2);
                }
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList2, arrayList3);
        }
        arrayList.addAll(arrayList2);
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames.isEmpty()) {
            return new C022F(arrayList, null);
        }
        return new C022F(arrayList, new ArrayList(queryParameterNames));
    }

    public C022F(List<String> list, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
