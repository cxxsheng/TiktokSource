package X;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberVideoChatViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectModelViewFragment;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FaZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C396920FaZ extends BaseSelectModelViewFragment<GroupMemberVideoChatViewModel> implements InterfaceC396940Fab {
    public String w;
    public String x;
    public Integer y;

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "group_member_video_chat";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectModelViewFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean JV() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectModelViewFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/group/GroupVideoChatBottomSheetFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectModelViewFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GroupVideoChatBottomSheetFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void finish() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setResult(231);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectModelViewFragment
    public final String jW() {
        String string = ApplicationHolder.getApplication().getString(R.string.__res_0x7f11433b);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final String getTitle() {
        int i;
        Bundle bundle;
        Application application = ApplicationHolder.getApplication();
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams != null && (bundle = enterRelationParams.H0) != null && bundle.getBoolean("feed_voip_share_is_open")) {
            i = R.string.__res_0x7f113fe0;
        } else {
            i = R.string.__res_0x7f11ba8e;
        }
        String string = application.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        IIMMainProxy proxy;
        IIMXRtcProxy xrtcProxy;
        Long lValueOf;
        if (this.p == 17 && (proxy = C1754270vdu.LIZ().getProxy()) != null && (xrtcProxy = proxy.getXrtcProxy()) != null) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.w);
            if (conversationLJII != null) {
                lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
            } else {
                lValueOf = null;
            }
            xrtcProxy.LJJJIL(lValueOf);
        }
        super.onDestroy();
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
            this.w = enterRelationParams2.A;
            EnterRelationParams enterRelationParams3 = this.k;
            Intrinsics.checkNotNull(enterRelationParams3);
            this.x = enterRelationParams3.H0.getString("click_from");
            EnterRelationParams enterRelationParams4 = this.k;
            Intrinsics.checkNotNull(enterRelationParams4);
            this.y = Integer.valueOf(enterRelationParams4.H0.getInt("voip_type"));
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        activity.finish();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Fb0] */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectModelViewFragment
    public final void updateConfirmButton() {
        int iQl1 = UV().ql1();
        if (iQl1 == 0) {
            DmtTextView dmtTextViewHW = hW();
            if (dmtTextViewHW != null) {
                dmtTextViewHW.setText(ApplicationHolder.getApplication().getString(R.string.__res_0x7f11433b));
            }
            Context context = getContext();
            if (context != null) {
                DmtTextView dmtTextViewHW2 = hW();
                if (dmtTextViewHW2 != null) {
                    dmtTextViewHW2.setBackground(ContextCompat.getDrawable(context, R.drawable.im_shape_bg_input3_corner_2dp));
                }
                DmtTextView dmtTextViewHW3 = hW();
                if (dmtTextViewHW3 != null) {
                    dmtTextViewHW3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
                    return;
                }
                return;
            }
            return;
        }
        DmtTextView dmtTextViewHW4 = hW();
        if (dmtTextViewHW4 != null) {
            dmtTextViewHW4.setText(ApplicationHolder.getApplication().getString(R.string.__res_0x7f114360, String.valueOf(iQl1)));
        }
        Context context2 = getContext();
        if (context2 == null) {
            return;
        }
        DmtTextView dmtTextViewHW5 = hW();
        if (dmtTextViewHW5 != null) {
            dmtTextViewHW5.setBackground(ContextCompat.getDrawable(context2, R.drawable.im_shape_primary_corner_8dp));
        }
        DmtTextView dmtTextViewHW6 = hW();
        if (dmtTextViewHW6 == null) {
            return;
        }
        dmtTextViewHW6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.ConstTextInverse));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bf  */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Fb0] */
    /* JADX WARN: Type inference failed for: r0v35, types: [X.0Fb0] */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectModelViewFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void oW() {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C396920FaZ.oW():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final AbstractC397190Fb0 IV(FragmentActivity lifecycleOwner) throws IllegalAccessException {
        ViewModel viewModel;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(this, 256);
        if (lifecycleOwner instanceof Fragment) {
            viewModel = ViewModelProviders.of((Fragment) lifecycleOwner, this.f10833m).get(GroupMemberVideoChatViewModel.class.getName(), (Class<ViewModel>) GroupMemberVideoChatViewModel.class);
            aLambdaS892S0100000_8.invoke(viewModel);
        } else if (lifecycleOwner instanceof FragmentActivity) {
            viewModel = ViewModelProviders.of(lifecycleOwner, this.f10833m).get(GroupMemberVideoChatViewModel.class.getName(), (Class<ViewModel>) GroupMemberVideoChatViewModel.class);
            aLambdaS892S0100000_8.invoke(viewModel);
        } else {
            throw new IllegalAccessException("owner must be either FragmentActivity or Fragment");
        }
        return (AbstractC397190Fb0) viewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberSelected(List<? extends IMContact> list) {
        if (list != null) {
            if (list.size() + ((ArrayList) ((GroupMemberVideoChatViewModel) UV()).v).size() >= 6) {
                ((ArrayList) ((GroupMemberVideoChatViewModel) UV()).u).clear();
                Iterator it = ((ArrayList) ((GroupMemberVideoChatViewModel) UV()).z).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (!list.contains(next)) {
                        ((ArrayList) ((GroupMemberVideoChatViewModel) UV()).u).add(next);
                    }
                }
            } else {
                ((ArrayList) ((GroupMemberVideoChatViewModel) UV()).u).clear();
                ((ArrayList) ((GroupMemberVideoChatViewModel) UV()).u).addAll(((GroupMemberVideoChatViewModel) UV()).v);
            }
        }
        super.onMemberSelected(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectModelViewFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        C0FZ6 c0fz6;
        GroupMemberVideoChatViewModel groupMemberVideoChatViewModel;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        VM vmUV = UV();
        if ((vmUV instanceof GroupMemberVideoChatViewModel) && (groupMemberVideoChatViewModel = (GroupMemberVideoChatViewModel) vmUV) != null) {
            groupMemberVideoChatViewModel.fy(true);
        }
        if (!UserActiveStatusManager.LJIL()) {
            CrashlyticsWrapper.log("[xr] GroupVideoChatBottomSheetFragment getGroupMemberActiveStatus() config disabled");
        } else {
            UserActiveStatusManager.LIZLLL(this.w, (InterfaceC1854380yFN) UV(), false);
        }
        BaseSelectListAdapter<IMContact> mAdapter = getMAdapter();
        if ((mAdapter instanceof C0FZ6) && (c0fz6 = (C0FZ6) mAdapter) != null) {
            c0fz6.H = this.w;
        }
    }
}
