package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0ZoS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C915130ZoS {
    public static final List<String> LIZ;

    static {
        ArrayList arrayList = new ArrayList();
        if (LiveFlavorUtils.isDouyin) {
            arrayList.add("snssdk32");
        }
        List<? extends String> spValue = new SSettingKey<List<? extends String>>() { // from class: X.0Osa
            {
                new ArrayList();
                new ArrayList();
            }
        }.getSpValue();
        Intrinsics.checkNotNullExpressionValue(spValue, "getSpValue(...)");
        arrayList.addAll(spValue);
        LIZ = arrayList;
    }

    public static Map LIZ(String str) {
        String str2;
        HashMap map = new HashMap();
        if (str != null) {
            for (String str3 : (String[]) StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"&"}, false, 0, 6, (Object) null).toArray(new String[0])) {
                String[] strArr = (String[]) StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{"="}, false, 0, 6, (Object) null).toArray(new String[0]);
                StringBuilder sb = new StringBuilder();
                if (strArr.length == 2) {
                    str2 = strArr[0];
                    sb.append(strArr[1]);
                } else {
                    str2 = "";
                }
                if (strArr.length > 2) {
                    str2 = strArr[0];
                    int length = strArr.length;
                    for (int i = 1; i < length; i++) {
                        sb.append(strArr[i]);
                        sb.append("=");
                    }
                }
                if (!TextUtils.isEmpty(str2)) {
                    map.put(str2, Uri.decode(sb.toString()));
                }
            }
        }
        return map;
    }

    @JvmStatic
    public static final Uri LIZJ(Uri uri) {
        String host;
        String scheme;
        String encodedQuery;
        Object obj;
        Map mapMinus;
        List<? extends C319950CZi> value = C914960ZoB.LIZ.getValue();
        if (value != null) {
            for (C319950CZi c319950CZi : value) {
                List listSplit$default = null;
                if (uri != null) {
                    host = uri.getHost();
                    scheme = uri.getScheme();
                } else {
                    host = null;
                    scheme = null;
                }
                if (Intrinsics.areEqual(host, c319950CZi.LIZ) && LIZIZ(uri, c319950CZi.LIZIZ)) {
                    if (uri != null) {
                        encodedQuery = uri.getEncodedQuery();
                    } else {
                        encodedQuery = null;
                    }
                    Map mapLIZ = LIZ(encodedQuery);
                    String strLIZ = c319950CZi.LIZ();
                    if (strLIZ != null) {
                        listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLIZ, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                    }
                    Map mapLIZ2 = LIZ(c319950CZi.LIZIZ());
                    Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    if (listSplit$default != null && (mapMinus = MapsKt__MapsKt.minus(mapLIZ, (Iterable) listSplit$default)) != null) {
                        mapEmptyMap = mapMinus;
                    }
                    Map mapPlus = MapsKt__MapsKt.plus(mapEmptyMap, mapLIZ2);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("isReplaceSchema=");
                    sb.append(mapPlus);
                    ALogger.i("SchemaInterceptHandler", StringBuilderCache.release(sb));
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(scheme);
                    sb2.append("://");
                    sb2.append(c319950CZi.LIZ);
                    if (mapPlus.isEmpty()) {
                        obj = Unit.INSTANCE;
                    } else {
                        obj = "?";
                    }
                    sb2.append(obj);
                    for (Map.Entry entry : mapPlus.entrySet()) {
                        sb2.append((String) entry.getKey());
                        sb2.append("=");
                        sb2.append(Uri.encode(String.valueOf(entry.getValue())));
                        sb2.append("&");
                    }
                    uri = Uri.parse(StringsKt__StringsKt.removeSuffix(sb2, "&").toString());
                }
            }
        }
        return uri;
    }

    public static boolean LIZIZ(Uri uri, String str) {
        String host;
        String queryParameter;
        Object obj;
        String string;
        if (Intrinsics.areEqual(str, "*")) {
            return true;
        }
        Map mapLIZ = LIZ(str);
        if (uri != null) {
            host = uri.getHost();
        } else {
            host = null;
        }
        if (!Intrinsics.areEqual(host, "webcast_webview") && !Intrinsics.areEqual(host, "webcast_lynxview")) {
            for (Map.Entry entry : ((HashMap) mapLIZ).entrySet()) {
                if (uri == null || uri.getQueryParameter((String) entry.getKey()) == null || !Intrinsics.areEqual(uri.getQueryParameter((String) entry.getKey()), entry.getValue())) {
                    return false;
                }
            }
            return true;
        }
        if (uri == null || (queryParameter = uri.getQueryParameter("url")) == null || (obj = ((HashMap) mapLIZ).get("url")) == null || (string = obj.toString()) == null) {
            return false;
        }
        return StringsKt__StringsJVMKt.startsWith$default(queryParameter, string, false, 2, null);
    }
}
