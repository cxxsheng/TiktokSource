package com.bytedance.android.live.broadcast.widget;

import X.AbstractC1444290nZw;
import X.C1438100nPx;
import X.C1444350na2;
import X.C1621630sBy;
import Y.ACListenerS43S0100000_6;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PreviewCustomerServiceWidget extends AbsPreviewWidget {
    public C1438100nPx p;
    public boolean q;

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewCustomerServiceWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d387b;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a135";
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.q = false;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        View view = this.contentView;
        if (view != null) {
            LiveAccessibilityHelper.LIZ(view, C1621630sBy.LJJIII(R.string.__res_0x7f119f3e));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.contentView, new ACListenerS43S0100000_6(this, 82));
        IPreviewWidget.DefaultImpls.LIZ(this, Jg().bl1(new ALambdaS890S0100000_6(this, 45)));
        if (Jg().tl1().getValue().booleanValue()) {
            Lg(Jg().gl1().getValue());
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void uh(AbstractC1444290nZw titleType) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(titleType, "titleType");
        if ((titleType instanceof C1444350na2) && (viewGroup = this.containerView) != null) {
            viewGroup.setVisibility(4);
        }
    }
}
