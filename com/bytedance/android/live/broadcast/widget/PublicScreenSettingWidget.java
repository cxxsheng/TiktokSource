package com.bytedance.android.live.broadcast.widget;

import X.C1441540nVV;
import X.C303170Bnk;
import X.InterfaceC1162204Zt;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.tools.ToolAreaItem;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

@ToolAreaItem(key = "PUBLIC_SCREEN_SETTING_V4")
/* loaded from: classes25.dex */
public final class PublicScreenSettingWidget extends AbsRecyclablePreviewWidget {
    public final Function0<Unit> o;
    public final String p;
    public View q;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d408c;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    public static boolean uh() {
        LiveMode value;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl1;
        PreviewWidgetContext.H.getClass();
        PreviewWidgetContext previewWidgetContextLIZ = C303170Bnk.LIZ();
        if (previewWidgetContextLIZ != null && (interfaceC1162204ZtGl1 = previewWidgetContextLIZ.gl1()) != null) {
            value = interfaceC1162204ZtGl1.getValue();
        } else {
            value = null;
        }
        if (PublicScreenStyleHelper.LIZ(true, value) && PublicScreenStyleHelper.LJII.LIZ().booleanValue()) {
            return true;
        }
        return false;
    }

    public PublicScreenSettingWidget(Function0<Unit> onShowPicker) {
        Intrinsics.checkNotNullParameter(onShowPicker, "onShowPicker");
        this.o = onShowPicker;
        this.p = "PublicScreenSettingWidget";
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.onInit(objArr);
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.gat);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        super.onLoad(objArr);
        th();
        if (C1441540nVV.LIZIZ()) {
            IPreviewWidget.DefaultImpls.LJ(this, new ALambdaS861S0100000_30(this, 324));
            this.k = new ALambdaS861S0100000_30(this, 325);
            return;
        }
        if (uh()) {
            View view = this.q;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIL(view);
            }
        } else {
            View view2 = this.q;
            if (view2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(view2);
            }
        }
        this.h = new ALambdaS914S0100000_30(this, 481);
    }
}
