package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.topic.vm.TopicDetailViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZDw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC900410ZDw extends AmeBaseFragment implements LazyFragmentPagerAdapter.Laziable {
    public ChallengeDetailParam c;
    public TopicDetailViewModel d;

    public abstract int getLayoutId();

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/topic/base/BaseTopicDetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseTopicDetailFragment";
    }

    public void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public abstract String o2();

    public final ChallengeDetailParam uV() {
        ChallengeDetailParam challengeDetailParam = this.c;
        if (challengeDetailParam == null) {
            return new ChallengeDetailParam("", "", "", "", false, 0, 0, "", 0, false, false, false, null, "", null, -1L, null, -1, "", "", "", "", null, null, false, null, null, false, null, null);
        }
        return challengeDetailParam;
    }

    public void initArguments(Bundle bundle) {
        NextLiveData<ChallengeDetailParam> nextLiveDataZk1;
        TopicDetailViewModel topicDetailViewModel = this.d;
        ChallengeDetailParam value = null;
        if (topicDetailViewModel != null && (nextLiveDataZk1 = topicDetailViewModel.Zk1()) != null) {
            value = nextLiveDataZk1.getValue();
        }
        this.c = value;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.d = (TopicDetailViewModel) ViewModelProviders.of(activity).get(TopicDetailViewModel.class);
        }
        initArguments(getArguments());
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayoutId(), viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        initView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
