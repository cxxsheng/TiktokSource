package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import Y.ASListenerS18S0100000_28;
import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.widget.GridSpacingItemDecoration;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.NewFaceSticker;
import com.ss.android.ugc.aweme.feed.model.NewStickerItemList;
import com.ss.android.ugc.aweme.profile.ProfileEffectTabTrigger;
import com.ss.android.ugc.aweme.profile.model.GeneralPermission;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.tabs.effect.EffectDesignerProfileReworkManager;
import com.ss.android.ugc.aweme.tabs.effect.api.EffectApi;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0kVp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1326420kVp extends AbstractC19287710Rc implements C0XH9<NewFaceSticker>, InterfaceC1512505pI, C10S6 {
    public View B;
    public ViewStub C;
    public boolean D;
    public Integer F;
    public boolean G;
    public JSONObject l;

    /* renamed from: m, reason: collision with root package name */
    public RecyclerView f3180m;
    public GridLayoutManager n;
    public ASListenerS18S0100000_28 o;
    public DmtStatusView p;
    public BaseListPresenter<C410230Fw2> q;
    public C1328420kZ3 r;

    /* renamed from: t, reason: collision with root package name */
    public String f3181t;
    public String u;
    public int w;
    public int x;
    public boolean s = true;
    public Boolean v = Boolean.FALSE;
    public final Set<String> y = new LinkedHashSet();
    public final int[] z = new int[2];
    public final int A = ScreenUtils.getScreenHeight(getContext());
    public boolean E = true;

    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/tabs/effect/EffectListFragment";
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "EffectListFragment";
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<NewFaceSticker> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.InterfaceC19282210Oz
    public final void LJIILLIIL() {
        tryRefreshList();
    }

    @Override // X.InterfaceC19282210Oz
    public final boolean LJJJZ() {
        return this.s;
    }

    @Override // X.InterfaceC1324000kRv
    public final View LJJI() {
        if (!isViewValid()) {
            return null;
        }
        return this.f3180m;
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        C1328420kZ3 c1328420kZ3;
        if (isViewValid() && (c1328420kZ3 = this.r) != null) {
            c1328420kZ3.showLoadMoreLoading();
        }
    }

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        C1328420kZ3 c1328420kZ3;
        if (isViewValid() && (c1328420kZ3 = this.r) != null && c1328420kZ3.getItemCount() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        RecyclerView recyclerView = this.f3180m;
        if (recyclerView != null) {
            ASListenerS18S0100000_28 aSListenerS18S0100000_28 = this.o;
            if (aSListenerS18S0100000_28 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mOnScrollListener");
                aSListenerS18S0100000_28 = null;
            }
            recyclerView.removeOnScrollListener(aSListenerS18S0100000_28);
        }
        EventBusWrapper.unregister(this);
        super.onDestroyView();
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        if (!isViewValid()) {
            return;
        }
        View view = this.B;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPrivateAccountView");
            view = null;
        }
        view.setVisibility(4);
        DmtStatusView dmtStatusView = this.p;
        if (dmtStatusView != null) {
            dmtStatusView.showEmpty();
        }
    }

    @Override // X.C0XH9
    public final void showLoading() {
        if (!isViewValid()) {
            return;
        }
        View view = this.B;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPrivateAccountView");
            view = null;
        }
        view.setVisibility(4);
        DmtStatusView dmtStatusView = this.p;
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        BaseListPresenter<C410230Fw2> baseListPresenter = this.q;
        if (baseListPresenter != null) {
            Object[] objArr = new Object[4];
            int iIntValue = 0;
            objArr[0] = 4;
            objArr[1] = this.f3181t;
            objArr[2] = this.u;
            Integer num = this.F;
            if (num != null) {
                iIntValue = num.intValue();
            }
            objArr[3] = Integer.valueOf(iIntValue);
            baseListPresenter.sendRequest(objArr);
        }
    }

    @Override // X.C10S6
    public final boolean tryRefreshList() {
        boolean z;
        if (!isViewValid() || this.f3181t == null) {
            return false;
        }
        RecyclerView recyclerView = this.f3180m;
        if (recyclerView != null) {
            recyclerView.setVisibility(4);
        }
        if (!NetworkUtils.isNetworkAvailable(getActivity())) {
            DmtToast.makeNegativeToast(requireActivity(), R.string.network_unavailable).show();
            DmtStatusView dmtStatusView = this.p;
            if (dmtStatusView != null) {
                dmtStatusView.showError();
            }
            this.s = true;
            return false;
        }
        BaseListPresenter<C410230Fw2> baseListPresenter = this.q;
        if (baseListPresenter != null && baseListPresenter.isLoading()) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !z;
        BaseListPresenter<C410230Fw2> baseListPresenter2 = this.q;
        if (baseListPresenter2 != null) {
            baseListPresenter2.sendRequest(1, this.f3181t, this.u, 0);
        }
        this.s = false;
        return z2;
    }

    @Override // X.AbstractC19287710Rc
    public final boolean BV(User user) {
        GeneralPermission generalPermission;
        if (user != null) {
            generalPermission = user.getGeneralPermission();
        } else {
            generalPermission = null;
        }
        if (generalPermission == null || generalPermission.getOriginalList() != 1) {
            return false;
        }
        showLoadEmpty();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000d A[PHI: r1
      0x000d: PHI (r1v2 java.lang.String) = (r1v0 java.lang.String), (r1v3 java.lang.String) binds: [B:7:0x000b, B:5:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W(com.ss.android.ugc.aweme.profile.model.User r4) {
        /*
            r3 = this;
            java.lang.String r2 = ""
            if (r4 == 0) goto La
            java.lang.String r1 = r4.getUid()
            if (r1 != 0) goto Ld
        La:
            r1 = r2
            if (r4 == 0) goto L14
        Ld:
            java.lang.String r0 = r4.getSecUid()
            if (r0 == 0) goto L14
            r2 = r0
        L14:
            r3.qF0(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1326420kVp.W(com.ss.android.ugc.aweme.profile.model.User):void");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEffectManagementEvent(C1091080eOF event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.G = true;
        C1328420kZ3 c1328420kZ3 = this.r;
        if (c1328420kZ3 != null) {
            c1328420kZ3.resetLoadMoreState();
        }
        DmtStatusView dmtStatusView = this.p;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        tryRefreshList();
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (!isViewValid()) {
            return;
        }
        DmtStatusView dmtStatusView = this.p;
        if (dmtStatusView != null) {
            dmtStatusView.showError();
        }
        this.s = true;
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception e) {
        C1328420kZ3 c1328420kZ3;
        Intrinsics.checkNotNullParameter(e, "e");
        if (isViewValid() && (c1328420kZ3 = this.r) != null) {
            c1328420kZ3.LLLLLLZZ();
        }
    }

    public final DmtTextView HV(int i) {
        DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(getContext(), R.style.__res_0x7f120720));
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextSecondary));
        dmtTextView.setText(i);
        return dmtTextView;
    }

    public final void IV(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        eventMapBuilderNewBuilder.appendParam("hint_type", "hint_bar");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("prop_creator_hint", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.tabs.effect.EffectListFragment", "com.ss.android.ugc.aweme.tabs.effect.EffectListFragment", "mobTipsEvent", "(Ljava/lang/String;)V", "0");
    }

    public final void JV(NewFaceSticker newFaceSticker) {
        String effectId;
        String str;
        if (newFaceSticker == null || (effectId = newFaceSticker.getEffectId()) == null || this.y.contains(effectId)) {
            return;
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("prop_id", effectId);
        eventMapBuilder.appendParam("from_user_id", this.f3181t);
        if (Intrinsics.areEqual(Boolean.TRUE, this.v)) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        eventMapBuilder.appendParam("enter_from", str);
        eventMapBuilder.appendParam("tab_name", this.d);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("prop_show_homepage", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.tabs.effect.EffectListFragment", "com.ss.android.ugc.aweme.tabs.effect.EffectListFragment", "statisticsSticker", "(Lcom/ss/android/ugc/aweme/feed/model/NewFaceSticker;)V", "0");
        this.y.add(effectId);
    }

    @Override // X.AbstractC19287710Rc
    public final void LLZZZZ(int i) {
        if (this.g) {
            tryRefreshList();
            Integer numValueOf = Integer.valueOf(i);
            FragmentActivity activity = getActivity();
            Fragment parentFragment = getParentFragment();
            if (activity != null && parentFragment != null) {
                Fragment parentFragment2 = getParentFragment();
                Integer numValueOf2 = null;
                if (parentFragment2 != null) {
                    C788130Up6.LIZ.getClass();
                    InterfaceC1326440kVr interfaceC1326440kVr = (InterfaceC1326440kVr) C788130Up6.LJFF(InterfaceC1326450kVs.class, parentFragment2);
                    if (interfaceC1326440kVr != null) {
                        numValueOf2 = Integer.valueOf(interfaceC1326440kVr.C40(4));
                    }
                }
                if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                    PopViewManager.LJIILL(C112K.LIZ(C112J.LIZJ, activity, parentFragment), ProfileEffectTabTrigger.LIZ);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        String str;
        super.setUserVisibleHint(z);
        if (this.D) {
            if (z) {
                if (this.E) {
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    if (Intrinsics.areEqual(this.v, Boolean.TRUE)) {
                        str = "personal_homepage";
                    } else {
                        str = "others_homepage";
                    }
                    eventMapBuilder.appendParam("enter_from", str);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("prop_creator_homepage_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.tabs.effect.EffectListFragment", "com.ss.android.ugc.aweme.tabs.effect.EffectListFragment", "mobEffectTabShow", "()V", "0");
                    this.E = false;
                    return;
                }
                return;
            }
        } else if (z) {
            return;
        }
        this.E = true;
    }

    @Override // X.AbstractC19287710Rc
    public final void qF0(String str, String str2) {
        String str3 = this.f3181t;
        if (str3 != null && StringsKt__StringsJVMKt.equals$default(str3, str, false, 2, null)) {
            return;
        }
        this.f3181t = str;
        this.u = str2;
        this.s = true;
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void updateAweme(Aweme aweme, boolean z) {
        String authorUid;
        super.updateAweme(aweme, z);
        String secAuthorUid = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
            secAuthorUid = aweme.getSecAuthorUid();
        } else {
            authorUid = null;
        }
        qF0(authorUid, secAuthorUid);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0XH9
    public final void onLoadMoreResult(List<NewFaceSticker> list, boolean z) {
        C410230Fw2 model;
        NewStickerItemList newStickerItemList;
        if (!isViewValid()) {
            return;
        }
        C1328420kZ3 c1328420kZ3 = this.r;
        if (c1328420kZ3 != null) {
            c1328420kZ3.addData(list);
        }
        Integer numValueOf = null;
        if (!z) {
            C1328420kZ3 c1328420kZ32 = this.r;
            if (c1328420kZ32 != null) {
                c1328420kZ32.o = null;
                c1328420kZ32.LLLLLLLLLL();
            }
        } else {
            C1328420kZ3 c1328420kZ33 = this.r;
            if (c1328420kZ33 != null) {
                c1328420kZ33.resetLoadMoreState();
            }
        }
        BaseListPresenter<C410230Fw2> baseListPresenter = this.q;
        if (baseListPresenter != null && (model = baseListPresenter.getModel()) != null && (newStickerItemList = (NewStickerItemList) model.mData) != null) {
            numValueOf = Integer.valueOf(newStickerItemList.getCursorFrom());
        }
        this.F = numValueOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0XH9
    public final void onRefreshResult(List<NewFaceSticker> list, boolean z) {
        C410230Fw2 model;
        NewStickerItemList newStickerItemList;
        Intrinsics.checkNotNullParameter(list, "list");
        if (!isViewValid()) {
            return;
        }
        DmtStatusView dmtStatusView = this.p;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        DmtStatusView dmtStatusView2 = this.p;
        if (dmtStatusView2 != null) {
            dmtStatusView2.setLoadSucceed();
        }
        RecyclerView recyclerView = this.f3180m;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        C1328420kZ3 c1328420kZ3 = this.r;
        if (c1328420kZ3 != null) {
            c1328420kZ3.resetLoadMoreState();
        }
        C1328420kZ3 c1328420kZ32 = this.r;
        if (c1328420kZ32 != null) {
            c1328420kZ32.setData(list);
        }
        Integer numValueOf = null;
        if (!z) {
            C1328420kZ3 c1328420kZ33 = this.r;
            if (c1328420kZ33 != null) {
                c1328420kZ33.o = null;
                c1328420kZ33.LLLLLLLLLL();
            }
        } else {
            C1328420kZ3 c1328420kZ34 = this.r;
            if (c1328420kZ34 != null) {
                c1328420kZ34.o = this;
            }
        }
        BaseListPresenter<C410230Fw2> baseListPresenter = this.q;
        if (baseListPresenter != null && (model = baseListPresenter.getModel()) != null && (newStickerItemList = (NewStickerItemList) model.mData) != null) {
            numValueOf = Integer.valueOf(newStickerItemList.getCursorFrom());
        }
        this.F = numValueOf;
        if (this.G) {
            RecyclerView recyclerView2 = this.f3180m;
            if (recyclerView2 != null) {
                Intrinsics.checkNotNull(recyclerView2);
                recyclerView2.scrollToPosition(0);
            }
            this.G = false;
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.0kZ3, X.0kiK] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Boolean boolValueOf;
        Integer numValueOf;
        Integer numValueOf2;
        ViewStub viewStub;
        final View viewInflate;
        int i;
        RecyclerView recyclerView;
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.s = true;
        Bundle arguments = getArguments();
        String string3 = null;
        if (arguments != null && (string = arguments.getString("userid")) != null) {
            this.f3181t = string;
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                string2 = arguments2.getString("sec_user_id");
            } else {
                string2 = null;
            }
            this.u = string2;
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            boolValueOf = Boolean.valueOf(arguments3.getBoolean("is_me", false));
        } else {
            boolValueOf = null;
        }
        this.v = boolValueOf;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            numValueOf = Integer.valueOf(arguments4.getInt("bottom_bar_height", 0));
        } else {
            numValueOf = null;
        }
        Intrinsics.checkNotNull(numValueOf);
        this.x = numValueOf.intValue();
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            numValueOf2 = Integer.valueOf(arguments5.getInt("is_prop_creator", 0));
        } else {
            numValueOf2 = null;
        }
        Intrinsics.checkNotNull(numValueOf2);
        this.w = numValueOf2.intValue();
        try {
            Bundle arguments6 = getArguments();
            if (arguments6 != null) {
                string3 = arguments6.getString("event_map_json");
            }
            this.l = new JSONObject(string3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tab3.ef.eff6", "ind", "java/lang/Exception", ProfileManager.VERSION);
        }
        Boolean bool = this.v;
        Intrinsics.checkNotNull(bool);
        final boolean zBooleanValue = bool.booleanValue();
        final JSONObject jSONObject = this.l;
        final int i2 = this.w;
        final String str = this.d;
        ?? r6 = new BaseAdapter<NewFaceSticker>(str, i2, jSONObject, zBooleanValue) { // from class: X.0kZ3
            public final String A;
            public final boolean x;
            public final JSONObject y;
            public final int z;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
                InterfaceC1332560kfj interfaceC1332560kfj;
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.onViewAttachedToWindow(holder);
                Lazy lazy = EffectDesignerProfileReworkManager.LIZ;
                if ((holder instanceof InterfaceC1332560kfj) && (interfaceC1332560kfj = (InterfaceC1332560kfj) holder) != null) {
                    interfaceC1332560kfj.setAttached(true);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
                InterfaceC1332560kfj interfaceC1332560kfj;
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.onViewDetachedFromWindow(holder);
                Lazy lazy = EffectDesignerProfileReworkManager.LIZ;
                if ((holder instanceof InterfaceC1332560kfj) && (interfaceC1332560kfj = (InterfaceC1332560kfj) holder) != null) {
                    interfaceC1332560kfj.setAttached(false);
                    interfaceC1332560kfj.LJJLJ();
                }
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i3) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                int i4 = ViewOnClickListenerC1328430kZ4.f3192t;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1080, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new ViewOnClickListenerC1328430kZ4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.x, this.y, this.z, this.A);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00bc  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x00c3  */
            /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r11, int r12) {
                /*
                    Method dump skipped, instructions count: 366
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1328420kZ3.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
            }

            {
                this.x = zBooleanValue;
                this.y = jSONObject;
                this.z = i2;
                this.A = str;
            }
        };
        this.r = r6;
        r6.o = this;
        r6.LLLLLJIL(R.string.__res_0x7f11226e);
        RecyclerView recyclerView2 = this.f3180m;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.r);
        }
        Lazy lazy = EffectDesignerProfileReworkManager.LIZ;
        final GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 3);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0kVq
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i3) {
                Integer numValueOf3;
                C1328420kZ3 c1328420kZ3 = this.LIZ.r;
                if (c1328420kZ3 != null && (numValueOf3 = Integer.valueOf(c1328420kZ3.getItemViewType(i3))) != null && numValueOf3.intValue() == Integer.MIN_VALUE) {
                    return gridLayoutManager.getSpanCount();
                }
                return 1;
            }
        });
        this.n = gridLayoutManager;
        RecyclerView recyclerView3 = this.f3180m;
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(gridLayoutManager);
        }
        int i3 = this.x;
        if (i3 != 0 && (recyclerView = this.f3180m) != null) {
            recyclerView.setPadding(0, 0, 0, i3);
        }
        ASListenerS18S0100000_28 aSListenerS18S0100000_28 = new ASListenerS18S0100000_28(this, 0);
        this.o = aSListenerS18S0100000_28;
        RecyclerView recyclerView4 = this.f3180m;
        if (recyclerView4 != null) {
            recyclerView4.addOnScrollListener(aSListenerS18S0100000_28);
        }
        RecyclerView recyclerView5 = this.f3180m;
        if (recyclerView5 != null) {
            recyclerView5.addItemDecoration(new GridSpacingItemDecoration(3, UnitUtils.dp2px(8.0d), true));
        }
        BaseListPresenter<C410230Fw2> baseListPresenter = new BaseListPresenter<>();
        this.q = baseListPresenter;
        Intrinsics.checkNotNull(baseListPresenter);
        baseListPresenter.LJJ(this);
        BaseListPresenter<C410230Fw2> baseListPresenter2 = this.q;
        Intrinsics.checkNotNull(baseListPresenter2);
        baseListPresenter2.bindModel(new AbstractC1023460cdB<NewFaceSticker, NewStickerItemList>() { // from class: X.0Fw2
            @Override // X.C0G80
            public final boolean checkParams(Object... params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return true;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1023460cdB
            public final List<NewFaceSticker> getItems() {
                NewStickerItemList newStickerItemList = (NewStickerItemList) this.mData;
                if (newStickerItemList != null) {
                    return newStickerItemList.getStickers();
                }
                return null;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1023460cdB
            public final boolean isHasMore() {
                T t2 = this.mData;
                if (t2 == 0 || ((NewStickerItemList) t2).getHasMore() != 1) {
                    return false;
                }
                return true;
            }

            @Override // X.C0G80
            public final void handleData(Object obj) {
                List<NewFaceSticker> stickers;
                NewStickerItemList newStickerItemList = (NewStickerItemList) obj;
                super.handleData(newStickerItemList);
                if (newStickerItemList != null && (stickers = newStickerItemList.getStickers()) != null) {
                    Iterator<T> it = stickers.iterator();
                    while (it.hasNext()) {
                        ((NewFaceSticker) it.next()).setLogPb(newStickerItemList.getLogPb());
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1023460cdB
            public final void loadMoreList(Object... params) {
                String str2;
                long cursor;
                int iIntValue;
                Intrinsics.checkNotNullParameter(params, "params");
                EffectApi.API api = EffectApi.LIZ;
                Object obj = params[1];
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                String str3 = (String) obj;
                if (params.length >= 3) {
                    Object obj2 = params[2];
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                    str2 = (String) obj2;
                } else {
                    str2 = null;
                }
                T t2 = this.mData;
                if (t2 == 0) {
                    cursor = 0;
                } else {
                    cursor = ((NewStickerItemList) t2).getCursor();
                }
                if (params.length >= 4) {
                    Object obj3 = params[3];
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
                    iIntValue = ((Integer) obj3).intValue();
                } else {
                    iIntValue = 0;
                }
                api.getEffectList(str3, str2, cursor, 20, iIntValue).continueWith(new C888750Yn0(this.mHandler, 0));
            }

            @Override // X.AbstractC1023460cdB
            public final void refreshList(Object... params) {
                String str2;
                int iIntValue;
                Intrinsics.checkNotNullParameter(params, "params");
                EffectApi.API api = EffectApi.LIZ;
                Object obj = params[1];
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                String str3 = (String) obj;
                if (params.length >= 3) {
                    Object obj2 = params[2];
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                    str2 = (String) obj2;
                } else {
                    str2 = null;
                }
                if (params.length >= 4) {
                    Object obj3 = params[3];
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
                    iIntValue = ((Integer) obj3).intValue();
                } else {
                    iIntValue = 0;
                }
                api.getEffectList(str3, str2, 0L, 20, iIntValue).continueWith(new C888750Yn0(this.mHandler, 0));
            }
        });
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
        try {
            DmtTextView dmtTextViewHV = HV(R.string.__res_0x7f115413);
            Boolean bool2 = this.v;
            Intrinsics.checkNotNull(bool2);
            if (bool2.booleanValue()) {
                i = R.string.__res_0x7f112e4b;
            } else {
                i = R.string.__res_0x7f112e4a;
            }
            DmtTextView dmtTextViewHV2 = HV(i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewHV, new ACListenerS40S0100000_2(this, 1));
            builderCreateDefaultBuilder.setEmptyView(dmtTextViewHV2);
            builderCreateDefaultBuilder.setErrorView(dmtTextViewHV);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.tab3.ef.eff6", "instav", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        DmtStatusView dmtStatusView = this.p;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        if (Intrinsics.areEqual(this.v, Boolean.TRUE)) {
            Lazy lazy2 = EffectDesignerProfileReworkManager.LIZ;
            User userLIZJ = C10W6.LIZJ();
            Intrinsics.checkNotNullExpressionValue(userLIZJ, "getCurUser(...)");
            if (userLIZJ.getVerificationType() != 5 && !EffectDesignerProfileReworkManager.LIZ().getBoolean("effect_designer_tips_closed_by_user", false) && (viewStub = this.C) != null && (viewInflate = viewStub.inflate()) != null) {
                viewInflate.setVisibility(0);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3md_res_0x7f0ac050);
                Context context = viewInflate.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                int i4 = EffectDesignerProfileReworkManager.LIZ().getInt("effect_designer_tips_count", 0);
                Lazy lazy3 = EffectDesignerProfileReworkManager.LIZ;
                int iIntValue = ((Number) ((List) lazy3.getValue()).get(i4 % ((List) lazy3.getValue()).size())).intValue();
                EffectDesignerProfileReworkManager.LIZ().storeInt("effect_designer_tips_count", i4 + 1);
                String string4 = context.getString(iIntValue);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                textView.setText(string4);
                ((AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3md_res_0x7f0ac050)).setTextSize(0, UIUtils.dip2Px(LargeFontModeService.LIZ().getCurrentFontScale() * 14));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iv_close), new ACListenerS42S0100000_4(this, 0));
                TimonTransmit.android_view_View_post(viewInflate, new Runnable() { // from class: X.08Mo
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewGroup.LayoutParams layoutParams;
                        if (viewInflate.getVisibility() == 0) {
                            RecyclerView recyclerView6 = this.f3180m;
                            ViewGroup.MarginLayoutParams marginLayoutParams = null;
                            if (recyclerView6 != null) {
                                layoutParams = recyclerView6.getLayoutParams();
                            } else {
                                layoutParams = null;
                            }
                            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                marginLayoutParams.topMargin = viewInflate.getHeight() - UnitUtils.dp2px(8.0d);
                            }
                            RecyclerView recyclerView7 = this.f3180m;
                            if (recyclerView7 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView7, marginLayoutParams);
                            }
                        }
                    }
                });
                IV("show");
            }
        }
        if (this.c) {
            tryRefreshList();
        }
        this.D = true;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1066, viewGroup, false);
        this.f3180m = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wrk);
        this.p = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uje);
        RecyclerView recyclerView2 = this.f3180m;
        if (recyclerView2 instanceof FpsRecyclerView) {
            Intrinsics.checkNotNull(recyclerView2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.views.FpsRecyclerView");
            ((FpsRecyclerView) recyclerView2).setLabel("profile_list");
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zaq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewStub viewStub = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewStub == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPrivateAccountStub");
            viewStub = null;
        }
        View viewInflate = viewStub.inflate();
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.B = viewInflate;
        viewInflate.setVisibility(4);
        if (!TiktokSkinHelper.isNightMode() && (recyclerView = this.f3180m) != null) {
            recyclerView.setBackgroundResource(R.drawable.__res_0x7f081dac);
        }
        this.C = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zot);
        EventBusWrapper.register(this);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.AbstractC19287710Rc
    public final void vV(C10P5 data, boolean z, int i) {
        String uid;
        String uid2;
        String secUid;
        Intrinsics.checkNotNullParameter(data, "data");
        super.vV(data, z, i);
        this.d = data.LIZLLL;
        if (data.LIZ) {
            if (z) {
                int i2 = data.LJII;
                User user = data.LIZIZ;
                String str = "";
                if (user == null || (uid2 = user.getUid()) == null) {
                    uid2 = "";
                }
                User user2 = data.LIZIZ;
                if (user2 != null && (secUid = user2.getSecUid()) != null) {
                    str = secUid;
                }
                C1326410kVo.LIZ(this, i2, uid2, str, true, data.LJIIIIZZ, 1);
            }
            User user3 = data.LIZIZ;
            String secUid2 = null;
            if (user3 != null) {
                uid = user3.getUid();
            } else {
                uid = null;
            }
            User user4 = data.LIZIZ;
            if (user4 != null) {
                secUid2 = user4.getSecUid();
            }
            qF0(uid, secUid2);
            this.c = data.LJ;
            return;
        }
        if (!z) {
            return;
        }
        C1326410kVo.LIZ(this, data.LJII, "", "", false, data.LJIIIIZZ, data.LJIIJ);
    }
}
