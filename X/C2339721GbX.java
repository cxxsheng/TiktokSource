package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesDialogFragment;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1GbX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2339721GbX {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, Map map) {
        Map map2;
        String str2;
        Integer numValueOf;
        String strRelease;
        String str3;
        Integer numValueOf2;
        Number number;
        Intrinsics.checkNotNullParameter(map, "map");
        C1GSS c1gss = new C1GSS();
        Object obj = map.get("params");
        String str4 = null;
        if ((obj instanceof Map) && (map2 = (Map) obj) != null) {
            Object obj2 = map.get("page_source");
            if (obj2 instanceof String) {
                str2 = (String) obj2;
            } else {
                str2 = null;
            }
            c1gss.LIZ = str2;
            Object obj3 = map.get("page_type");
            if ((obj3 instanceof Number) && (number = (Number) obj3) != null) {
                numValueOf = Integer.valueOf(number.intValue());
            } else {
                numValueOf = null;
            }
            c1gss.LIZIZ = numValueOf;
            Object obj4 = map.get("selected_tab_id");
            if (obj4 != null && (numValueOf2 = Integer.valueOf(C08HV.LIZ(obj4))) != null && numValueOf2.intValue() > 0) {
                c1gss.LJI = numValueOf2.intValue();
            }
            Object obj5 = map2.get("from_position");
            if (obj5 instanceof String) {
                strRelease = (String) obj5;
            } else {
                strRelease = null;
            }
            Object obj6 = map2.get("extra_request_params");
            if (obj6 instanceof String) {
                str3 = (String) obj6;
            } else {
                str3 = null;
            }
            Object obj7 = map2.get("coupon_ids");
            if (obj7 instanceof String) {
                str4 = (String) obj7;
            }
            if (str4 != null && str4.length() != 0) {
                c1gss.LIZJ = str4;
            }
            if (strRelease == null || strRelease.length() == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fromJSBMethod_");
                sb.append(str2);
                strRelease = StringBuilderCache.release(sb);
            }
            c1gss.LIZLLL = strRelease;
            c1gss.LJ = str3;
        }
        LIZIZ(c1gss, str);
    }

    public static void LIZIZ(C1GSS c1gss, String str) {
        if (str == null || str.length() == 0) {
            str = LiveLocalLifeViewModel.f8018O;
        }
        FragmentActivity fragmentActivityLIZ = C2339871Gbm.LIZ(str);
        if (fragmentActivityLIZ != null) {
            C2340481Gcl.LIZ.getClass();
            JSONObject jSONObjectLIZIZ = C2340481Gcl.LIZIZ(str);
            if (jSONObjectLIZIZ != null) {
                C2340501Gcn c2340501Gcn = GoodsShelvesDialogFragment.Companion;
                Bundle bundle = new Bundle();
                String strOptString = jSONObjectLIZIZ.optString("room_id");
                Intrinsics.checkNotNullExpressionValue(strOptString, "it.optString(ROOM_ID)");
                bundle.putLong("room_id", Long.parseLong(strOptString));
                String strOptString2 = jSONObjectLIZIZ.optString("anchor_id");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "it.optString(ANCHOR_ID)");
                bundle.putLong("anchor_id", Long.parseLong(strOptString2));
                bundle.putString("enter_from_merge", jSONObjectLIZIZ.optString("enter_from_merge"));
                bundle.putString("action_type", jSONObjectLIZIZ.optString("action_type"));
                bundle.putString("request_id", jSONObjectLIZIZ.optString("request_id"));
                bundle.putString("is_other_channel", jSONObjectLIZIZ.optString("is_other_channel"));
                bundle.putString("enter_method", jSONObjectLIZIZ.optString("enter_method"));
                bundle.putString("log_extra", jSONObjectLIZIZ.optString("log_extra"));
                String strOptString3 = "";
                bundle.putString("video_id", jSONObjectLIZIZ.optString("video_id", ""));
                String str2 = c1gss.LJ;
                if (str2 != null) {
                    try {
                        strOptString3 = new JSONObject(str2).optString("source_btm_token");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.l.goo1.man.cou23", "gsobtmtok", "java/lang/Exception", ProfileManager.VERSION);
                    }
                } else {
                    strOptString3 = null;
                }
                bundle.putString("source_btm_token", strOptString3);
                c2340501Gcn.getClass();
                GoodsShelvesDialogFragment goodsShelvesDialogFragmentLIZ = C2340501Gcn.LIZ(bundle, str);
                goodsShelvesDialogFragmentLIZ.setCouponMigrationInfo(c1gss);
                FragmentManager supportFragmentManager = fragmentActivityLIZ.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "activity.supportFragmentManager");
                goodsShelvesDialogFragmentLIZ.show(supportFragmentManager, "live_goods_shelves_dialog_fragment");
            }
        }
    }
}
