package com.bytedance.android.live.revlink.impl.multianchor.dialog.pk;

import X.AbstractC20964916uC;
import X.AnonymousClass1735;
import X.AnonymousClass1743;
import X.AnonymousClass1763;
import X.AnonymousClass1768;
import X.AnonymousClass1779;
import X.AnonymousClass1786;
import X.AnonymousClass1792;
import X.C05F3;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486800ogV;
import X.C15979067i;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C1641000shD;
import X.C173R;
import X.C176Y;
import X.C177R;
import X.C183P;
import X.C183Q;
import X.C1990107k8;
import X.C20865916eE;
import X.C20867016eP;
import X.C20871516f8;
import X.C20881916go;
import X.C20900016jj;
import X.C20901916k2;
import X.C20903316kG;
import X.C20903616kJ;
import X.C20903816kL;
import X.C20921316nA;
import X.C20926216nx;
import X.C20936016pX;
import X.C20954716sY;
import X.C20955616sh;
import X.C20964516u8;
import X.C20965116uE;
import X.C20982016wx;
import X.C20983016x7;
import X.C210030170v;
import X.C210148175j;
import X.C210163175y;
import X.C210164175z;
import X.C210183176s;
import X.C21223317um;
import X.C849740XEz;
import X.C945080aal;
import X.InterfaceC1162704Zy;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import X.InterfaceC20867216eR;
import X.InterfaceC20872216fF;
import X.InterfaceC20906416kl;
import X.InterfaceC20941316qO;
import X.InterfaceC20964616u9;
import X.InterfaceC20984416xL;
import X.InterfaceC918970Zue;
import Y.ACListenerS265S0000000_43;
import Y.ACListenerS80S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AConsumerS194S0000000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS27S1000000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import Y.AObjectS521S0100000_43;
import Y.ARunnableS379S0100000_43;
import Y.ASListenerS31S0100000_43;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.control.dialog.RevLinkDialog;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.vm.MultiAnchorPkInviteViewModel;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.pk.MultiAnchorTeamPkUserInviteDialog;
import com.bytedance.android.live.revlink.impl.multianchor.ui.MultiAnchorTeamPkRandomView;
import com.bytedance.android.live.revlink.impl.pk.ui.PkItemExposeRecyclerView;
import com.bytedance.android.live.revlink.impl.pk.utils.SearchSourceFlag;
import com.bytedance.android.live.ui.PkInviteUserListRefreshLayout;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.link.model.IBattleRival;
import com.bytedance.android.livesdk.link.model.IRecommendSearchBar;
import com.bytedance.android.livesdk.link.model.IRivalExtraInfo;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MultiAnchorTeamPkUserInviteDialog extends LiveDialogFragment implements C177R {
    public static final AnonymousClass1735 Companion = new Object() { // from class: X.1735
    };
    public boolean hasBeenNotMatching;
    public Boolean isFirstRefresh;
    public boolean loggedShow;
    public C849740XEz mAdapter;
    public DataCenter mDataCenter;
    public final Handler mHandler;
    public boolean mInHourlyRank;
    public View mPreloadProgressIcon;
    public View mRefreshProgress;
    public final IRoom mRoom;
    public int mType;
    public final AbstractC20964916uC matchStatusWhenShow;
    public final C210164175z metricUtil;
    public final AnonymousClass1743 pageSource;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final Lazy multiViewModel$delegate = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 109));
    public final CompositeDisposable cd = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment
    public String getDegradeTag() {
        return "anchor_link_invite_panel";
    }

    @Override // X.C177R
    public void onExpose(String str, int i) {
    }

    public static final C210030170v onCreate$lambda$1() {
        return new C210030170v();
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public final MultiAnchorPkInviteViewModel getMultiViewModel() {
        return (MultiAnchorPkInviteViewModel) this.multiViewModel$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        QmiHandler.removeCallbacksAndMessages2(this.mHandler, null);
        this.metricUtil.LIZJ();
        this.metricUtil.LIZIZ();
    }

    public MultiAnchorTeamPkUserInviteDialog() {
        IRoom room;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            room = interfaceC1642330sjM.k6();
        } else {
            room = null;
        }
        this.mRoom = room;
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "MultiAnchorTeamPkUserInviteDialog_<init>_mHandler");
        this.mHandler = transmitHandler;
        AbstractC20964916uC abstractC20964916uCLIZ = C20865916eE.LIZ();
        this.matchStatusWhenShow = abstractC20964916uCLIZ;
        this.hasBeenNotMatching = abstractC20964916uCLIZ instanceof C20871516f8;
        this.metricUtil = new C210164175z(C20901916k2.LJIIJ(), "team");
        this.pageSource = new AnonymousClass1743() { // from class: X.174a
        };
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        boolean z;
        InterfaceC20964616u9 interfaceC20964616u9LJJIJIL;
        super.onDestroyView();
        this.cd.dispose();
        AbstractC20964916uC abstractC20964916uC = this.matchStatusWhenShow;
        AbstractC20964916uC abstractC20964916uCLIZ = C20865916eE.LIZ();
        boolean z2 = false;
        if (this.hasBeenNotMatching && abstractC20964916uCLIZ.LIZ) {
            z = true;
        } else {
            z = false;
        }
        if (abstractC20964916uC.LIZ && !abstractC20964916uC.LIZJ && abstractC20964916uCLIZ.LIZJ) {
            z2 = true;
        }
        if ((z || z2) && (interfaceC20964616u9LJJIJIL = C20901916k2.LJJIJIL()) != null) {
            interfaceC20964616u9LJJIJIL.A8(null);
        }
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager != null) {
            iPerformanceManager.onModuleStop("revlink_invite_panel");
        }
        _$_clearFindViewByIdCache();
    }

    private final void logSearchClick() {
        Long lValueOf;
        Long lValueOf2;
        InterfaceC20941316qO linkUserCenter;
        String str;
        HashMap map = new HashMap();
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        Integer numValueOf = null;
        if (c20903816kLLJIIIZ != null) {
            lValueOf = Long.valueOf(c20903816kLLJIIIZ.LIZJ());
        } else {
            lValueOf = null;
        }
        map.put("channel_id", String.valueOf(lValueOf));
        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL != null) {
            lValueOf2 = Long.valueOf(c20903316kGLJJJJIZL.LJIIJJI());
        } else {
            lValueOf2 = null;
        }
        map.put("pk_id", String.valueOf(lValueOf2));
        if (getMultiViewModel().getCurrentScene() == 1) {
            numValueOf = 2;
        } else {
            InterfaceC20872216fF interfaceC20872216fFLJJII = C20901916k2.LJJII();
            if (interfaceC20872216fFLJJII != null && (linkUserCenter = interfaceC20872216fFLJJII.getLinkUserCenter()) != null) {
                numValueOf = Integer.valueOf(linkUserCenter.LLILZ());
            }
        }
        map.put("anchor_connect_status", String.valueOf(numValueOf));
        C20926216nx c20926216nxLJIIJJI = C20901916k2.LJIIJJI();
        if (c20926216nxLJIIJJI == null || (str = c20926216nxLJIIJJI.LIZIZ) == null) {
            str = "";
        }
        map.put("source", str);
        map.put("enter_button", "team");
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_tab_search_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    private final void initViews() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        PkItemExposeRecyclerView pkItemExposeRecyclerView = (PkItemExposeRecyclerView) _$_findCachedViewById(R.id.recycler_view);
        if (pkItemExposeRecyclerView != null) {
            pkItemExposeRecyclerView.setInviteIconPanelType("team");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.js), new ACListenerS80S0100000_43(this, 63));
        ((PkInviteUserListRefreshLayout) _$_findCachedViewById(R.id._33k_res_0x7f0ac305)).setRecyclerView((RecyclerView) _$_findCachedViewById(R.id.recycler_view));
        ((PkInviteUserListRefreshLayout) _$_findCachedViewById(R.id._33k_res_0x7f0ac305)).setFirstView(_$_findCachedViewById(R.id.a06));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        if (C1641000shD.LIZ()) {
            View view = getView();
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._33i_res_0x7f0ac303);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
            this.mRefreshProgress = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View view2 = getView();
            if (view2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.uf3);
            }
            this.mPreloadProgressIcon = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        } else {
            View view3 = getView();
            if (view3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._33j_res_0x7f0ac304);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.mRefreshProgress = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View view4 = getView();
            if (view4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.uf4);
            }
            this.mPreloadProgressIcon = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        }
        View view5 = this.mRefreshProgress;
        if (view5 != null) {
            view5.setVisibility(4);
        }
        View view6 = this.mPreloadProgressIcon;
        if (view6 != null) {
            view6.setVisibility(0);
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.js);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(8);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.amt);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setVisibility(8);
        }
        View view7 = getView();
        if (view7 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id._31v_res_0x7f0ac2c0)) != null) {
            if (this.mType == 3) {
                i = R.string.__res_0x7f11a2a5;
            } else {
                i = R.string.__res_0x7f11a2a4;
            }
            textView.setText(getText(i));
        }
        this.isFirstRefresh = Boolean.TRUE;
        PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout = (PkInviteUserListRefreshLayout) _$_findCachedViewById(R.id._33k_res_0x7f0ac305);
        if (pkInviteUserListRefreshLayout != null) {
            pkInviteUserListRefreshLayout.setOnRefreshListener(new PkInviteUserListRefreshLayout.OnRefreshListener() { // from class: X.175x
                @Override // com.bytedance.android.live.ui.PkInviteUserListRefreshLayout.OnRefreshListener
                public final void onLoose() {
                    View view8 = this.a.mRefreshProgress;
                    if (view8 != null) {
                        view8.setVisibility(8);
                    }
                }

                @Override // com.bytedance.android.live.ui.PkInviteUserListRefreshLayout.OnRefreshListener
                public final void onFinish() {
                    MultiAnchorTeamPkUserInviteDialog multiAnchorTeamPkUserInviteDialog = this.a;
                    multiAnchorTeamPkUserInviteDialog.isFirstRefresh = Boolean.TRUE;
                    PkItemExposeRecyclerView pkItemExposeRecyclerView2 = (PkItemExposeRecyclerView) multiAnchorTeamPkUserInviteDialog._$_findCachedViewById(R.id.recycler_view);
                    if (pkItemExposeRecyclerView2 != null) {
                        pkItemExposeRecyclerView2.LJJ();
                    }
                }

                @Override // com.bytedance.android.live.ui.PkInviteUserListRefreshLayout.OnRefreshListener
                public final void onRefresh() {
                    C173E c173e = this.a.getMultiViewModel().a.LIZ.k;
                    c173e.getClass();
                    C21223317um.LJ("ttlive_anchor_link_panel", "refreshRecs fetchRecommendList", null);
                    c173e.LIZ(true);
                    C20955616sh c20955616shLJJJLIIL = C20901916k2.LJJJLIIL();
                    if (c20955616shLJJJLIIL != null) {
                        c20955616shLJJJLIIL.LIZLLL++;
                    }
                }

                @Override // com.bytedance.android.live.ui.PkInviteUserListRefreshLayout.OnRefreshListener
                public final void onNormal() {
                    View view8;
                    if (Intrinsics.areEqual(this.a.isFirstRefresh, Boolean.TRUE)) {
                        View view9 = this.a.mRefreshProgress;
                        if (view9 != null) {
                            view9.setVisibility(0);
                        }
                        this.a.isFirstRefresh = Boolean.FALSE;
                        return;
                    }
                    PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout2 = (PkInviteUserListRefreshLayout) this.a._$_findCachedViewById(R.id._33k_res_0x7f0ac305);
                    if (pkInviteUserListRefreshLayout2 != null && pkInviteUserListRefreshLayout2.mCurrentTargetOffsetTop == 0) {
                        View view10 = this.a.mRefreshProgress;
                        if (view10 == null) {
                            return;
                        }
                        view10.setVisibility(8);
                        return;
                    }
                    PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout3 = (PkInviteUserListRefreshLayout) this.a._$_findCachedViewById(R.id._33k_res_0x7f0ac305);
                    if ((pkInviteUserListRefreshLayout3 != null && pkInviteUserListRefreshLayout3.mCurrentTargetOffsetTop == 0) || (view8 = this.a.mRefreshProgress) == null) {
                        return;
                    }
                    view8.setVisibility(0);
                }
            });
        }
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.recycler_view);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        C849740XEz c849740XEz = new C849740XEz();
        this.mAdapter = c849740XEz;
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            c849740XEz.LLLLJI(C210148175j.class, new C176Y(new AnonymousClass1792(), this, dataCenter));
            C849740XEz c849740XEz2 = this.mAdapter;
            if (c849740XEz2 != null) {
                c849740XEz2.LLLLJI(AnonymousClass1779.class, new C210183176s(true));
            }
        }
        PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout2 = (PkInviteUserListRefreshLayout) _$_findCachedViewById(R.id._33k_res_0x7f0ac305);
        if (pkInviteUserListRefreshLayout2 != null) {
            pkInviteUserListRefreshLayout2.setmIsDisable(false);
        }
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R.id.recycler_view);
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.mAdapter);
        }
        RecyclerView recyclerView3 = (RecyclerView) _$_findCachedViewById(R.id.recycler_view);
        if (recyclerView3 != null) {
            recyclerView3.addOnScrollListener(new ASListenerS31S0100000_43(this, 3));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.anp), new ACListenerS80S0100000_43(this, 65));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ssz), new ACListenerS265S0000000_43(0));
        getMultiViewModel().i = true;
        getMultiViewModel().p.observe(this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 58));
        getMultiViewModel().e.observe(this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 59));
        getMultiViewModel().c.observe(this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 60));
        getMultiViewModel().d.observe(this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 61));
        getMultiViewModel().h.observe(this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 62));
        Disposable disposableSubscribe = getMultiViewModel().b.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(97), 376));
        if (disposableSubscribe != null) {
            this.cd.add(disposableSubscribe);
        }
        getMultiViewModel().al1(4);
    }

    private final void tryLogShow() {
        Long lValueOf;
        Long lValueOf2;
        InterfaceC20941316qO linkUserCenter;
        String strLIZJ;
        String strLIZIZ;
        String str;
        String strLJFF;
        String strLIZLLL;
        int i;
        int i2;
        if (this.loggedShow) {
            return;
        }
        this.loggedShow = true;
        HashMap map = new HashMap();
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        Integer numValueOf = null;
        if (c20903816kLLJIIIZ != null) {
            lValueOf = Long.valueOf(c20903816kLLJIIIZ.LIZJ());
        } else {
            lValueOf = null;
        }
        map.put("channel_id", String.valueOf(lValueOf));
        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
        if (c20903316kGLJJJJIZL != null) {
            lValueOf2 = Long.valueOf(c20903316kGLJJJJIZL.LJIIJJI());
        } else {
            lValueOf2 = null;
        }
        map.put("pk_id", String.valueOf(lValueOf2));
        if (getMultiViewModel().getCurrentScene() == 1) {
            numValueOf = 2;
        } else {
            InterfaceC20872216fF interfaceC20872216fFLJJII = C20901916k2.LJJII();
            if (interfaceC20872216fFLJJII != null && (linkUserCenter = interfaceC20872216fFLJJII.getLinkUserCenter()) != null) {
                numValueOf = Integer.valueOf(linkUserCenter.LLILZ());
            }
        }
        map.put("anchor_connect_status", String.valueOf(numValueOf));
        C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
        String strLJIIZILJ = "";
        if (c20900016jjLJJJJZI == null) {
            strLIZJ = "";
        } else {
            strLIZJ = c20900016jjLJJJJZI.LIZJ();
        }
        map.put("connection_type", strLIZJ);
        C20900016jj c20900016jjLJJJJZI2 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI2 == null) {
            strLIZIZ = "";
        } else {
            strLIZIZ = c20900016jjLJJJJZI2.LIZIZ();
        }
        map.put("connection_sub_type", strLIZIZ);
        C20926216nx c20926216nxLJIIJJI = C20901916k2.LJIIJJI();
        if (c20926216nxLJIIJJI == null || (str = c20926216nxLJIIJJI.LIZIZ) == null) {
            str = "";
        }
        map.put("source", str);
        C20900016jj c20900016jjLJJJJZI3 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI3 == null) {
            strLJFF = "";
        } else {
            strLJFF = c20900016jjLJJJJZI3.LJFF();
        }
        map.put("invite_mode", strLJFF);
        C20900016jj c20900016jjLJJJJZI4 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI4 == null) {
            strLIZLLL = "";
        } else {
            strLIZLLL = c20900016jjLJJJJZI4.LIZLLL();
        }
        map.put("battle_mode", strLIZLLL);
        map.put("enter_button", "team");
        C210163175y c210163175y = getMultiViewModel().f;
        if (c210163175y != null) {
            i = c210163175y.LIZ;
        } else {
            i = 0;
        }
        map.put("friends_cnt", String.valueOf(i));
        C210163175y c210163175y2 = getMultiViewModel().f;
        if (c210163175y2 != null) {
            i2 = c210163175y2.LIZIZ;
        } else {
            i2 = 0;
        }
        map.put("total_friends_num", String.valueOf(i2));
        C20900016jj c20900016jjLJJJJZI5 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI5 != null) {
            strLJIIZILJ = c20900016jjLJJJJZI5.LJIIZILJ();
        }
        map.put("room_status", strLJIIZILJ);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_invite_banner_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            C20955616sh c20955616shLJJJLIIL = C20901916k2.LJJJLIIL();
            if (c20955616shLJJJLIIL != null) {
                c20955616shLJJJLIIL.LIZIZ = System.currentTimeMillis();
                c20955616shLJJJLIIL.LIZLLL = 0;
            }
            C20867016eP.LIZJ();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static final void initViews$lambda$21$lambda$18(MultiAnchorTeamPkUserInviteDialog multiAnchorTeamPkUserInviteDialog) {
        ((PkInviteUserListRefreshLayout) multiAnchorTeamPkUserInviteDialog._$_findCachedViewById(R.id._33k_res_0x7f0ac305)).stopRefresh();
    }

    public static final void loadBackground$lambda$30(Throwable obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(obj);
    }

    public static final MultiAnchorPkInviteViewModel multiViewModel_delegate$lambda$0(MultiAnchorTeamPkUserInviteDialog multiAnchorTeamPkUserInviteDialog) {
        return (MultiAnchorPkInviteViewModel) ViewModelProviders.of(multiAnchorTeamPkUserInviteDialog).get(MultiAnchorPkInviteViewModel.class);
    }

    public static final void initViews$lambda$16(View view) {
        InterfaceC20906416kl interfaceC20906416klLJJIFFI;
        InterfaceC20941316qO interfaceC20941316qOLIZ = C20982016wx.LIZ();
        List<IBaseUser> listLLILII = null;
        if (interfaceC20941316qOLIZ != null) {
            listLLILII = interfaceC20941316qOLIZ.LLILII();
        }
        if ((listLLILII == null || listLLILII.isEmpty()) && (interfaceC20906416klLJJIFFI = C20901916k2.LJJIFFI()) != null) {
            interfaceC20906416klLJJIFFI.mf(0, -1);
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (_$_findCachedViewById(R.id.recycler_view) != null) {
            ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).setNestedScrollingEnabled(z);
            ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).requestLayout();
        }
    }

    public static final Unit onCreate$lambda$4(String source) {
        C20881916go c20881916goLJJIJIIJI;
        InterfaceC1162704Zy<InterfaceC20984416xL> interfaceC1162704ZyFl1;
        InterfaceC20984416xL value;
        InterfaceC20964616u9 interfaceC20964616u9LJJIJIL;
        Intrinsics.checkNotNullParameter(source, "source");
        if (source.length() > 0 && (c20881916goLJJIJIIJI = C20901916k2.LJJIJIIJI()) != null && (interfaceC1162704ZyFl1 = c20881916goLJJIJIIJI.fl1()) != null && (value = interfaceC1162704ZyFl1.getValue()) != null && (interfaceC20964616u9LJJIJIL = C20901916k2.LJJIJIL()) != null) {
            interfaceC20964616u9LJJIJIL.sg(value, 6, false, 0, "", new AObjectS27S1000000_43(source, 7));
        }
        return Unit.INSTANCE;
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setLayout(-1, -1);
            window.setGravity(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setSoftInputMode(48);
        }
    }

    public static final Unit initViews$lambda$26(Boolean bool) {
        long jLIZ;
        C20881916go c20881916goLJJIJIIJI = C20901916k2.LJJIJIIJI();
        if (c20881916goLJJIJIIJI != null) {
            long jLongValue = c20881916goLJJIJIIJI.bl1().getValue().longValue();
            InterfaceC20984416xL value = c20881916goLJJIJIIJI.fl1().getValue();
            if (value != null) {
                jLIZ = C20983016x7.LIZ(value);
            } else {
                jLIZ = 10;
            }
            if (bool.booleanValue() && ((1 > jLongValue || jLongValue >= jLIZ) && (C20865916eE.LIZ() instanceof C20965116uE) && C20901916k2.LJJIJIIJIL() != null)) {
                C20964516u8.LJIIJ();
            }
        }
        return Unit.INSTANCE;
    }

    private final void onSearch(IRecommendSearchBar iRecommendSearchBar) {
        String str;
        String content;
        if (C20903616kJ.LIZ()) {
            str = "pk_participate";
        } else if (C20982016wx.LIZIZ()) {
            str = "link_participate";
        } else {
            str = "";
        }
        RevLinkDialog revLinkDialogLIZ = RevLinkDialog.builder(this.mDataCenter, this).LIZ();
        DataCenter dataCenter = this.mDataCenter;
        if (iRecommendSearchBar != null) {
            content = iRecommendSearchBar.getContent();
        } else {
            content = null;
        }
        revLinkDialogLIZ.setInitFragment(AnonymousClass1763.LIZ(revLinkDialogLIZ, dataCenter, content, this.mInHourlyRank, true, new AnonymousClass1786(SearchSourceFlag.INVITE_LINKING, str)));
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        revLinkDialogLIZ.show(supportFragmentManager, "LinkDialog");
        logSearchClick();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120b77);
        Pair pairLIZ = C183P.LIZ(new AObjectS46S0000000_43(174));
        C210030170v c210030170v = (C210030170v) pairLIZ.getFirst();
        Disposable disposable = (Disposable) pairLIZ.getSecond();
        c210030170v.Zk1().setValue(Boolean.valueOf(AnonymousClass1768.LIZJ()));
        C183Q.LIZ("random_check_data_context", c210030170v);
        this.cd.add(disposable);
        this.cd.add(c210030170v.al1().onEvent().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(98), 378)));
        C20881916go c20881916goLJJIJIIJI = C20901916k2.LJJIJIIJI();
        if (c20881916goLJJIJIIJI != null) {
            Disposable disposableSubscribe = c20881916goLJJIJIIJI.cl1().onValueChanged().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 187), 379));
            if (disposableSubscribe != null) {
                this.cd.add(disposableSubscribe);
            }
            Disposable disposableSubscribe2 = c20881916goLJJIJIIJI.dl1().onEvent().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 188), 368));
            if (disposableSubscribe2 != null) {
                this.cd.add(disposableSubscribe2);
            }
        }
        this.metricUtil.LJ();
    }

    public static final Unit onCreate$lambda$12$lambda$9(MultiAnchorTeamPkUserInviteDialog multiAnchorTeamPkUserInviteDialog, C1990107k8 c1990107k8) {
        multiAnchorTeamPkUserInviteDialog.dismiss();
        return Unit.INSTANCE;
    }

    public static final void initViews$lambda$13(MultiAnchorTeamPkUserInviteDialog multiAnchorTeamPkUserInviteDialog, View view) {
        multiAnchorTeamPkUserInviteDialog.onSearch(multiAnchorTeamPkUserInviteDialog.getMultiViewModel().d.getValue());
    }

    public static final void initViews$lambda$17(MultiAnchorTeamPkUserInviteDialog multiAnchorTeamPkUserInviteDialog, Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            multiAnchorTeamPkUserInviteDialog.dismiss();
        }
    }

    public static final void loadBackground$lambda$29(View view, Bitmap bitmap) {
        view.setBackground(new BitmapDrawable(bitmap));
    }

    public static final Unit onCreate$lambda$4$lambda$3$lambda$2(String str, C20954716sY c20954716sY) {
        C20921316nA c20921316nALJIL = C20901916k2.LJIL();
        if (c20921316nALJIL != null) {
            c20921316nALJIL.LJIJJLI(6, str, c20954716sY, null);
        }
        return Unit.INSTANCE;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViews();
    }

    public static final Unit onCreate$lambda$12$lambda$6(MultiAnchorTeamPkUserInviteDialog multiAnchorTeamPkUserInviteDialog, AbstractC20964916uC abstractC20964916uC) {
        abstractC20964916uC.getClass();
        if (abstractC20964916uC instanceof C20871516f8) {
            multiAnchorTeamPkUserInviteDialog.hasBeenNotMatching = true;
        }
        if (abstractC20964916uC.LIZ) {
            multiAnchorTeamPkUserInviteDialog.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static final void initViews$lambda$15(MultiAnchorTeamPkUserInviteDialog multiAnchorTeamPkUserInviteDialog, View view) {
        InterfaceC20906416kl interfaceC20906416klLJJIFFI;
        multiAnchorTeamPkUserInviteDialog.dismiss();
        InterfaceC20941316qO interfaceC20941316qOLIZ = C20982016wx.LIZ();
        List<IBaseUser> listLLILII = null;
        if (interfaceC20941316qOLIZ != null) {
            listLLILII = interfaceC20941316qOLIZ.LLILII();
        }
        if ((listLLILII == null || listLLILII.isEmpty()) && (interfaceC20906416klLJJIFFI = C20901916k2.LJJIFFI()) != null) {
            interfaceC20906416klLJJIFFI.mf(0, -1);
        }
    }

    private final void loadBackground(View view, IImageModel iImageModel) {
        Observable<Bitmap> observableLJIIJ = LiveImageUtils.LJIIJ(iImageModel);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        ((InterfaceC918970Zue) observableLJIIJ.compose(new C945080aal()).as(C1634230sWI.LIZLLL(this))).LIZJ(new AConsumerS130S0100000_43(view, 377), new AConsumerS194S0000000_43(2));
    }

    public static final void initViews$lambda$23(MultiAnchorTeamPkUserInviteDialog multiAnchorTeamPkUserInviteDialog, IRecommendSearchBar iRecommendSearchBar) {
        boolean z;
        if (!multiAnchorTeamPkUserInviteDialog.isViewValid() || iRecommendSearchBar == null) {
            return;
        }
        String content = iRecommendSearchBar.getContent();
        IImageModel backgroundImage = iRecommendSearchBar.getBackgroundImage();
        if (content != null && content.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            ((TextView) multiAnchorTeamPkUserInviteDialog._$_findCachedViewById(R.id.x9v)).setText(content);
        }
        if (backgroundImage != null && backgroundImage.isValid()) {
            multiAnchorTeamPkUserInviteDialog.mInHourlyRank = true;
            multiAnchorTeamPkUserInviteDialog.loadBackground(multiAnchorTeamPkUserInviteDialog._$_findCachedViewById(R.id.js), backgroundImage);
            ((TextView) multiAnchorTeamPkUserInviteDialog._$_findCachedViewById(R.id.x9v)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#809C4800"));
            ((ImageView) multiAnchorTeamPkUserInviteDialog._$_findCachedViewById(R.id.ka__res_0x7f0a4648)).setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086adf));
        }
    }

    public static final void initViews$lambda$21(MultiAnchorTeamPkUserInviteDialog multiAnchorTeamPkUserInviteDialog, List list) {
        Integer numValueOf;
        View view_$_findCachedViewById;
        if (!multiAnchorTeamPkUserInviteDialog.isViewValid()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("teamPkInvitePanel listDataModel updated ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C21223317um.LJ("ttlive_anchor_link_panel", StringBuilderCache.release(sb), null);
        if (((PkInviteUserListRefreshLayout) multiAnchorTeamPkUserInviteDialog._$_findCachedViewById(R.id._33k_res_0x7f0ac305)).isRefreshing()) {
            multiAnchorTeamPkUserInviteDialog.mHandler.postDelayed(new ARunnableS379S0100000_43(multiAnchorTeamPkUserInviteDialog, 15), 300L);
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            arrayList.addAll(list);
        }
        if (arrayList.isEmpty()) {
            multiAnchorTeamPkUserInviteDialog._$_findCachedViewById(R.id.recycler_view).setVisibility(8);
            multiAnchorTeamPkUserInviteDialog._$_findCachedViewById(R.id._18p_res_0x7f0ab734).setVisibility(0);
        } else {
            multiAnchorTeamPkUserInviteDialog._$_findCachedViewById(R.id.recycler_view).setVisibility(0);
            multiAnchorTeamPkUserInviteDialog._$_findCachedViewById(R.id._18p_res_0x7f0ab734).setVisibility(8);
        }
        C849740XEz c849740XEz = multiAnchorTeamPkUserInviteDialog.mAdapter;
        if (c849740XEz != null) {
            c849740XEz.setItems(arrayList);
        }
        C849740XEz c849740XEz2 = multiAnchorTeamPkUserInviteDialog.mAdapter;
        if (c849740XEz2 != null) {
            c849740XEz2.notifyDataSetChanged();
        }
        View view = multiAnchorTeamPkUserInviteDialog.mRefreshProgress;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = multiAnchorTeamPkUserInviteDialog.mPreloadProgressIcon;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view_$_findCachedViewById2 = multiAnchorTeamPkUserInviteDialog._$_findCachedViewById(R.id.js);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setVisibility(0);
        }
        if (multiAnchorTeamPkUserInviteDialog.getMultiViewModel().h.getValue() != null && (view_$_findCachedViewById = multiAnchorTeamPkUserInviteDialog._$_findCachedViewById(R.id.amt)) != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
        multiAnchorTeamPkUserInviteDialog.tryLogShow();
        C210163175y c210163175y = multiAnchorTeamPkUserInviteDialog.getMultiViewModel().f;
        if (c210163175y != null) {
            multiAnchorTeamPkUserInviteDialog.metricUtil.LJFF(c210163175y);
        }
    }

    public static final void initViews$lambda$24(MultiAnchorTeamPkUserInviteDialog multiAnchorTeamPkUserInviteDialog, C173R c173r) {
        if (multiAnchorTeamPkUserInviteDialog.isViewValid() && c173r != null) {
            MultiAnchorTeamPkRandomView multiAnchorTeamPkRandomView = (MultiAnchorTeamPkRandomView) multiAnchorTeamPkUserInviteDialog._$_findCachedViewById(R.id.amt);
            multiAnchorTeamPkRandomView.getClass();
            ((TextView) multiAnchorTeamPkRandomView.D1(R.id._222_res_0x7f0abc9e)).getPaint().setFakeBoldText(true);
            InterfaceC20984416xL interfaceC20984416xL = c173r.LIZ;
            String mainTitle = interfaceC20984416xL.getMainTitle();
            if (mainTitle != null) {
                ((TextView) multiAnchorTeamPkRandomView.D1(R.id._222_res_0x7f0abc9e)).setText(mainTitle);
            }
            String subTitle = interfaceC20984416xL.getSubTitle();
            if (subTitle != null) {
                ((TextView) multiAnchorTeamPkRandomView.D1(R.id.yb6)).setText(subTitle);
            }
            Long lValueOf = Long.valueOf(interfaceC20984416xL.getWaitSec());
            if (lValueOf.longValue() <= 0) {
                lValueOf = null;
            }
            if (lValueOf != null) {
                long jLongValue = lValueOf.longValue();
                if (jLongValue >= 60) {
                    int i = (int) jLongValue;
                    int i2 = i / 60;
                    if (i % 60 != 0) {
                        i2++;
                    }
                    ((TextView) multiAnchorTeamPkRandomView.D1(R.id._3ko_res_0x7f0ac00b)).setText(String.valueOf(i2));
                    ((TextView) multiAnchorTeamPkRandomView.D1(R.id._3kn_res_0x7f0ac00a)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a36e));
                } else {
                    ((TextView) multiAnchorTeamPkRandomView.D1(R.id._3ko_res_0x7f0ac00b)).setText(String.valueOf(jLongValue));
                    ((TextView) multiAnchorTeamPkRandomView.D1(R.id._3kn_res_0x7f0ac00a)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a370));
                }
            }
            ((TextView) multiAnchorTeamPkRandomView.D1(R.id._3ko_res_0x7f0ac00b)).setTypeface(Typeface.createFromAsset(multiAnchorTeamPkRandomView.getContext().getAssets(), "fonts/clarity_mono_bold.otf"));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(multiAnchorTeamPkRandomView.D1(R.id._2_6_res_0x7f0abe0e), C05F3.LIZ(500L, new AObjectS204S0200000_43(multiAnchorTeamPkRandomView, c173r, 58)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0060  */
    @Override // X.C177R
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCancel(com.bytedance.android.livesdkapi.depend.model.live.IRoom r19, com.bytedance.android.livesdk.link.model.IBattleRival r20) {
        /*
            r18 = this;
            X.16n5 r1 = X.C20901916k2.LJJJJJL()
            if (r1 == 0) goto L10
            com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.vm.MultiAnchorPkInviteViewModel r0 = r18.getMultiViewModel()
            r0.getClass()
            r1.LJFF()
        L10:
            r6 = 0
            r0 = r19
            if (r0 == 0) goto L50
            com.bytedance.android.live.base.model.user.IBaseUser r1 = r0.getOwner()
            if (r1 == 0) goto L50
            java.lang.String r14 = r1.getSecUid()
        L1f:
            java.lang.String r4 = ""
            r1 = r20
            if (r1 == 0) goto L60
            java.util.List r2 = r1.getParticipantRooms()
            if (r2 == 0) goto L60
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r3 = r2.iterator()
        L34:
            boolean r2 = r3.hasNext()
            if (r2 == 0) goto L52
            java.lang.Object r2 = r3.next()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r2 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r2
            com.bytedance.android.live.base.model.user.IBaseUser r2 = r2.getOwner()
            if (r2 == 0) goto L34
            java.lang.String r2 = X.C1639270seQ.LIZ(r2)
            if (r2 == 0) goto L34
            r5.add(r2)
            goto L34
        L50:
            r14 = r6
            goto L1f
        L52:
            r9 = 0
            r12 = 63
            r7 = r6
            r8 = r6
            r10 = r6
            r11 = r6
            r13 = r6
            java.lang.String r16 = kotlin.collections.CollectionsKt.joinToString$default(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            if (r16 != 0) goto L62
        L60:
            r16 = r4
        L62:
            if (r0 == 0) goto Lb4
            com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.vm.MultiAnchorPkInviteViewModel r2 = r18.getMultiViewModel()
            int r3 = r2.getCurrentScene()
            r2 = 1
            if (r3 != r2) goto Lba
            X.172i r2 = X.C20901916k2.LJJIZ()
            if (r2 == 0) goto La0
            X.16th r3 = r2.B9()
            if (r3 == 0) goto La0
            X.16tj r7 = new X.16tj
            r12 = 1
            X.16kL r2 = X.C20901916k2.LJIIIZ()
            if (r2 == 0) goto Lb7
            long r8 = r2.LIZJ()
        L88:
            long r10 = r0.getId()
            com.bytedance.android.live.base.model.user.IBaseUser r2 = r0.getOwner()
            if (r2 == 0) goto Lb5
            java.lang.String r13 = X.C1639270seQ.LIZ(r2)
        L96:
            r17 = 0
            java.lang.String r15 = "click_item_cancel"
            r7.<init>(r8, r10, r12, r13, r14, r15, r16, r17)
            r3.LJFF(r7, r6)
        La0:
            X.16nA r3 = X.C20901916k2.LJIL()
            if (r3 == 0) goto Lb4
            X.16nx r2 = X.C20901916k2.LJIIJJI()
            if (r2 == 0) goto Lb0
            java.lang.String r2 = r2.LIZIZ
            if (r2 != 0) goto Lb1
        Lb0:
            r2 = r4
        Lb1:
            X.C20921316nA.LJIJJ(r3, r0, r1, r2)
        Lb4:
            return
        Lb5:
            r13 = r6
            goto L96
        Lb7:
            r8 = 0
            goto L88
        Lba:
            com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.vm.MultiAnchorPkInviteViewModel r2 = r18.getMultiViewModel()
            int r3 = r2.getCurrentScene()
            r2 = 7
            if (r3 != r2) goto La0
            X.16ks r2 = X.C20901916k2.LJIJI()
            if (r2 == 0) goto La0
            X.16th r3 = r2.B9()
            if (r3 == 0) goto La0
            X.16tj r7 = new X.16tj
            r12 = 7
            X.16kL r2 = X.C20901916k2.LJIIIZ()
            if (r2 == 0) goto Lf5
            long r8 = r2.LIZJ()
        Lde:
            long r10 = r0.getId()
            com.bytedance.android.live.base.model.user.IBaseUser r2 = r0.getOwner()
            java.lang.String r13 = X.C1639270seQ.LIZ(r2)
            r17 = 0
            java.lang.String r15 = "click_item_cancel"
            r7.<init>(r8, r10, r12, r13, r14, r15, r16, r17)
            r3.LJFF(r7, r6)
            goto La0
        Lf5:
            r8 = 0
            goto Lde
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.multianchor.dialog.pk.MultiAnchorTeamPkUserInviteDialog.onCancel(com.bytedance.android.livesdkapi.depend.model.live.IRoom, com.bytedance.android.livesdk.link.model.IBattleRival):void");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3bad, viewGroup, false);
    }

    @Override // X.C177R
    public /* bridge */ /* synthetic */ void onInvite(IRoom iRoom, int i, IRivalExtraInfo iRivalExtraInfo, int i2, IBattleRival iBattleRival, int i3, Boolean bool, int i4, String str) {
        onInvite(iRoom, i, iRivalExtraInfo, i2, iBattleRival, i3, bool.booleanValue(), i4, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02f8 A[PHI: r5
      0x02f8: PHI (r5v1 java.util.ArrayList) = (r5v0 java.util.ArrayList), (r5v3 java.util.ArrayList) binds: [B:36:0x0094, B:38:0x009a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0218  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onInvite(com.bytedance.android.livesdkapi.depend.model.live.IRoom r51, int r52, com.bytedance.android.livesdk.link.model.IRivalExtraInfo r53, int r54, com.bytedance.android.livesdk.link.model.IBattleRival r55, int r56, boolean r57, int r58, java.lang.String r59) {
        /*
            Method dump skipped, instructions count: 763
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.multianchor.dialog.pk.MultiAnchorTeamPkUserInviteDialog.onInvite(com.bytedance.android.livesdkapi.depend.model.live.IRoom, int, com.bytedance.android.livesdk.link.model.IRivalExtraInfo, int, com.bytedance.android.livesdk.link.model.IBattleRival, int, boolean, int, java.lang.String):void");
    }
}
