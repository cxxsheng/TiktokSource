package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.Iterator;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0cQw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1015870cQw {
    public static String LJ(View view) {
        if (view == null) {
            return null;
        }
        String str = "";
        do {
            Object tag = view.getTag(R.id.t_u);
            if (tag instanceof String) {
                str = (String) tag;
            } else {
                Object parent = view.getParent();
                if (parent instanceof View) {
                    view = (View) parent;
                } else {
                    view = null;
                }
            }
            if (str.length() != 0) {
                break;
            }
        } while (view != null);
        return str;
    }

    public static String LJFF(Object obj) {
        String str;
        View view;
        PageFinder pageFinder = new PageFinder();
        Fragment fragment = null;
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        pageFinder.btmPageId = str;
        if (obj instanceof View) {
            view = (View) obj;
        } else {
            view = null;
        }
        pageFinder.view = view;
        pageFinder.page = obj;
        if (obj instanceof Fragment) {
            fragment = (Fragment) obj;
        }
        pageFinder.fragment = fragment;
        return BtmSDK.INSTANCE.getPageId(pageFinder);
    }

    public static void LJI(Object page, String btm) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(btm, "btm");
        BtmSDK.INSTANCE.getDepend().registerPageInstance(page, btm, true);
    }

    public static void LJII(Object page, String bitCode) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(bitCode, "bitCode");
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(page);
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("biz_code", bitCode);
        btmSDK.setBcmPageParams(pageFinderVia, bcmParams, true);
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, C1015900cQz btmItemBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(btmItemBuilder, "btmItemBuilder");
        JSONObject jSONObjectLIZ = btmItemBuilder.LIZ();
        Iterator<String> itKeys = jSONObjectLIZ.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            eventMapBuilder.appendParam(next, jSONObjectLIZ.optString(next));
        }
    }

    public static void LIZJ(Map map, C1015900cQz btmItemBuilder) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(btmItemBuilder, "btmItemBuilder");
        JSONObject jSONObjectLIZ = btmItemBuilder.LIZ();
        Iterator<String> itKeys = jSONObjectLIZ.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkNotNull(next);
            map.put(next, jSONObjectLIZ.optString(next));
        }
    }

    public static void LIZLLL(EventMapBuilder eventMapBuilder, View view, String abcd, boolean z) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(abcd, "abcd");
        C1015900cQz c1015900cQz = new C1015900cQz(abcd, Boolean.valueOf(z));
        c1015900cQz.LIZIZ(view);
        c1015900cQz.LIZJ.setAddBtmChain(false);
        JSONObject jSONObjectLIZ = c1015900cQz.LIZ();
        Iterator<String> itKeys = jSONObjectLIZ.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            eventMapBuilder.appendParam(next, jSONObjectLIZ.optString(next));
        }
    }

    @Deprecated(message = "根据View来找页面很不靠谱，非常不推荐使用该方式来埋BTM", replaceWith = @ReplaceWith(expression = "appendBtmId(btmPageId, abcd, enterPage, addBtmChain, chainLength)", imports = {}))
    public static void LIZIZ(Map map, View view, String abcd, boolean z, boolean z2, int i) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(abcd, "abcd");
        C1015900cQz c1015900cQz = new C1015900cQz(abcd, Boolean.valueOf(z));
        c1015900cQz.LIZIZ(view);
        c1015900cQz.LIZJ.setAddBtmChain(z2);
        if (z2 && i > -1) {
            c1015900cQz.LIZJ.setBtmChainLength(i);
        }
        JSONObject jSONObjectLIZ = c1015900cQz.LIZ();
        Iterator<String> itKeys = jSONObjectLIZ.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkNotNull(next);
            map.put(next, jSONObjectLIZ.optString(next));
        }
    }
}
