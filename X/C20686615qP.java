package X;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.WebSharePackage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.15qP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20686615qP {
    public static void LIZ(WebSharePackage sharePackage, JSONObject params) {
        boolean z;
        boolean z2;
        boolean z3;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(params, "params");
        Bundle extras = sharePackage.getExtras();
        boolean z4 = true;
        if (params.optInt("hide_toast", 0) != 0) {
            z = true;
        } else {
            z = false;
        }
        extras.putBoolean("hideToast", z);
        if (params.optInt("hide_bottom_tips", 0) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        extras.putBoolean("hideBottomTips", z2);
        if (params.optInt("once_close", 0) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        extras.putBoolean("once_close", z3);
        if (params.optInt("half_screen", 0) == 0) {
            z4 = false;
        }
        extras.putBoolean("half_screen", z4);
        extras.putString("exclude_group_type", params.optString("exclude_group_type"));
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("im_extra");
        if (jSONObjectOptJSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        extras.putString("im_extra", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        extras.putString("big_pic_url", params.optString("big_pic_url"));
        extras.putString("small_icon_url", params.optString("small_icon_url"));
        extras.putString("activity_slogan", params.optString("activity_slogan"));
        extras.putString("share_id", params.optString("share_id"));
        extras.putString("scene_type", params.optString("scene_type"));
        extras.putInt("disable_forward", params.optInt("disable_forward", 0));
        extras.putString("custom_params", params.optString("custom_params"));
        extras.putBoolean("key_no_read_external_storage", params.optBoolean("skip_permission", false));
        extras.putBoolean("key_enable_send_raw_pic", params.optBoolean("enable_raw_pic", false));
        extras.putString("im_image_path", params.optString("im_image_url"));
    }
}
