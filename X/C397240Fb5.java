package X;

import Y.AComparatorS793S0100000_8;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupListViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.SearchHeadListView;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fb5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C397240Fb5 extends BaseSelectFragment<GroupListViewModel> {
    public Map<Integer, View> s = new LinkedHashMap();

    /* renamed from: t, reason: collision with root package name */
    public List<IMContact> f1556t;
    public List<IMContact> u;

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "FansGroupSelectFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final int SV(boolean z) {
        return R.drawable.__res_0x7f0873d2;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/group/FansGroupSelectFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FansGroupSelectFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean handleBackPressed() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean handleOnResume() {
        return true;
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
        String string = getString(R.string.__res_0x7f113f7a);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViews() {
        super.initViews();
        _$_findCachedViewById(R.id.w98).setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final View createEmptyView() {
        DmtDefaultView dmtDefaultView = new DmtDefaultView(getContext(), null);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.title(R.string.__res_0x7f113df3);
        dmtDefaultView.setStatus(builder.build());
        return dmtDefaultView;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViewModel() {
        super.initViewModel();
        UV().vl1(3);
        List<IMContact> list = this.f1556t;
        if (list != null) {
            GroupListViewModel groupListViewModelUV = UV();
            groupListViewModelUV.getClass();
            groupListViewModelUV.I = list;
            UV().g.postValue(this.f1556t);
        }
        if (C1748690vUu.LIZIZ(this.u)) {
            UV().f1555m.postValue(this.u);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void updateTitleBar() {
        ViewGroup rightView;
        ImTextTitleBar titleBar = getTitleBar();
        if (titleBar != null) {
            titleBar.setLeftIcon(R.drawable.__res_0x7f0873d2);
        }
        ImTextTitleBar titleBar2 = getTitleBar();
        if (titleBar2 != null) {
            titleBar2.setTitle(getTitle());
        }
        ImTextTitleBar titleBar3 = getTitleBar();
        if (titleBar3 != null && (rightView = titleBar3.getRightView()) != null) {
            rightView.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initParams() {
        List<IMContact> mutableList;
        super.initParams();
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams != null) {
            Intrinsics.checkNotNull(enterRelationParams);
            LinkedHashSet<IMContact> linkedHashSet = enterRelationParams.x;
            List<IMContact> mutableList2 = null;
            if (linkedHashSet != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashSet);
            } else {
                mutableList = null;
            }
            this.u = mutableList;
            EnterRelationParams enterRelationParams2 = this.k;
            Intrinsics.checkNotNull(enterRelationParams2);
            LinkedHashSet<IMContact> linkedHashSet2 = enterRelationParams2.v;
            if (linkedHashSet2 != null) {
                mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashSet2);
            }
            this.f1556t = mutableList2;
            Intrinsics.checkNotNull(mutableList2);
            CollectionsKt__MutableCollectionsJVMKt.sortWith(mutableList2, new AComparatorS793S0100000_8(this, 16));
            List<IMContact> list = this.f1556t;
            Intrinsics.checkNotNull(list);
            list.get(0).setType(25);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void hW() {
        /*
            r8 = this;
            android.content.Intent r4 = new android.content.Intent
            r4.<init>()
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            X.0Fb0 r0 = r8.UV()
            java.util.List r1 = r0.pl1()
            java.util.ArrayList r7 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r7.<init>(r0)
            java.util.Iterator r6 = r1.iterator()
        L21:
            boolean r0 = r6.hasNext()
            r3 = 0
            if (r0 == 0) goto L47
            java.lang.Object r2 = r6.next()
            com.ss.android.ugc.aweme.im.service.model.IMContact r2 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r2
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.im.service.model.IMConversation
            if (r0 == 0) goto L43
            com.ss.android.ugc.aweme.im.service.model.IMConversation r2 = (com.ss.android.ugc.aweme.im.service.model.IMConversation) r2
            if (r2 == 0) goto L43
            com.ss.android.ugc.aweme.im.sdk.group.fansgroup.SelfPublicGroupSelectData r3 = new com.ss.android.ugc.aweme.im.sdk.group.fansgroup.SelfPublicGroupSelectData
            java.lang.String r1 = r2.getConversationId()
            java.lang.Long r0 = r2.getSelectTime()
            r3.<init>(r1, r0)
        L43:
            r7.add(r3)
            goto L21
        L47:
            java.util.List r0 = kotlin.collections.CollectionsKt.filterNotNull(r7)
            java.util.LinkedList r1 = new java.util.LinkedList
            r1.<init>(r0)
            java.lang.String r0 = "key_selected_contact_uid"
            r5.putSerializable(r0, r1)
            X.0Fb0 r0 = r8.UV()
            com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupListViewModel r0 = (com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupListViewModel) r0
            boolean r3 = r0.Cl1()
            X.0Fb0 r0 = r8.UV()
            androidx.lifecycle.MutableLiveData<java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact>> r0 = r0.f1555m
            java.lang.Object r0 = r0.getValue()
            java.util.Collection r0 = (java.util.Collection) r0
            r2 = 0
            if (r0 == 0) goto Lb0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lb0
            r0 = 0
        L75:
            r1 = -1
            if (r3 == 0) goto Lac
            r2 = 1
        L79:
            java.lang.String r0 = "key_selected_all_or_none"
            r5.putInt(r0, r2)
            r4.putExtras(r5)
            com.ss.android.ugc.aweme.im.service.model.EnterRelationParams r0 = r8.k
            if (r0 == 0) goto L9d
            int r0 = r0.D
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 == 0) goto L9d
            r0.intValue()
            androidx.fragment.app.FragmentActivity r0 = r8.getActivity()
            if (r0 == 0) goto L9d
            r0.setResult(r1, r4)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto La2
        L9d:
            java.lang.String r0 = "request code is null, so activity is finish straightly! "
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZJ(r0)
        La2:
            androidx.fragment.app.FragmentActivity r0 = r8.getActivity()
            if (r0 == 0) goto Lab
            r0.finish()
        Lab:
            return
        Lac:
            if (r0 != 0) goto L79
            r2 = -1
            goto L79
        Lb0:
            r0 = 1
            goto L75
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C397240Fb5.hW():void");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void showEmptyView() {
        if (UV().sl1()) {
            DmtDefaultView dmtDefaultView = new DmtDefaultView(getContext(), null);
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
            builder.title(R.string.__res_0x7f114903);
            builder.desc(R.string.__res_0x7f1148fd);
            builder.LIZLLL(R.drawable.__res_0x7f0840c0);
            dmtDefaultView.setStatus(builder.build());
            DmtStatusView statusView = getStatusView();
            if (statusView != null) {
                DmtStatusView.Builder builder2 = new DmtStatusView.Builder(getContext());
                builder2.setEmptyView(dmtDefaultView);
                statusView.setBuilder(builder2);
            }
        } else {
            DmtStatusView statusView2 = getStatusView();
            if (statusView2 != null) {
                DmtStatusView.Builder builder3 = new DmtStatusView.Builder(getContext());
                builder3.setEmptyView(createEmptyView());
                statusView2.setBuilder(builder3);
            }
        }
        DmtStatusView statusView3 = getStatusView();
        if (statusView3 != null) {
            statusView3.reset();
        }
        DmtStatusView statusView4 = getStatusView();
        if (statusView4 != null) {
            statusView4.showEmpty();
        }
        DmtStatusView statusView5 = getStatusView();
        if (statusView5 != null) {
            statusView5.setVisibility(0);
        }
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberLoaded(List<? extends IMContact> list) {
        boolean z;
        if (list != 0 && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            showEmptyView();
            SearchHeadListView searchHeadListViewWV = WV();
            if (searchHeadListViewWV != null) {
                searchHeadListViewWV.setVisibility(8);
                return;
            }
            return;
        }
        SearchHeadListView searchHeadListViewWV2 = WV();
        if (searchHeadListViewWV2 != null) {
            searchHeadListViewWV2.setVisibility(0);
        }
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            statusView.setVisibility(8);
        }
        getMAdapter().setData(list);
        getMAdapter().LLLLZLL(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberSearched(List<? extends IMContact> list) {
        if (this.g != null) {
            getMAdapter().LLLZIIL();
        }
        if (list != 0 && !list.isEmpty()) {
            DmtStatusView statusView = getStatusView();
            if (statusView != null) {
                statusView.setVisibility(8);
            }
        } else {
            showEmptyView();
        }
        getMAdapter().setData(list);
        getMAdapter().LLLLZLL(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final AbstractC397190Fb0 IV(FragmentActivity lifecycleOwner) throws IllegalAccessException {
        ViewModel viewModel;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(this, 243);
        if (lifecycleOwner instanceof Fragment) {
            viewModel = ViewModelProviders.of((Fragment) lifecycleOwner, this.f10833m).get(GroupListViewModel.class.getName(), (Class<ViewModel>) GroupListViewModel.class);
            aLambdaS892S0100000_8.invoke(viewModel);
        } else if (lifecycleOwner instanceof FragmentActivity) {
            viewModel = ViewModelProviders.of(lifecycleOwner, this.f10833m).get(GroupListViewModel.class.getName(), (Class<ViewModel>) GroupListViewModel.class);
            aLambdaS892S0100000_8.invoke(viewModel);
        } else {
            throw new IllegalAccessException("owner must be either FragmentActivity or Fragment");
        }
        return (AbstractC397190Fb0) viewModel;
    }
}
