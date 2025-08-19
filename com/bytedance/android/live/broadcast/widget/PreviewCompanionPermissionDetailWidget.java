package com.bytedance.android.live.broadcast.widget;

import X.C08UF;
import X.C1139404Qz;
import X.C1440020nT3;
import X.C951570alE;
import X.InterfaceC1616790s4A;
import Y.AConsumerS117S0100000_30;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.viewmodel.PreviewCompanionPermissionContext;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public final class PreviewCompanionPermissionDetailWidget extends AbsPreviewWidget {
    public static final /* synthetic */ KProperty<Object>[] s;
    public LinearLayout q;
    public final Lazy p = IPreviewWidget.DefaultImpls.LIZIZ(this, PreviewCompanionPermissionContext.class);
    public final Lazy r = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 286));

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewCompanionPermissionDetailWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4386;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final PreviewCompanionPermissionContext zh() {
        return (PreviewCompanionPermissionContext) IPreviewWidget.DefaultImpls.LIZLLL(this.p, this, s[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewCompanionPermissionDetailWidget.class, "permissionContext", "getPermissionContext()Lcom/bytedance/android/live/broadcast/viewmodel/PreviewCompanionPermissionContext;", 0);
        Reflection.property1(propertyReference1Impl);
        s = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        this.q = (LinearLayout) findViewById(R.id.n_f_res_0x7f0a5f83);
        PreviewCompanionPermissionContext previewCompanionPermissionContextZh = zh();
        DataContextExtensionKt.LIZIZ(previewCompanionPermissionContextZh.l, new ALambdaS888S0100000_4(this, 26));
        previewCompanionPermissionContextZh.bl1().onEvent().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 373), 186));
        C951570alE c951570alE = previewCompanionPermissionContextZh.h;
        KProperty<?>[] kPropertyArr = PreviewCompanionPermissionContext.q;
        ((InterfaceC1616790s4A) c951570alE.LIZ(previewCompanionPermissionContextZh, kPropertyArr[2])).onEvent().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 374), 186));
        ((InterfaceC1616790s4A) previewCompanionPermissionContextZh.i.LIZ(previewCompanionPermissionContextZh, kPropertyArr[3])).onEvent().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 375), 186));
        super.onCreate();
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void th(LiveMode liveMode) {
        if (liveMode == null) {
            return;
        }
        if (C1139404Qz.LIZ[liveMode.ordinal()] == 1) {
            zh().gl1(new C1440020nT3(Jg().kl1()));
        } else {
            zh().gl1(new C08UF() { // from class: X.0myO
            });
        }
    }
}
