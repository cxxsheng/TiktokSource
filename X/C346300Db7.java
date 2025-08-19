package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Db7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C346300Db7 {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZIZ(String str) {
        if (str != null && str.length() != 0) {
            Uri uri = Uri.parse(str);
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str2 : queryParameterNames) {
                String queryParameter = uri.getQueryParameter(str2);
                if (queryParameter == null) {
                    queryParameter = "";
                }
                linkedHashMap.put(str2, queryParameter);
            }
            return MapsKt__MapsKt.toMap(linkedHashMap);
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public static Uri LIZ(Context context, PageFinder pageFinder, String schema, String btm, Map map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(btm, "btm");
        if (pageFinder != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            BcmParams bcmParams = new BcmParams();
            bcmParams.merge((Map<String, ? extends Object>) map);
            String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(btm, pageFinder, bcmParams);
            if (strCreateJumpSourceBtmToken != null && strCreateJumpSourceBtmToken.length() != 0) {
                Uri uriBuild = Uri.parse(schema).buildUpon().appendQueryParameter("source_btm_token", strCreateJumpSourceBtmToken).build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                return uriBuild;
            }
        }
        Uri uri = Uri.parse(schema);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return uri;
    }
}
