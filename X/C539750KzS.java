package X;

import android.os.Bundle;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.ss.android.ugc.aweme.sticker.channel.network.RequestInfo;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KzS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C539750KzS {
    public static final RequestInfo LIZ(Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        RequestInfo requestInfo = new RequestInfo(str);
        requestInfo.setRequestType("GET");
        if (bundle != null && bundle.getInt("parse_query") == 1) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            UrlUtils.parseUrl(requestInfo.getUrl(), linkedHashMap);
            requestInfo.setParamsMap(C2045307t2.LIZ(linkedHashMap));
        }
        return requestInfo;
    }
}
