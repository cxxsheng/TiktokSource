package X;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0qT5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1555360qT5 {
    public final String LIZ;

    public C1555360qT5(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = key;
    }

    public static WebResourceResponse LIZ(Uri uri, C1561440qct c1561440qct) {
        Object obj;
        String host;
        String lastPathSegment;
        if (uri == null) {
            return null;
        }
        HashMap<String, Object> map = c1561440qct.LIZJ;
        if (map == null) {
            obj = null;
        } else {
            obj = map.get("ad_orange_preload_html");
        }
        if (!(obj instanceof Boolean)) {
            obj = null;
        }
        if (!Intrinsics.areEqual(obj, Boolean.TRUE) || (host = uri.getHost()) == null || !StringsKt__StringsKt.contains$default((CharSequence) host, (CharSequence) "chengzijianzhan", false, 2, (Object) null) || (lastPathSegment = uri.getLastPathSegment()) == null) {
            return null;
        }
        String str = C1555400qT9.LIZJ.get(lastPathSegment);
        if (str == null) {
            c1561440qct.LIZ().LIZ();
            return null;
        }
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
        WebResourceResponse webResourceResponseLIZIZ = LIZIZ(new ByteArrayInputStream(bytes), "text/html", "utf-8");
        c1561440qct.LIZ().LIZIZ();
        c1561440qct.LIZ().LIZLLL();
        return webResourceResponseLIZIZ;
    }

    public static WebResourceResponse LIZIZ(InputStream inputStream, String str, String str2) {
        try {
            HashMap map = new HashMap();
            map.put("Access-Control-Allow-Origin", "*");
            if (TextUtils.equals(str, "font/ttf")) {
                return new WebResourceResponse(str, str2, CameraPositionSearchWaitTime.DEFAULT, "OK", map, inputStream);
            }
            WebResourceResponse webResourceResponse = new WebResourceResponse(str, str2, inputStream);
            webResourceResponse.setResponseHeaders(map);
            return webResourceResponse;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.pre1.AdPreloadUrlInterceptor", "lolocres1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
