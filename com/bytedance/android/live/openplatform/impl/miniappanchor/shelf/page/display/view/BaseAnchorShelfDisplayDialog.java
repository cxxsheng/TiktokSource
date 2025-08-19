package com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.display.view;

import X.AbstractC1471070oH8;
import X.C0XF0;
import X.C1439540nSH;
import X.C1461930o2O;
import X.C1462200o2p;
import X.C1469280oEF;
import X.C1469690oEu;
import X.C1470590oGM;
import X.C1471660oI5;
import X.C1471680oI7;
import X.C1471730oIC;
import X.C1473780oLV;
import X.C1621630sBy;
import X.C268930AZc;
import X.C289910BHu;
import X.C297850BfA;
import X.C304930Bqa;
import X.C470430IQc;
import X.InterfaceC1162704Zy;
import X.InterfaceC1469380oEP;
import X.InterfaceC1473810oLY;
import X.InterfaceC2168108Uq;
import X.InterfaceC2168208Ur;
import X.InterfaceC652690Pc8;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS67S0100000_30;
import Y.AObjectS167S0100000_30;
import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.bubble.LiveBubbleView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.api.utils.SchemaInfo;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformAnchorServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.view.OpenPlatformTitleBar;
import com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincard.AnchorExplainCardContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.display.view.trade.AnchorShelfDisplayTradeLayout;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.display.viewmodel.BaseAnchorShelfDisplayViewModel;
import com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonShelfDisplayDialog;
import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public abstract class BaseAnchorShelfDisplayDialog extends CommonShelfDisplayDialog<BaseAnchorShelfDisplayViewModel> implements InterfaceC2168208Ur, InterfaceC2168108Uq, Observer<KVData> {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public InterfaceC1469380oEP miniAppAnchorService;
    public C1473780oLV<Object> scrollReporter;
    public long startShowTime;

    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonShelfDisplayDialog
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonShelfDisplayDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        tryReportAnchorShelfDisplayDialogShowDuration();
    }

    public final InterfaceC1469380oEP getMiniAppAnchorService() {
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            return interfaceC1469380oEP;
        }
        Intrinsics.throwUninitializedPropertyAccessException("miniAppAnchorService");
        return null;
    }

    private final void reportLiveMpMountPageShow() {
        boolean z;
        OpenPlatformContext openPlatformContextLIZ = getMiniAppAnchorService().LIZ();
        int i = 1;
        if (openPlatformContextLIZ != null && openPlatformContextLIZ.LJ()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2;
        }
        C1439540nSH.LIZLLL(2, i, 4, "", "");
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonShelfDisplayDialog
    public int getFixedHeight() {
        return UtilityKotlinExtentionsKt.LJIIJ(C1470590oGM.LIZ.getValue().LJIIZILJ());
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        ActivityUtil.LIZ.getClass();
        if (Intrinsics.areEqual(ActivityUtil.LIZLLL(), getContext())) {
            this.startShowTime = SystemClock.uptimeMillis();
        }
    }

    public BaseAnchorShelfDisplayDialog() {
        OpenPlatformAnchorServiceImpl.Companion.getClass();
        setMiniAppAnchorService(((C1469280oEF) OpenPlatformAnchorServiceImpl.diComponent).LIZ().LIZ.LIZIZ.get());
    }

    public void initListView() {
        getShelfDisplayAdapter().LLLLJI(C470430IQc.class, new C0XF0<C470430IQc, C1471730oIC>() { // from class: X.0oIA
            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C470430IQc c470430IQc) throws Throwable {
                C1471730oIC vh = (C1471730oIC) viewHolder;
                C470430IQc unitList = c470430IQc;
                Intrinsics.checkNotNullParameter(vh, "vh");
                Intrinsics.checkNotNullParameter(unitList, "unitList");
                vh.getClass();
                vh.a.LIZ(unitList, vh.b);
            }

            /* JADX WARN: Type inference failed for: r0v4, types: [X.0oIH] */
            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3f74, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.display.view.trade.AnchorShelfDisplayTradeLayout");
                return new C1471730oIC((AnchorShelfDisplayTradeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new InterfaceC1478440oT1() { // from class: X.0oIH
                    @Override // X.InterfaceC1478440oT1
                    public final int LIZ() {
                        return 16;
                    }

                    @Override // X.InterfaceC1478440oT1
                    public final int LIZIZ() {
                        return 12;
                    }

                    @Override // X.InterfaceC1478440oT1
                    public final int getTitleTextSize() {
                        return 12;
                    }
                });
            }
        });
        getShelfDisplayAdapter().LLLLJI(C1471680oI7.class, new C0XF0<C1471680oI7, C1471660oI5>(this, this) { // from class: X.0oI6
            public final InterfaceC2168208Ur b;
            public final InterfaceC2168108Uq c;

            {
                Intrinsics.checkNotNullParameter(this, "onItemExplainButtonClickListener");
                Intrinsics.checkNotNullParameter(this, "onItemClickListener");
                this.b = this;
                this.c = this;
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [X.0oIG] */
            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3f77, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C1471660oI5(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b, this.c, new InterfaceC1478440oT1() { // from class: X.0oIG
                    @Override // X.InterfaceC1478440oT1
                    public final int LIZ() {
                        return 14;
                    }

                    @Override // X.InterfaceC1478440oT1
                    public final int LIZIZ() {
                        return 11;
                    }

                    @Override // X.InterfaceC1478440oT1
                    public final int getTitleTextSize() {
                        return 11;
                    }
                });
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1471680oI7 c1471680oI7) throws Throwable {
                boolean z;
                int i;
                C1471660oI5 vh = (C1471660oI5) viewHolder;
                C1471680oI7 data = c1471680oI7;
                Intrinsics.checkNotNullParameter(vh, "vh");
                Intrinsics.checkNotNullParameter(data, "data");
                vh.getClass();
                vh.p2(data);
                if (data.getStatus() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    vh.a.setBackgroundResource(R.drawable.__res_0x7f086394);
                } else {
                    vh.a.setBackground(null);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(vh.a, new ACListenerS18S0200000_4(vh, data, 13));
                Button button = vh.f;
                if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isLinkCasting()) {
                    i = 8;
                } else {
                    i = 0;
                }
                button.setVisibility(i);
                Button button2 = vh.f;
                AbstractC1461890o2K.d.getClass();
                if (C1469960oFL.LIZJ(C1461940o2P.LIZIZ()) && data.a.getPriority() != -1) {
                    button2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a6b4));
                    button2.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062342));
                    button2.setBackgroundResource(R.drawable.__res_0x7f086392);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, new ACListenerS18S0200000_4(vh, data, 14));
                } else if (data.getStatus() == 1) {
                    button2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a6b1));
                    button2.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062342));
                    button2.setBackgroundResource(R.drawable.__res_0x7f086392);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, new ACListenerS18S0200000_4(vh, data, 15));
                } else {
                    button2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a6b3));
                    button2.setTextColor(C1621630sBy.LJ(R.color.white));
                    button2.setBackgroundResource(R.drawable.__res_0x7f08639b);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, new ACListenerS18S0200000_4(vh, data, 16));
                }
                if (data.LIZLLL(-1)) {
                    vh.n.setVisibility(0);
                    vh.n.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a88d));
                    vh.n.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0620dc));
                    vh.n.setBackgroundResource(R.drawable.__res_0x7f086fbc);
                    vh.n.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086fbd), (Drawable) null);
                    vh.n.setCompoundDrawablePadding((int) C1752906my.LIZ(vh.itemView.getContext(), 2.0f));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(vh.n, new ACListenerS18S0200000_4(vh, data, 17));
                } else if (data.LJ(-1)) {
                    vh.n.setVisibility(0);
                    vh.n.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a88e));
                    vh.n.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0620db));
                    vh.n.setBackgroundResource(R.drawable.__res_0x7f086fbe);
                    vh.n.setCompoundDrawables(null, null, null, null);
                    vh.n.setCompoundDrawablePadding(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(vh.n, null);
                } else {
                    vh.n.setVisibility(8);
                }
                if (data.b != null) {
                    vh.o.setVisibility(0);
                    vh.o.LIZ(data.b, vh.f3386m);
                } else {
                    vh.o.setVisibility(8);
                }
            }
        });
        this.scrollReporter = new C1473780oLV<>((RecyclerView) _$_findCachedViewById(R.id.x7e), 1, 2, new InterfaceC1473810oLY<Object>() { // from class: X.0oI8
            @Override // X.InterfaceC1473810oLY
            public final boolean LIZIZ(Object newVisibleData, Object oldVisibleData) {
                Intrinsics.checkNotNullParameter(newVisibleData, "newVisibleData");
                Intrinsics.checkNotNullParameter(oldVisibleData, "oldVisibleData");
                if (newVisibleData instanceof C1471680oI7) {
                    if ((oldVisibleData instanceof C1471680oI7) && ((C1471680oI7) newVisibleData).getCardId() == ((C1471680oI7) oldVisibleData).getCardId()) {
                        return true;
                    }
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1473810oLY
            public final void LIZ(int i, Object data) {
                OpenPlatformContext openPlatformContextLIZ;
                String str;
                String string;
                Intrinsics.checkNotNullParameter(data, "data");
                if ((data instanceof C1471680oI7) && (openPlatformContextLIZ = this.LIZ.getMiniAppAnchorService().LIZ()) != null) {
                    AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
                    ShelfMicroAppInfo value = this.LIZ.getShelfDisplayViewModel().b.getValue();
                    String str2 = "";
                    if (value == null || (str = value.a) == null) {
                        str = "";
                    }
                    Bundle arguments = this.LIZ.getArguments();
                    if (arguments != null && (string = arguments.getString("click_source")) != null) {
                        str2 = string;
                    }
                    anchorMiniAppAppLogContextService.reportAnchorShelfDisplayDialogCardShow(str, str2, ((C1471680oI7) data).a);
                }
            }
        });
        getShelfDisplayViewModel().d.observe(this, new AObjectS167S0100000_30(this, 56));
        TimonTransmit.android_view_View_post(_$_findCachedViewById(R.id.x7e), new Runnable() { // from class: X.0oI3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                OpenPlatformContext openPlatformContextLIZ = this.a.getMiniAppAnchorService().LIZ();
                if (openPlatformContextLIZ != null) {
                    openPlatformContextLIZ.LIZIZ(C1470070oFW.class);
                    C1470070oFW.LJIIIZ(true);
                }
                this.a.tryToShowOpenExplainGuide();
            }
        });
    }

    public void initTitleBar() {
        OpenPlatformTitleBar openPlatformTitleBar = (OpenPlatformTitleBar) _$_findCachedViewById(R.id.title_bar);
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a8ba);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        openPlatformTitleBar.setRightTvText(strLJJIII);
        openPlatformTitleBar.setRightTvVisibility(true);
        openPlatformTitleBar.setOnRightTvClickListener(new ACListenerS67S0100000_30(this, 31));
        tryShowImportantCardBubble();
        getShelfDisplayViewModel().b.observe(this, new AObjectS167S0100000_30(this, 57));
        getShelfDisplayViewModel().g.observe(this, new AObjectS167S0100000_30(this, 58));
    }

    public final void tryReportAnchorShelfDisplayDialogShowDuration() {
        String str;
        String string;
        if (this.startShowTime != -1) {
            OpenPlatformContext openPlatformContextLIZ = getMiniAppAnchorService().LIZ();
            if (openPlatformContextLIZ != null) {
                AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
                ShelfMicroAppInfo value = getShelfDisplayViewModel().b.getValue();
                String str2 = "";
                if (value == null || (str = value.a) == null) {
                    str = "";
                }
                Bundle arguments = getArguments();
                if (arguments != null && (string = arguments.getString("click_source")) != null) {
                    str2 = string;
                }
                anchorMiniAppAppLogContextService.reportAnchorShelfDisplayDialogShowDuration(str, str2, SystemClock.uptimeMillis() - this.startShowTime);
            }
            this.startShowTime = -1L;
        }
    }

    private final void tryShowImportantCardBubble() {
        DataCenter dataCenter;
        Object obj;
        String str;
        InterfaceC652690Pc8 interfaceC652690Pc8CardRecorder = ((IMsgWindowService) ServiceManager.LJIIJ(IMsgWindowService.class)).cardRecorder();
        OpenPlatformContext openPlatformContextLIZ = getMiniAppAnchorService().LIZ();
        Activity activity = null;
        if (openPlatformContextLIZ != null) {
            dataCenter = openPlatformContextLIZ.c;
        } else {
            dataCenter = null;
        }
        if (interfaceC652690Pc8CardRecorder.LIZIZ(dataCenter, 33, MsgWindowPosition.TOP_RIGHT)) {
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_OPEN_PLATFORM_SHOW_IMPORTANT_CARD_BUBBLE;
            Boolean boolLIZ = pluginProperty.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
            if (boolLIZ.booleanValue()) {
                OpenPlatformTitleBar openPlatformTitleBar = (OpenPlatformTitleBar) _$_findCachedViewById(R.id.title_bar);
                OpenPlatformContext openPlatformContextLIZ2 = getMiniAppAnchorService().LIZ();
                if (openPlatformContextLIZ2 != null) {
                    obj = openPlatformContextLIZ2.b;
                } else {
                    obj = null;
                }
                if (obj instanceof Activity) {
                    activity = (Activity) obj;
                }
                String string = getString(R.string.__res_0x7f11a92c);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                openPlatformTitleBar.LIZIZ(activity, 2, new C304930Bqa(string, PageSessionHandleDelay.DEFAULT, 0, 4));
                C289910BHu.LJ(pluginProperty, Boolean.FALSE);
                OpenPlatformContext openPlatformContextLIZ3 = getMiniAppAnchorService().LIZ();
                if (openPlatformContextLIZ3 != null) {
                    AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ3.LIZIZ(AnchorMiniAppAppLogContextService.class);
                    ShelfMicroAppInfo value = getShelfDisplayViewModel().b.getValue();
                    if (value == null || (str = value.a) == null) {
                        str = "";
                    }
                    anchorMiniAppAppLogContextService.reportPageShelfBubblePush(str, "key_info_card_guide");
                }
            }
        }
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonShelfDisplayDialog
    public void initView() {
        String str;
        int size;
        String string;
        super.initView();
        boolean z = true;
        if (C1470590oGM.LIZ.getValue().LJIJJ() == 1) {
            getRootView().setBackgroundResource(R.drawable.__res_0x7f08622a);
        } else {
            getRootView().setBackgroundResource(R.drawable.__res_0x7f0865c1);
        }
        initTitleBar();
        initListView();
        OpenPlatformContext openPlatformContextLIZ = getMiniAppAnchorService().LIZ();
        if (openPlatformContextLIZ != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
            ShelfMicroAppInfo value = getShelfDisplayViewModel().b.getValue();
            String str2 = "";
            if (value == null || (str = value.a) == null) {
                str = "";
            }
            Bundle arguments = getArguments();
            if (arguments != null && (string = arguments.getString("click_source")) != null) {
                str2 = string;
            }
            List<ShelfCardInfo> value2 = getShelfDisplayViewModel().c.getValue();
            if (value2 != null) {
                size = value2.size();
            } else {
                size = 0;
            }
            List<ShelfCardInfo> value3 = getShelfDisplayViewModel().c.getValue();
            if (value3 != null) {
                Iterator<T> it = value3.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((ShelfCardInfo) next).LJJIJLIJ()) {
                        if (next == null) {
                            break;
                        }
                    }
                }
                z = false;
            } else {
                z = false;
            }
            anchorMiniAppAppLogContextService.reportAnchorShelfDisplayDialogShow(str, str2, size, z);
        }
    }

    public final void tryToShowOpenExplainGuide() {
        AnchorExplainCardContextService anchorExplainCardContextService;
        String str;
        OpenPlatformContext openPlatformContextLIZ = getMiniAppAnchorService().LIZ();
        AbstractC1471070oH8 abstractC1471070oH8 = null;
        if (openPlatformContextLIZ != null && (anchorExplainCardContextService = (AnchorExplainCardContextService) openPlatformContextLIZ.LIZIZ(AnchorExplainCardContextService.class)) != null && !anchorExplainCardContextService.a) {
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_OPEN_PLATFORM_ANCHOR_SHELF_DIALOG_EXPLAIN_GUIDE;
            Boolean boolLIZ = pluginProperty.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
            if (boolLIZ.booleanValue()) {
                C289910BHu.LJ(pluginProperty, Boolean.FALSE);
                C268930AZc.LIZJ("CommonShelfDisplayDialog", "show anchor shelf display dialog explain guide");
                RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition = ((RecyclerView) _$_findCachedViewById(R.id.x7e)).findViewHolderForLayoutPosition(0);
                if (viewHolderFindViewHolderForLayoutPosition instanceof C1471660oI5) {
                    abstractC1471070oH8 = (AbstractC1471070oH8) viewHolderFindViewHolderForLayoutPosition;
                }
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    if (abstractC1471070oH8 != null) {
                        String string = activity.getString(R.string.__res_0x7f11a928);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        C304930Bqa c304930Bqa = new C304930Bqa(string, PageSessionHandleDelay.DEFAULT, 0, 4);
                        LiveBubbleView.Builder builder = new LiveBubbleView.Builder(activity);
                        String str2 = c304930Bqa.LIZ;
                        Intrinsics.checkNotNullParameter(str2, "str");
                        builder.LJIIJ = str2;
                        builder.LJFF = c304930Bqa.LIZIZ;
                        new LiveBubbleView(builder).LJIIJJI(abstractC1471070oH8.f, 3, true);
                    }
                    OpenPlatformContext openPlatformContextLIZ2 = getMiniAppAnchorService().LIZ();
                    if (openPlatformContextLIZ2 != null) {
                        AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ2.LIZIZ(AnchorMiniAppAppLogContextService.class);
                        ShelfMicroAppInfo value = getShelfDisplayViewModel().b.getValue();
                        if (value == null || (str = value.a) == null) {
                            str = "";
                        }
                        anchorMiniAppAppLogContextService.reportPageShelfBubblePush(str, "click_explanation_guide");
                    }
                }
            }
        }
    }

    public final void setMiniAppAnchorService(InterfaceC1469380oEP interfaceC1469380oEP) {
        Intrinsics.checkNotNullParameter(interfaceC1469380oEP, "<set-?>");
        this.miniAppAnchorService = interfaceC1469380oEP;
    }

    private final void cancelExplain(long j) {
        OpenPlatformContext openPlatformContextLIZ = getMiniAppAnchorService().LIZ();
        if (openPlatformContextLIZ != null) {
            ((AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class)).reportAnchorCancelExplain();
        }
        getShelfDisplayViewModel().fl1(j);
    }

    private final void startExplain(long j) {
        OpenPlatformContext openPlatformContextLIZ = getMiniAppAnchorService().LIZ();
        if (openPlatformContextLIZ != null) {
            ((AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class)).reportAnchorStartExplain(false);
        }
        getShelfDisplayViewModel().jl1(j);
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonShelfDisplayDialog
    public View inflateTopView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._01__res_0x7f0aafed);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d3f86);
        View viewInflate = viewStub.inflate();
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(KVData kVData) {
        String key;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -1973549549 && key.equals("cmd_live_shelf_display_dialog_dismiss")) {
            dismissAllowingStateLoss();
        }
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

    @Override // X.InterfaceC2168108Uq
    public void onItemViewClick(C1471680oI7 cardInfo) {
        String strLJII;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        C1469690oEu c1469690oEu = new C1469690oEu(cardInfo.a.getSchema());
        String strLJJIJIIJI = cardInfo.a.LJJIJIIJI();
        if (strLJJIJIIJI != null && (!StringsKt__StringsKt.isBlank(strLJJIJIIJI))) {
            c1469690oEu.LJI(strLJJIJIIJI);
        }
        SchemaInfo schemaInfoLIZJ = c1469690oEu.LIZJ();
        if (schemaInfoLIZJ == null || (strLJII = schemaInfoLIZJ.LJII()) == null) {
            strLJII = "";
        }
        getShelfDisplayViewModel().il1(strLJII, false);
    }

    @Override // X.InterfaceC2168108Uq
    public void onReviewRejectedViewClick(C1471680oI7 cardInfo) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        LiveDialog.Builder builder = new LiveDialog.Builder(getContext(), 0);
        builder.LIZ.LIZ = 4;
        builder.LIZ.LIZJ = getString(R.string.__res_0x7f11a906);
        builder.LIZ.LIZLLL = cardInfo.a.LJJIII();
        builder.LIZJ(0, getString(R.string.__res_0x7f11a905), new DialogInterface.OnClickListener() { // from class: X.0oIF
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.LIZLLL(0, true);
        C297850BfA c297850BfA = builder.LIZ;
        c297850BfA.LJIIJ = true;
        c297850BfA.LJIIJJI = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(builder.LIZ());
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonShelfDisplayDialog, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        DataCenter dataCenter;
        String str;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        ShelfMicroAppInfo shelfMicroAppInfo;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_OPEN_PLATFORM_FIRST_CLOSE_SHELF_DISPLAY_DIALOG;
        if (pluginProperty.LIZ().booleanValue()) {
            C289910BHu.LJ(pluginProperty, Boolean.FALSE);
            OpenPlatformContext openPlatformContextLIZ = getMiniAppAnchorService().LIZ();
            if (openPlatformContextLIZ != null) {
                AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
                C1462200o2p.o.getClass();
                C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
                if (c1462200o2pLIZ == null || (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (shelfMicroAppInfo = value.a) == null || (str = shelfMicroAppInfo.a) == null) {
                    str = "";
                }
                anchorMiniAppAppLogContextService.reportPageShelfBubblePush(str, "in_live_guide");
            }
            OpenPlatformContext openPlatformContextLIZ2 = getShelfDisplayViewModel().hl1().LIZ();
            if (openPlatformContextLIZ2 != null && (dataCenter = openPlatformContextLIZ2.c) != null) {
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a92a);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                dataCenter.lambda$put$1("open_platform_toolbar_show_tips", new C304930Bqa(strLJJIII, 0L, 0, 6));
            }
        }
    }

    @Override // X.InterfaceC2168208Ur
    public void onExplainButtonClick(int i, long j) {
        if (i != 1) {
            if (i == 2) {
                cancelExplain(j);
                return;
            }
            return;
        }
        startExplain(j);
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonShelfDisplayDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        DataCenter dataCenter;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        OpenPlatformContext openPlatformContextLIZ = getMiniAppAnchorService().LIZ();
        if (openPlatformContextLIZ != null && (dataCenter = openPlatformContextLIZ.c) != null) {
            dataCenter.observe("cmd_live_shelf_display_dialog_dismiss", this);
        }
        reportLiveMpMountPageShow();
    }
}
