package com.bytedance.android.live.broadcast.widget;

import X.AbstractC1444290nZw;
import X.C1409070mf8;
import X.C1444370na4;
import X.C1444470naE;
import X.C1444500naH;
import X.C280670AsY;
import X.InterfaceC1445080nbD;
import Y.ACListenerS19S0400000_30;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.LiveTypeButton;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.livesdk.config.setting.StartPageAbConfig;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS253S0300000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class SelectLiveTypeRadicalWidget extends C1444470naE {
    @Override // X.C1444470naE, com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "SelectLiveTypeRadicalWidget";
    }

    @Override // X.C1444470naE, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a220";
    }

    @Override // X.C1444470naE, com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C1444470naE
    public final void zh(List<LiveTypeButton> buttonList, PreviewWidgetContext previewWidgetContext) {
        C280670AsY c280670AsYLIZIZ;
        C280670AsY c280670AsYLIZIZ2;
        C1444370na4 c1444370na4;
        Observable<AbstractC1444290nZw> observableLIZ;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(buttonList, "buttonList");
        Intrinsics.checkNotNullParameter(previewWidgetContext, "previewWidgetContext");
        if (CollectionUtils.isEmpty(buttonList)) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ca__res_0x7f0a136e));
        for (LiveTypeButton data : buttonList) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            C1444500naH c1444500naH = new C1444500naH(context);
            PreviewWidgetContext dataContext = Jg();
            InterfaceC1445080nbD interfaceC1445080nbD = this.f;
            if (interfaceC1445080nbD != null) {
                c280670AsYLIZIZ = interfaceC1445080nbD.LIZIZ();
            } else {
                c280670AsYLIZIZ = null;
            }
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(dataContext, "dataContext");
            ((TextView) c1444500naH.LIZ(R.id.ca0)).setText(c1444500naH.getContext().getString(data.getTitleId()));
            if (C1409070mf8.LIZ().booleanValue() && dataContext.tl1().getValue().booleanValue() && data.getRemoteTitle().length() > 0) {
                ((TextView) c1444500naH.LIZ(R.id.ca0)).setText(data.getRemoteTitle());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1444500naH, new ACListenerS19S0400000_30(data, dataContext, c1444500naH, c280670AsYLIZIZ, 1));
            if (StartPageAbConfig.LIZLLL()) {
                InterfaceC1445080nbD interfaceC1445080nbD2 = this.f;
                if (interfaceC1445080nbD2 != null && (c280670AsYLIZIZ2 = interfaceC1445080nbD2.LIZIZ()) != null && (c1444370na4 = (C1444370na4) c280670AsYLIZIZ2.getAbility(C1444370na4.class)) != null && (observableLIZ = c1444370na4.LIZ()) != null && (disposableSubscribe = observableLIZ.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS253S0300000_30(c1444500naH, (C1444500naH) data, (LiveTypeButton) buttonList, (List<LiveTypeButton>) 10), 209))) != null) {
                    IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
                }
            } else {
                DataContextExtensionKt.LIZ(previewWidgetContext.gl1(), new ALambdaS253S0300000_30(c1444500naH, (C1444500naH) data, (LiveTypeButton) buttonList, (List<LiveTypeButton>) 11));
            }
            ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ca__res_0x7f0a136e)).addView(c1444500naH);
            if (buttonList.indexOf(data) < buttonList.size() - 1) {
                ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ca__res_0x7f0a136e)).addView(new View(getContext()), new LinearLayout.LayoutParams((int) UIUtils.dip2Px(getContext(), 28.0f), (int) UIUtils.dip2Px(getContext(), 1.0f)));
            }
        }
    }
}
