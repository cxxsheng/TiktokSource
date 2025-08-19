package com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt;

import X.AbstractC20964916uC;
import X.AnonymousClass1701;
import X.AnonymousClass1734;
import X.AnonymousClass1743;
import X.AnonymousClass1763;
import X.AnonymousClass1768;
import X.AnonymousClass1779;
import X.AnonymousClass1786;
import X.AnonymousClass1792;
import X.AnonymousClass1793;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486800ogV;
import X.C15979067i;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C1641000shD;
import X.C173R;
import X.C1752906my;
import X.C176F;
import X.C176Y;
import X.C177R;
import X.C183P;
import X.C183Q;
import X.C1990107k8;
import X.C20865916eE;
import X.C20866916eO;
import X.C20867016eP;
import X.C20867316eS;
import X.C20871516f8;
import X.C20881916go;
import X.C20899316jc;
import X.C20900016jj;
import X.C20901916k2;
import X.C20903316kG;
import X.C20903616kJ;
import X.C20903816kL;
import X.C20921316nA;
import X.C20922716nO;
import X.C20926216nx;
import X.C20928716oM;
import X.C20936016pX;
import X.C20954716sY;
import X.C20955616sh;
import X.C20964516u8;
import X.C20965116uE;
import X.C20982016wx;
import X.C20983016x7;
import X.C210030170v;
import X.C210075172o;
import X.C210076172p;
import X.C210082172v;
import X.C210148175j;
import X.C210163175y;
import X.C210164175z;
import X.C210183176s;
import X.C21223317um;
import X.C21248617yr;
import X.C849740XEz;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import X.InterfaceC1702506eq;
import X.InterfaceC20867216eR;
import X.InterfaceC20872216fF;
import X.InterfaceC20901816k1;
import X.InterfaceC20906416kl;
import X.InterfaceC20941316qO;
import X.InterfaceC20964616u9;
import X.InterfaceC20984416xL;
import X.InterfaceC210160175v;
import X.InterfaceC918970Zue;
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
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.control.dialog.RevLinkDialog;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.MultiAnchorLinkUserInviteDialog;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.vm.MultiAnchorPkInviteViewModel;
import com.bytedance.android.live.revlink.impl.multianchor.ui.MultiAnchorRandomView;
import com.bytedance.android.live.revlink.impl.pk.ui.LinkCommonDialogFragment;
import com.bytedance.android.live.revlink.impl.pk.ui.PkItemExposeRecyclerView;
import com.bytedance.android.live.revlink.impl.pk.utils.SearchSourceFlag;
import com.bytedance.android.live.ui.PkInviteUserListRefreshLayout;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.link.model.IBattleRival;
import com.bytedance.android.livesdk.link.model.IRecommendSearchBar;
import com.bytedance.android.livesdk.link.model.IRivalExtraInfo;
import com.bytedance.android.livesdk.link.model.IRivalsListsData;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MultiAnchorLinkUserInviteDialog extends LinkCommonDialogFragment implements C177R, InterfaceC210160175v {
    public static final AnonymousClass1734 Companion = new Object() { // from class: X.1734
    };
    public IRivalsListsData data;
    public boolean firstRefresh;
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
    public long panelInitTime;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final Lazy multiViewModel$delegate = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 94));
    public final CompositeDisposable cd = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment
    public String getDegradeTag() {
        return "anchor_link_invite_panel";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finish() {
        dismiss();
    }

    private final C20881916go getMatchContext() {
        return C20901916k2.LJJIJIIJI();
    }

    public static final C210030170v onCreate$lambda$1() {
        return new C210030170v();
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // X.InterfaceC210160175v
    public C210163175y getListInfo() {
        return getMultiViewModel().f;
    }

    public final MultiAnchorPkInviteViewModel getMultiViewModel() {
        return (MultiAnchorPkInviteViewModel) this.multiViewModel$delegate.getValue();
    }

    private final AnonymousClass1743 getPageSource() {
        if (getMultiViewModel().getCurrentScene() == 1) {
            return C20922716nO.LIZJ;
        }
        return C20928716oM.LIZJ;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.metricUtil.LIZJ();
        this.metricUtil.LIZIZ();
        QmiHandler.removeCallbacksAndMessages2(this.mHandler, null);
    }

    private final float getContainerHeight() {
        AnonymousClass1793 anonymousClass1793LJIIIIZZ = AnonymousClass1701.LIZ.LJIIIIZZ();
        if (anonymousClass1793LJIIIIZZ != null && anonymousClass1793LJIIIIZZ.getEnable()) {
            return C1752906my.LIZLLL(C1621630sBy.LJI(), (C1752906my.LIZIZ(C1621630sBy.LJI()) * C176F.LIZ(anonymousClass1793LJIIIIZZ)) + 26);
        }
        return 488.0f;
    }

    public MultiAnchorLinkUserInviteDialog() {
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
        QmiHandler.setName2(transmitHandler, "MultiAnchorLinkUserInviteDialog_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.firstRefresh = true;
        AbstractC20964916uC abstractC20964916uCLIZ = C20865916eE.LIZ();
        this.matchStatusWhenShow = abstractC20964916uCLIZ;
        this.hasBeenNotMatching = abstractC20964916uCLIZ instanceof C20871516f8;
        this.metricUtil = new C210164175z(C20901916k2.LJIIJ(), "find");
    }

    private final void bindRandomMatchObservers() {
        InterfaceC1162204Zt<Long> interfaceC1162204ZtBl1;
        Observable<Long> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<AbstractC20964916uC> interfaceC1162204ZtCl1;
        Observable<AbstractC20964916uC> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        C20881916go matchContext = getMatchContext();
        if (matchContext != null && (interfaceC1162204ZtCl1 = matchContext.cl1()) != null && (observableOnValueChanged2 = interfaceC1162204ZtCl1.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 116), 275))) != null) {
            this.cd.add(disposableSubscribe2);
        }
        C20881916go matchContext2 = getMatchContext();
        if (matchContext2 != null && (interfaceC1162204ZtBl1 = matchContext2.bl1()) != null && (observableOnValueChanged = interfaceC1162204ZtBl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 117), 266))) != null) {
            this.cd.add(disposableSubscribe);
        }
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
        map.put("enter_button", "find");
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
        map.put("enter_button", "find");
        C20900016jj c20900016jjLJJJJZI5 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI5 != null) {
            strLJIIZILJ = c20900016jjLJJJJZI5.LJIIZILJ();
        }
        map.put("room_status", strLJIIZILJ);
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

    private final void initViews() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        TextView textView;
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        int iLIZJ = C1621630sBy.LIZJ(getContainerHeight());
        ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.container).getLayoutParams();
        Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
        if (layoutParams.height != iLIZJ) {
            layoutParams.height = iLIZJ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(_$_findCachedViewById(R.id.container), layoutParams);
        }
        PkItemExposeRecyclerView pkItemExposeRecyclerView = (PkItemExposeRecyclerView) _$_findCachedViewById(R.id.recycler_view);
        if (pkItemExposeRecyclerView != null) {
            pkItemExposeRecyclerView.setInviteIconPanelType("find");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.js), new ACListenerS80S0100000_43(this, 31));
        ((PkInviteUserListRefreshLayout) _$_findCachedViewById(R.id._33k_res_0x7f0ac305)).setRecyclerView((RecyclerView) _$_findCachedViewById(R.id.recycler_view));
        ((PkInviteUserListRefreshLayout) _$_findCachedViewById(R.id._33k_res_0x7f0ac305)).setFirstView(_$_findCachedViewById(R.id.a06));
        if (C1641000shD.LIZ()) {
            View view = getView();
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._33i_res_0x7f0ac303);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
            }
            this.mRefreshProgress = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            View view2 = getView();
            if (view2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.uf3);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
            }
            this.mPreloadProgressIcon = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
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
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.uf4);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
            this.mPreloadProgressIcon = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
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
        ((MultiAnchorRandomView) _$_findCachedViewById(R.id.amt)).setLogCallback(this);
        PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout = (PkInviteUserListRefreshLayout) _$_findCachedViewById(R.id._33k_res_0x7f0ac305);
        if (pkInviteUserListRefreshLayout != null) {
            pkInviteUserListRefreshLayout.setOnRefreshListener(new PkInviteUserListRefreshLayout.OnRefreshListener() { // from class: X.175w
                @Override // com.bytedance.android.live.ui.PkInviteUserListRefreshLayout.OnRefreshListener
                public final void onLoose() {
                    View view8 = this.a.mRefreshProgress;
                    if (view8 != null) {
                        view8.setVisibility(4);
                    }
                }

                @Override // com.bytedance.android.live.ui.PkInviteUserListRefreshLayout.OnRefreshListener
                public final void onFinish() {
                    MultiAnchorLinkUserInviteDialog multiAnchorLinkUserInviteDialog = this.a;
                    multiAnchorLinkUserInviteDialog.isFirstRefresh = Boolean.TRUE;
                    PkItemExposeRecyclerView pkItemExposeRecyclerView2 = (PkItemExposeRecyclerView) multiAnchorLinkUserInviteDialog._$_findCachedViewById(R.id.recycler_view);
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
                        view10.setVisibility(4);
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
                c849740XEz2.LLLLJI(AnonymousClass1779.class, new C210183176s(false));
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
            recyclerView3.addOnScrollListener(new ASListenerS31S0100000_43(this, 2));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.anp), new ACListenerS80S0100000_43(this, 32));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ssz), new ACListenerS80S0100000_43(this, 33));
        getMultiViewModel().p.observe(this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 41));
        getMultiViewModel().e.observe(this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 42));
        getMultiViewModel().c.observe(this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 44));
        getMultiViewModel().d.observe(this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 46));
        getMultiViewModel().g.observe(this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 43));
        getMultiViewModel().h.observe(this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 45));
        Disposable disposableSubscribe = getMultiViewModel().b.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(61), 267));
        if (disposableSubscribe != null) {
            this.cd.add(disposableSubscribe);
        }
        getMultiViewModel().al1(null);
        bindRandomMatchObservers();
    }

    public static final void initViews$lambda$25$lambda$22(MultiAnchorLinkUserInviteDialog multiAnchorLinkUserInviteDialog) {
        ((PkInviteUserListRefreshLayout) multiAnchorLinkUserInviteDialog._$_findCachedViewById(R.id._33k_res_0x7f0ac305)).stopRefresh();
    }

    public static final void loadBackground$lambda$35(Throwable obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(obj);
    }

    public static final MultiAnchorPkInviteViewModel multiViewModel_delegate$lambda$0(MultiAnchorLinkUserInviteDialog multiAnchorLinkUserInviteDialog) {
        return (MultiAnchorPkInviteViewModel) ViewModelProviders.of(multiAnchorLinkUserInviteDialog).get(MultiAnchorPkInviteViewModel.class);
    }

    public static final Unit onCreate$lambda$16$lambda$10$lambda$9(C20881916go c20881916go) {
        if (!C20866916eO.LIZ(c20881916go).LIZJ && C20901916k2.LJJIJIIJIL() != null) {
            C20964516u8.LJIIJ();
        }
        return Unit.INSTANCE;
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
            interfaceC20964616u9LJJIJIL.sg(value, 4, false, 0, "", new AObjectS27S1000000_43(source, 6));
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

    public static final Unit initViews$lambda$31(Boolean bool) {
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

    @Override // com.bytedance.android.live.revlink.impl.pk.ui.LinkCommonDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Pair pairLIZ = C183P.LIZ(new AObjectS46S0000000_43(141));
        C210030170v c210030170v = (C210030170v) pairLIZ.getFirst();
        Disposable disposable = (Disposable) pairLIZ.getSecond();
        c210030170v.Zk1().setValue(Boolean.valueOf(AnonymousClass1768.LIZJ()));
        C183Q.LIZ("random_check_data_context", c210030170v);
        this.cd.add(disposable);
        this.cd.add(c210030170v.al1().onEvent().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(62), 270)));
        C20881916go c20881916goLJJIJIIJI = C20901916k2.LJJIJIIJI();
        if (c20881916goLJJIJIIJI != null) {
            Disposable disposableSubscribe = c20881916goLJJIJIIJI.cl1().onValueChanged().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(this, c20881916goLJJIJIIJI, 16), 271));
            if (disposableSubscribe != null) {
                this.cd.add(disposableSubscribe);
            }
            this.cd.add(c20881916goLJJIJIIJI.bl1().onValueChanged().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(c20881916goLJJIJIIJI, 114), 272)));
            Disposable disposableSubscribe2 = c20881916goLJJIJIIJI.dl1().onEvent().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 115), 273));
            if (disposableSubscribe2 != null) {
                this.cd.add(disposableSubscribe2);
            }
        }
        this.panelInitTime = System.currentTimeMillis();
        this.metricUtil.LJ();
    }

    public static final Unit onCreate$lambda$16$lambda$13(MultiAnchorLinkUserInviteDialog multiAnchorLinkUserInviteDialog, C1990107k8 c1990107k8) {
        multiAnchorLinkUserInviteDialog.finish();
        return Unit.INSTANCE;
    }

    public static final void initViews$lambda$17(MultiAnchorLinkUserInviteDialog multiAnchorLinkUserInviteDialog, View view) {
        multiAnchorLinkUserInviteDialog.onSearch(multiAnchorLinkUserInviteDialog.getMultiViewModel().d.getValue());
    }

    public static final void initViews$lambda$21(MultiAnchorLinkUserInviteDialog multiAnchorLinkUserInviteDialog, Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            multiAnchorLinkUserInviteDialog.finish();
        }
    }

    public static final void loadBackground$lambda$34(View view, Bitmap bitmap) {
        view.setBackground(new BitmapDrawable(bitmap));
    }

    public static final Unit onCreate$lambda$4$lambda$3$lambda$2(String str, C20954716sY c20954716sY) {
        C20921316nA c20921316nALJIL = C20901916k2.LJIL();
        if (c20921316nALJIL != null) {
            c20921316nALJIL.LJIJJLI(4, str, c20954716sY, null);
        }
        return Unit.INSTANCE;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViews();
    }

    public static final void initViews$lambda$19(MultiAnchorLinkUserInviteDialog multiAnchorLinkUserInviteDialog, View view) {
        InterfaceC20906416kl interfaceC20906416klLJJIFFI;
        InterfaceC20964616u9 interfaceC20964616u9LJJIJIL = C20901916k2.LJJIJIL();
        if ((interfaceC20964616u9LJJIJIL == null || !interfaceC20964616u9LJJIJIL.isMatching()) && (interfaceC20906416klLJJIFFI = C20901916k2.LJJIFFI()) != null) {
            interfaceC20906416klLJJIFFI.mf(0, -1);
        }
        multiAnchorLinkUserInviteDialog.finish();
    }

    public static final void initViews$lambda$29(MultiAnchorLinkUserInviteDialog multiAnchorLinkUserInviteDialog, C173R c173r) {
        if (multiAnchorLinkUserInviteDialog.isViewValid() && c173r != null) {
            ((MultiAnchorRandomView) multiAnchorLinkUserInviteDialog._$_findCachedViewById(R.id.amt)).T1(c173r);
        }
    }

    public static final Unit onCreate$lambda$16$lambda$10(C20881916go c20881916go, Long l) {
        if (l != null && l.longValue() == 1) {
            UtilityKotlinExtentionsKt.LJIIZILJ(1000L, false, false, new AObjectS521S0100000_43(c20881916go, 92));
        }
        return Unit.INSTANCE;
    }

    public static final Unit bindRandomMatchObservers$lambda$47(MultiAnchorLinkUserInviteDialog multiAnchorLinkUserInviteDialog, Long l) {
        InterfaceC20984416xL interfaceC20984416xLZk1;
        if (l.longValue() < 0) {
            return Unit.INSTANCE;
        }
        MultiAnchorRandomView multiAnchorRandomView = (MultiAnchorRandomView) multiAnchorLinkUserInviteDialog._$_findCachedViewById(R.id.amt);
        if (multiAnchorRandomView != null) {
            C20881916go matchContext = multiAnchorLinkUserInviteDialog.getMatchContext();
            if (matchContext == null || (interfaceC20984416xLZk1 = matchContext.Zk1()) == null) {
                interfaceC20984416xLZk1 = (InterfaceC20984416xL) ((FlexModel) C21248617yr.LIZLLL(Object.class));
            }
            Intrinsics.checkNotNull(l);
            multiAnchorRandomView.P1(l.longValue(), interfaceC20984416xLZk1);
        }
        return Unit.INSTANCE;
    }

    public static final void initViews$lambda$28(MultiAnchorLinkUserInviteDialog multiAnchorLinkUserInviteDialog, Boolean bool) {
        if (multiAnchorLinkUserInviteDialog.isViewValid() && bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            MultiAnchorRandomView multiAnchorRandomView = (MultiAnchorRandomView) multiAnchorLinkUserInviteDialog._$_findCachedViewById(R.id.amt);
            boolean z = !zBooleanValue;
            multiAnchorRandomView.i = z;
            if (z) {
                multiAnchorRandomView.e.setVisibility(0);
                multiAnchorRandomView.f.setVisibility(8);
                return;
            }
            multiAnchorRandomView.e.setVisibility(8);
            multiAnchorRandomView.f.setVisibility(0);
            if (!multiAnchorRandomView.E1()) {
                return;
            }
            multiAnchorRandomView.D1(false);
        }
    }

    private final void loadBackground(View view, IImageModel iImageModel) {
        Observable<Bitmap> observableLJIIJ = LiveImageUtils.LJIIJ(iImageModel);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        ((InterfaceC918970Zue) observableLJIIJ.compose(new C945080aal()).as(C1634230sWI.LIZLLL(this))).LIZJ(new AConsumerS130S0100000_43(view, 268), new AConsumerS194S0000000_43(1));
    }

    @Override // X.C177R
    public void onExpose(String str, int i) {
        C210082172v c210082172vLJIILL;
        InterfaceC20901816k1 interfaceC20901816k1;
        C210076172p c210076172pLLLLLZIL;
        InterfaceC1702506eq interfaceC1702506eq;
        C210075172o c210075172o;
        if (str != null && i != 1 && (c210082172vLJIILL = C20901916k2.LJIILL()) != null && (interfaceC20901816k1 = c210082172vLJIILL.LIZ) != null && (c210076172pLLLLLZIL = interfaceC20901816k1.LLLLLZIL()) != null && (interfaceC1702506eq = (InterfaceC1702506eq) c210076172pLLLLLZIL.d.LIZ(c210076172pLLLLLZIL, C210076172p.h[1])) != null && (c210075172o = (C210075172o) interfaceC1702506eq.getValue()) != null) {
            ((HashSet) c210075172o.LJIIJJI.getValue()).add(str);
        }
    }

    public static final void initViews$lambda$27(MultiAnchorLinkUserInviteDialog multiAnchorLinkUserInviteDialog, IRecommendSearchBar iRecommendSearchBar) {
        boolean z;
        if (!multiAnchorLinkUserInviteDialog.isViewValid() || iRecommendSearchBar == null) {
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
            ((TextView) multiAnchorLinkUserInviteDialog._$_findCachedViewById(R.id.x9v)).setText(content);
        }
        if (backgroundImage != null && backgroundImage.isValid()) {
            multiAnchorLinkUserInviteDialog.mInHourlyRank = true;
            multiAnchorLinkUserInviteDialog.loadBackground(multiAnchorLinkUserInviteDialog._$_findCachedViewById(R.id.js), backgroundImage);
            ((TextView) multiAnchorLinkUserInviteDialog._$_findCachedViewById(R.id.x9v)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#809C4800"));
            ((ImageView) multiAnchorLinkUserInviteDialog._$_findCachedViewById(R.id.ka__res_0x7f0a4648)).setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086adf));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit bindRandomMatchObservers$lambda$43(com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.MultiAnchorLinkUserInviteDialog r7, X.AbstractC20964916uC r8) {
        /*
            boolean r0 = r8.LIZ
            r6 = 1
            if (r0 == 0) goto L13
            int r0 = r8.LIZIZ
            boolean r0 = X.C20964416u7.LJI(r0)
            if (r0 == 0) goto L13
            r7.dismiss()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L13:
            r0 = 2131363988(0x7f0a0894, float:1.83478E38)
            android.view.View r4 = r7._$_findCachedViewById(r0)
            com.bytedance.android.live.revlink.impl.multianchor.ui.MultiAnchorRandomView r4 = (com.bytedance.android.live.revlink.impl.multianchor.ui.MultiAnchorRandomView) r4
            if (r4 == 0) goto L43
            boolean r0 = r8 instanceof X.C20871516f8
            if (r0 == 0) goto L46
            X.16go r0 = r7.getMatchContext()
            if (r0 == 0) goto L36
            X.04Zy r0 = r0.fl1()
            if (r0 == 0) goto L36
            java.lang.Object r0 = r0.getValue()
            X.16xL r0 = (X.InterfaceC20984416xL) r0
            if (r0 != 0) goto L40
        L36:
            java.lang.Class<com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfo> r0 = com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfo.class
            X.17yo r0 = X.C21248617yr.LIZLLL(r0)
            com.bytedance.tools.kcp.modelx.runtime.FlexModel r0 = (com.bytedance.tools.kcp.modelx.runtime.FlexModel) r0
            X.16xL r0 = (X.InterfaceC20984416xL) r0
        L40:
            r4.L1(r0)
        L43:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L46:
            boolean r0 = r8.LIZLLL
            if (r0 == 0) goto L96
            X.16go r0 = r7.getMatchContext()
            if (r0 == 0) goto L5e
            X.04Zy r0 = r0.el1()
            if (r0 == 0) goto L5e
            java.lang.Object r5 = r0.getValue()
            X.16xL r5 = (X.InterfaceC20984416xL) r5
        L5c:
            if (r5 != 0) goto L68
        L5e:
            java.lang.Class<com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfo> r0 = com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfo.class
            X.17yo r5 = X.C21248617yr.LIZLLL(r0)
            com.bytedance.tools.kcp.modelx.runtime.FlexModel r5 = (com.bytedance.tools.kcp.modelx.runtime.FlexModel) r5
            X.16xL r5 = (X.InterfaceC20984416xL) r5
        L68:
            X.16go r3 = r7.getMatchContext()
            if (r3 == 0) goto L8e
            X.0alE r2 = r3.d
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C20881916go.j
            r0 = 2
            r0 = r1[r0]
            java.lang.Object r0 = r2.LIZ(r3, r0)
            X.04Zu r0 = (X.InterfaceC1162304Zu) r0
            if (r0 == 0) goto L8e
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L8e
            boolean r0 = r0 instanceof X.C20871516f8
            if (r0 != r6) goto L8e
            long r0 = r5.getWaitSec()
            r4.P1(r0, r5)
        L8e:
            boolean r0 = r8.LIZJ
            if (r0 == 0) goto L43
            r4.Q1()
            goto L43
        L96:
            X.16go r0 = r7.getMatchContext()
            if (r0 == 0) goto L5e
            X.04Zy r0 = r0.fl1()
            if (r0 == 0) goto L5e
            java.lang.Object r5 = r0.getValue()
            X.16xL r5 = (X.InterfaceC20984416xL) r5
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.MultiAnchorLinkUserInviteDialog.bindRandomMatchObservers$lambda$43(com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.MultiAnchorLinkUserInviteDialog, X.16uC):kotlin.Unit");
    }

    public static final void initViews$lambda$25(MultiAnchorLinkUserInviteDialog multiAnchorLinkUserInviteDialog, List list) {
        Integer numValueOf;
        View view_$_findCachedViewById;
        if (!multiAnchorLinkUserInviteDialog.isViewValid()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("linkingInvitePanel listDataModel updated ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C21223317um.LJ("ttlive_anchor_link_panel", StringBuilderCache.release(sb), null);
        if (((PkInviteUserListRefreshLayout) multiAnchorLinkUserInviteDialog._$_findCachedViewById(R.id._33k_res_0x7f0ac305)).isRefreshing()) {
            multiAnchorLinkUserInviteDialog.mHandler.postDelayed(new ARunnableS379S0100000_43(multiAnchorLinkUserInviteDialog, 10), 300L);
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            arrayList.addAll(list);
        }
        if (arrayList.isEmpty()) {
            multiAnchorLinkUserInviteDialog._$_findCachedViewById(R.id.recycler_view).setVisibility(8);
            multiAnchorLinkUserInviteDialog._$_findCachedViewById(R.id._18p_res_0x7f0ab734).setVisibility(0);
        } else {
            multiAnchorLinkUserInviteDialog._$_findCachedViewById(R.id.recycler_view).setVisibility(0);
            multiAnchorLinkUserInviteDialog._$_findCachedViewById(R.id._18p_res_0x7f0ab734).setVisibility(8);
        }
        C849740XEz c849740XEz = multiAnchorLinkUserInviteDialog.mAdapter;
        if (c849740XEz != null) {
            c849740XEz.setItems(arrayList);
        }
        C849740XEz c849740XEz2 = multiAnchorLinkUserInviteDialog.mAdapter;
        if (c849740XEz2 != null) {
            c849740XEz2.notifyDataSetChanged();
        }
        View view = multiAnchorLinkUserInviteDialog.mRefreshProgress;
        if (view != null) {
            view.setVisibility(4);
        }
        View view2 = multiAnchorLinkUserInviteDialog.mPreloadProgressIcon;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view_$_findCachedViewById2 = multiAnchorLinkUserInviteDialog._$_findCachedViewById(R.id.js);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setVisibility(0);
        }
        if (multiAnchorLinkUserInviteDialog.getMultiViewModel().h.getValue() != null && (view_$_findCachedViewById = multiAnchorLinkUserInviteDialog._$_findCachedViewById(R.id.amt)) != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
        if (multiAnchorLinkUserInviteDialog.firstRefresh && (!arrayList.isEmpty())) {
            multiAnchorLinkUserInviteDialog.firstRefresh = false;
            C20899316jc c20899316jcLJJJLL = C20901916k2.LJJJLL();
            if (c20899316jcLJJJLL != null) {
                long jLIZ = C20867316eS.LIZ(multiAnchorLinkUserInviteDialog.panelInitTime);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("event_type", "linking_invite_panel_first_refresh_duration");
                linkedHashMap.put("duration", String.valueOf(jLIZ));
                c20899316jcLJJJLL.LIZIZ(linkedHashMap);
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_rd_revenue_link_metrics", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                }
            }
        }
        multiAnchorLinkUserInviteDialog.tryLogShow();
        C210163175y c210163175y = multiAnchorLinkUserInviteDialog.getMultiViewModel().f;
        if (c210163175y != null) {
            multiAnchorLinkUserInviteDialog.metricUtil.LJFF(c210163175y);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0070  */
    @Override // X.C177R
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCancel(com.bytedance.android.livesdkapi.depend.model.live.IRoom r19, com.bytedance.android.livesdk.link.model.IBattleRival r20) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.MultiAnchorLinkUserInviteDialog.onCancel(com.bytedance.android.livesdkapi.depend.model.live.IRoom, com.bytedance.android.livesdk.link.model.IBattleRival):void");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3bac, viewGroup, false);
    }

    public static final Unit onCreate$lambda$16$lambda$6(MultiAnchorLinkUserInviteDialog multiAnchorLinkUserInviteDialog, C20881916go c20881916go, AbstractC20964916uC abstractC20964916uC) {
        abstractC20964916uC.getClass();
        if (abstractC20964916uC instanceof C20871516f8) {
            multiAnchorLinkUserInviteDialog.hasBeenNotMatching = true;
        }
        if (!((AbstractC20964916uC) ((InterfaceC1162304Zu) c20881916go.d.LIZ(c20881916go, C20881916go.j[2])).getValue()).LIZ && abstractC20964916uC.LIZ && !abstractC20964916uC.LIZLLL && !abstractC20964916uC.LIZJ && C20901916k2.LJJIJIIJIL() != null) {
            C20964516u8.LJIIJ();
        }
        return Unit.INSTANCE;
    }

    @Override // X.C177R
    public /* bridge */ /* synthetic */ void onInvite(IRoom iRoom, int i, IRivalExtraInfo iRivalExtraInfo, int i2, IBattleRival iBattleRival, int i3, Boolean bool, int i4, String str) {
        onInvite(iRoom, i, iRivalExtraInfo, i2, iBattleRival, i3, bool.booleanValue(), i4, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02f3 A[PHI: r4
      0x02f3: PHI (r4v1 java.util.ArrayList) = (r4v0 java.util.ArrayList), (r4v6 java.util.ArrayList) binds: [B:36:0x0094, B:38:0x009a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x020a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onInvite(com.bytedance.android.livesdkapi.depend.model.live.IRoom r51, int r52, com.bytedance.android.livesdk.link.model.IRivalExtraInfo r53, int r54, com.bytedance.android.livesdk.link.model.IBattleRival r55, int r56, boolean r57, int r58, java.lang.String r59) {
        /*
            Method dump skipped, instructions count: 758
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.MultiAnchorLinkUserInviteDialog.onInvite(com.bytedance.android.livesdkapi.depend.model.live.IRoom, int, com.bytedance.android.livesdk.link.model.IRivalExtraInfo, int, com.bytedance.android.livesdk.link.model.IBattleRival, int, boolean, int, java.lang.String):void");
    }
}
