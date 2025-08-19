package X;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.compatible.GroupMemberTagComponent2;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberListViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.SearchHeadListView;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Far, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public class C397100Far extends BaseSelectFragment<GroupMemberListViewModel> {
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public C1835530xky f1554t;

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "group_member_inactive";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final int SV(boolean z) {
        return R.drawable.__res_0x7f0873d2;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/group/GroupMemberInActiveFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GroupMemberInActiveFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final String getTitle() {
        String string = getString(R.string.__res_0x7f113f49);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean handleBackPressed() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void updateTitleBar() {
        ImTextTitleBar titleBar = getTitleBar();
        if (titleBar != null) {
            titleBar.setRightText(getString(R.string.__res_0x7f1141d7));
        }
        ImTextTitleBar titleBar2 = getTitleBar();
        if (titleBar2 != null) {
            titleBar2.setLeftIcon(R.drawable.__res_0x7f0873d2);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void dW() {
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        EnterRelationParams.V2.getClass();
        EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(15, null);
        String str = this.s;
        EnterRelationParams enterRelationParams = builderLIZ.LIZ;
        enterRelationParams.A = str;
        enterRelationParams.Q = this.p;
        enterRelationParams.D = 233;
        C1839330xr6.LIZ(activity, enterRelationParams);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initParams() {
        super.initParams();
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams != null) {
            Intrinsics.checkNotNull(enterRelationParams);
            this.p = enterRelationParams.d;
            EnterRelationParams enterRelationParams2 = this.k;
            Intrinsics.checkNotNull(enterRelationParams2);
            this.s = enterRelationParams2.A;
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setResult(227);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 == null) {
            return;
        }
        activity2.finish();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onAttach(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onAttach(activity);
        if (activity instanceof FragmentActivity) {
            C1835530xky c1835530xky = new C1835530xky((FragmentActivity) activity);
            c1835530xky.LJIILLIIL(c1835530xky);
            this.f1554t = c1835530xky;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberLoaded(List<? extends IMContact> list) {
        ImTextTitleBar titleBar = getTitleBar();
        if (titleBar != null) {
            titleBar.setTitle(getTitle());
        }
        SearchHeadListView searchHeadListViewWV = WV();
        if (searchHeadListViewWV != null) {
            searchHeadListViewWV.setVisibility(8);
        }
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            statusView.setVisibility(8);
        }
        getMAdapter().LLLLZLL(list);
        updateTitleBar();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final AbstractC397190Fb0 IV(FragmentActivity lifecycleOwner) {
        GroupMemberTagComponent2 groupMemberTagComponent2;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(this, 252);
        ViewModel viewModel = ViewModelProviders.of(this, this.f10833m).get(GroupMemberListViewModel.class.getName(), (Class<ViewModel>) GroupMemberListViewModel.class);
        aLambdaS892S0100000_8.invoke(viewModel);
        GroupMemberListViewModel groupMemberListViewModel = (GroupMemberListViewModel) viewModel;
        if (getActivity() != null && !ConversationExtKt.LLJLLIL(groupMemberListViewModel.B)) {
            String str = this.s;
            if (str != null) {
                groupMemberTagComponent2 = new GroupMemberTagComponent2(str);
                C1835530xky c1835530xky = this.f1554t;
                if (c1835530xky != null) {
                    c1835530xky.LJIIL(groupMemberTagComponent2);
                }
            } else {
                groupMemberTagComponent2 = null;
            }
            groupMemberListViewModel.v = groupMemberTagComponent2;
        }
        return groupMemberListViewModel;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        if (i == 233) {
            SearchHeadListView searchHeadListViewWV = WV();
            if (searchHeadListViewWV != null) {
                searchHeadListViewWV.LIZJ();
            }
            SearchHeadListView searchHeadListViewWV2 = WV();
            if (searchHeadListViewWV2 != null) {
                searchHeadListViewWV2.LIZ();
            }
            UV().refresh();
        }
        SceneContextTracker.pop(zPush);
    }
}
