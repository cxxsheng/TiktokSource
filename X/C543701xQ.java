package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01xQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C543701xQ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String enterFrom, Aweme aweme, String str, int i, int i2) throws JSONException {
        String uid;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (aweme == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enter_from", enterFrom);
            jSONObject.put("aweme_type", aweme.getAwemeType());
            String aid = aweme.getAid();
            String str2 = "";
            if (aid == null) {
                aid = "";
            }
            jSONObject.put("group_id", aid);
            User author = aweme.getAuthor();
            if (author == null || (uid = author.getUid()) == null) {
                uid = "";
            }
            jSONObject.put("author_id", uid);
            String curUserId = AccountProxyService.userService().getCurUserId();
            if (curUserId != null) {
                str2 = curUserId;
            }
            jSONObject.put("uid", str2);
            jSONObject.put("error_code", i);
            jSONObject.put("error_msg", str);
            jSONObject.put("add_all", i2);
            ApmAgent.monitorEvent("watch_later_add_result", jSONObject, null, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wat1.mon.wat12", "moares", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZIZ(int i, int i2, String enterFrom, String str, String str2, boolean z) throws JSONException {
        int i3;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", enterFrom);
        jSONObject.put("first_load", i);
        if (z) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        jSONObject.put("has_more", i3);
        jSONObject.put("error_code", i2);
        jSONObject.put("error_msg", str);
        jSONObject.put("log_id", str2);
        ApmAgent.monitorEvent("watch_later_list_load", jSONObject, null, null);
    }
}
