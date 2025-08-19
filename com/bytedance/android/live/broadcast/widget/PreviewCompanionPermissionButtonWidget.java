package com.bytedance.android.live.broadcast.widget;

import X.AnonymousClass0284;
import X.C05F3;
import X.C1417110ms6;
import X.C1419400mvn;
import X.C1420870myA;
import X.C1445410nbk;
import X.C1634230sWI;
import X.C2359291HGy;
import X.C2532609pR;
import X.C915090ZoO;
import X.InterfaceC1162204Zt;
import X.InterfaceC918970Zue;
import Y.AConsumerS117S0100000_30;
import android.app.Dialog;
import android.net.Uri;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.viewmodel.PreviewCompanionCertificationContext;
import com.bytedance.android.live.broadcast.viewmodel.PreviewCompanionPermissionContext;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public final class PreviewCompanionPermissionButtonWidget extends AbsPreviewWidget {
    public static final /* synthetic */ KProperty<Object>[] y;
    public TextView q;
    public C1417110ms6 s;

    /* renamed from: t, reason: collision with root package name */
    public C2532609pR f5676t;
    public C1419400mvn v;
    public Disposable w;
    public final String p = "webcastBroadcastPermission-pc_live";
    public final Lazy r = IPreviewWidget.DefaultImpls.LIZIZ(this, PreviewCompanionPermissionContext.class);
    public final Lazy u = IPreviewWidget.DefaultImpls.LIZIZ(this, PreviewCompanionCertificationContext.class);
    public final Lazy x = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS834S0100000_3(this, 13));

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewCompanionPermissionWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4383;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final PreviewCompanionPermissionContext Ah() {
        return (PreviewCompanionPermissionContext) IPreviewWidget.DefaultImpls.LIZLLL(this.r, this, y[0]);
    }

    public final PreviewCompanionCertificationContext Bh() {
        return (PreviewCompanionCertificationContext) IPreviewWidget.DefaultImpls.LIZLLL(this.u, this, y[1]);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.w;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStart() {
        super.onStart();
        getCompositeDisposable().add(Bh().al1());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewCompanionPermissionButtonWidget.class, "permissionContext", "getPermissionContext()Lcom/bytedance/android/live/broadcast/viewmodel/PreviewCompanionPermissionContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PreviewCompanionPermissionButtonWidget.class, "previewCompanionCertificationContext", "getPreviewCompanionCertificationContext()Lcom/bytedance/android/live/broadcast/viewmodel/PreviewCompanionCertificationContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        y = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final void zh() {
        if (!((Dialog) this.x.getValue()).isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show((Dialog) this.x.getValue());
        }
        C1445410nbk.LIZJ().LIZ().getClass();
        ((InterfaceC918970Zue) C1420870myA.LIZ().getPCLivePermissionStatus("pc_live", Boolean.FALSE).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZJ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 367), 185), new AConsumerS117S0100000_30((Function1) new ALambdaS887S0100000_3(this, 35), 185));
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        Disposable disposableSubscribe;
        Disposable disposableSubscribe2;
        super.onCreate();
        if (this.contentView == null) {
            return;
        }
        PreviewCompanionCertificationContext previewCompanionCertificationContextBh = Bh();
        if (previewCompanionCertificationContextBh != null && (disposableSubscribe2 = ((InterfaceC1162204Zt) previewCompanionCertificationContextBh.f.LIZ(previewCompanionCertificationContextBh, PreviewCompanionCertificationContext.g[1])).onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 368), 185))) != null) {
            IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe2);
        }
        PreviewCompanionCertificationContext previewCompanionCertificationContextBh2 = Bh();
        if (previewCompanionCertificationContextBh2 != null && (disposableSubscribe = ((InterfaceC1162204Zt) previewCompanionCertificationContextBh2.e.LIZ(previewCompanionCertificationContextBh2, PreviewCompanionCertificationContext.g[0])).onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 369), 185))) != null) {
            IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.cb7);
        this.q = textView;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, C05F3.LIZ(500L, new ALambdaS914S0100000_30(this, 370)));
        }
        PreviewCompanionPermissionContext previewCompanionPermissionContextAh = Ah();
        if (previewCompanionPermissionContextAh != null) {
            DataContextExtensionKt.LIZ(previewCompanionPermissionContextAh.f, new ALambdaS914S0100000_30(this, 371));
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void th(LiveMode liveMode) {
        TextView textView;
        if (liveMode != null && liveMode == LiveMode.THIRD_PARTY && (textView = this.q) != null && textView.getVisibility() == 0) {
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            HashMap map = new HashMap();
            map.put("live_type", "third_party");
            iLiveLoggerLIZLLL.sendLog("livesdk_live_application_show", map, new Object[0]);
        }
    }

    public final void Ch(int i) {
        String value = C915090ZoO.LIZ.getValue();
        if (value != null && value.length() != 0) {
            String string = Uri.parse(Uri.parse(value).getQueryParameter("url")).buildUpon().appendQueryParameter(Scene.SCENE_SERVICE, "pc_live").appendQueryParameter("apply_status", String.valueOf(i)).appendQueryParameter("enter_from", "live_take_page").appendQueryParameter("broadcast_name", this.p).build().toString();
            Uri uri = Uri.parse(value);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            String string2 = AnonymousClass0284.LIZ(uri, string).toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("finalUrl is ");
            sb.append(string2);
            ALogger.i("PreviewCompanionPermissionWidget", StringBuilderCache.release(sb));
            ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).actionHandler().handle(this.context, string2);
            Disposable disposable = this.w;
            if (disposable != null && (!disposable.isDisposed())) {
                disposable.dispose();
            }
            this.w = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).registerJsEventSubscriber(this.p).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 372), 185));
        }
    }
}
