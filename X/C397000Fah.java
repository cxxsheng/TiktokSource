package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.BatchUpdateConversationParticipantResponseBody;
import com.bytedance.im.core.proto.GroupRole;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberListViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fah, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C397000Fah extends BaseSelectFragment<GroupMemberListViewModel> {
    public Map<Integer, View> s = new LinkedHashMap();

    /* renamed from: t, reason: collision with root package name */
    public String f1553t;
    public boolean u;
    public String v;

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "group_manager_remove";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean JV() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean KV() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean MV() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final int SV(boolean z) {
        return R.drawable.im_ic_titlebar_close;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/group/GroupManagerRemoveFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GroupManagerRemoveFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void cW() {
        hW();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void _$_clearFindViewByIdCache() {
        this.s.clear();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final String getTitle() {
        String string = getString(R.string.__res_0x7f1141d6);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViewModel() {
        super.initViewModel();
        UV().vl1(3);
    }

    public final void hW() {
        FragmentManager childFragmentManager;
        if (this.u) {
            Fragment parentFragment = getParentFragment();
            if (parentFragment != null && (childFragmentManager = parentFragment.getChildFragmentManager()) != null) {
                childFragmentManager.popBackStack();
                return;
            }
            return;
        }
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager == null) {
            return;
        }
        fragmentManager.popBackStack();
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
            this.f1553t = enterRelationParams2.A;
            EnterRelationParams enterRelationParams3 = this.k;
            Intrinsics.checkNotNull(enterRelationParams3);
            this.u = enterRelationParams3.R;
            EnterRelationParams enterRelationParams4 = this.k;
            Intrinsics.checkNotNull(enterRelationParams4);
            this.v = enterRelationParams4.G;
            return;
        }
        hW();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViews() {
        super.initViews();
        if (getActivity() != null && C1838840xqJ.LIZIZ.LJFF().LJIIIZ(getActivity())) {
            C0XKR.LIZ(this);
        }
        _$_findCachedViewById(R.id.w98).setVisibility(8);
        _$_findCachedViewById(R.id.bqj).setBackgroundResource(R.drawable.im_group_manager_container_fragment_bg);
        if (Intrinsics.areEqual(this.v, "group_member_list")) {
            _$_findCachedViewById(R.id.bqj).setPadding(0, StatusBarUtil.getStatusBarHeight(), 0, 0);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void updateTitleBar() {
        Context contextLIZJ;
        DmtTextView rightTexView;
        Context contextLIZJ2;
        DmtTextView rightTexView2;
        ViewGroup rightView;
        super.updateTitleBar();
        if (UV().rl1()) {
            if (UV().ql1() == 0) {
                ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).setRightText(R.string.__res_0x7f114148);
                ImTextTitleBar titleBar = getTitleBar();
                if (titleBar != null && (rightView = titleBar.getRightView()) != null) {
                    rightView.setEnabled(false);
                }
                ImTextTitleBar titleBar2 = getTitleBar();
                if (titleBar2 != null) {
                    ImTextTitleBar titleBar3 = getTitleBar();
                    if (titleBar3 == null || (rightTexView2 = titleBar3.getRightTexView()) == null || (contextLIZJ2 = rightTexView2.getContext()) == null) {
                        contextLIZJ2 = C1740710vI2.LIZJ();
                    }
                    titleBar2.setRightTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLIZJ2, R.color.__res_0x7f0601ce));
                    return;
                }
                return;
            }
            if (UV().ql1() <= 0) {
                return;
            }
            ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).setRightText(R.string.__res_0x7f114148);
            ViewGroup rightView2 = ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).getRightView();
            if (rightView2 != null) {
                rightView2.setEnabled(true);
            }
            ImTextTitleBar imTextTitleBar = (ImTextTitleBar) _$_findCachedViewById(R.id.title_bar);
            ImTextTitleBar titleBar4 = getTitleBar();
            if (titleBar4 == null || (rightTexView = titleBar4.getRightTexView()) == null || (contextLIZJ = rightTexView.getContext()) == null) {
                contextLIZJ = C1740710vI2.LIZJ();
            }
            imTextTitleBar.setRightTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLIZJ, R.color.__res_0x7f06175d));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void dW() {
        String str;
        String str2;
        String str3;
        String strLJJJLZIJ;
        String string;
        String strLJJJLZIJ2;
        String str4;
        Member member;
        List<IMContact> value = UV().f1555m.getValue();
        if (value != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
            for (IMContact iMContact : value) {
                Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember");
                arrayList.add(iMContact);
            }
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f1553t);
            if (arrayList.size() == 1) {
                C397250Fb6.LJFF(this.f1553t, ((IMMember) arrayList.get(0)).getUid(), GroupRole.ORDINARY.getValue(), new IRequestListener<Member>() { // from class: X.0Fai
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Member member2) {
                        this.a.hW();
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        C398470Fd4.LIZJ(this.a.getContext(), iMError, true);
                        this.a.hW();
                    }
                });
            } else {
                C397250Fb6.LIZ(this.f1553t, arrayList, GroupRole.ORDINARY.getValue(), new IRequestListener<BatchUpdateConversationParticipantResponseBody>() { // from class: X.0Faj
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(BatchUpdateConversationParticipantResponseBody batchUpdateConversationParticipantResponseBody) {
                        this.a.hW();
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        C398470Fd4.LIZJ(this.a.getContext(), iMError, true);
                        this.a.hW();
                    }
                });
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                IMMember iMMember = (IMMember) it.next();
                new C1854550yFe();
                String strValueOf = String.valueOf(iMMember.getUid());
                HashMap map = new HashMap();
                map.put("enter_from", "admin_page");
                map.put("kicked_user", strValueOf);
                if (conversationLJII != null) {
                    map.put("conversation_id", conversationLJII.getConversationId());
                }
                map.put("group_type", ConversationExtKt.LJJJLZIJ(conversationLJII));
                C1866710yZG.LJFF("chat_admin_kick_click", map);
            }
            Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(this.f1553t);
            Integer numValueOf = null;
            if (ConversationExtKt.LLLIIIIL(conversationLJII2)) {
                Pair[] pairArr = new Pair[5];
                pairArr[0] = TuplesKt.to("enter_from", "group_management_page");
                if (conversationLJII2 != null) {
                    strLJJJLZIJ2 = ConversationExtKt.LJJJLZIJ(conversationLJII2);
                } else {
                    strLJJJLZIJ2 = null;
                }
                pairArr[1] = TuplesKt.to("group_type", strLJJJLZIJ2);
                pairArr[2] = TuplesKt.to("conversation_id", this.f1553t);
                if (conversationLJII2 != null && (member = conversationLJII2.getMember()) != null) {
                    numValueOf = Integer.valueOf(member.getRole());
                }
                int value2 = GroupRole.OWNER.getValue();
                if (numValueOf != null && numValueOf.intValue() == value2) {
                    str4 = "owner";
                } else {
                    int value3 = GroupRole.MANAGER.getValue();
                    if (numValueOf != null && numValueOf.intValue() == value3) {
                        str4 = "admin";
                    } else {
                        str4 = "";
                    }
                }
                pairArr[3] = TuplesKt.to("user_role", str4);
                pairArr[4] = TuplesKt.to("action_type", "remove");
                C1866710yZG.LJFF("set_group_admin_complete", MapsKt__MapsKt.mapOf(pairArr));
                return;
            }
            for (IMContact iMContact2 : value) {
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
                c0ff8.LIZ.LJ = "GroupManagerRemoveFragment-onTitleBarRightClick";
                c0ff8.LIZ.LIZ = iMContact2.getUidS();
                String secUid = iMContact2.getSecUid();
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LIZIZ = secUid;
                IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
                EnterRelationParams enterRelationParams = this.k;
                if (enterRelationParams != null) {
                    str = enterRelationParams.F;
                    str2 = enterRelationParams.G;
                    str3 = enterRelationParams.A;
                } else {
                    str = null;
                    str2 = null;
                    str3 = null;
                }
                if (conversationLJII2 != null) {
                    strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversationLJII2);
                } else {
                    strLJJJLZIJ = null;
                }
                String uidS = iMContact2.getUidS();
                if (iMUserLJJ != null) {
                    string = Integer.valueOf(iMUserLJJ.getFollowStatus()).toString();
                } else {
                    string = null;
                }
                HashMap map2 = new HashMap();
                map2.put("enter_from", str);
                map2.put("previous_page", str2);
                map2.put("conversation_id", str3);
                map2.put("group_type", strLJJJLZIJ);
                map2.put("to_user_id", uidS);
                map2.put("relation_tag", string);
                map2.put("action_type", "remove");
                C1866710yZG.LJFF("edit_group_manager", map2);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberLoaded(List<? extends IMContact> list) {
        super.onMemberLoaded(list);
        _$_findCachedViewById(R.id.w98).setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final AbstractC397190Fb0 IV(FragmentActivity lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(this, 247);
        ViewModel viewModel = ViewModelProviders.of(this, this.f10833m).get(GroupMemberListViewModel.class.getName(), (Class<ViewModel>) GroupMemberListViewModel.class);
        aLambdaS892S0100000_8.invoke(viewModel);
        return (AbstractC397190Fb0) viewModel;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final View _$_findCachedViewById(int i) {
        if (this.s == null) {
            this.s = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.s.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.s.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
