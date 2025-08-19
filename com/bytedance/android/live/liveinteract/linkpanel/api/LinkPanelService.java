package com.bytedance.android.live.liveinteract.linkpanel.api;

import X.C0BSZ;
import X.C0BV6;
import X.C0BW3;
import X.C0BZ7;
import X.C1627510sLS;
import X.C183P;
import X.C268550AXq;
import X.C294900BaP;
import X.C315150CGw;
import X.C671040QDr;
import X.InterfaceC1162204Zt;
import X.InterfaceC292650BSi;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.linkpanel.dialog.GuestApplyDialog;
import com.bytedance.android.live.liveinteract.linkpanel.dialog.LinkPanelManageDialog;
import com.bytedance.android.live.liveinteract.linkpanel.vm.AdminInviteAndApplyViewModel;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.MultiLinkPanelLifecycle;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LinkPanelService implements InterfaceC292650BSi {
    public LinkPanelManageDialog a;
    public GuestApplyDialog b;
    public final HashSet<Function1<C294900BaP, Unit>> c = new HashSet<>();
    public final HashSet<Function1<Integer, Unit>> d = new HashSet<>();
    public final HashSet<Function1<Integer, Unit>> e = new HashSet<>();
    public final CompositeDisposable f = new CompositeDisposable();
    public int g = MultiLinkPanelLifecycle.HIDE.ordinal();

    @Override // X.InterfaceC292650BSi, X.InterfaceC268520AXn
    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public /* bridge */ /* synthetic */ void onPause() {
        C268550AXq.LIZJ(this);
    }

    @Override // X.InterfaceC292650BSi, X.InterfaceC268520AXn
    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public /* bridge */ /* synthetic */ void onResume() {
        C268550AXq.LIZLLL(this);
    }

    @Override // X.InterfaceC292650BSi, X.InterfaceC268520AXn
    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public /* bridge */ /* synthetic */ void onStart() {
        C268550AXq.LJ(this);
    }

    @Override // X.InterfaceC292650BSi, X.InterfaceC268520AXn
    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public /* bridge */ /* synthetic */ void onStop() {
        C268550AXq.LJFF(this);
    }

    @Override // X.InterfaceC292650BSi
    public final void removePermitCallback() {
    }

    @Override // X.InterfaceC292650BSi
    public final boolean isShowing() {
        LinkPanelManageDialog linkPanelManageDialog = this.a;
        if (linkPanelManageDialog == null || !linkPanelManageDialog.isShowing()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC292650BSi, X.InterfaceC268520AXn
    public final void onDestroy() {
        C268550AXq.LIZIZ(this);
        this.a = null;
        this.b = null;
        this.f.clear();
    }

    @Override // X.InterfaceC292650BSi
    public final void close() {
        C0BZ7 c0bz7LIZ = C671040QDr.LIZ();
        if (c0bz7LIZ != null && c0bz7LIZ.LJI()) {
            LinkPanelManageDialog linkPanelManageDialog = this.a;
            if (linkPanelManageDialog != null) {
                linkPanelManageDialog.dismissAllowingStateLoss();
                this.a = null;
            }
            GuestApplyDialog guestApplyDialog = this.b;
            if (guestApplyDialog != null) {
                guestApplyDialog.dismissAllowingStateLoss();
                this.b = null;
                return;
            }
            return;
        }
        LinkPanelManageDialog linkPanelManageDialog2 = this.a;
        if (linkPanelManageDialog2 != null && linkPanelManageDialog2.isShowing()) {
            linkPanelManageDialog2.dismiss();
        }
        GuestApplyDialog guestApplyDialog2 = this.b;
        if (guestApplyDialog2 == null || !guestApplyDialog2.isShowing()) {
            return;
        }
        guestApplyDialog2.dismiss();
    }

    @Override // X.InterfaceC292650BSi, X.InterfaceC268520AXn
    public final void onCreate() {
        InterfaceC1162204Zt interfaceC1162204Zt;
        Observable observableOnValueChanged;
        Observable observableObserveOn;
        Disposable disposableSubscribe;
        C268550AXq.LIZ(this);
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService() != null) {
            C0BV6.e.getClass();
            C0BV6 c0bv6LIZ = C0BSZ.LIZ();
            if (c0bv6LIZ != null && (interfaceC1162204Zt = (InterfaceC1162204Zt) c0bv6LIZ.d.LIZ(c0bv6LIZ, C0BV6.f[2])) != null && (observableOnValueChanged = interfaceC1162204Zt.onValueChanged()) != null && (observableObserveOn = observableOnValueChanged.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(60), 93))) != null) {
                this.f.add(disposableSubscribe);
            }
        }
    }

    @Override // X.InterfaceC292650BSi
    public final void nC(int i) {
        this.g = i;
    }

    @Override // X.InterfaceC292650BSi
    public final void Lg1(Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.e.remove(listener);
    }

    @Override // X.InterfaceC292650BSi
    public final void WS0(Function1<? super C294900BaP, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c.add(listener);
    }

    @Override // X.InterfaceC292650BSi
    public final void dA0(Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d.remove(listener);
    }

    @Override // X.InterfaceC292650BSi
    public final void ly(Function1<? super C294900BaP, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c.remove(listener);
    }

    @Override // X.InterfaceC292650BSi
    public final void mz(Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.e.add(listener);
    }

    @Override // X.InterfaceC292650BSi
    public final void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        Intrinsics.checkNotNullParameter(onDismissListener, "onDismissListener");
        LinkPanelManageDialog linkPanelManageDialog = this.a;
        if (linkPanelManageDialog != null) {
            linkPanelManageDialog.setOnDismissListener(onDismissListener);
        }
    }

    @Override // X.InterfaceC292650BSi
    public final void wg1(Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d.add(listener);
    }

    @Override // X.InterfaceC292650BSi
    public final void P01(int i) {
        Iterator<Function1<Integer, Unit>> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().invoke(Integer.valueOf(i));
        }
    }

    @Override // X.InterfaceC292650BSi
    public final void di1(int i) {
        Iterator<Function1<Integer, Unit>> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().invoke(Integer.valueOf(i));
        }
    }

    @Override // X.InterfaceC292650BSi
    public final void eR0(C294900BaP config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Iterator<Function1<C294900BaP, Unit>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().invoke(config);
        }
    }

    @Override // X.InterfaceC292650BSi
    public final void h41(Context context, DataCenter dataCenter, IRoom room, boolean z, LifecycleOwner lifecycleOwner) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C0BW3 c0bw3Builder = LinkPanelManageDialog.builder(dataCenter, lifecycleOwner, new Runnable() { // from class: X.0BZx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.a = null;
            }
        });
        Boolean bool = (Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        c0bw3Builder.LJII = room;
        c0bw3Builder.LJIIIIZZ = true;
        c0bw3Builder.LJIIIZ = zBooleanValue;
        c0bw3Builder.LJFF = -1;
        c0bw3Builder.LJIIJ = z;
        LinkPanelManageDialog linkPanelManageDialogLIZ = c0bw3Builder.LIZ(24);
        this.a = linkPanelManageDialogLIZ;
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        linkPanelManageDialogLIZ.show(supportFragmentManager, "LinkDialog");
    }

    @Override // X.InterfaceC292650BSi
    public final void iG0(Context context, DataCenter dataCenter, IRoom room, String requestPage, LifecycleOwner lifecycleOwner) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C0BW3 c0bw3Builder = LinkPanelManageDialog.builder(dataCenter, lifecycleOwner, new Runnable() { // from class: X.0BZw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.a = null;
            }
        });
        Boolean bool = (Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        c0bw3Builder.LJII = room;
        c0bw3Builder.LJIIIIZZ = true;
        c0bw3Builder.LJIIIZ = zBooleanValue;
        c0bw3Builder.LJFF = -1;
        c0bw3Builder.LJI = requestPage;
        LinkPanelManageDialog linkPanelManageDialogLIZ = c0bw3Builder.LIZ(26);
        this.a = linkPanelManageDialogLIZ;
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        linkPanelManageDialogLIZ.show(supportFragmentManager, "LinkDialog");
    }

    @Override // X.InterfaceC292650BSi
    public final void sl(Context context, DataCenter dataCenter, String requestPage, int i, LifecycleOwner lifecycleOwner) {
        AdminInviteAndApplyViewModel adminInviteAndApplyViewModel;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C315150CGw.LJII(0, "apply_panel");
        C0BZ7 c0bz7LIZ = C671040QDr.LIZ();
        if (c0bz7LIZ != null && c0bz7LIZ.LIZIZ()) {
            C1627510sLS c1627510sLSLJFF = C183P.LJFF("AdminInviteAndApplyViewModel");
            if ((c1627510sLSLJFF instanceof AdminInviteAndApplyViewModel) && (adminInviteAndApplyViewModel = (AdminInviteAndApplyViewModel) c1627510sLSLJFF) != null) {
                adminInviteAndApplyViewModel.Zk1();
            }
        }
        C0BW3 c0bw3Builder = LinkPanelManageDialog.builder(dataCenter, lifecycleOwner, new Runnable() { // from class: X.0BZv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.a = null;
            }
        });
        c0bw3Builder.LJI = requestPage;
        c0bw3Builder.LJFF = i;
        LinkPanelManageDialog linkPanelManageDialogLIZ = c0bw3Builder.LIZ(17);
        this.a = linkPanelManageDialogLIZ;
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        linkPanelManageDialogLIZ.show(supportFragmentManager, "LinkDialog");
    }

    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0159  */
    @Override // X.InterfaceC292650BSi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ns(android.content.Context r12, com.bytedance.android.livesdkapi.depend.model.live.IRoom r13, com.bytedance.android.live.base.model.message.IText r14, java.lang.String r15, int r16) {
        /*
            Method dump skipped, instructions count: 562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.linkpanel.api.LinkPanelService.ns(android.content.Context, com.bytedance.android.livesdkapi.depend.model.live.IRoom, com.bytedance.android.live.base.model.message.IText, java.lang.String, int):void");
    }

    @Override // X.InterfaceC292650BSi
    public final void B01(Context context, DataCenter dataCenter, IRoom room, List list, String platformActivityId, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(platformActivityId, "platformActivityId");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C0BW3 c0bw3Builder = LinkPanelManageDialog.builder(dataCenter, lifecycleOwner, new Runnable() { // from class: X.0BZy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.a = null;
            }
        });
        c0bw3Builder.LJII = room;
        c0bw3Builder.LJIIJJI = list;
        c0bw3Builder.LJIIL = platformActivityId;
        c0bw3Builder.LJIILIIL = 1;
        LinkPanelManageDialog linkPanelManageDialogLIZ = c0bw3Builder.LIZ(25);
        this.a = linkPanelManageDialogLIZ;
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        linkPanelManageDialogLIZ.show(supportFragmentManager, "LinkDialog");
    }

    @Override // X.InterfaceC292650BSi
    public final void Oi1(Context context, DataCenter dataCenter, int i, String requestPage, int i2, IRoom room, LifecycleOwner lifecycleOwner) {
        AdminInviteAndApplyViewModel adminInviteAndApplyViewModel;
        AdminInviteAndApplyViewModel adminInviteAndApplyViewModel2;
        LinkPanelManageDialog linkPanelManageDialog;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        LinkPanelManageDialog linkPanelManageDialog2 = this.a;
        if (linkPanelManageDialog2 != null && linkPanelManageDialog2.isShowing() && (linkPanelManageDialog = this.a) != null && linkPanelManageDialog.isLinkPanelInitByListAdminType()) {
            return;
        }
        C315150CGw.LJII(i, "apply_panel");
        C315150CGw.LJII(i, "invite_panel");
        C0BZ7 c0bz7LIZ = C671040QDr.LIZ();
        if (c0bz7LIZ != null && c0bz7LIZ.LIZIZ()) {
            C1627510sLS c1627510sLSLJFF = C183P.LJFF("AdminInviteAndApplyViewModel");
            if ((c1627510sLSLJFF instanceof AdminInviteAndApplyViewModel) && (adminInviteAndApplyViewModel2 = (AdminInviteAndApplyViewModel) c1627510sLSLJFF) != null) {
                adminInviteAndApplyViewModel2.Zk1();
            }
            C1627510sLS c1627510sLSLJFF2 = C183P.LJFF("AdminInviteAndApplyViewModel");
            if ((c1627510sLSLJFF2 instanceof AdminInviteAndApplyViewModel) && (adminInviteAndApplyViewModel = (AdminInviteAndApplyViewModel) c1627510sLSLJFF2) != null) {
                AdminInviteAndApplyViewModel.al1(adminInviteAndApplyViewModel);
            }
        }
        C0BW3 c0bw3Builder = LinkPanelManageDialog.builder(dataCenter, lifecycleOwner, new Runnable() { // from class: X.0BZu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.a = null;
            }
        });
        c0bw3Builder.LJ = i;
        c0bw3Builder.LJI = requestPage;
        c0bw3Builder.LJFF = i2;
        c0bw3Builder.LIZLLL = room;
        LinkPanelManageDialog linkPanelManageDialogLIZ = c0bw3Builder.LIZ(7);
        this.a = linkPanelManageDialogLIZ;
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        linkPanelManageDialogLIZ.show(supportFragmentManager, "LinkDialog");
    }
}
