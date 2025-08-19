package X;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16B0, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16B0 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJ(String str) {
        return Intrinsics.areEqual("graphic_minidetail", str);
    }

    public static boolean LJFF(String str) {
        return Intrinsics.areEqual("graphic_detail", str);
    }

    public static boolean LIZ(JSONObject jSONObject) {
        return MainServiceImpl.createIMainServicebyMonsterPlugin(false).isFromBarragePlayer(jSONObject);
    }

    public static boolean LIZIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        if (!JSONObjectProtectorUtils.getString(jSONObject, "enter_from").equals("message") && !JSONObjectProtectorUtils.getString(jSONObject, "enter_method").equals("click_comment_icon") && !JSONObjectProtectorUtils.getString(jSONObject, "enter_method").equals("click_danmu")) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(JSONObject jSONObject) {
        if (jSONObject == null || !TextUtils.equals(jSONObject.optString("is_photo"), "0") || !TextUtils.equals(jSONObject.optString("enter_method"), "click_label")) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(Activity activity, String str, JSONObject jSONObject) {
        String strOptString;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("enter_from");
        } else {
            strOptString = null;
        }
        if (Intrinsics.areEqual(strOptString, "related_video_page")) {
            IRelatedVideoService.Companion.get().LJJIIZ();
        }
        if (Intrinsics.areEqual(str, "related_video_page")) {
            IRelatedVideoService.Companion.get().LJJIIZ();
            return false;
        }
        return false;
    }
}
