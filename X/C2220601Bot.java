package X;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.ies.security.processor.ILoadURLProcessor;
import com.coremedia.iso.boxes.UserBox;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bot, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2220601Bot implements ILoadURLProcessor {
    public static final C2220601Bot LIZ = new C2220601Bot();
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"lbs", "geo", "imei_md5_x", "idfa_x", "oaid_x", "oaid_md5_x", "android_id_md5_x", "mac_x", "mac1_x", "did", "uid", "idfa", "imei", UserBox.TYPE, "udid", "gaid", "dix_x", "openudid_x", "openudid", "open_udid", "androidid1", "deviceid", "union_imei", "gid", "caid1_x", "caid2_x", "oaid", "oaid_md5", "androidid", "mac", "mac1", "caid1", "caid2", "tt_id", "__LBS__", "__GEO__", "__IMEI_MD5_X__", "__IDFA_X__", "__OAID_X__", "__OAID_MD5_X__", "__ANDROID_ID_MD5_X__", "__MAC_X__", "__MAC1_X__", "__DID__", "__UID__", "__IDFA__", "__IMEI__", "__UUID__", "__UDID__", "__GAID__", "__DIX_X__", "__OPENUDID_X__", "__OPENUDID__", "__OPEN_UDID__", "__ANDROIDID1__", "__DEVICEID__", "__UNION_IMEI__", "__GID__", "__CAID1_X__", "__CAID2_X__", "__OAID__", "__OAID_MD5__", "__ANDROIDID__", "__MAC__", "__MAC1__", "__CAID1__", "__CAID2__", "__TT_ID__"});
    public static final ArrayList<String> LIZJ;

    static {
        C3283019a.LIZ.getClass();
        ArrayList<String> arrayListLIZJ = C3283019a.LIZ().LIZJ();
        if (arrayListLIZJ == null) {
            arrayListLIZJ = new ArrayList<>();
        }
        LIZJ = arrayListLIZJ;
    }

    public static List LIZJ(String urlStr) {
        Intrinsics.checkNotNullParameter(urlStr, "urlStr");
        Uri uri = Uri.parse(urlStr);
        ArrayList arrayList = new ArrayList();
        if (uri != null) {
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (Object obj : queryParameterNames) {
                if (LIZIZ.contains(obj) || LIZJ.contains(obj)) {
                    Intrinsics.checkNotNull(obj);
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.ies.security.processor.ILoadURLProcessor
    public final String onLoadUrl(WebView webView, String str) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Intrinsics.checkNotNull(str);
        return LIZIZ(webView, str, FetchV3Method.METHOD_GET);
    }

    @Override // com.bytedance.ies.security.processor.ILoadURLProcessor
    public final String onPostUrl(WebView webView, String str) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Intrinsics.checkNotNull(str);
        return LIZIZ(webView, str, "post");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(android.webkit.WebView r16, java.lang.String r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2220601Bot.LIZIZ(android.webkit.WebView, java.lang.String, java.lang.String):java.lang.String");
    }
}
