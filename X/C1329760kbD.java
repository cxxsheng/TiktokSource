package X;

import android.app.Application;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0kbD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1329760kbD {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Challenge challenge, User user) {
        String str;
        String uid;
        String str2;
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://challenge/detail/");
        String cid = challenge.getCid();
        if (cid == null) {
            cid = "";
        }
        sb.append(cid);
        C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
        if (C10W6.LJIL(user)) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        c1b0h.LIZIZ("extra_challenge_from", str);
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        c1b0h.LIZIZ("extra_enterprise_challenge_uid", uid);
        c1b0h.LIZ(challenge.getSubType(), "com.ss.android.ugc.aweme.intent.extra.EXTRA_CHALLENGE_TYPE");
        if (CommerceChallengeServiceImpl.LJJ().LJIILIIL(challenge)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        c1b0h.LIZIZ("is_commerce", str2);
        String strLIZJ = c1b0h.LIZJ();
        C2249061Cth.LIZLLL();
        C2249061Cth.LJFF.LJI(AppMonitor.INSTANCE.getCurrentActivity(), strLIZJ);
        LIZ("challenge_click", "click_original_tag", challenge, user);
    }

    public static void LIZ(String str, String str2, Challenge challenge, User user) {
        String str3;
        String uid;
        Application application = ApplicationUtil.INSTANCE.getApplication();
        if (C10W6.LJIL(user)) {
            str3 = "personal_homepage";
        } else {
            str3 = "others_homepage";
        }
        String uid2 = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        MobClickHelper.onEvent(application, str, str3, uid, challenge.getCid(), (JSONObject) null);
        Pair[] pairArr = new Pair[2];
        if (user != null) {
            uid2 = user.getUid();
        }
        pairArr[0] = new Pair("author_id", uid2);
        pairArr[1] = new Pair("tag_id", challenge.getCid());
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.enterprise.challenge.ChallengeHelper", "com.ss.android.ugc.aweme.enterprise.challenge.ChallengeHelper", "logChallengeEvent", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/discover/model/Challenge;Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
    }
}
