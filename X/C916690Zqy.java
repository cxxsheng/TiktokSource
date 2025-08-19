package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.base.NoPriority;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewDeleteWidgetOpt;
import com.ss.android.ugc.aweme.feed.widget.LiveFullScreenProductCardWidget;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewLabelWidget;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewNickNameWidget;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zqy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C916690Zqy extends AbstractC916820ZrB {
    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
    }

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "PreviewLeftAreaGroupWidget";
    }

    @Override // X.AbstractC916820ZrB, X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.o52;
    }

    @Override // X.AbstractC916820ZrB, com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        super.ti();
    }

    @Override // X.AbstractC916820ZrB
    public final InterfaceC916870ZrG ui() {
        return NoPriority.NO_PRIORITY;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        if (C916650Zqu.LIZ) {
            return R.layout.__res_0x7f0d220b;
        }
        return 0;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void li(Function1<? super Class<? extends VHWidget>, Unit> registerAction) {
        Intrinsics.checkNotNullParameter(registerAction, "registerAction");
        registerAction.invoke(C923440a1r.class);
        registerAction.invoke(LivePreviewNickNameWidget.class);
        if (!((Boolean) LivePreviewDeleteWidgetOpt.LIZ.getValue()).booleanValue()) {
            registerAction.invoke(LiveFullScreenProductCardWidget.class);
        }
        registerAction.invoke(LivePreviewLabelWidget.class);
        registerAction.invoke(C916730Zr2.class);
        registerAction.invoke(C916750Zr4.class);
    }
}
