package com.bytedance.android.live.broadcast.widget;

import X.C0WW3;
import X.C1444670naY;
import X.C1445700ncD;
import X.C1634230sWI;
import X.C197309121o;
import X.C21244117y8;
import X.C2359291HGy;
import X.C289910BHu;
import X.C933930aIm;
import X.InterfaceC1162204Zt;
import X.InterfaceC1419010mvA;
import X.InterfaceC1485280oe3;
import X.InterfaceC1774330wAG;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS535S0100000_6;
import Y.AConsumerS94S0100000_6;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class PreviewLiveInfoLocationWidget extends AbsRecyclablePreviewWidget {
    public static final /* synthetic */ KProperty<Object>[] u;
    public static final List<Integer> v;
    public boolean q;
    public boolean r;
    public boolean s;
    public final Lazy o = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);
    public String p = "";

    /* renamed from: t, reason: collision with root package name */
    public final TokenCert f5686t = TokenCert.Companion.with("bpea-live_start_live_show_location_live_info");

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewLiveInfoLocationWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3891;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStop() {
        super.onStop();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewLiveInfoLocationWidget.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        u = new KProperty[]{propertyReference1Impl};
        v = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 3, 7});
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        super.onLoad(objArr);
        if (cc() != 0) {
            th();
        }
    }

    public final void xh(boolean z) {
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_PREVIEW_LOCATION_CLOSED_ACTIVELY;
        Boolean boolValueOf = Boolean.valueOf(z);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
    }

    public final void wh(final boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.q = z;
        View view = this.contentView;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p0a)) != null) {
            TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new Runnable() { // from class: X.0BVq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    View view2 = this.a.contentView;
                    if (view2 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.p0a);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                    }
                    LiveSwitchButton liveSwitchButton = (LiveSwitchButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    if (liveSwitchButton != null) {
                        liveSwitchButton.setChecked(z);
                    }
                }
            });
        }
    }

    public final void uh(boolean z) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtXl1;
        if (z) {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1h__res_0x7f0ab30b)).setText(this.p);
            PluginProperty<Integer> pluginProperty = LivePluginProperties.LIVE_PREVIEW_LOCATION_SHOW_STATE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, 1);
            ((IMiddlewareBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).justReportRoomEvent(9, 0L, 13, "");
        } else {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1h__res_0x7f0ab30b)).setText(this.context.getResources().getString(R.string.__res_0x7f11af64));
            PluginProperty<Integer> pluginProperty2 = LivePluginProperties.LIVE_PREVIEW_LOCATION_SHOW_STATE;
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, 0);
        }
        StartLiveViewModel startLiveViewModel = (StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.o, this, u[0]);
        if (startLiveViewModel != null && (interfaceC1162204ZtXl1 = startLiveViewModel.xl1()) != null) {
            interfaceC1162204ZtXl1.setValue(Boolean.valueOf(z));
        }
    }

    public final void vh(boolean z) {
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl1;
        LiveMode value = null;
        if (z) {
            if (C197309121o.LJ(this.context, "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION")) {
                wh(true);
                uh(true);
                xh(false);
                return;
            }
            IService service = ServiceManager.getService(IUserService.class);
            Intrinsics.checkNotNull(service);
            C1445700ncD.LIZJ(((IUserService) service).user().getCurrentUserIdStr());
            Context context = this.context;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            SettingKey<Boolean> settingKey = C0WW3.LIZ;
            C21244117y8 c21244117y8 = new C21244117y8((Activity) context);
            c21244117y8.LIZLLL = new Runnable() { // from class: X.0BVs
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1445700ncD.LJ("show", null);
                }
            };
            c21244117y8.LJ = new Runnable() { // from class: X.0BVr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1445700ncD.LJ("click", "confirm");
                }
            };
            c21244117y8.LIZIZ(new InterfaceC1774330wAG() { // from class: X.0BVp
                @Override // X.InterfaceC1774330wAG
                public final void LIZ(String... permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    IService service2 = ServiceManager.getService(IUserService.class);
                    Intrinsics.checkNotNull(service2);
                    C1445700ncD.LIZ(((IUserService) service2).user().getCurrentUserIdStr());
                }

                @Override // X.InterfaceC1774330wAG
                public final void LIZJ(String... permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    this.LIZ.wh(true);
                    this.LIZ.uh(true);
                    this.LIZ.xh(false);
                    IService service2 = ServiceManager.getService(IUserService.class);
                    Intrinsics.checkNotNull(service2);
                    C1445700ncD.LIZIZ(((IUserService) service2).user().getCurrentUserIdStr());
                }
            }, null, this.f5686t, "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION");
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this.context);
        builder.setMessage(R.string.__res_0x7f11ab57);
        builder.setNegativeButton(R.string.__res_0x7f11921e, new ACListenerS535S0100000_6(this, 11));
        builder.setPositiveButton(R.string.__res_0x7f119414, new ACListenerS535S0100000_6(this, 12));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShowX(builder);
        PreviewWidgetContext previewWidgetContextIg = Ig();
        if (previewWidgetContextIg != null && (interfaceC1162204ZtGl1 = previewWidgetContextIg.gl1()) != null) {
            value = interfaceC1162204ZtGl1.getValue();
        }
        C2359291HGy.LIZLLL().sendLog("location_cancel_page_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("live_type", C1444670naY.LIZJ(value))), new Object[0]);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        String str;
        IUser currentUser;
        Integer numLIZ;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        super.onInit(objArr);
        xh(false);
        C933930aIm currentLocation = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getCurrentLocation();
        if (currentLocation == null || (str = currentLocation.LIZIZ) == null) {
            str = "";
        }
        this.p = str;
        if (TextUtils.isEmpty(str)) {
            String string = this.context.getString(R.string.__res_0x7f11af62);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.p = string;
        }
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUser = interfaceC1485280oe3User.getCurrentUser();
        } else {
            currentUser = null;
        }
        if (currentUser instanceof User) {
            User user = (User) currentUser;
            if (user.getSecret() == 1) {
                this.r = true;
            }
            ((InterfaceC1419010mvA) ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().queryUserWithIdExt(user.getIdStr()).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 48), 19), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(26), 19));
        }
        wh(false);
        if (C197309121o.LJ(this.context, "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION") && (numLIZ = LivePluginProperties.LIVE_PREVIEW_LOCATION_SHOW_STATE.LIZ()) != null && numLIZ.intValue() == 1 && !this.r) {
            uh(true);
            wh(true);
        } else {
            uh(false);
        }
        if (this.r) {
            this.contentView.setAlpha(0.5f);
        } else {
            this.contentView.setAlpha(1.0f);
        }
        ((LiveSwitchButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.p0a)).setEnableEffect(false);
        ((LiveSwitchButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.p0a)).setChecked(this.q);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.p0a), new ACListenerS19S0200000_6(this, currentUser, 19));
    }
}
