package X;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.trends.ab.TrendsDetailMusicCutAB;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0kfS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1332390kfS {
    public static Bundle LIZ(Intent intent) {
        String strValueOf;
        String string;
        Uri uri;
        String[] strArr;
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.getStringExtra("extra_log_pb");
        String strLIZJ = C1326250kVY.LIZJ(intent);
        Uri uri2 = (Uri) intent.getParcelableExtra("extra_uri_data");
        intent.getStringExtra("extra_music_from");
        C1332340kfN.LIZIZ(intent, uri2);
        boolean z = intent.getSerializableExtra("sticker_music") instanceof AVMusic;
        intent.getSerializableExtra("music_model");
        String stringExtra = intent.getStringExtra("previous_page");
        String stringExtra2 = intent.getStringExtra("shoot_previous_page");
        int intExtra = intent.getIntExtra("is_prop_creator", 0);
        String stringExtra3 = intent.getStringExtra("gd_label");
        if (stringExtra3 == null) {
            if (uri2 != null) {
                stringExtra3 = uri2.getQueryParameter("gd_label");
            } else {
                stringExtra3 = null;
            }
        }
        String stringExtra4 = intent.getStringExtra("style_info_extra");
        String stringExtra5 = intent.getStringExtra("enter_from");
        String stringExtra6 = intent.getStringExtra("from_anchor");
        String stringExtra7 = intent.getStringExtra("previous_prop_id");
        String str = "";
        if (stringExtra7 == null) {
            stringExtra7 = "";
        }
        String stringExtra8 = intent.getStringExtra("original_prop_id");
        if (stringExtra8 == null) {
            stringExtra8 = "";
        }
        String stringExtra9 = intent.getStringExtra("dynamic_record_schema");
        if (stringExtra9 == null) {
            stringExtra9 = "";
        }
        String stringExtra10 = intent.getStringExtra("template_type");
        if (stringExtra10 == null) {
            stringExtra10 = "";
        }
        String stringExtra11 = intent.getStringExtra("extra_customized_prop");
        if (stringExtra11 == null) {
            stringExtra11 = "";
        }
        boolean booleanExtra = intent.getBooleanExtra("extra_is_ai_creation_sticker", false);
        boolean booleanExtra2 = intent.getBooleanExtra("extra_is_image_template_sticker", false);
        int intExtra2 = intent.getIntExtra("extra_is_note", 0);
        boolean booleanExtra3 = intent.getBooleanExtra("extra_is_text_to_image", false);
        int intExtra3 = intent.getIntExtra("activity_video_type", -1);
        String stringExtra12 = intent.getStringExtra("activity_extra_json");
        String stringExtra13 = intent.getStringExtra("activity_mob_json");
        String stringExtra14 = intent.getStringExtra("desc_text");
        String stringExtra15 = intent.getStringExtra("extra_prop_req_id");
        if (stringExtra15 != null) {
            str = stringExtra15;
        }
        String stringExtra16 = intent.getStringExtra("prop_search_params");
        if (stringExtra16 == null) {
            if (uri2 != null) {
                stringExtra16 = uri2.getQueryParameter("prop_search_params");
            } else {
                stringExtra16 = null;
            }
        }
        if (uri2 == null || (strValueOf = uri2.getQueryParameter("enter_timestamp")) == null) {
            strValueOf = String.valueOf(System.currentTimeMillis());
        }
        long longExtra = intent.getLongExtra("enter_timestamp", Long.parseLong(strValueOf));
        int intExtra4 = intent.getIntExtra("music_start", 0);
        String strLIZJ2 = C544300LGf.LIZJ(intent);
        Bundle extras = intent.getExtras();
        if (extras == null) {
            string = null;
        } else {
            string = extras.getString("preset_track_params_for_events");
            if ((string == null || StringsKt__StringsKt.isBlank(string)) && (uri = (Uri) extras.getParcelable("extra_uri_data")) != null) {
                string = uri.getQueryParameter("preset_track_params_for_events");
            }
        }
        String strLIZLLL = C1326250kVY.LIZLLL(intent);
        String stringExtra17 = intent.getStringExtra("anchor_title");
        String stringExtra18 = intent.getStringExtra("extra_features_json");
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("extra_stickers");
        if (stringArrayListExtra == null || stringArrayListExtra.isEmpty()) {
            stringArrayListExtra = new ArrayList<>();
            String stringExtra19 = intent.getStringExtra("id");
            if (!StringUtilsKt.isNonNullOrEmpty(stringExtra19)) {
                stringExtra19 = null;
            }
            if (stringExtra19 != null) {
                List<String> listSplit = new Regex(Constants.ACCEPT_TIME_SEPARATOR_SP).split(stringExtra19, 0);
                if (listSplit != null && (strArr = (String[]) listSplit.toArray(new String[0])) != null) {
                    for (String str2 : strArr) {
                        if (StringUtilsKt.isNonNullOrEmpty(str2)) {
                            stringArrayListExtra.add(str2);
                        }
                    }
                }
            }
        }
        if (stringArrayListExtra.isEmpty()) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("shoot_way", intent.getStringExtra("shoot_way"));
        bundle.putString("new_selected_method", intent.getStringExtra("new_selected_method"));
        bundle.putString("shoot_previous_page", stringExtra2);
        bundle.putString("previous_page", stringExtra);
        bundle.putString("track_params", strLIZJ2);
        bundle.putString("preset_track_params_for_events", string);
        bundle.putString("direct_to_detail_feed", strLIZLLL);
        bundle.putString("extra_customized_prop", stringExtra11);
        bundle.putBoolean("extra_is_ai_creation_sticker", booleanExtra);
        bundle.putBoolean("extra_is_image_template_sticker", booleanExtra2);
        bundle.putInt("extra_is_note", intExtra2);
        bundle.putBoolean("extra_is_text_to_image", booleanExtra3);
        bundle.putString("prop_creator_push", stringExtra3);
        bundle.putInt("is_prop_creator", intExtra);
        bundle.putString("enter_from", stringExtra5);
        bundle.putString("previous_prop_id", stringExtra7);
        bundle.putString("original_prop_id", stringExtra8);
        bundle.putString("dynamic_record_schema", stringExtra9);
        bundle.putString("template_type", stringExtra10);
        bundle.putString("tab_name", intent.getStringExtra("tab_name"));
        bundle.putString("style_info_extra", stringExtra4);
        bundle.putString("extra_prop_req_id", str);
        String stringExtra20 = intent.getStringExtra("from_group_id");
        if (stringExtra20 == null) {
            stringExtra20 = strLIZJ;
        }
        bundle.putString("from_group_id", stringExtra20);
        bundle.putString("prop_search_params", stringExtra16);
        bundle.putString("from_anchor", stringExtra6);
        bundle.putString("activity_extra_json", stringExtra12);
        bundle.putString("activity_mob_json", stringExtra13);
        bundle.putInt("activity_video_type", intExtra3);
        bundle.putString("desc_text", stringExtra14);
        bundle.putLong("enter_timestamp", longExtra);
        bundle.putString("anchor_title", stringExtra17);
        String stringExtra21 = intent.getStringExtra("from_anchor_prop_id");
        if (stringExtra21 != null) {
            bundle.putString("from_anchor_prop_id", stringExtra21);
        }
        if (TrendsDetailMusicCutAB.LIZIZ(strLIZJ)) {
            bundle.putInt("music_start", intExtra4);
        }
        String stringExtra22 = intent.getStringExtra("extra_effect_social_data");
        if (stringExtra22 != null) {
            bundle.putString("extra_effect_social_data", stringExtra22);
        }
        String stringExtra23 = intent.getStringExtra("follow_material_info");
        if (stringExtra23 != null) {
            bundle.putString("follow_material_info", stringExtra23);
        }
        String stringExtra24 = intent.getStringExtra("effect_extra");
        if (stringExtra24 != null) {
            bundle.putString("effect_extra", stringExtra24);
        }
        Serializable serializableExtra = intent.getSerializableExtra("follow_shot_detail_param");
        if (serializableExtra != null) {
            bundle.putSerializable("follow_shot_detail_param", serializableExtra);
        }
        bundle.putString("extra_features_json", stringExtra18);
        return bundle;
    }
}
