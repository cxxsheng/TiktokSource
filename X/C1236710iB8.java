package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iB8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1236710iB8 {
    public static String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Biz");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static Map LIZIZ(C1236380iAb c1236380iAb) {
        String scheme;
        String strLIZIZ;
        String encodedPath;
        String str;
        String str2;
        String str3;
        List<String> listEmptyList;
        List<String> listEmptyList2;
        List<String> listEmptyList3;
        List<String> listEmptyList4;
        List<String> listEmptyList5;
        List<String> listEmptyList6;
        List<String> listEmptyList7;
        List<String> listEmptyList8;
        String strLIZJ;
        String str4;
        int i;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, ? extends Object> map = c1236380iAb.LJIILJJIL;
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                Object value = entry.getValue();
                if (value != null) {
                    if (value instanceof Number) {
                        linkedHashMap.put(LIZ(entry.getKey()), value);
                    } else if (value instanceof Boolean) {
                        linkedHashMap.put(LIZ(entry.getKey()), value);
                    } else if ((value instanceof Character) || (value instanceof String)) {
                        linkedHashMap.put(LIZ(entry.getKey()), value.toString());
                    }
                }
            }
        }
        linkedHashMap.put("source", "app_jump");
        Uri uri = c1236380iAb.LJIILL;
        linkedHashMap.put("url", String.valueOf(uri));
        String encodedQuery = null;
        if (uri != null) {
            scheme = uri.getScheme();
            strLIZIZ = C5767026o.LIZIZ(uri);
            encodedPath = uri.getEncodedPath();
            encodedQuery = uri.getEncodedQuery();
        } else {
            scheme = null;
            strLIZIZ = null;
            encodedPath = null;
        }
        String str5 = "";
        if (scheme == null) {
            str = "";
        } else {
            str = scheme;
        }
        linkedHashMap.put("scheme", str);
        if (strLIZIZ == null) {
            str2 = "";
        } else {
            str2 = strLIZIZ;
        }
        linkedHashMap.put("host", str2);
        if (encodedPath == null) {
            str3 = "";
        } else {
            str3 = encodedPath;
        }
        linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str3);
        if (encodedQuery == null) {
            encodedQuery = "";
        }
        linkedHashMap.put("query", encodedQuery);
        String string = new Uri.Builder().scheme(scheme).authority(strLIZIZ).toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "Uri.Builder().scheme(sch…uthority(host).toString()");
        linkedHashMap.put("scheme_to_host", string);
        String string2 = new Uri.Builder().scheme(scheme).authority(strLIZIZ).encodedPath(encodedPath).toString();
        Intrinsics.checkExpressionValueIsNotNull(string2, "Uri.Builder().scheme(sch…h(encodedPath).toString()");
        linkedHashMap.put("scheme_to_path", string2);
        String str6 = c1236380iAb.LJIJI;
        if (str6 == null) {
            str6 = "";
        }
        linkedHashMap.put(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, str6);
        String str7 = c1236380iAb.LJIILLIIL;
        if (str7 == null) {
            str7 = "";
        }
        linkedHashMap.put("action", str7);
        String str8 = c1236380iAb.LJIIZILJ;
        if (str8 == null) {
            str8 = "";
        }
        linkedHashMap.put("data_type", str8);
        String str9 = c1236380iAb.LJIJ;
        if (str9 == null) {
            str9 = "";
        }
        linkedHashMap.put("category", str9);
        String str10 = c1236380iAb.LIZLLL;
        if (str10 != null) {
            linkedHashMap.put("target_pkg", str10);
        }
        String str11 = c1236380iAb.LJ;
        if (str11 == null) {
            str11 = "";
        }
        linkedHashMap.put("cert_token", str11);
        C1236740iBB c1236740iBB = c1236380iAb.LJFF;
        if (c1236740iBB == null || (listEmptyList = c1236740iBB.LJIIIIZZ()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        linkedHashMap.put("cert_trust_scheme", listEmptyList);
        if (c1236740iBB == null || (listEmptyList2 = c1236740iBB.LJ()) == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        linkedHashMap.put("cert_trust_host", listEmptyList2);
        if (c1236740iBB == null || (listEmptyList3 = c1236740iBB.LJI()) == null) {
            listEmptyList3 = CollectionsKt__CollectionsKt.emptyList();
        }
        linkedHashMap.put("cert_trust_path", listEmptyList3);
        if (c1236740iBB == null || (listEmptyList4 = c1236740iBB.LJIIIZ()) == null) {
            listEmptyList4 = CollectionsKt__CollectionsKt.emptyList();
        }
        linkedHashMap.put("cert_trust_url", listEmptyList4);
        if (c1236740iBB == null || (listEmptyList5 = c1236740iBB.LIZ()) == null) {
            listEmptyList5 = CollectionsKt__CollectionsKt.emptyList();
        }
        linkedHashMap.put("cert_trust_action", listEmptyList5);
        if (c1236740iBB == null || (listEmptyList6 = c1236740iBB.LIZLLL()) == null) {
            listEmptyList6 = CollectionsKt__CollectionsKt.emptyList();
        }
        linkedHashMap.put("cert_trust_data_type", listEmptyList6);
        if (c1236740iBB == null || (listEmptyList7 = c1236740iBB.LIZIZ()) == null) {
            listEmptyList7 = CollectionsKt__CollectionsKt.emptyList();
        }
        linkedHashMap.put("cert_trust_category", listEmptyList7);
        if (c1236740iBB == null || (listEmptyList8 = c1236740iBB.LJII()) == null) {
            listEmptyList8 = CollectionsKt__CollectionsKt.emptyList();
        }
        linkedHashMap.put("cert_trust_package", listEmptyList8);
        if (c1236740iBB == null || (strLIZJ = c1236740iBB.LIZJ()) == null) {
            strLIZJ = "";
        }
        linkedHashMap.put("cert_control", strLIZJ);
        linkedHashMap.put("is_from_deeplink", Boolean.FALSE);
        C1236830iBK c1236830iBK = c1236380iAb.LJII;
        if (c1236830iBK == null || (str4 = c1236830iBK.LIZ) == null) {
            str4 = "empty";
        }
        linkedHashMap.put("sec_result_action", str4);
        C1236200iAJ c1236200iAJ = c1236380iAb.LJI;
        if (c1236200iAJ != null) {
            i = c1236200iAJ.LIZ;
        } else {
            i = 300;
        }
        linkedHashMap.put("sec_result_level", Integer.valueOf(i));
        String str12 = c1236380iAb.LJJII;
        if (str12 == null) {
            str12 = "";
        }
        linkedHashMap.put("ug_last_id", str12);
        String str13 = c1236380iAb.LJJIII;
        if (str13 != null) {
            str5 = str13;
        }
        linkedHashMap.put("ug_present_id", str5);
        return linkedHashMap;
    }
}
