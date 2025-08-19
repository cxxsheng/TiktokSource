package X;

import android.view.View;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0cQr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1015820cQr {
    public static String LIZJ(View view) {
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

    public static void LIZLLL(Object page, String btm) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(btm, "btm");
        HostServiceUtilsKt.LJIIL().LJIIIIZZ(page, btm, true);
    }

    public static void LJ(Object page, String bitCode) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(bitCode, "bitCode");
        HostServiceUtilsKt.LJIIL().LJIIZILJ(page, bitCode, true);
    }

    public static void LIZ(Map map, C1015800cQp btmItemBuilder) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(btmItemBuilder, "btmItemBuilder");
        JSONObject jSONObjectLIZ = btmItemBuilder.LIZ();
        Iterator<String> itKeys = jSONObjectLIZ.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "json.keys()");
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            Intrinsics.checkNotNullExpressionValue(key, "key");
            map.put(key, jSONObjectLIZ.optString(key));
        }
    }

    public static void LIZIZ(C1909230zfq c1909230zfq, View view, String abcd) {
        Intrinsics.checkNotNullParameter(c1909230zfq, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(abcd, "abcd");
        C1015800cQp c1015800cQp = new C1015800cQp(abcd, Boolean.FALSE);
        c1015800cQp.LIZLLL = view;
        c1015800cQp.LIZJ.withView(view);
        c1015800cQp.LIZJ.setAddBtmChain(false);
        JSONObject jSONObjectLIZ = c1015800cQp.LIZ();
        Iterator<String> itKeys = jSONObjectLIZ.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "json.keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            c1909230zfq.LIZLLL(next, jSONObjectLIZ.optString(next));
        }
    }
}
