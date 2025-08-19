package com.bytedance.android.live.broadcast.widget;

import X.C084K;
import X.C1441490nVQ;
import X.C1441520nVT;
import X.C1441540nVV;
import X.C2359291HGy;
import X.C289910BHu;
import X.InterfaceC918970Zue;
import Y.AConsumerS115S0100000_28;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.tools.ToolAreaItem;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS914S0100000_30;

@ToolAreaItem(key = "ALL_TYPE_STAR_GRAPH_TASK")
/* loaded from: classes25.dex */
public final class PreviewAllStarGraphTaskWidget extends AbsPreviewWidget {
    public String p = "";
    public View q;

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewAllStarGraphTaskWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d38a5;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public PreviewAllStarGraphTaskWidget() {
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C084K.class).as(autoDispose())).LIZJ(new AConsumerS115S0100000_28((Function1) new ALambdaS914S0100000_30(this, 356), 2), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 0), 2));
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Disposable disposableBl1;
        int i;
        super.onCreate();
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._1b__res_0x7f0ab21b);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        boolean z = !LivePluginProperties.LIVE_PREVIEW_STAR_GRAPH_DOT_SHOW.LIZ().booleanValue();
        View view = this.q;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
        PreviewWidgetContext previewWidgetContextJg = Jg();
        if (previewWidgetContextJg != null && (disposableBl1 = previewWidgetContextJg.bl1(new ALambdaS914S0100000_30(this, 357))) != null) {
            IPreviewWidget.DefaultImpls.LIZ(this, disposableBl1);
        }
        this.k = new ALambdaS914S0100000_30(this, 358);
        IPreviewWidget.DefaultImpls.LJ(this, new ALambdaS861S0100000_30(this, 280));
        this.l = new ALambdaS861S0100000_30(this, 281);
    }

    public final void zh() {
        IBaseLiveActionHandler iBaseLiveActionHandler;
        String str = this.p;
        if (str != null) {
            View view = this.q;
            if (view != null) {
                view.setVisibility(8);
            }
            C1441490nVQ c1441490nVQ = this.h;
            if (c1441490nVQ != null) {
                c1441490nVQ.LJIILL(false, true);
            }
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_PREVIEW_STAR_GRAPH_DOT_SHOW;
            Boolean bool = Boolean.TRUE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
            if (str.length() > 0 && (iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class)) != null) {
                iBaseLiveActionHandler.handle(this.context, Uri.parse(str));
            }
            if (C1441540nVV.LIZ().booleanValue()) {
                C2359291HGy.LIZLLL().sendLog("livesdk_xingtu_icon_click", C1441520nVT.LJFF(this.g, "live_take_page", Jg().gl1().getValue()), new Object[0]);
            }
        }
    }
}
