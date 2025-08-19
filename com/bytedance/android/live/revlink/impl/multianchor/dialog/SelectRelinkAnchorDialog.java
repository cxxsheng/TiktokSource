package com.bytedance.android.live.revlink.impl.multianchor.dialog;

import X.AbstractC1443570nYm;
import X.C05F3;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486680ogJ;
import X.C15979067i;
import X.C1614380s0H;
import X.C175B;
import X.C17G4;
import X.C20868316ec;
import X.C20868716eg;
import X.C20869116ek;
import X.C20881216gh;
import X.C20900016jj;
import X.C20901916k2;
import X.C20903616kJ;
import X.C20926216nx;
import X.C20936016pX;
import X.C20950916rw;
import X.C20981216wp;
import X.C21000816zz;
import X.InterfaceC1487320ohL;
import X.InterfaceC15980067j;
import X.InterfaceC1615890s2i;
import X.InterfaceC1616790s4A;
import X.InterfaceC20867216eR;
import X.InterfaceC20896516jA;
import X.InterfaceC20907116ks;
import X.InterfaceC20941316qO;
import Y.ACListenerS80S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.ui.SelectRelinkAnchorListView;
import com.bytedance.android.live.revlink.impl.pk.ui.LinkCommonDialogFragment;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.ISwitchChannelInviteData;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class SelectRelinkAnchorDialog extends LinkCommonDialogFragment implements InterfaceC1615890s2i {
    public SelectRelinkAnchorListView anchorListView;
    public View inviteRelinkBtn;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final InterfaceC20941316qO linkUserCenter = C20901916k2.LJ();
    public final CompositeDisposable cd = new CompositeDisposable();
    public final C175B anchorCallback = new C20868316ec() { // from class: X.175B
        @Override // X.C20868316ec, X.InterfaceC20939616q7
        public final void LIZJ(int i, List<? extends IAnchorLinkUser> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            if (list.isEmpty()) {
                return;
            }
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list;
            if (copyOnWriteArrayList.size() <= 2) {
                this.a.dismiss();
                return;
            }
            SelectRelinkAnchorListView selectRelinkAnchorListView = this.a.anchorListView;
            if (selectRelinkAnchorListView != null) {
                selectRelinkAnchorListView.LIZIZ(copyOnWriteArrayList);
            }
        }
    };

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    private final C20981216wp getRelinkService() {
        InterfaceC20907116ks interfaceC20907116ksLJIJI = C20901916k2.LJIJI();
        if (interfaceC20907116ksLJIJI != null) {
            return interfaceC20907116ksLJIJI.F9();
        }
        return null;
    }

    private final C17G4 getRoomContext() {
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null) {
            return interfaceC1487320ohL.getRoomContext();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        InterfaceC20941316qO interfaceC20941316qO = this.linkUserCenter;
        if (interfaceC20941316qO != null) {
            interfaceC20941316qO.LJII(this.anchorCallback);
        }
        this.cd.dispose();
        _$_clearFindViewByIdCache();
    }

    private final void inviteRelink() {
        List<String> listEmptyList;
        List<IAnchorLinkUser> onlineUserList;
        SelectRelinkAnchorListView selectRelinkAnchorListView = this.anchorListView;
        if (selectRelinkAnchorListView == null || (listEmptyList = selectRelinkAnchorListView.getSelectedAnchorList()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (listEmptyList.isEmpty()) {
            ToastUtil.centerToast(R.string.__res_0x7f11ad74);
            return;
        }
        InterfaceC20941316qO interfaceC20941316qO = this.linkUserCenter;
        if (interfaceC20941316qO != null && (onlineUserList = interfaceC20941316qO.getOnlineUserList()) != null && listEmptyList.size() + 1 == onlineUserList.size()) {
            ToastUtil.centerToast(R.string.__res_0x7f11ad71);
            return;
        }
        if (C21000816zz.LIZ.LIZ() && listEmptyList.size() > 1) {
            ToastUtil.centerToast(R.string.__res_0x7f11ad73);
            return;
        }
        int size = listEmptyList.size();
        int i = 0;
        while (i < size) {
            String str = listEmptyList.get(i);
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            i++;
            C20869116ek.LIZ(listEmptyList.size(), i, str, false);
        }
        C20926216nx c20926216nxLJIIJJI = C20901916k2.LJIIJJI();
        if (c20926216nxLJIIJJI != null) {
            c20926216nxLJIIJJI.LIZIZ = "relink_tab";
            c20926216nxLJIIJJI.LIZLLL = "relink_tab";
        }
        C20981216wp relinkService = getRelinkService();
        if (relinkService != null) {
            relinkService.LJIIJ(21, 21, listEmptyList);
        }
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

    @Override // X.InterfaceC1615890s2i
    public void onAnchorSelected(List<String> list) {
        List<IAnchorLinkUser> onlineUserList;
        Intrinsics.checkNotNullParameter(list, "list");
        boolean z = false;
        if (C21000816zz.LIZ.LIZ()) {
            View view = this.inviteRelinkBtn;
            if (view != null) {
                if (list.size() == 1) {
                    z = true;
                }
                view.setSelected(z);
                return;
            }
            return;
        }
        InterfaceC20941316qO interfaceC20941316qO = this.linkUserCenter;
        if (interfaceC20941316qO != null && (onlineUserList = interfaceC20941316qO.getOnlineUserList()) != null && list.size() + 1 == onlineUserList.size()) {
            View view2 = this.inviteRelinkBtn;
            if (view2 == null) {
                return;
            }
            view2.setSelected(false);
            return;
        }
        View view3 = this.inviteRelinkBtn;
        if (view3 == null) {
            return;
        }
        view3.setSelected(!list.isEmpty());
    }

    @Override // com.bytedance.android.live.revlink.impl.pk.ui.LinkCommonDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Map<String, String> mapEmptyMap;
        String str;
        C20950916rw c20950916rw;
        InterfaceC1616790s4A interfaceC1616790s4A;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        NextLiveData<C20881216gh> nextLiveDataSk1;
        Observable observableLIZ;
        Disposable disposableSubscribe2;
        super.onCreate(bundle);
        InterfaceC20941316qO interfaceC20941316qO = this.linkUserCenter;
        if (interfaceC20941316qO != null) {
            interfaceC20941316qO.LJIJ(this.anchorCallback);
        }
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataSk1 = interfaceC20896516jALIZ.sk1()) != null && (observableLIZ = C1614380s0H.LIZ(nextLiveDataSk1)) != null && (disposableSubscribe2 = observableLIZ.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 18), 42))) != null) {
            this.cd.add(disposableSubscribe2);
        }
        C20981216wp relinkService = getRelinkService();
        if (relinkService != null && (c20950916rw = relinkService.d) != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) c20950916rw.h.LIZ(c20950916rw, C20950916rw.f4329m[5])) != null && (publishSubjectOnEvent = interfaceC1616790s4A.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 19), 43))) != null) {
            this.cd.add(disposableSubscribe);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI != null) {
            mapEmptyMap = c20900016jjLJJJJZI.LJIIIIZZ();
        } else {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(mapEmptyMap);
        if (C20903616kJ.LIZLLL()) {
            str = "pk_participate";
        } else {
            str = "link_participate";
        }
        linkedHashMap.put("source", str);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_quit_relink_tab_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static final Unit onCreate$lambda$0(SelectRelinkAnchorDialog selectRelinkAnchorDialog, AbstractC1443570nYm abstractC1443570nYm) {
        selectRelinkAnchorDialog.dismiss();
        return Unit.INSTANCE;
    }

    public static final Unit onViewCreated$lambda$7(SelectRelinkAnchorDialog selectRelinkAnchorDialog, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        selectRelinkAnchorDialog.inviteRelink();
        return Unit.INSTANCE;
    }

    public static final Unit onCreate$lambda$3(SelectRelinkAnchorDialog selectRelinkAnchorDialog, ISwitchChannelInviteData iSwitchChannelInviteData) {
        Map<String, Boolean> notAllowMap;
        if (iSwitchChannelInviteData.isFailure() && (notAllowMap = iSwitchChannelInviteData.getNotAllowMap()) != null && !notAllowMap.isEmpty()) {
            SelectRelinkAnchorListView selectRelinkAnchorListView = selectRelinkAnchorDialog.anchorListView;
            if (selectRelinkAnchorListView != null) {
                Map<String, Boolean> notAllowMap2 = iSwitchChannelInviteData.getNotAllowMap();
                Intrinsics.checkNotNull(notAllowMap2);
                Intrinsics.checkNotNullParameter(notAllowMap2, "notAllowMap");
                for (Map.Entry<String, Boolean> entry : notAllowMap2.entrySet()) {
                    String key = entry.getKey();
                    if (entry.getValue().booleanValue()) {
                        View viewFindViewWithTag = selectRelinkAnchorListView.findViewWithTag(key);
                        if (viewFindViewWithTag.isSelected()) {
                            selectRelinkAnchorListView.b.remove(key);
                        } else {
                            selectRelinkAnchorListView.b.add(key);
                        }
                        InterfaceC1615890s2i interfaceC1615890s2i = selectRelinkAnchorListView.c;
                        if (interfaceC1615890s2i != null) {
                            interfaceC1615890s2i.onAnchorSelected(selectRelinkAnchorListView.b);
                        }
                        viewFindViewWithTag.setSelected(!viewFindViewWithTag.isSelected());
                    }
                }
            }
        } else {
            selectRelinkAnchorDialog.dismiss();
        }
        return Unit.INSTANCE;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        List<IAnchorLinkUser> onlineUserList;
        SelectRelinkAnchorListView selectRelinkAnchorListView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        SelectRelinkAnchorListView selectRelinkAnchorListView2 = (SelectRelinkAnchorListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xpf);
        this.anchorListView = selectRelinkAnchorListView2;
        if (selectRelinkAnchorListView2 != null) {
            selectRelinkAnchorListView2.setSelectCallback(this);
        }
        InterfaceC20941316qO interfaceC20941316qO = this.linkUserCenter;
        if (interfaceC20941316qO != null && (onlineUserList = interfaceC20941316qO.getOnlineUserList()) != null && (selectRelinkAnchorListView = this.anchorListView) != null) {
            selectRelinkAnchorListView.LIZIZ(onlineUserList);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l70);
        this.inviteRelinkBtn = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, C05F3.LIZ(500L, new AObjectS332S0100000_43(this, 21)));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ssz), new ACListenerS80S0100000_43(this, 3));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d415c, viewGroup);
    }
}
