package com.bytedance.android.live.broadcast.widget;

import X.C084K;
import X.C0C7G;
import X.C1441490nVQ;
import X.C1441520nVT;
import X.C1441540nVV;
import X.C1445270nbW;
import X.C1461930o2O;
import X.C1462200o2p;
import X.C1463580o53;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C289910BHu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1440200nTL;
import X.InterfaceC1468860oDZ;
import Y.AConsumerS117S0100000_30;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.broadcast.api.model.PreviewStatusInfo;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem;
import com.bytedance.android.live.broadcast.preview.tools.ToolAreaItem;
import com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse;
import com.bytedance.android.live.broadcastgame.api.stampavailable.OpenPlatformApi;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.LiveLoadingDialog;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

@ToolAreaItem(key = "MINI_APP")
/* loaded from: classes25.dex */
public final class PreviewMiniAppWidget extends AbsPreviewWidget implements InterfaceC1468860oDZ {
    public static final /* synthetic */ KProperty<Object>[] w;
    public final SharedPrefHelper p;
    public final String q;
    public final Lazy r;
    public MiniAppEntrancePermissionResponse s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC1440200nTL f5689t;
    public volatile int u;
    public boolean v;

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "OpenPlatformLog_PreviewMiniAppWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3898;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final Map<String, String> pc() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        return linkedHashMap;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final Map<String, String> qc() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        return linkedHashMap;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewMiniAppWidget.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        w = new KProperty[]{propertyReference1Impl};
    }

    public final void Ah() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.gax)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        C1441490nVQ c1441490nVQ = this.h;
        if (c1441490nVQ != null) {
            c1441490nVQ.LJIILL(false, false);
        }
    }

    public PreviewMiniAppWidget() {
        SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(C1621630sBy.LJI());
        Intrinsics.checkNotNullExpressionValue(sharedPrefHelperLIZIZ, "from(...)");
        this.p = sharedPrefHelperLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveMiniAppEntranceShowDot:");
        sb.append(((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getServerDeviceId());
        this.q = StringBuilderCache.release(sb);
        this.r = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);
        this.u = 1;
    }

    @Override // X.InterfaceC1468860oDZ
    public final int getCoexistComponent() {
        C1463580o53 c1463580o53;
        RoomCreateInfo value = Jg().kl1().getValue();
        if (value != null && (c1463580o53 = value.W) != null && c1463580o53.b && Jg().dl1().getValue().getCommodityCount() != 0) {
            return 1;
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, kotlin.Unit] */
    public final void Bh() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            ((OpenPlatformApi) LiveClient.get().getService(OpenPlatformApi.class)).requestEntrancePermission().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 427), 197), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 428), 197));
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public final void Fh() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ImageView imageView;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ALogger.d("OpenPlatformLog_PreviewMiniAppWidget", "showUnselectedIcon");
        ViewGroup viewGroup = this.containerView;
        ViewGroup.LayoutParams layoutParams = null;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._09p_res_0x7f0ab115);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.rightMargin = 0;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
            }
        }
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._09p_res_0x7f0ab115)) != null) {
            imageView.setImageResource(R.drawable.__res_0x7f086815);
        }
        PreviewStatusInfo value = Jg().dl1().getValue();
        value.setMixMiniAppCount(0L);
        Jg().dl1().setValue(value);
        C1441490nVQ c1441490nVQ = this.h;
        if (c1441490nVQ != null) {
            c1441490nVQ.LJIJJ();
        }
        C1441490nVQ c1441490nVQ2 = this.h;
        if (c1441490nVQ2 != null) {
            c1441490nVQ2.LJIIIZ();
        }
    }

    public final void Dh() {
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null && interfaceC1162704ZyZk1.getValue() != null) {
            ((IOpenPlatformAnchorService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class)).openShelfManagementPage();
            return;
        }
        ((IOpenPlatformAnchorService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class)).openChoosePage("", C0C7G.LIZ(Jg().gl1().getValue()), null);
        MiniAppEntrancePermissionResponse miniAppEntrancePermissionResponse = this.s;
        if (miniAppEntrancePermissionResponse == null || !miniAppEntrancePermissionResponse.permit || !miniAppEntrancePermissionResponse.showIntroPanel) {
            return;
        }
        ((OpenPlatformApi) LiveClient.get().getService(OpenPlatformApi.class)).requestIntroPanelFinished().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 425), 197), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 426), 197));
    }

    /* JADX WARN: Type inference failed for: r0v36, types: [T, kotlin.Unit] */
    public final void Ch() {
        ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getSecUid();
        if (Jg().dl1().getValue().status() != 4 && Jg().dl1().getValue().status() != 5 && Jg().dl1().getValue().status() != 6) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                if (C1441540nVV.LIZ().booleanValue()) {
                    Map extra = C1441520nVT.LJFF(this.g, "live_take_page", Jg().gl1().getValue());
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                    HashMap map = new HashMap(extra);
                    map.put("_param_for_special", "micro_app");
                    iLiveLoggerLIZLLL.sendLog("livesdk_live_takepage_function_icon_click", map, new Object[0]);
                }
                Ah();
                if (this.u == 1) {
                    Context context = this.context;
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                    final LiveLoadingDialog liveLoadingDialog = new LiveLoadingDialog((Activity) context);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveLoadingDialog);
                    this.f5689t = new InterfaceC1440200nTL() { // from class: X.0nTK
                        @Override // X.InterfaceC1440200nTL
                        public final void onSuccess() {
                            liveLoadingDialog.dismiss();
                            this.Dh();
                        }

                        @Override // X.InterfaceC1440200nTL
                        public final void onFail() {
                            liveLoadingDialog.dismiss();
                            ToastUtil.centerToast(R.string.__res_0x7f11a6ab);
                            this.Bh();
                        }
                    };
                } else if (this.u == 0) {
                    Dh();
                } else {
                    ToastUtil.centerToast(R.string.__res_0x7f11a6ab);
                    Bh();
                }
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            return;
        }
        String string = this.context.getString(R.string.__res_0x7f11a4c7, C1621630sBy.LJJIII(R.string.__res_0x7f11a677), Jg().dl1().getValue().currentStatusName());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ToastUtil.centerToast(string);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        String payLoad;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        Disposable disposableLIZIZ;
        TextView textView;
        ImageView imageView;
        String payLoad2;
        super.onCreate();
        if (C1441540nVV.LIZIZ()) {
            PreviewSourceParam value = ((StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.r, this, w[0])).Vl1().getValue();
            if (value != null && (payLoad2 = value.getPayLoad()) != null && StringsKt__StringsKt.contains$default((CharSequence) payLoad2, (CharSequence) "star_app_id", false, 2, (Object) null)) {
                this.v = true;
                ((IOpenPlatformAnchorService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class)).unmount();
                Fh();
                C1441490nVQ c1441490nVQ = this.h;
                if (c1441490nVQ != null) {
                    c1441490nVQ.y = "无法同时添加星图和小程序";
                    BasePreviewToolbarItem.LJ(c1441490nVQ, false);
                }
            }
        } else {
            PreviewSourceParam value2 = ((StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.r, this, w[0])).Vl1().getValue();
            if (value2 != null && (payLoad = value2.getPayLoad()) != null && StringsKt__StringsKt.contains$default((CharSequence) payLoad, (CharSequence) "star_app_id", false, 2, (Object) null)) {
                ((IOpenPlatformAnchorService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class)).unmount();
                dc();
                Fh();
                return;
            }
        }
        IOpenPlatformAnchorService iOpenPlatformAnchorService = (IOpenPlatformAnchorService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class);
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        LifecycleObserver previewMiniAppWidgetLifecycleObserver = iOpenPlatformAnchorService.getPreviewMiniAppWidgetLifecycleObserver(context, this.containerView, ((StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.r, this, w[0])).Vl1().getValue(), C1445270nbW.LIZ, this);
        if (previewMiniAppWidgetLifecycleObserver != null) {
            getLifecycle().addObserver(previewMiniAppWidgetLifecycleObserver);
        }
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_PREVIEW_MP_SHOW_STATE;
        Boolean bool = Boolean.FALSE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        IPreviewWidget.DefaultImpls.LIZ(this, DataContextExtensionKt.LIZIZ(Jg().kl1(), new ALambdaS914S0100000_30(this, 418)));
        if (C1441540nVV.LIZIZ()) {
            Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C084K.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 419), 197), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(42), 197));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
        } else {
            IPreviewWidget.DefaultImpls.LIZ(this, DataContextExtensionKt.LIZ(Jg().ol1(), new ALambdaS914S0100000_30(this, 420)));
            Disposable disposableSubscribe2 = RxBus.LIZJ().LIZIZ(C084K.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 421), 197), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(43), 197));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
            IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe2);
        }
        this.k = new ALambdaS914S0100000_30(this, 422);
        this.l = new ALambdaS861S0100000_30(this, 301);
        Disposable disposableSubscribe3 = Jg().dl1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 417), 197));
        if (disposableSubscribe3 != null) {
            IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe3);
        }
        if (LiveFlavorUtils.isDouyin) {
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._09p_res_0x7f0ab115)) != null) {
                imageView.setImageResource(R.drawable.__res_0x7f086815);
            }
            ViewGroup viewGroup2 = this.containerView;
            if (viewGroup2 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.text)) != null) {
                textView.setText(R.string.__res_0x7f11979e);
            }
            Bh();
        }
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null && (disposableLIZIZ = DataContextExtensionKt.LIZIZ(interfaceC1162704ZyZk1, new ALambdaS914S0100000_30(this, 416))) != null) {
            IPreviewWidget.DefaultImpls.LIZ(this, disposableLIZIZ);
        }
    }

    public static void Eh(String liveType) {
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        C2359291HGy.LIZLLL().sendLog("livesdk_live_takepage_function_icon_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("_param_for_special", "micro_app"), TuplesKt.to("live_type", liveType), TuplesKt.to("event_page", "live_take_page")), new Object[0]);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void th(LiveMode liveMode) {
        if (liveMode != null && cc() == 0 && Jg().ol1().getValue().hasMiniAppPermission()) {
            Eh(C0C7G.LIZ(liveMode));
        }
    }

    public final void zh(PreviewStatusInfo previewStatusInfo) {
        boolean z;
        C1463580o53 c1463580o53;
        if (previewStatusInfo == null) {
            return;
        }
        if (C1441540nVV.LIZIZ() && this.v) {
            return;
        }
        RoomCreateInfo value = Jg().kl1().getValue();
        if (value != null && (c1463580o53 = value.W) != null && c1463580o53.b) {
            z = true;
        } else {
            z = false;
        }
        if (z && previewStatusInfo.status() == 1) {
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null) {
                viewGroup.setAlpha(1.0f);
            }
            C1441490nVQ c1441490nVQ = this.h;
            if (c1441490nVQ != null) {
                c1441490nVQ.y = null;
                BasePreviewToolbarItem.LJ(c1441490nVQ, true);
                return;
            }
            return;
        }
        int iStatus = previewStatusInfo.status();
        if (iStatus != 1 && iStatus != 4 && iStatus != 5 && iStatus != 6) {
            ViewGroup viewGroup2 = this.containerView;
            if (viewGroup2 != null) {
                viewGroup2.setAlpha(1.0f);
            }
            C1441490nVQ c1441490nVQ2 = this.h;
            if (c1441490nVQ2 != null) {
                c1441490nVQ2.y = null;
                BasePreviewToolbarItem.LJ(c1441490nVQ2, true);
                return;
            }
            return;
        }
        ViewGroup viewGroup3 = this.containerView;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(0.5f);
        }
        C1441490nVQ c1441490nVQ3 = this.h;
        if (c1441490nVQ3 != null) {
            c1441490nVQ3.y = this.context.getString(R.string.__res_0x7f11a4c7, C1621630sBy.LJJIII(R.string.__res_0x7f11a677), previewStatusInfo.currentStatusName());
        }
        C1441490nVQ c1441490nVQ4 = this.h;
        if (c1441490nVQ4 == null) {
            return;
        }
        BasePreviewToolbarItem.LJ(c1441490nVQ4, false);
    }
}
