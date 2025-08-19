package X;

import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0680, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0680 {
    public static final int LIZ;
    public static final int LIZIZ;

    static {
        C1621630sBy.LIZJ(14.0f);
        LIZ = C1621630sBy.LIZJ(5.0f);
        LIZIZ = C1621630sBy.LIZJ(12.0f);
    }

    public static final String LIZ(String lynxUrl, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(lynxUrl, "lynxUrl");
        Intrinsics.checkNotNullParameter(params, "params");
        UrlBuilder urlBuilder = new UrlBuilder(lynxUrl);
        for (Map.Entry entry : ((LinkedHashMap) params).entrySet()) {
            urlBuilder.addParam((String) entry.getKey(), (String) entry.getValue());
        }
        String strBuild = urlBuilder.build();
        Intrinsics.checkNotNullExpressionValue(strBuild, "build(...)");
        return strBuild;
    }
}
