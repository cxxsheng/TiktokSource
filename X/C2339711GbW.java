package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesDialogFragment;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1GbW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2339711GbW {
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
        C1GS9 c1gs9 = new C1GS9();
        Object obj = map.get("params");
        String str4 = null;
        if ((obj instanceof Map) && (map2 = (Map) obj) != null) {
            Object obj2 = map.get("page_source");
            if (obj2 instanceof String) {
                str2 = (String) obj2;
            } else {
                str2 = null;
            }
            c1gs9.LIZ = str2;
            Object obj3 = map.get("page_type");
            if ((obj3 instanceof Number) && (number = (Number) obj3) != null) {
                numValueOf = Integer.valueOf(number.intValue());
            } else {
                numValueOf = null;
            }
            c1gs9.LIZIZ = numValueOf;
            Object obj4 = map.get("selected_tab_id");
            if (obj4 != null && (numValueOf2 = Integer.valueOf(C2238841CdD.LIZIZ(obj4))) != null && numValueOf2.intValue() > 0) {
                c1gs9.LJI = numValueOf2.intValue();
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
            if (StringUtilsKt.isNonNullOrEmpty(str4)) {
                c1gs9.LIZJ = str4;
            }
            if (strRelease == null || strRelease.length() == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fromJSBMethod_");
                sb.append(str2);
                strRelease = StringBuilderCache.release(sb);
            }
            c1gs9.LIZLLL = strRelease;
            c1gs9.LJ = str3;
        }
        LIZIZ(c1gs9, str);
    }

    public static void LIZIZ(C1GS9 c1gs9, String str) {
        if (str == null || str.length() == 0) {
            str = LiveLocalLifeViewModel.f11070O;
        }
        FragmentActivity fragmentActivityLIZ = C21285618Bn.LIZ(str);
        if (fragmentActivityLIZ != null) {
            LiveLocalLifeUtil.LIZ.getClass();
            JSONObject jSONObjectLIZJ = LiveLocalLifeUtil.LIZJ(str);
            if (jSONObjectLIZJ != null) {
                C2340511Gco c2340511Gco = GoodsShelvesDialogFragment.Companion;
                Bundle bundle = new Bundle();
                String strOptString = jSONObjectLIZJ.optString("room_id");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                bundle.putLong("room_id", Long.parseLong(strOptString));
                String strOptString2 = jSONObjectLIZJ.optString("anchor_id");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                bundle.putLong("anchor_id", Long.parseLong(strOptString2));
                bundle.putString("enter_from_merge", jSONObjectLIZJ.optString("enter_from_merge"));
                bundle.putString("action_type", jSONObjectLIZJ.optString("action_type"));
                bundle.putString("request_id", jSONObjectLIZJ.optString("request_id"));
                bundle.putString("is_other_channel", jSONObjectLIZJ.optString("is_other_channel"));
                bundle.putString("enter_method", jSONObjectLIZJ.optString("enter_method"));
                bundle.putString("log_extra", jSONObjectLIZJ.optString("log_extra"));
                String strOptString3 = "";
                bundle.putString("video_id", jSONObjectLIZJ.optString("video_id", ""));
                String str2 = c1gs9.LJ;
                if (str2 != null) {
                    try {
                        strOptString3 = new JSONObject(str2).optString("source_btm_token");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.goo1.man.cou23", "gsobtmtok", "java/lang/Exception", ProfileManager.VERSION);
                    }
                } else {
                    strOptString3 = null;
                }
                bundle.putString("source_btm_token", strOptString3);
                c2340511Gco.getClass();
                GoodsShelvesDialogFragment goodsShelvesDialogFragmentLIZ = C2340511Gco.LIZ(bundle, str);
                goodsShelvesDialogFragmentLIZ.setCouponMigrationInfo(c1gs9);
                FragmentManager supportFragmentManager = fragmentActivityLIZ.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                goodsShelvesDialogFragmentLIZ.show(supportFragmentManager, "live_goods_shelves_dialog_fragment");
            }
        }
    }
}
