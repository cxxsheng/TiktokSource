package X;

import android.net.Uri;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0W42, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W42 {
    @JvmStatic
    public static Map LIZ(Aweme aweme) {
        AnchorInfo anchorInfo;
        String openUrl;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (openUrl = anchorInfo.getOpenUrl()) != null) {
            Uri uri = Uri.parse(openUrl);
            if (StringsKt__StringsJVMKt.startsWith$default(openUrl, "aweme://webview/?", false, 2, null) && !uri.isOpaque()) {
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                for (String str : queryParameterNames) {
                    String queryParameter = uri.getQueryParameter(str);
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                    linkedHashMap.put(str, queryParameter);
                }
            }
        }
        return linkedHashMap;
    }
}
