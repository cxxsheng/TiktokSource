package com.bytedance.android.livesdk.chatroom.replay.element;

import X.AnonymousClass0731;
import X.C06YB;
import X.C06YM;
import X.C1704906fE;
import X.C289910BHu;
import X.InterfaceC1669606Yx;
import Y.AConsumerS91S0100000_3;
import Y.AObserverS237S0100000_3;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.uicomponent.popover.PopLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayPlayerViewLockGuideWidget extends LiveWidget {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, NitaOptAB.OPEN_ALL));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 128));
    public boolean c;
    public Disposable d;
    public Disposable e;
    public final String f;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4116;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final PopLayout Jg() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (PopLayout) value;
    }

    public ReplayPlayerViewLockGuideWidget() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VSPlayerViewLockGuideWidget[");
        sb.append(hashCode());
        sb.append(']');
        this.f = StringBuilderCache.release(sb);
    }

    public final void Ig() {
        this.c = false;
        UtilityKotlinExtentionsKt.LJII(Jg());
        View contentView = this.contentView;
        Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
        UtilityKotlinExtentionsKt.LJII(contentView);
        Disposable disposable = this.d;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        Disposable disposable2 = this.e;
        if (disposable2 != null && !disposable2.isDisposed()) {
            disposable2.dispose();
        }
        PluginProperty<Boolean> pluginProperty = AnonymousClass0731.LJIILIIL;
        Boolean bool = Boolean.FALSE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._0_2_res_0x7f0ab19a);
        if (simpleDraweeView != null) {
            simpleDraweeView.setActualImageResource(R.drawable.__res_0x7f0870ed);
        }
        View view = this.contentView;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIIIIZZ(view);
        }
        this.dataCenter.observe("cmd_try_show_lock_view_guide_pop", new AObserverS237S0100000_3(this, 7));
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        C06YM c06ymProvideVSPlayerViewControlService;
        C06YB c06ybProvideContext;
        super.onResume();
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        if (interfaceC1669606YxLJ != null && (c06ymProvideVSPlayerViewControlService = interfaceC1669606YxLJ.provideVSPlayerViewControlService(this.dataCenter)) != null && (c06ybProvideContext = c06ymProvideVSPlayerViewControlService.provideContext()) != null) {
            c06ybProvideContext.cl1().onValueChanged().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 279), 157));
        }
    }
}
