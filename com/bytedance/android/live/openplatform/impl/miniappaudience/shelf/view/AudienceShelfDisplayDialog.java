package com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.view;

import X.AbstractC1461890o2K;
import X.C0QS7;
import X.C0XF0;
import X.C1439540nSH;
import X.C1461940o2P;
import X.C1469280oEF;
import X.C1469960oFL;
import X.C1469970oFM;
import X.C1470150oFe;
import X.C1470590oGM;
import X.C1470830oGk;
import X.C1470860oGn;
import X.C1471000oH1;
import X.C1471010oH2;
import X.C1471030oH4;
import X.C1471540oHt;
import X.C18567078w;
import X.C1887107Ko;
import X.C2166708Uc;
import X.C23532093v;
import X.C2398201Inf;
import X.C268930AZc;
import X.C849740XEz;
import X.InterfaceC1162704Zy;
import X.InterfaceC1470050oFU;
import X.InterfaceC2156608Qf;
import X.InterfaceC2398221Inh;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS67S0100000_30;
import Y.AObjectS167S0100000_30;
import Y.ASListenerS20S0100000_30;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.openplatform.api.constant.MountedMiniAppSource;
import com.bytedance.android.live.openplatform.api.model.shelf.MicroAppLabel;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformAudienceServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.miniappaudience.applog.AudienceMiniAppAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.launch.AudienceLaunchContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.AudienceShelfInfoService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.view.AudienceShelfDisplayDialog;
import com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.viewmodel.AudienceShelfDisplayViewModel;
import com.bytedance.android.live.openplatform.impl.miniappcommon.context.MiniAppContext;
import com.bytedance.android.live.openplatform.impl.miniappcommon.context.OnMiniAppLifecycleChangeListener;
import com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonShelfDisplayDialog;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.HostAppMonitorService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public class AudienceShelfDisplayDialog extends CommonShelfDisplayDialog<AudienceShelfDisplayViewModel> {
    public static final C1471030oH4 Companion = new Object() { // from class: X.0oH4
    };
    public InterfaceC1470050oFU miniAppAudienceService;
    public OpenPlatformContext openPlatformContext;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public boolean isFirstIn = true;
    public List<ShelfCardInfo> visibleCardInfoList = new ArrayList();
    public int preFirstVisiblePosition = -1;
    public int preLastVisiblePosition = -1;
    public final C1471540oHt labelListAdapter = new C1471540oHt(new ArrayList());
    public final C1470150oFe shelfItemCallback = new C0QS7() { // from class: X.0oFe
        @Override // X.C0QS7
        public final void LIZ(C1470830oGk cardInfo, MountedMiniAppSource source, boolean z) {
            String str;
            Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
            Intrinsics.checkNotNullParameter(source, "source");
            if (source == MountedMiniAppSource.ShelfPageCardActionButton) {
                str = "view";
            } else {
                str = "card";
            }
            OpenPlatformContext openPlatformContext = this.LIZ.openPlatformContext;
            if (openPlatformContext != null) {
                ((AudienceMiniAppAppLogContextService) openPlatformContext.LIZIZ(AudienceMiniAppAppLogContextService.class)).reportMpLiveLinkShelfCardClick(cardInfo.a, str, z, this.LIZ.isSecurityDeposit());
            }
            OpenPlatformContext openPlatformContext2 = this.LIZ.openPlatformContext;
            if (openPlatformContext2 != null) {
                ((AudienceLaunchContextService) openPlatformContext2.LIZIZ(AudienceLaunchContextService.class)).openMiniApp(source, cardInfo.a);
            }
            OpenPlatformContext openPlatformContext3 = this.LIZ.openPlatformContext;
            if (openPlatformContext3 != null) {
                ((AudienceShelfInfoService) openPlatformContext3.LIZIZ(AudienceShelfInfoService.class)).LJIIJ(3, cardInfo.getCardId());
            }
        }
    };
    public final C2398201Inf shelfState = new C2398201Inf(new InterfaceC2398221Inh() { // from class: X.0oFR
        @Override // X.InterfaceC2398221Inh
        public final void LIZ() {
            OpenPlatformContext openPlatformContext = this.LIZ.openPlatformContext;
            if (openPlatformContext != null) {
                ((AudienceMiniAppAppLogContextService) openPlatformContext.LIZIZ(AudienceMiniAppAppLogContextService.class)).reportMpLiveLinkShelfShow(this.LIZ.isSecurityDeposit());
            }
        }

        @Override // X.InterfaceC2398221Inh
        public final void LIZIZ(long j, long j2) {
            OpenPlatformContext openPlatformContext = this.LIZ.openPlatformContext;
            if (openPlatformContext != null) {
                ((AudienceMiniAppAppLogContextService) openPlatformContext.LIZIZ(AudienceMiniAppAppLogContextService.class)).reportMpLiveLinkShelfStayTime(j, j2);
            }
        }
    });
    public final C18567078w appLifecycleChangeListener = new C18567078w() { // from class: X.0oGu
        @Override // X.C18567078w, X.InterfaceC1269100j1N
        public final void LJ(boolean z, boolean z2) {
            if (z) {
                C268930AZc.LIZJ("AudienceShelfDisplayDialog", "transit event EnterBackground, caused by app enter background");
                this.a.shelfState.LIZ(C1471000oH1.LIZ);
                return;
            }
            C268930AZc.LIZJ("AudienceShelfDisplayDialog", "transit event EnterForeground, caused by app enter foreground");
            this.a.shelfState.LIZ(C1471010oH2.LIZ);
            AudienceShelfDisplayDialog audienceShelfDisplayDialog = this.a;
            Iterator<T> it = audienceShelfDisplayDialog.visibleCardInfoList.iterator();
            while (it.hasNext()) {
                audienceShelfDisplayDialog.doReportShelfCardShow((ShelfCardInfo) it.next());
            }
        }
    };
    public final OnMiniAppLifecycleChangeListener miniAppLifecycleChangeListener = new OnMiniAppLifecycleChangeListener() { // from class: X.0oGx
        @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.context.OnMiniAppLifecycleChangeListener
        public final void LIZIZ() {
        }

        @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.context.OnMiniAppLifecycleChangeListener
        public final void LIZLLL() {
        }

        @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.context.OnMiniAppLifecycleChangeListener
        public final void LIZ() {
            C268930AZc.LIZJ("AudienceShelfDisplayDialog", "transit event OpenMiniApp, caused by open miniapp");
            this.LIZ.shelfState.LIZ(C1471020oH3.LIZ);
        }

        @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.context.OnMiniAppLifecycleChangeListener
        public final void LIZJ() {
            C268930AZc.LIZJ("AudienceShelfDisplayDialog", "transit event CloseMiniApp, caused by close miniapp");
            this.LIZ.shelfState.LIZ(C1470990oH0.LIZ);
        }
    };

    public final InterfaceC1470050oFU getMiniAppAudienceService() {
        return this.miniAppAudienceService;
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonShelfDisplayDialog
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonShelfDisplayDialog
    public AudienceShelfDisplayViewModel initViewModel() {
        return (AudienceShelfDisplayViewModel) ViewModelProviders.of(this).get(AudienceShelfDisplayViewModel.class);
    }

    private final void reportLiveMpMountPageShow() {
        boolean z;
        OpenPlatformContext openPlatformContext = this.openPlatformContext;
        int i = 1;
        if (openPlatformContext != null && openPlatformContext.LJ()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2;
        }
        C1439540nSH.LIZLLL(2, i, 5, "", "");
    }

    public final boolean isSecurityDeposit() {
        boolean z;
        List<MicroAppLabel> list;
        ShelfMicroAppInfo value = getShelfDisplayViewModel().b.getValue();
        if (value != null && (list = value.f) != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    private final void initTitleBar() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getTopView(), new ACListenerS67S0100000_30(this, 43));
        ((ListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getTopView(), R.id.k7k)).setAdapter((ListAdapter) this.labelListAdapter);
        getShelfDisplayViewModel().b.observe(this, new AObjectS167S0100000_30(this, 64));
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonShelfDisplayDialog
    public int getFixedHeight() {
        C1470590oGM c1470590oGM = C1470590oGM.LIZ;
        int iLJIILL = c1470590oGM.getValue().LJIILL();
        if (iLJIILL != 1) {
            if (iLJIILL == 2) {
                AbstractC1461890o2K.d.getClass();
                if (!C1469960oFL.LIZLLL(C1461940o2P.LIZIZ())) {
                    return 0;
                }
            } else {
                return 0;
            }
        }
        return UtilityKotlinExtentionsKt.LJIIJ(c1470590oGM.getValue().LJIIZILJ());
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonShelfDisplayDialog
    public void initView() {
        super.initView();
        getRootView().setBackgroundResource(R.drawable.__res_0x7f0865c1);
        initTitleBar();
        initListView();
        TimonTransmit.android_view_View_post(_$_findCachedViewById(R.id.x7e), new Runnable() { // from class: X.0oGv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                OpenPlatformContext openPlatformContextLIZ;
                InterfaceC1470050oFU miniAppAudienceService = this.a.getMiniAppAudienceService();
                if (miniAppAudienceService != null && (openPlatformContextLIZ = miniAppAudienceService.LIZ()) != null) {
                    openPlatformContextLIZ.LIZIZ(C1470070oFW.class);
                    C1470070oFW.LJIIIZ(false);
                }
            }
        });
        reportLiveMpMountPageShow();
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonShelfDisplayDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        MiniAppContext miniAppContext;
        super.onDestroyView();
        OpenPlatformContext openPlatformContext = this.openPlatformContext;
        if ((openPlatformContext instanceof MiniAppContext) && (miniAppContext = (MiniAppContext) openPlatformContext) != null) {
            OnMiniAppLifecycleChangeListener listener = this.miniAppLifecycleChangeListener;
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((ArrayList) miniAppContext.l).remove(listener);
        }
        Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
        C1887107Ko.LIZ().LIZIZ(this.appLifecycleChangeListener);
        C268930AZc.LIZJ("AudienceShelfDisplayDialog", "transit event EnterBackground, caused by close shelf");
        this.shelfState.LIZ(C1471000oH1.LIZ);
        _$_clearFindViewByIdCache();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0oGl] */
    private final void initListView() {
        getShelfDisplayViewModel().c.observe(this, new AObjectS167S0100000_30(this, 61));
        getShelfDisplayViewModel().h.observe(this, new AObjectS167S0100000_30(this, 62));
        getShelfDisplayViewModel().d.observe(this, new AObjectS167S0100000_30(this, 63));
        C849740XEz shelfDisplayAdapter = getShelfDisplayAdapter();
        final ?? r0 = new InterfaceC2156608Qf() { // from class: X.0oGl
            @Override // X.InterfaceC2156608Qf
            public final void LIZIZ(C23532093v privateMsgEntranceInfo) {
                Intrinsics.checkNotNullParameter(privateMsgEntranceInfo, "privateMsgEntranceInfo");
                AudienceShelfDisplayViewModel shelfDisplayViewModel = this.LIZ.getShelfDisplayViewModel();
                shelfDisplayViewModel.getClass();
                InterfaceC1470050oFU interfaceC1470050oFU = shelfDisplayViewModel.f;
                if (interfaceC1470050oFU == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("miniAppAudienceService");
                    interfaceC1470050oFU = null;
                }
                OpenPlatformContext openPlatformContextLIZ = interfaceC1470050oFU.LIZ();
                if (openPlatformContextLIZ != null) {
                    ((AudienceMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AudienceMiniAppAppLogContextService.class)).reportMpImAuthPushEntryShow(privateMsgEntranceInfo);
                }
            }

            @Override // X.InterfaceC2156608Qf
            public final void LIZ(C23532093v privateMsgEntranceInfo) {
                Intrinsics.checkNotNullParameter(privateMsgEntranceInfo, "privateMsgEntranceInfo");
                AudienceShelfDisplayViewModel shelfDisplayViewModel = this.LIZ.getShelfDisplayViewModel();
                Context context = this.LIZ.getContext();
                String strLJI = privateMsgEntranceInfo.LJI();
                shelfDisplayViewModel.getClass();
                ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).actionHandler().handle(context, strLJI);
                AudienceShelfDisplayViewModel shelfDisplayViewModel2 = this.LIZ.getShelfDisplayViewModel();
                shelfDisplayViewModel2.getClass();
                InterfaceC1470050oFU interfaceC1470050oFU = shelfDisplayViewModel2.f;
                if (interfaceC1470050oFU == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("miniAppAudienceService");
                    interfaceC1470050oFU = null;
                }
                OpenPlatformContext openPlatformContextLIZ = interfaceC1470050oFU.LIZ();
                if (openPlatformContextLIZ != null) {
                    ((AudienceMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AudienceMiniAppAppLogContextService.class)).reportMpImAuthPushEntryClick(privateMsgEntranceInfo);
                }
            }
        };
        shelfDisplayAdapter.LLLLJI(C23532093v.class, new C0XF0<C23532093v, C2166708Uc>(r0) { // from class: X.08Ud
            public final InterfaceC2156608Qf b;

            {
                Intrinsics.checkNotNullParameter(r0, "callback");
                this.b = r0;
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3f76, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C2166708Uc(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C23532093v c23532093v) {
                C2166708Uc vh = (C2166708Uc) viewHolder;
                C23532093v privateMsgEntranceInfo = c23532093v;
                Intrinsics.checkNotNullParameter(vh, "vh");
                Intrinsics.checkNotNullParameter(privateMsgEntranceInfo, "privateMsgEntranceInfo");
                vh.getClass();
                HSImageView hSImageView = vh.b;
                String strLIZ = privateMsgEntranceInfo.LIZ();
                String str = "";
                if (strLIZ == null) {
                    strLIZ = "";
                }
                ImageLoader.LJIIJ(hSImageView, strLIZ);
                HSImageView hSImageView2 = vh.c;
                String strLJFF = privateMsgEntranceInfo.LJFF();
                if (strLJFF != null) {
                    str = strLJFF;
                }
                ImageLoader.LJIIJ(hSImageView2, str);
                vh.d.setText(privateMsgEntranceInfo.LJII());
                vh.e.setText(privateMsgEntranceInfo.LIZJ());
                vh.f.setText(privateMsgEntranceInfo.LIZLLL());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(vh.f, new ACListenerS18S0200000_4(vh, privateMsgEntranceInfo, 22));
                vh.a.LIZIZ(privateMsgEntranceInfo);
            }
        });
        C849740XEz shelfDisplayAdapter2 = getShelfDisplayAdapter();
        final C1470150oFe c1470150oFe = this.shelfItemCallback;
        shelfDisplayAdapter2.LLLLJI(C1470830oGk.class, new C0XF0<C1470830oGk, C1470860oGn>(c1470150oFe) { // from class: X.0oGo
            public final C0QS7 b;

            {
                Intrinsics.checkNotNullParameter(c1470150oFe, "callback");
                this.b = c1470150oFe;
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3f79, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C1470860oGn(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
            }

            /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
            @Override // X.C0XF0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(androidx.recyclerview.widget.RecyclerView.ViewHolder r6, X.C1470830oGk r7) {
                /*
                    r5 = this;
                    X.0oGn r6 = (X.C1470860oGn) r6
                    X.0oGk r7 = (X.C1470830oGk) r7
                    java.lang.String r0 = "vh"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.String r0 = "cardInfo"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    r6.getClass()
                    r6.p2(r7)
                    long r3 = r7.getStatus()
                    r1 = 1
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    r1 = 1
                    if (r0 != 0) goto L78
                    X.0o2P r0 = X.AbstractC1461890o2K.d
                    r0.getClass()
                    com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo r0 = X.C1461940o2P.LIZIZ()
                    if (r0 == 0) goto L78
                    java.util.List<com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo> r0 = r0.b
                    if (r0 == 0) goto L78
                    int r0 = r0.size()
                    if (r0 <= r1) goto L78
                    r3 = 1
                    android.view.View r1 = r6.itemView
                    r0 = 2131256212(0x7f086394, float:1.8129205E38)
                    r1.setBackgroundResource(r0)
                L3d:
                    android.view.View r2 = r6.itemView
                    Y.ACListenerS4S0210000_16 r1 = new Y.ACListenerS4S0210000_16
                    r0 = 3
                    r1.<init>(r6, r7, r3, r0)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
                    android.widget.Button r2 = r6.f
                    com.bytedance.android.live.openplatform.api.model.shelf.ProductInfo r0 = r7.getProductInfo()
                    r1 = 0
                    if (r0 == 0) goto L70
                    java.lang.String r0 = r0.g
                    if (r0 == 0) goto L70
                    boolean r0 = kotlin.text.StringsKt.isBlank(r0)
                    if (r0 != 0) goto L70
                    com.bytedance.android.live.openplatform.api.model.shelf.ProductInfo r0 = r7.getProductInfo()
                    if (r0 == 0) goto L63
                    java.lang.String r1 = r0.g
                L63:
                    r2.setText(r1)
                    Y.ACListenerS4S0210000_16 r1 = new Y.ACListenerS4S0210000_16
                    r0 = 4
                    r1.<init>(r6, r7, r3, r0)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
                    return
                L70:
                    r0 = 2131863218(0x7f11a6b2, float:1.936036E38)
                    java.lang.String r1 = X.C1621630sBy.LJJIII(r0)
                    goto L63
                L78:
                    r3 = 0
                    android.view.View r1 = r6.itemView
                    r0 = 2131256211(0x7f086393, float:1.8129203E38)
                    r1.setBackgroundResource(r0)
                    goto L3d
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1470870oGo.LIZIZ(androidx.recyclerview.widget.RecyclerView$ViewHolder, java.lang.Object):void");
            }
        });
        ((RecyclerView) _$_findCachedViewById(R.id.x7e)).addOnScrollListener(new ASListenerS20S0100000_30(this, 6));
    }

    public final void setMiniAppAudienceService(InterfaceC1470050oFU interfaceC1470050oFU) {
        this.miniAppAudienceService = interfaceC1470050oFU;
    }

    public final void notifyVisibleCardInfoListChange(final List<ShelfCardInfo> list) {
        TimonTransmit.android_view_View_post(_$_findCachedViewById(R.id.x7e), new Runnable() { // from class: X.0oGw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AudienceShelfDisplayDialog audienceShelfDisplayDialog = this.a;
                if (audienceShelfDisplayDialog.isFirstIn) {
                    View view_$_findCachedViewById = audienceShelfDisplayDialog._$_findCachedViewById(R.id.x7e);
                    final AudienceShelfDisplayDialog audienceShelfDisplayDialog2 = this.a;
                    final List<ShelfCardInfo> list2 = list;
                    TimonTransmit.android_view_View_post(view_$_findCachedViewById, new Runnable() { // from class: X.0oGy
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            audienceShelfDisplayDialog2.doNotifyVisibleCardInfoListChange(list2);
                        }
                    });
                } else {
                    audienceShelfDisplayDialog.doNotifyVisibleCardInfoListChange(list);
                }
                this.a.isFirstIn = false;
            }
        });
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonShelfDisplayDialog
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

    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonShelfDisplayDialog
    public View inflateTopView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._01__res_0x7f0aafed);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d3f87);
        View viewInflate = viewStub.inflate();
        Intrinsics.checkNotNull(viewInflate);
        int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(60);
        Intrinsics.checkNotNullParameter(viewInflate, "<this>");
        viewInflate.getLayoutParams().height = iLJIIJ;
        viewInflate.requestLayout();
        return viewInflate;
    }

    public final void doReportShelfCardShow(ShelfCardInfo shelfCardInfo) {
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        List<ShelfCardInfo> list;
        List<ShelfCardInfo> value2;
        OpenPlatformContext openPlatformContext = this.openPlatformContext;
        if (openPlatformContext != null) {
            AudienceMiniAppAppLogContextService audienceMiniAppAppLogContextService = (AudienceMiniAppAppLogContextService) openPlatformContext.LIZIZ(AudienceMiniAppAppLogContextService.class);
            AudienceShelfDisplayViewModel shelfDisplayViewModel = getShelfDisplayViewModel();
            shelfDisplayViewModel.getClass();
            Intrinsics.checkNotNullParameter(shelfCardInfo, "shelfCardInfo");
            boolean z = false;
            if (shelfCardInfo.getStatus() == 1) {
                AbstractC1461890o2K.d.getClass();
                AbstractC1461890o2K abstractC1461890o2KLIZ = C1461940o2P.LIZ();
                if (abstractC1461890o2KLIZ != null && (interfaceC1162704ZyZk1 = abstractC1461890o2KLIZ.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null && (list = value.b) != null && list.size() > 1 && C1469970oFM.LIZ(shelfCardInfo.getCardId()) != 1 && (value2 = shelfDisplayViewModel.c.getValue()) != null && value2.get(0) == shelfCardInfo) {
                    z = true;
                }
            }
            audienceMiniAppAppLogContextService.reportMpLiveLinkShelfCardShow(shelfCardInfo, z, isSecurityDeposit());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0070, code lost:
    
        doReportShelfCardShow(((X.C1470830oGk) r10).a);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void doNotifyVisibleCardInfoListChange(java.util.List<com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo> r13) {
        /*
            r12 = this;
            r2 = 2131402173(0x7f0a9dbd, float:1.8425249E38)
            android.view.View r0 = r12._$_findCachedViewById(r2)
            androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r0.getLayoutManager()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.recyclerview.widget.LinearLayoutManager r0 = (androidx.recyclerview.widget.LinearLayoutManager) r0
            int r5 = r0.findFirstVisibleItemPosition()
            android.view.View r0 = r12._$_findCachedViewById(r2)
            androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r0.getLayoutManager()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.recyclerview.widget.LinearLayoutManager r0 = (androidx.recyclerview.widget.LinearLayoutManager) r0
            int r4 = r0.findLastVisibleItemPosition()
            com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.viewmodel.CommonShelfDisplayViewModel r0 = r12.getShelfDisplayViewModel()
            androidx.lifecycle.MutableLiveData<java.util.List<java.lang.Object>> r0 = r0.d
            java.lang.Object r8 = r0.getValue()
            java.util.List r8 = (java.util.List) r8
            if (r8 == 0) goto La7
            int r0 = r8.size()
            if (r4 >= r0) goto La7
            if (r5 > r4) goto L7c
            r9 = r5
        L42:
            java.lang.Object r10 = r8.get(r9)
            boolean r0 = r10 instanceof X.C1470830oGk
            if (r0 == 0) goto L77
            java.util.List<com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo> r0 = r12.visibleCardInfoList
            java.util.Iterator r11 = r0.iterator()
        L50:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L70
            java.lang.Object r3 = r11.next()
            r0 = r3
            com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo r0 = (com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo) r0
            long r6 = r0.getCardId()
            r0 = r10
            X.0oGk r0 = (X.C1470830oGk) r0
            com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo r0 = r0.a
            long r1 = r0.getCardId()
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 != 0) goto L50
            if (r3 != 0) goto L77
        L70:
            X.0oGk r10 = (X.C1470830oGk) r10
            com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo r0 = r10.a
            r12.doReportShelfCardShow(r0)
        L77:
            if (r9 == r4) goto L7c
            int r9 = r9 + 1
            goto L42
        L7c:
            java.util.List<com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo> r0 = r12.visibleCardInfoList
            r0.clear()
            int r0 = r4 + 1
            java.util.List r0 = r8.subList(r5, r0)
            java.util.Iterator r3 = r0.iterator()
        L8b:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto La3
            java.lang.Object r2 = r3.next()
            boolean r0 = r2 instanceof X.C1470830oGk
            if (r0 == 0) goto L8b
            java.util.List<com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo> r1 = r12.visibleCardInfoList
            X.0oGk r2 = (X.C1470830oGk) r2
            com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo r0 = r2.a
            r1.add(r0)
            goto L8b
        La3:
            r12.preFirstVisiblePosition = r5
            r12.preLastVisiblePosition = r4
        La7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.view.AudienceShelfDisplayDialog.doNotifyVisibleCardInfoListChange(java.util.List):void");
    }

    public final void onRecyclerViewScrolled(int i) {
        int i2;
        RecyclerView.LayoutManager layoutManager = ((RecyclerView) _$_findCachedViewById(R.id.x7e)).getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
        RecyclerView.LayoutManager layoutManager2 = ((RecyclerView) _$_findCachedViewById(R.id.x7e)).getLayoutManager();
        Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager2).findLastVisibleItemPosition();
        List<Object> value = getShelfDisplayViewModel().d.getValue();
        if (value != null && iFindLastVisibleItemPosition < value.size()) {
            if (i > 0) {
                int i3 = this.preLastVisiblePosition;
                if (i3 >= 0 && (i2 = i3 + 1) <= iFindLastVisibleItemPosition) {
                    while (true) {
                        Object obj = value.get(i2);
                        if (obj instanceof C1470830oGk) {
                            doReportShelfCardShow(((C1470830oGk) obj).a);
                        }
                        if (i2 == iFindLastVisibleItemPosition) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            } else if (i < 0) {
                int i4 = this.preFirstVisiblePosition;
                for (int i5 = iFindFirstVisibleItemPosition; i5 < i4; i5++) {
                    Object obj2 = value.get(i5);
                    if (obj2 instanceof C1470830oGk) {
                        doReportShelfCardShow(((C1470830oGk) obj2).a);
                    }
                }
            }
            this.visibleCardInfoList.clear();
            for (Object obj3 : value.subList(iFindFirstVisibleItemPosition, iFindLastVisibleItemPosition + 1)) {
                if (obj3 instanceof C1470830oGk) {
                    this.visibleCardInfoList.add(((C1470830oGk) obj3).a);
                }
            }
            this.preFirstVisiblePosition = iFindFirstVisibleItemPosition;
            this.preLastVisiblePosition = iFindLastVisibleItemPosition;
        }
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonShelfDisplayDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        MiniAppContext miniAppContext;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        OpenPlatformAudienceServiceImpl.Companion.getClass();
        C1469280oEF c1469280oEF = (C1469280oEF) OpenPlatformAudienceServiceImpl.diComponent;
        c1469280oEF.getClass();
        setMiniAppAudienceService(c1469280oEF.LIZ.LIZLLL.get());
        InterfaceC1470050oFU interfaceC1470050oFU = this.miniAppAudienceService;
        OpenPlatformContext openPlatformContextLIZ = null;
        if (interfaceC1470050oFU != null) {
            openPlatformContextLIZ = interfaceC1470050oFU.LIZ();
        }
        this.openPlatformContext = openPlatformContextLIZ;
        if ((openPlatformContextLIZ instanceof MiniAppContext) && (miniAppContext = (MiniAppContext) openPlatformContextLIZ) != null) {
            OnMiniAppLifecycleChangeListener listener = this.miniAppLifecycleChangeListener;
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((ArrayList) miniAppContext.l).add(listener);
        }
        C268930AZc.LIZJ("AudienceShelfDisplayDialog", "transit event EnterForeground, caused by open shelf");
        this.shelfState.LIZ(C1471010oH2.LIZ);
        Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
        C1887107Ko.LIZ().LIZ(this.appLifecycleChangeListener);
    }
}
