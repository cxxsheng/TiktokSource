package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.topic.vm.TopicDetailViewModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y9g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C873730Y9g {
    @JvmStatic
    public static final ItemMobParam LIZ(Context context, Function1<? super HashMap<String, String>, Unit> function1) {
        FragmentActivity fragmentActivity;
        ChallengeDetailParam value;
        String str;
        String cid;
        String challengeName;
        String enterFrom;
        String cid2;
        String challengeName2;
        String enterFrom2;
        NextLiveData<Challenge> nextLiveDataYk1;
        NextLiveData<ChallengeDetailParam> nextLiveDataZk1;
        Intrinsics.checkNotNullParameter(context, "context");
        Challenge value2 = null;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        TopicDetailViewModel topicDetailViewModelLIZ = C900420ZDx.LIZ(fragmentActivity);
        if (topicDetailViewModelLIZ != null && (nextLiveDataZk1 = topicDetailViewModelLIZ.Zk1()) != null) {
            value = nextLiveDataZk1.getValue();
        } else {
            value = null;
        }
        TopicDetailViewModel topicDetailViewModelLIZ2 = C900420ZDx.LIZ(fragmentActivity);
        if (topicDetailViewModelLIZ2 != null && (nextLiveDataYk1 = topicDetailViewModelLIZ2.Yk1()) != null) {
            value2 = nextLiveDataYk1.getValue();
        }
        TopicDetailViewModel topicDetailViewModelLIZ3 = C900420ZDx.LIZ(fragmentActivity);
        String str2 = "";
        if (topicDetailViewModelLIZ3 == null || (str = topicDetailViewModelLIZ3.f) == null) {
            str = "";
        }
        ItemMobParam.LJLIL.getClass();
        ItemMobParam itemMobParam = new ItemMobParam();
        if (value != null && (enterFrom2 = value.getEnterFrom()) != null) {
            itemMobParam.LJIJJ = enterFrom2;
        }
        itemMobParam.LJII = "challenge";
        itemMobParam.LJJJJZI = str;
        if (value == null || (cid = value.getCid()) == null) {
            cid = "";
        }
        itemMobParam.LJJJLIIL = cid;
        HashMap map = new HashMap();
        if (function1 != null) {
            function1.invoke(map);
        }
        if (value2 == null || (challengeName = value2.getChallengeName()) == null) {
            challengeName = "";
        }
        map.put("search_keyword", challengeName);
        map.put("challenge_session_id", str);
        if (value == null || (enterFrom = value.getEnterFrom()) == null) {
            enterFrom = "";
        }
        map.put("previous_page", enterFrom);
        if (value == null || (cid2 = value.getCid()) == null) {
            cid2 = "";
        }
        map.put("tag_id", cid2);
        if (value2 != null && (challengeName2 = value2.getChallengeName()) != null) {
            str2 = challengeName2;
        }
        itemMobParam.LJFF = str2;
        String json = GsonUtil.toJson(map);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        itemMobParam.LJIJJ(json);
        itemMobParam.LJJIIJZLJL.put("search_params", itemMobParam.LJIILIIL);
        return itemMobParam;
    }
}
