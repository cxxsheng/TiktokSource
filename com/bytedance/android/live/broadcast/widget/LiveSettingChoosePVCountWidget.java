package com.bytedance.android.live.broadcast.widget;

import X.C1441490nVQ;
import X.C1441540nVV;
import X.C1621630sBy;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveSettingChoosePVCountWidget extends AbsRecyclablePreviewWidget {
    public final Function0<Unit> o;
    public View p;
    public TextView q;

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "LiveSettingShowPVCountWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3e62;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        TextView textView = this.q;
        if (textView != null) {
            textView.setText(uh());
        }
    }

    public final String uh() {
        Integer numLIZ = LivePluginProperties.AUDIENCE_DISPLAY_TYPE.LIZ();
        if (numLIZ != null && numLIZ.intValue() == 2) {
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11974e);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            return strLJJIII;
        }
        if (numLIZ != null && numLIZ.intValue() == 1) {
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11974f);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            return strLJJIII2;
        }
        String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f11974f);
        Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
        return strLJJIII3;
    }

    public final void vh() {
        ALogger.d("LiveSettingShowPVCountWidget", "on_click");
        this.o.invoke();
        if (this.context instanceof FragmentActivity) {
            LiveMode value = Ig().gl1().getValue();
            IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class);
            Context context = this.context;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            iBroadcastService.openRoomChoosePVCountDialog((FragmentActivity) context, null, value);
            C1441490nVQ c1441490nVQ = this.j;
            if (c1441490nVQ != null) {
                c1441490nVQ.LJIIJ(uh(), false);
            }
        }
    }

    public LiveSettingChoosePVCountWidget(Function0<Unit> onShowPicker) {
        Intrinsics.checkNotNullParameter(onShowPicker, "onShowPicker");
        this.o = onShowPicker;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup = this.containerView;
        TextView textView = null;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.x___res_0x7f0a9ed1);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.x___res_0x7f0a9ecf);
        }
        this.q = textView;
        IPreviewWidget.DefaultImpls.LJ(this, new ALambdaS861S0100000_30(this, 258));
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        super.onLoad(objArr);
        if (C1441540nVV.LIZIZ()) {
            if (C1441540nVV.LIZJ()) {
                th();
            }
            Lg(new ALambdaS914S0100000_30(this, 340));
            Kg(new ALambdaS861S0100000_30(this, 259));
            return;
        }
        View view = this.p;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 249));
        }
        ViewGroup viewGroup = this.containerView;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(0);
    }
}
