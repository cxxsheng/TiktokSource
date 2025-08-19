package com.bytedance.android.livesdk.chatroom.replay.toolbar.widget;

import X.C1699006eH;
import X.C1708606fp;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.presenter.ReplayABSToolBarPresenter;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.ss.android.ugc.aweme.R;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayPortraitVideoBottomToolbarWidget extends C1699006eH {
    public static final Set<ToolbarButton> f = SetsKt__SetsKt.setOf((Object[]) new ToolbarButton[]{ToolbarButton.VS_PORTRAIT_OPERATION, ToolbarButton.VS_ACTIVITY_ONE, ToolbarButton.VS_ACTIVITY_TWO, ToolbarButton.VS_ACTIVITY_THREE});
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 181));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 182));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 180));

    @Override // X.C1699006eH, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d42d9;
    }

    @Override // X.C1699006eH, X.AbstractC1699306eK, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C1699006eH, X.AbstractC1699306eK
    public final ReplayABSToolBarPresenter Ig() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        Object value2 = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        Object value3 = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        View view = this.contentView;
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return new C1708606fp((ViewGroup) value, (ImageView) value2, (ViewGroup) value3, view, (FragmentActivity) context, this, this.dataCenter);
    }
}
