package com.bytedance.android.live.broadcast.widget;

import X.C0WW3;
import X.C1430690nE0;
import X.C1442220nWb;
import X.C1444670naY;
import X.C1445700ncD;
import X.C1634230sWI;
import X.C1882907Iy;
import X.C197309121o;
import X.C21244117y8;
import X.C2359291HGy;
import X.C289910BHu;
import X.C828450WVc;
import X.C933930aIm;
import X.InterfaceC1162204Zt;
import X.InterfaceC1419010mvA;
import X.InterfaceC1445080nbD;
import X.InterfaceC1485280oe3;
import X.InterfaceC1774330wAG;
import X.InterfaceC828440WVb;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS535S0100000_6;
import Y.AConsumerS117S0100000_30;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;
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
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.uikit.dialog.AlertDialog;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.common.BottomSheetActionPickerDialog;
import com.bytedance.android.livesdk.comp.base.AbsFragmentScene;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public class PreviewLocationWidget extends AbsPreviewWidget {
    public static final /* synthetic */ KProperty<Object>[] u;
    public boolean r;
    public boolean s;
    public final Lazy p = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);
    public String q = "";

    /* renamed from: t, reason: collision with root package name */
    public final TokenCert f5687t = TokenCert.Companion.with("bpea-live_start_live_show_location");

    public String LLIZ() {
        return "PreviewLocationWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3894;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a174";
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStop() {
        super.onStop();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewLocationWidget.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        u = new KProperty[]{propertyReference1Impl};
    }

    public final boolean Ah() {
        if (C1442220nWb.LIZ.getValue().booleanValue()) {
            return true;
        }
        return C197309121o.LJ(this.context, "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION");
    }

    public int Bh() {
        Integer numLIZ = LivePluginProperties.LIVE_PREVIEW_LOCATION_SHOW_STATE.LIZ();
        Intrinsics.checkNotNullExpressionValue(numLIZ, "getValue(...)");
        return numLIZ.intValue();
    }

    public final void Eh() {
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        if (interfaceC1445080nbD instanceof StartLiveScene) {
            Intrinsics.checkNotNull(interfaceC1445080nbD, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene");
            ImageView imageView = (ImageView) ((AbsFragmentScene) interfaceC1445080nbD).findViewById(R.id.m9t);
            if (imageView != null) {
                imageView.setImageTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.context.getResources(), R.color.__res_0x7f0621b9)));
            }
        }
    }

    public final void Ih() {
        Context context = this.context;
        if (context == null) {
            return;
        }
        if (this.r) {
            ToastUtil.centerToast(R.string.__res_0x7f11ab67);
            return;
        }
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.string.__res_0x7f11af62), Integer.valueOf(R.string.__res_0x7f119a21)});
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            arrayList.add(new C1882907Iy(((Number) it.next()).intValue(), false, 0, 6));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new BottomSheetActionPickerDialog(context, R.string.__res_0x7f11a560, arrayList, CollectionsKt__CollectionsKt.listOf((Object[]) new PopupMenu.OnMenuItemClickListener[]{new PopupMenu.OnMenuItemClickListener() { // from class: X.0nXM
            @Override // android.widget.PopupMenu.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                this.LIZ.Dh(true);
                return true;
            }
        }, new PopupMenu.OnMenuItemClickListener() { // from class: X.0nXN
            @Override // android.widget.PopupMenu.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                this.LIZ.Dh(false);
                return true;
            }
        }}), R.string.__res_0x7f11921e, null));
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        IUser currentUser;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        String str;
        super.onCreate();
        View view = this.contentView;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1h__res_0x7f0ab30b);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (textView != null) {
            textView.setMaxEms(6);
        }
        Hh(false);
        if (Ah()) {
            ALambdaS861S0100000_30 aLambdaS861S0100000_30 = new ALambdaS861S0100000_30(this, 300);
            C933930aIm currentLocation = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getCurrentLocation();
            if (currentLocation == null || (str = currentLocation.LIZIZ) == null) {
                str = "";
            }
            this.q = str;
            aLambdaS861S0100000_30.invoke();
        } else {
            String string = this.context.getString(R.string.__res_0x7f11af62);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.q = string;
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
            ((InterfaceC1419010mvA) ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().queryUserWithIdExt(user.getIdStr()).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZJ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 415), 196), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(41), 196));
        }
        if (Ah() && Bh() == 1 && !this.r) {
            zh(true);
        } else {
            zh(false);
        }
        if (this.r) {
            this.contentView.setAlpha(0.5f);
            Eh();
        } else {
            this.contentView.setAlpha(1.0f);
            InterfaceC1445080nbD interfaceC1445080nbD = this.f;
            if (interfaceC1445080nbD instanceof StartLiveScene) {
                Intrinsics.checkNotNull(interfaceC1445080nbD, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene");
                ImageView imageView = (ImageView) ((AbsFragmentScene) interfaceC1445080nbD).findViewById(R.id.m9t);
                if (imageView != null) {
                    imageView.setImageTintList(null);
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.contentView, new ACListenerS19S0200000_6(this, currentUser, 20));
        getCompositeDisposable().add(RxBus.LIZJ().LIZIZ(C1430690nE0.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS479S0200000_6(this, currentUser, 12), 196)));
    }

    public void Fh(int i) {
        PluginProperty<Integer> pluginProperty = LivePluginProperties.LIVE_PREVIEW_LOCATION_SHOW_STATE;
        Integer numValueOf = Integer.valueOf(i);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, numValueOf);
    }

    public final void Hh(boolean z) {
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_PREVIEW_LOCATION_CLOSED_ACTIVELY;
        Boolean boolValueOf = Boolean.valueOf(z);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
    }

    public final void Ch(IUser iUser) {
        if (!this.s) {
            if (iUser instanceof User) {
                ((InterfaceC1419010mvA) ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().queryUserWithIdExt(((User) iUser).getIdStr()).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZJ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 414), 196), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(40), 196));
                return;
            }
            return;
        }
        Ih();
    }

    public final void Dh(boolean z) {
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl1;
        LiveMode value = null;
        if (z) {
            if (Ah()) {
                zh(true);
                Hh(false);
                return;
            }
            IService service = ServiceManager.getService(IUserService.class);
            Intrinsics.checkNotNull(service);
            C1445700ncD.LIZJ(((IUserService) service).user().getCurrentUserIdStr());
            Context context = this.context;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            SettingKey<Boolean> settingKey = C0WW3.LIZ;
            C21244117y8 c21244117y8 = new C21244117y8((Activity) context);
            c21244117y8.LIZLLL = new Runnable() { // from class: X.0nXL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1445700ncD.LJ("show", null);
                }
            };
            c21244117y8.LJ = new Runnable() { // from class: X.0nXK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1445700ncD.LJ("click", "confirm");
                }
            };
            c21244117y8.LIZIZ(new InterfaceC1774330wAG() { // from class: X.0BVm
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
                    this.LIZ.getClass();
                    this.LIZ.zh(true);
                    this.LIZ.Hh(false);
                    IService service2 = ServiceManager.getService(IUserService.class);
                    Intrinsics.checkNotNull(service2);
                    C1445700ncD.LIZIZ(((IUserService) service2).user().getCurrentUserIdStr());
                }
            }, null, this.f5687t, "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION");
            return;
        }
        AlertDialog.setNightMode(new InterfaceC828440WVb() { // from class: X.0nXO
            @Override // X.InterfaceC828440WVb
            public final boolean isToggled() {
                return false;
            }
        });
        AlertDialog.Builder builder = new AlertDialog.Builder(this.context);
        C828450WVc c828450WVc = builder.LIZ;
        c828450WVc.LIZJ = c828450WVc.LIZ.getText(R.string.__res_0x7f11ab57);
        ACListenerS535S0100000_6 aCListenerS535S0100000_6 = new ACListenerS535S0100000_6(this, 13);
        C828450WVc c828450WVc2 = builder.LIZ;
        c828450WVc2.LJFF = c828450WVc2.LIZ.getText(R.string.__res_0x7f11921e);
        C828450WVc c828450WVc3 = builder.LIZ;
        c828450WVc3.LJI = aCListenerS535S0100000_6;
        ACListenerS535S0100000_6 aCListenerS535S0100000_62 = new ACListenerS535S0100000_6(this, 14);
        c828450WVc3.LIZLLL = c828450WVc3.LIZ.getText(R.string.__res_0x7f119414);
        builder.LIZ.LJ = aCListenerS535S0100000_62;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(builder.LIZ());
        PreviewWidgetContext previewWidgetContextJg = Jg();
        if (previewWidgetContextJg != null && (interfaceC1162204ZtGl1 = previewWidgetContextJg.gl1()) != null) {
            value = interfaceC1162204ZtGl1.getValue();
        }
        C2359291HGy.LIZLLL().sendLog("location_cancel_page_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("live_type", C1444670naY.LIZJ(value))), new Object[0]);
    }

    public final void zh(boolean z) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtXl1;
        String str;
        if (z) {
            if (Ah()) {
                ALambdaS861S0100000_30 aLambdaS861S0100000_30 = new ALambdaS861S0100000_30(this, 299);
                C933930aIm currentLocation = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getCurrentLocation();
                if (currentLocation == null || (str = currentLocation.LIZIZ) == null) {
                    str = "";
                }
                this.q = str;
                aLambdaS861S0100000_30.invoke();
            } else {
                String string = this.context.getString(R.string.__res_0x7f11af62);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                this.q = string;
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1h__res_0x7f0ab30b)).setText(this.q);
            }
            Fh(1);
            ((IMiddlewareBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).justReportRoomEvent(9, 0L, 13, "");
        } else {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1h__res_0x7f0ab30b)).setText(this.context.getResources().getString(R.string.__res_0x7f11af64));
            Fh(0);
        }
        StartLiveViewModel startLiveViewModel = (StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.p, this, u[0]);
        if (startLiveViewModel != null && (interfaceC1162204ZtXl1 = startLiveViewModel.xl1()) != null) {
            interfaceC1162204ZtXl1.setValue(Boolean.valueOf(z));
        }
    }
}
