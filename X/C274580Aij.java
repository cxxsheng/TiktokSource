package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;

/* renamed from: X.0Aij, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C274580Aij {
    public static void LIZ(String str, List<Long> list, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        Bundle bundle2 = bundle.getBundle("live.intent.extra.ENTER_LIVE_EXTRA");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        bundle2.putString("enter_from_merge", str);
        String string = bundle.getString("live.intent.extra.ENTER_AWEME_ID");
        if (!TextUtils.isEmpty(string) && ((!"homepage_life".equals(str) && !"life_dual_idpt".equals(str)) || !"live_cell".equals(bundle.get("enter_method")))) {
            try {
                bundle2.putLong("video_id", Long.parseLong(string));
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.com14.roo2.leg11", "pre2exbun", "java/lang/NumberFormatException", ProfileManager.VERSION);
                C1EWD.LIZ("LegacyParamLogic", e);
            }
        }
        String string2 = bundle.getString("enter_method");
        if (!TextUtils.isEmpty(string2)) {
            bundle2.putString("enter_method", string2);
        }
        String string3 = bundle.getString("previous_page");
        if (!TextUtils.isEmpty(string3)) {
            bundle2.putString("previous_page", string3);
        }
        String string4 = bundle.getString("live_reason");
        if (!TextUtils.isEmpty(string4)) {
            bundle2.putString("live_reason", string4);
        }
        String string5 = bundle.getString("live_recommend_info");
        if (!TextUtils.isEmpty(string5)) {
            bundle2.putString("live_recommend_info", string5);
        }
        String string6 = bundle.getString("live.intent.extra.TAG_INFO");
        if (!TextUtils.isEmpty(string6)) {
            bundle2.putString("live.intent.extra.TAG_INFO", string6);
        }
        String string7 = bundle.getString("live.intent.extra.FIRST_LABEL");
        if (!TextUtils.isEmpty(string7)) {
            bundle2.putString("live.intent.extra.FIRST_LABEL", string7);
        }
        String string8 = bundle.getString("live.intent.extra.SECOND_LABEL");
        if (!TextUtils.isEmpty(string8)) {
            bundle2.putString("live.intent.extra.SECOND_LABEL", string8);
        }
        String string9 = bundle.getString("live.intent.extra.LABEL_CITY");
        if (!TextUtils.isEmpty(string9)) {
            bundle2.putString("live.intent.extra.LABEL_CITY", string9);
        }
        String string10 = bundle.getString("live.intent.extra.LABEL_RECOMMEND");
        if (!TextUtils.isEmpty(string10)) {
            bundle2.putString("live.intent.extra.LABEL_RECOMMEND", string10);
        }
        int i = bundle.getInt("order");
        String string11 = bundle.getString("room_level");
        bundle2.putInt("live.intent.extra.ENTER_LIVE_ORDER", i);
        bundle2.putString("room_level", string11);
        bundle.putString("enter_from_user_id", UserIdCompat.CC.readUidStrFromBundle(bundle, "anchor_id"));
        bundle2.putBoolean("live.intent.extra.FROM_CLICK_BUTTON", bundle.getBoolean("live.intent.extra.FROM_CLICK_BUTTON", false));
        String string12 = bundle.getString("challenge_page");
        if (!TextUtils.isEmpty(string12)) {
            bundle2.putString("challenge_page", string12);
        }
        String string13 = bundle.getString("tag_id");
        if (!TextUtils.isEmpty(string13)) {
            bundle2.putString("tag_id", string13);
        }
        if (!TextUtils.isEmpty(bundle.getString("preview_extra_info"))) {
            bundle2.putString("preview_extra_info", bundle.getString("preview_extra_info"));
        }
        String uidStrFromBundle = UserIdCompat.CC.readUidStrFromBundle(bundle, "enter_from_user_id");
        bundle2.putString("enter_from_user_id", uidStrFromBundle);
        if (!TextUtils.isEmpty(bundle.getString("is_live_record"))) {
            bundle2.putString("is_live_record", bundle.getString("is_live_record"));
        }
        if (!TextUtils.isEmpty(bundle.getString("is_watched_record"))) {
            bundle2.putString("is_watched_record", bundle.getString("is_watched_record"));
        }
        if (!TextUtils.isEmpty(bundle.getString("live.intent.extra.EXTRA_PARAMS"))) {
            bundle2.putString("live.intent.extra.EXTRA_PARAMS", bundle.getString("live.intent.extra.EXTRA_PARAMS"));
        }
        if (!TextUtils.isEmpty(bundle.getString("enter_type"))) {
            bundle2.putString("enter_type", bundle.getString("enter_type"));
        }
        if (!TextUtils.isEmpty(bundle.getString("anchor_type"))) {
            bundle2.putString("anchor_type", bundle.getString("anchor_type"));
        }
        if (!TextUtils.isEmpty(bundle.getString("video_point_type"))) {
            bundle2.putString("video_point_type", bundle.getString("video_point_type"));
        }
        if (!TextUtils.isEmpty(bundle.getString("push_type"))) {
            bundle2.putString("push_type", bundle.getString("push_type"));
        }
        String string14 = bundle.getString("bar_type");
        if (!TextUtils.isEmpty(string14)) {
            bundle2.putString("bar_type", string14);
        }
        if (bundle.getInt("is_ecom") != 0) {
            bundle2.putInt("is_ecom", 1);
        }
        if (!TextUtils.isEmpty(bundle.getString("ecom_live_params"))) {
            bundle2.putString("ecom_live_params", bundle.getString("ecom_live_params"));
        }
        if (!TextUtils.isEmpty(bundle.getString("pop_type"))) {
            bundle2.putString("pop_type", bundle.getString("pop_type"));
        }
        if (!TextUtils.isEmpty(bundle.getString("is_expand_area"))) {
            bundle2.putString("is_expand_area", bundle.getString("is_expand_area"));
        }
        if (!TextUtils.isEmpty(bundle.getString("from_expand_area"))) {
            bundle2.putString("from_expand_area", bundle.getString("from_expand_area"));
        }
        if (!TextUtils.isEmpty(bundle.getString("expand_type"))) {
            bundle2.putString("expand_type", bundle.getString("expand_type"));
        }
        if (!TextUtils.isEmpty(bundle.getString("game_promote_live_cell_value"))) {
            bundle2.putString("game_promote_live_cell_value", bundle.getString("game_promote_live_cell_value"));
        }
        if (!TextUtils.isEmpty(bundle.getString("game_promote_if_broadcast_promoted_same"))) {
            bundle2.putString("game_promote_if_broadcast_promoted_same", bundle.getString("game_promote_if_broadcast_promoted_same"));
        }
        if (!TextUtils.isEmpty(bundle.getString("game_promote_game_id"))) {
            bundle2.putString("game_promote_game_id", bundle.getString("game_promote_game_id"));
        }
        bundle2.putLong("is_game_promote_room", bundle.getLong("is_game_promote_room", 0L));
        bundle2.putInt("is_show_distant_module", bundle.getInt("is_show_distant_module", 0));
        bundle2.putInt("is_same_city", bundle.getInt("is_same_city", 0));
        bundle2.putInt("distinct_level", bundle.getInt("distinct_level", 0));
        bundle2.putString("distant_km", bundle.getString("distant_km", GeckoXAdapter.INVALID_BUCKET_ID));
        bundle2.putInt("is_life", bundle.getInt("is_life", 0));
        bundle2.putInt("has_ecom_tag", bundle.getInt("has_ecom_tag", 0));
        bundle2.putString("life_expand_product_sku_id", bundle.getString("life_expand_product_sku_id", ""));
        bundle2.putString("life_expand_type", bundle.getString("life_expand_type"));
        if (!TextUtils.isEmpty(bundle.getString("game_promote_game_name"))) {
            bundle2.putString("game_promote_game_name", bundle.getString("game_promote_game_name"));
        }
        if (!TextUtils.isEmpty(bundle.getString("game_promote_gift_type"))) {
            bundle2.putString("game_promote_gift_type", bundle.getString("game_promote_gift_type"));
        }
        bundle2.putInt("live_video_types", bundle.getInt("live_video_types", 0));
        bundle2.putString("enter_from_user_id", uidStrFromBundle);
        if (bundle.getBundle("live.intent.extra.EXTRA_FIRST_ROOM_LOG") != null) {
            bundle2.putBundle("live.intent.extra.EXTRA_FIRST_ROOM_LOG", bundle.getBundle("live.intent.extra.EXTRA_FIRST_ROOM_LOG"));
        } else {
            bundle2.putBundle("live.intent.extra.EXTRA_FIRST_ROOM_LOG", new Bundle());
        }
        bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle2);
        if (!CollectionUtils.isEmpty(list)) {
            long[] jArr = new long[list.size()];
            for (int i2 = 0; i2 < list.size(); i2++) {
                jArr[i2] = list.get(i2).longValue();
            }
            bundle.putLongArray("live.intent.extra.ENTER_ROOM_IDS", jArr);
        }
    }
}
