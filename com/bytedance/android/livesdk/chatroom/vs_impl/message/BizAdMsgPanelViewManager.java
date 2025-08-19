package com.bytedance.android.livesdk.chatroom.vs_impl.message;

import X.AbstractC1597600rZD;
import X.AnonymousClass0701;
import X.C07JV;
import X.C0APP;
import X.C1696306dq;
import X.C1756906nc;
import X.InterfaceC1162204Zt;
import X.InterfaceC1597590rZC;
import X.InterfaceC1597630rZG;
import X.InterfaceC1597720rZP;
import X.InterfaceC1702406ep;
import X.InterfaceC1773006qD;
import X.ViewTreeObserverOnGlobalLayoutListenerC1602620rhJ;
import Y.AObjectS169S0100000_32;
import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.vs_impl.message.BizAdMsgPanelViewManager;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.CleanStrategy;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.ConflictStrategy;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.DiscardReason;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.NativePSTopViewType;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessConfigure;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessResourceConfigure;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS306S0300000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class BizAdMsgPanelViewManager implements InterfaceC1597720rZP {
    public final DataCenter a;
    public final ViewGroup b;
    public final String c;
    public LinkedList<BusinessConfigure> d;
    public final CompositeDisposable e;
    public boolean f;
    public final Lazy<BusinessMsgView> g;
    public final Lazy h;
    public final AObjectS169S0100000_32 i;
    public int j;
    public final ViewTreeObserverOnGlobalLayoutListenerC1602620rhJ k;
    public InterfaceC1597590rZC l;

    @Override // X.InterfaceC1597720rZP
    public final String getId() {
        return this.c;
    }

    public final BusinessMsgView LJII() {
        return (BusinessMsgView) this.h.getValue();
    }

    public final void LJIIIZ() {
        this.j = -1;
        ViewTreeObserver viewTreeObserver = this.b.getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.k);
        }
    }

    @Override // X.InterfaceC1597720rZP
    public final void onUnload() {
        InterfaceC1162204Zt<MutableLiveData<Boolean>> interfaceC1162204ZtJ5;
        MutableLiveData<Boolean> value;
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.a, null);
        if (c07jvLJIJI != null && (interfaceC1162204ZtJ5 = c07jvLJIJI.j5()) != null && (value = interfaceC1162204ZtJ5.getValue()) != null) {
            value.removeObserver(this.i);
        }
        this.d = null;
        this.e.dispose();
        if (this.g.isInitialized()) {
            LJII().LIZJ(new ALambdaS863S0100000_32(this, 125), false);
        }
        this.f = false;
    }

    public final void LJIIIIZZ() {
        BusinessResourceConfigure businessResourceConfigure;
        InterfaceC1773006qD interfaceC1773006qDLJIIJ;
        InterfaceC1702406ep<C0APP> interfaceC1702406epLJJJJ;
        C0APP value;
        LinkedList<BusinessConfigure> linkedList = null;
        if (this.d == null) {
            C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.a, null);
            if (c07jvLJIJI != null && (interfaceC1702406epLJJJJ = c07jvLJIJI.LJJJJ()) != null && (value = interfaceC1702406epLJJJJ.getValue()) != null) {
                linkedList = value.LIZIZ;
            }
            this.d = linkedList;
        }
        LinkedList<BusinessConfigure> linkedList2 = this.d;
        if (linkedList2 != null && !linkedList2.isEmpty() && !this.f) {
            try {
                LinkedList<BusinessConfigure> linkedList3 = this.d;
                if (linkedList3 != null) {
                    BusinessConfigure businessConfigureRemoveFirst = linkedList3.removeFirst();
                    if (businessConfigureRemoveFirst != null && (businessResourceConfigure = businessConfigureRemoveFirst.resourceConfig) != null && businessResourceConfigure.barrageConfig != null) {
                        String currentUserId = C1696306dq.LIZ().getCurrentUserId();
                        InterfaceC1773006qD interfaceC1773006qDLJIIJ2 = C1756906nc.LJIIJ();
                        if ((interfaceC1773006qDLJIIJ2 != null && interfaceC1773006qDLJIIJ2.LIZ(businessConfigureRemoveFirst)) || ((interfaceC1773006qDLJIIJ = C1756906nc.LJIIJ()) != null && !interfaceC1773006qDLJIIJ.LIZIZ(businessConfigureRemoveFirst, currentUserId))) {
                            LJIIIIZZ();
                            return;
                        }
                        InterfaceC1597590rZC interfaceC1597590rZC = this.l;
                        if (interfaceC1597590rZC != null) {
                            interfaceC1597590rZC.LIZIZ(new BizAdMsgTopView(this, businessConfigureRemoveFirst));
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vs_2.mes.biz12", "pulbizd", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("try get next show msg fail, ");
                sb.append(e.getMessage());
                ALogger.i("BusinessConfigure", StringBuilderCache.release(sb));
            }
        }
    }

    public final class BizAdMsgTopView extends AbstractC1597600rZD<BusinessConfigure> {
        public final BusinessConfigure LJIILIIL;
        public final /* synthetic */ BizAdMsgPanelViewManager LJIILJJIL;

        @Override // X.InterfaceC1597630rZG
        public final CleanStrategy LIZ(InterfaceC1597590rZC container) {
            Intrinsics.checkNotNullParameter(container, "container");
            this.LJIILJJIL.LJIIIZ();
            return CleanStrategy.REMOVE_VIEWS;
        }

        @Override // X.InterfaceC1597630rZG
        public final void LIZIZ(DiscardReason reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            BizAdMsgPanelViewManager bizAdMsgPanelViewManager = this.LJIILJJIL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("discard by ");
            sb.append(reason);
            String strRelease = StringBuilderCache.release(sb);
            bizAdMsgPanelViewManager.getClass();
            ALogger.w("BizAdMsgPannelView", strRelease);
            this.LJIILJJIL.LJIIIZ();
        }

        @Override // X.InterfaceC1597630rZG
        public final void LJII(InterfaceC1597590rZC container) {
            ViewGroup viewGroup;
            Intrinsics.checkNotNullParameter(container, "container");
            ViewParent parent = this.LJIILJJIL.LJII().getParent();
            Long lValueOf = null;
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.LJIILJJIL.LJII());
            }
            container.LIZLLL(this, this.LJIILJJIL.LJII(), new ViewGroup.LayoutParams(-1, -1));
            BusinessResourceConfigure businessResourceConfigure = this.LJIILIIL.resourceConfig;
            if (businessResourceConfigure != null && businessResourceConfigure.barrageConfig != null) {
                this.LJIILJJIL.LJII().LIZIZ(this.LJIILIIL, "business_info_portrait");
                BizAdMsgPanelViewManager bizAdMsgPanelViewManager = this.LJIILJJIL;
                BusinessMsgView businessMsgViewLJII = bizAdMsgPanelViewManager.LJII();
                BusinessResourceConfigure businessResourceConfigure2 = this.LJIILIIL.resourceConfig;
                if (businessResourceConfigure2 != null) {
                    lValueOf = Long.valueOf(businessResourceConfigure2.resourceId);
                }
                boolean z = true;
                if (!businessMsgViewLJII.LJ(String.valueOf(lValueOf), new ALambdaS306S0300000_32(this.LJIILJJIL, this, container, 14))) {
                    z = false;
                }
                bizAdMsgPanelViewManager.f = z;
            }
        }

        @Override // X.InterfaceC1597630rZG
        public final CleanStrategy LJIIL(InterfaceC1597590rZC container, InterfaceC1597630rZG interfaceC1597630rZG) {
            Intrinsics.checkNotNullParameter(container, "container");
            this.LJIILJJIL.getClass();
            ALogger.w("BizAdMsgPannelView", "interrupted");
            this.LJIILJJIL.LJII().LIZJ(new ALambdaS863S0100000_32(this.LJIILJJIL, 123), false);
            this.LJIILJJIL.f = false;
            return CleanStrategy.REMOVE_VIEWS;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /* JADX WARN: Multi-variable type inference failed */
        public BizAdMsgTopView(BizAdMsgPanelViewManager bizAdMsgPanelViewManager, BusinessConfigure nextShowMsg) {
            Intrinsics.checkNotNullParameter(nextShowMsg, "nextShowMsg");
            this.LJIILJJIL = bizAdMsgPanelViewManager;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("_bizad_");
            sb.append(System.currentTimeMillis());
            sb.append(nextShowMsg.businessId);
            long j = 0;
            ConflictStrategy conflictStrategy = ConflictStrategy.QUEUE;
            super(StringBuilderCache.release(sb), NativePSTopViewType.BusinessMsg, j, 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, j, conflictStrategy, conflictStrategy, ConflictStrategy.INTERRUPT, 0 == true ? 1 : 0, null, nextShowMsg, 3072);
            this.LJIILIIL = nextShowMsg;
        }
    }

    @Override // X.InterfaceC1597720rZP
    public final void LIZIZ(InterfaceC1597590rZC container) {
        InterfaceC1162204Zt<MutableLiveData<Boolean>> interfaceC1162204ZtJ5;
        MutableLiveData<Boolean> value;
        Intrinsics.checkNotNullParameter(container, "container");
        this.l = container;
        LJIIIIZZ();
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.a, null);
        if (c07jvLJIJI != null && (interfaceC1162204ZtJ5 = c07jvLJIJI.j5()) != null && (value = interfaceC1162204ZtJ5.getValue()) != null) {
            value.observeForever(this.i);
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0rhJ] */
    public BizAdMsgPanelViewManager(Context context, ViewGroup rootView, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = dataCenter;
        this.b = rootView;
        this.c = "BizAdMsgPanelViewManager";
        this.e = new CompositeDisposable();
        Lazy<BusinessMsgView> lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 124));
        this.g = lazy;
        this.h = lazy;
        this.i = new AObjectS169S0100000_32(this, 9);
        this.j = -1;
        this.k = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0rhJ
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                BizAdMsgPanelViewManager bizAdMsgPanelViewManager = this.a;
                if (bizAdMsgPanelViewManager.j > 0 && bizAdMsgPanelViewManager.b.getWidth() > this.a.j + C1621630sBy.LIZJ(5.0f)) {
                    this.a.LJII().e.cancelMarquee();
                }
            }
        };
    }
}
