package X;

import com.bytedance.android.live.base.model.NameValuePair;
import com.bytedance.retrofit2.client.Request;
import com.ss.ugc.live.sdk.msg.network.HttpMethod;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.12NA, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12NA {
    public static final C19784712Mg LIZ(Request request, long j, long j2, List<? extends NameValuePair> pairs) {
        Map<String, String> map;
        Pair pair;
        Intrinsics.checkNotNullParameter(request, "<this>");
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (NameValuePair nameValuePair : pairs) {
            String name = nameValuePair.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            String value = nameValuePair.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            linkedHashMap.put(name, value);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        request.getBody().writeTo(byteArrayOutputStream);
        String url = request.getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) url, '?', 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            map = MapsKt__MapsKt.emptyMap();
        } else {
            String url2 = request.getUrl();
            Intrinsics.checkNotNullExpressionValue(url2, "getUrl(...)");
            String strSubstring = url2.substring(iIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strSubstring, new char[]{'&'}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSplit$default) {
                if (!StringsKt__StringsKt.isBlank((String) obj)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) str, '=', 0, false, 6, (Object) null);
                if (iIndexOf$default2 == -1) {
                    pair = TuplesKt.to(str, "");
                } else {
                    String strSubstring2 = str.substring(0, iIndexOf$default2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    String strSubstring3 = str.substring(iIndexOf$default2 + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                    pair = TuplesKt.to(strSubstring2, strSubstring3);
                }
                arrayList2.add(pair);
            }
            map = MapsKt__MapsKt.toMap(arrayList2);
        }
        C12Z7 c12z7 = new C12Z7();
        String url3 = request.getUrl();
        C12Z6 c12z6 = c12z7.LIZ;
        c12z6.LIZIZ = url3;
        c12z6.LIZJ = linkedHashMap;
        c12z6.LIZLLL = map;
        c12z6.LIZ = HttpMethod.POST;
        c12z6.LJIIIIZZ = j;
        c12z7.LIZ.LJI = request.getBody().mimeType();
        c12z7.LIZ.LJ = byteArrayOutputStream.toByteArray();
        C12Z6 c12z6LIZ = c12z7.LIZ();
        Intrinsics.checkNotNullExpressionValue(c12z6LIZ, "build(...)");
        return new C19784712Mg(j2, c12z6LIZ);
    }
}
