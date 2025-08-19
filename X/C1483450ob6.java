package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0ob6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1483450ob6 {
    public static final C1F5J LIZ = new C1F5J("sslocal://webcast_redirect?entry=initialize", "initialize", null, null, null);

    @JvmStatic
    public static final C1F5J LIZIZ(String str) {
        Object obj = null;
        if (str == null) {
            return null;
        }
        try {
            Uri uri = Uri.parse(str);
            if (!TextUtils.equals(uri.getHost(), "webcast_redirect")) {
                return null;
            }
            Intrinsics.checkNotNull(uri);
            Map<String, String> mapLIZ = LIZ(uri);
            String str2 = mapLIZ.get("entry");
            String str3 = mapLIZ.get("scheme_query");
            String str4 = mapLIZ.get("url_query");
            String str5 = mapLIZ.get("default_schema");
            boolean zAreEqual = Intrinsics.areEqual(mapLIZ.get("decode_query_value"), ProfileManager.VERSION);
            Intrinsics.checkNotNull(str2);
            C1F5J c1f5j = new C1F5J(str, str2, str3, str4, str5);
            c1f5j.LJFF = zAreEqual;
            return c1f5j;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.sc.api.ut.web36", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            return (C1F5J) obj;
        }
    }

    @JvmStatic
    public static final Map<String, String> LIZ(Uri url) {
        String str;
        Intrinsics.checkNotNullParameter(url, "url");
        String encodedQuery = url.getEncodedQuery();
        if (encodedQuery != null && encodedQuery.length() != 0) {
            HashMap map = new HashMap();
            for (String str2 : (String[]) StringsKt__StringsKt.split$default((CharSequence) encodedQuery, new String[]{"&"}, false, 0, 6, (Object) null).toArray(new String[0])) {
                String[] strArr = (String[]) StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"="}, false, 0, 6, (Object) null).toArray(new String[0]);
                StringBuilder sb = new StringBuilder();
                if (strArr.length == 2) {
                    str = strArr[0];
                    sb.append(strArr[1]);
                } else {
                    str = "";
                }
                if (strArr.length > 2) {
                    str = strArr[0];
                    int length = strArr.length;
                    for (int i = 1; i < length; i++) {
                        sb.append(strArr[i]);
                        sb.append("=");
                    }
                }
                if (!TextUtils.isEmpty(str)) {
                    map.put(str, Uri.decode(sb.toString()));
                }
            }
            return map;
        }
        return MapsKt__MapsKt.emptyMap();
    }
}
