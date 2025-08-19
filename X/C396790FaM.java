package X;

import android.content.Intent;
import android.content.res.Resources;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberListViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FaM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C396790FaM extends BaseSelectFragment<GroupMemberListViewModel> {
    public String s;

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "at_member";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean KV() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final int SV(boolean z) {
        return R.drawable.im_ic_titlebar_close;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/group/AtMemberFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AtMemberFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViewModel() {
        super.initViewModel();
        UV().vl1(2);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final String getTitle() throws Resources.NotFoundException {
        String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114bce);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initParams() {
        super.initParams();
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams != null) {
            Intrinsics.checkNotNull(enterRelationParams);
            this.s = enterRelationParams.A;
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setResult(223);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 == null) {
            return;
        }
        activity2.finish();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberSelected(List<? extends IMContact> list) {
        if (list != null && !list.isEmpty()) {
            Intent intent = new Intent();
            Object objFirst = CollectionsKt___CollectionsKt.first((List<? extends Object>) list);
            Intrinsics.checkNotNull(objFirst, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember");
            intent.putExtra("key_at_member", (IMContact) objFirst);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.setResult(223, intent);
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.finish();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final AbstractC397190Fb0 IV(FragmentActivity lifecycleOwner) throws IllegalAccessException {
        ViewModel viewModel;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(this, 239);
        if (lifecycleOwner instanceof Fragment) {
            viewModel = ViewModelProviders.of((Fragment) lifecycleOwner, this.f10833m).get(GroupMemberListViewModel.class.getName(), (Class<ViewModel>) GroupMemberListViewModel.class);
            aLambdaS892S0100000_8.invoke(viewModel);
        } else if (lifecycleOwner instanceof FragmentActivity) {
            viewModel = ViewModelProviders.of(lifecycleOwner, this.f10833m).get(GroupMemberListViewModel.class.getName(), (Class<ViewModel>) GroupMemberListViewModel.class);
            aLambdaS892S0100000_8.invoke(viewModel);
        } else {
            throw new IllegalAccessException("owner must be either FragmentActivity or Fragment");
        }
        return (AbstractC397190Fb0) viewModel;
    }
}
