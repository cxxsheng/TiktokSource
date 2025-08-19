package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.topic.vm.TopicDetailViewModel;

/* renamed from: X.0ZDx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C900420ZDx {
    public static TopicDetailViewModel LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        return (TopicDetailViewModel) ViewModelProviders.of(fragmentActivity).get(TopicDetailViewModel.class);
    }

    public static ChallengeDetailParam LIZIZ(FragmentActivity fragmentActivity) {
        NextLiveData<ChallengeDetailParam> nextLiveDataZk1;
        ChallengeDetailParam value;
        TopicDetailViewModel topicDetailViewModelLIZ = LIZ(fragmentActivity);
        if (topicDetailViewModelLIZ == null || (nextLiveDataZk1 = topicDetailViewModelLIZ.Zk1()) == null || (value = nextLiveDataZk1.getValue()) == null) {
            return new ChallengeDetailParam("", "", "", "", false, 0, 0, "", 0, false, false, false, null, "", null, -1L, null, -1, "", "", "", "", null, null, false, null, null, false, null, null);
        }
        return value;
    }
}
