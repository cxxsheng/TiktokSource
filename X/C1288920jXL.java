package X;

import com.bytedance.retrofit2.client.Header;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jXL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1288920jXL {
    public final Map<String, List<Header>> LIZ;

    public final List<Header> LIZIZ() {
        Map<String, List<Header>> map = this.LIZ;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((LinkedHashMap) map).entrySet().iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, (List) ((Map.Entry) it.next()).getValue());
        }
        return arrayList;
    }

    public final void LJ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ.remove(LIZLLL(name));
    }

    public static String LIZLLL(String str) {
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "Locale.getDefault()");
        if (str != null) {
            String lowerCase = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            return lowerCase;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public final String LIZJ(String name) {
        Object next;
        Intrinsics.checkNotNullParameter(name, "name");
        List list = (List) ((LinkedHashMap) this.LIZ).get(LIZLLL(name));
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((Header) next).getValue() != null) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Header header = (Header) next;
        if (header == null) {
            return null;
        }
        return header.getValue();
    }

    public C1288920jXL(List<Header> originHeaders) {
        Intrinsics.checkNotNullParameter(originHeaders, "originHeaders");
        this.LIZ = new LinkedHashMap();
        for (Header header : originHeaders) {
            String name = header.getName();
            Intrinsics.checkNotNullExpressionValue(name, "header.name");
            Map<String, List<Header>> map = this.LIZ;
            String strLIZLLL = LIZLLL(name);
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            Object arrayList = linkedHashMap.get(strLIZLLL);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strLIZLLL, arrayList);
            }
            ((List) arrayList).add(header);
        }
    }

    public final void LIZ(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        Header header = new Header(name, value);
        Map<String, List<Header>> map = this.LIZ;
        String strLIZLLL = LIZLLL(name);
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object arrayList = linkedHashMap.get(strLIZLLL);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(strLIZLLL, arrayList);
        }
        ((List) arrayList).add(header);
    }

    public final void LJFF(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        Map<String, List<Header>> map = this.LIZ;
        String strLIZLLL = LIZLLL(name);
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object arrayList = linkedHashMap.get(strLIZLLL);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(strLIZLLL, arrayList);
        }
        List list = (List) arrayList;
        list.clear();
        list.add(new Header(name, value));
    }
}
