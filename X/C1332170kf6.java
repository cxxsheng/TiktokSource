package X;

import android.content.Intent;
import android.os.Bundle;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kf6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1332170kf6 {
    /* JADX WARN: Type inference failed for: r0v48, types: [T, kotlin.Unit] */
    public static Bundle LIZ(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        String stringExtra = intent.getStringExtra("mv_id");
        String str = "";
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = intent.getStringExtra("enter_method");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        String stringExtra3 = intent.getStringExtra("enter_from");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        String stringExtra4 = intent.getStringExtra("group_id");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        int intExtra = intent.getIntExtra("mv_type", -1);
        String stringExtra5 = intent.getStringExtra("shoot_way");
        if (stringExtra5 == null) {
            stringExtra5 = "";
        }
        String stringExtra6 = intent.getStringExtra("mv_loki_id");
        if (stringExtra6 != null) {
            str = stringExtra6;
        }
        if (intExtra == -1) {
            intExtra = intent.getIntExtra("type", 0);
        }
        String stringExtra7 = intent.getStringExtra("previous_page");
        String stringExtra8 = intent.getStringExtra("shoot_previous_page");
        String strLIZJ = C544300LGf.LIZJ(intent);
        String strLIZJ2 = C1326250kVY.LIZJ(intent);
        String strLIZLLL = C1326250kVY.LIZLLL(intent);
        String stringExtra9 = intent.getStringExtra("mv_source");
        long longExtra = intent.getLongExtra("music_id", 0L);
        intent.getStringExtra("task_id");
        intent.getStringExtra("task_key");
        intent.getStringExtra("task_name");
        intent.getStringExtra("gold_amount");
        String stringExtra10 = intent.getStringExtra("activity_mob_json");
        boolean booleanExtra = intent.getBooleanExtra("extra_is_note", false);
        String stringExtra11 = intent.getStringExtra("anchor_title");
        String stringExtra12 = intent.getStringExtra("mv_provider");
        boolean booleanExtra2 = intent.getBooleanExtra("is_image_template", false);
        String stringExtra13 = intent.getStringExtra("new_selected_type");
        int intExtra2 = intent.getIntExtra("is_dynamic_template", 0);
        String stringExtra14 = intent.getStringExtra("template_transition_path");
        long longExtra2 = intent.getLongExtra("ug_id", 0L);
        String stringExtra15 = intent.getStringExtra("mv_ability");
        String stringExtra16 = intent.getStringExtra("extra_features_json");
        if (stringExtra.length() == 0) {
            return null;
        }
        int intExtra3 = intent.getIntExtra("is_new_text_mode", 0);
        Bundle bundle = new Bundle();
        bundle.putString("new_selected_type", stringExtra13);
        bundle.putInt("is_dynamic_template", intExtra2);
        bundle.putString("template_transition_path", stringExtra14);
        bundle.putLong("ug_id", longExtra2);
        bundle.putString("previous_page", stringExtra7);
        bundle.putString("shoot_previous_page", stringExtra8);
        bundle.putString("track_params", strLIZJ);
        bundle.putString("direct_to_detail_feed", strLIZLLL);
        bundle.putString("mv_source", stringExtra9);
        bundle.putString("aweme_id", strLIZJ2);
        bundle.putLong("music_id", longExtra);
        bundle.putBoolean("extra_is_note", booleanExtra);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        bundle.putString("shoot_way", stringExtra5);
        bundle.putString("activity_mob_json", stringExtra10);
        bundle.putString("mv_loki_id", str);
        bundle.putString("anchor_title", stringExtra11);
        bundle.putString("mv_provider", stringExtra12);
        bundle.putBoolean("is_image_template", booleanExtra2);
        bundle.putString("mv_id", stringExtra);
        bundle.putString("enter_from", stringExtra3);
        bundle.putString("enter_method", stringExtra2);
        bundle.putString("group_id", stringExtra4);
        bundle.putInt("mv_type", intExtra);
        bundle.putInt("type", intExtra);
        bundle.putInt("is_new_text_mode", intExtra3);
        bundle.putString("mv_ability", stringExtra15);
        Serializable serializableExtra = intent.getSerializableExtra("follow_shot_detail_param");
        if (serializableExtra != null) {
            bundle.putSerializable("follow_shot_detail_param", serializableExtra);
        }
        bundle.putString("extra_features_json", stringExtra16);
        return bundle;
    }
}
