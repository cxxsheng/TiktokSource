package X;

import android.net.Uri;
import android.view.View;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.order.IOrderSchema;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* renamed from: X.0D0O, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D0O {
    public static final C330710Cr4 LJII(Map<String, ? extends Object> map) {
        String str;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Object obj = map.get("btm_code");
        Map map2 = null;
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        Object obj2 = map.get("bcm_context");
        if (obj2 instanceof Map) {
            map2 = (Map) obj2;
        }
        return new C330710Cr4(str, map2);
    }

    public static final String LIZLLL(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (StringUtilsKt.takeIfNotEmpty(str2) != null) {
            return ECUrlUtil.INSTANCE.replaceOrAppendUriParameter(str, "source_btm_token", str2);
        }
        return str;
    }

    public static void LJI(IOrderSchema iOrderSchema, PageFinder pageFinder) {
        Intrinsics.checkNotNullParameter(iOrderSchema, "<this>");
        Intrinsics.checkNotNullParameter(pageFinder, "pageFinder");
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(BtmSDK.INSTANCE.createJumpSourceBtmToken("a1.b5267.c7323.d7439", pageFinder, null));
        if (strTakeIfNotEmpty != null) {
            iOrderSchema.replaceOrAppendParam("source_btm_token", strTakeIfNotEmpty);
        }
    }

    public static String LJFF(String str, PageFinder pageFinder, String str2) {
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(pageFinder, "pageFinder");
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(BtmSDK.INSTANCE.createJumpSourceBtmToken(str2, pageFinder, null));
        if (strTakeIfNotEmpty != null && (strLIZLLL = LIZLLL(str, strTakeIfNotEmpty)) != null) {
            return strLIZLLL;
        }
        return str;
    }

    public static final Uri LIZ(Uri uri, View view, C330710Cr4 c330710Cr4) {
        Uri uriReplaceOrAppendParameter;
        Intrinsics.checkNotNullParameter(uri, "<this>");
        if (c330710Cr4 != null && c330710Cr4.LIZIZ() != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            String strLIZIZ = c330710Cr4.LIZIZ();
            PageFinder pageFinderVia = PageFinder.via(view);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(btmSDK.createJumpSourceBtmToken(strLIZIZ, pageFinderVia, BcmParams.Companion.fromMap(c330710Cr4.LIZ())));
            if (strTakeIfNotEmpty != null && (uriReplaceOrAppendParameter = ECUrlUtil.INSTANCE.replaceOrAppendParameter(uri, "source_btm_token", strTakeIfNotEmpty)) != null) {
                return uriReplaceOrAppendParameter;
            }
        }
        return uri;
    }

    public static final void LJ(IOrderSchema iOrderSchema, View view, Pair... params) {
        Intrinsics.checkNotNullParameter(iOrderSchema, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MapsKt__MapsKt.putAll(linkedHashMap, SequencesKt___SequencesKt.filterNotNull(ArraysKt___ArraysKt.asSequence(params)));
        BcmParams bcmParamsFromMap = BcmParams.Companion.fromMap(linkedHashMap);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(btmSDK.createJumpSourceBtmToken("a1.b5267.c7323.d7439", pageFinderVia, bcmParamsFromMap));
        if (strTakeIfNotEmpty != null) {
            iOrderSchema.replaceOrAppendParam("source_btm_token", strTakeIfNotEmpty);
        }
    }

    public static final String LIZIZ(String str, View view, String str2, BcmParams bcmParams) {
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(bcmParams, "bcmParams");
        if (str2 == null) {
            return str;
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(btmSDK.createJumpSourceBtmToken(str2, pageFinderVia, bcmParams));
        if (strTakeIfNotEmpty != null && (strLIZLLL = LIZLLL(str, strTakeIfNotEmpty)) != null) {
            return strLIZLLL;
        }
        return str;
    }

    public static final String LIZJ(String str, View view, String str2, Pair<String, ? extends Object>... params) {
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        if (str2 == null) {
            return str;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MapsKt__MapsKt.putAll(linkedHashMap, SequencesKt___SequencesKt.filterNotNull(ArraysKt___ArraysKt.asSequence(params)));
        BcmParams bcmParamsFromMap = BcmParams.Companion.fromMap(linkedHashMap);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(btmSDK.createJumpSourceBtmToken(str2, pageFinderVia, bcmParamsFromMap));
        if (strTakeIfNotEmpty != null && (strLIZLLL = LIZLLL(str, strTakeIfNotEmpty)) != null) {
            return strLIZLLL;
        }
        return str;
    }
}
