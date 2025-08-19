package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewDeleteWidgetOpt;
import com.ss.android.ugc.aweme.feed.widget.LiveFullScreenMallWidget;
import com.ss.android.ugc.aweme.feed.widget.LiveHandleInnerBackWidget;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewCheckAliveWidget;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewCommonMobWidget;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewMicFunctionWidget;
import com.ss.android.ugc.aweme.feed.widget.LiveSeiProcessorWidget;
import com.ss.android.ugc.aweme.feed.widget.mannor.LivePreviewCommonMannorWidget;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zrj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C917160Zrj extends VHWidget {
    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
    }

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "PreviewCommonFunctionGroupWidget";
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void li(Function1<? super Class<? extends VHWidget>, Unit> registerAction) {
        Intrinsics.checkNotNullParameter(registerAction, "registerAction");
        registerAction.invoke(LiveSeiProcessorWidget.class);
        registerAction.invoke(C928040a9H.class);
        registerAction.invoke(LivePreviewCheckAliveWidget.class);
        registerAction.invoke(LivePreviewCommonMobWidget.class);
        registerAction.invoke(C917490ZsG.class);
        registerAction.invoke(LivePreviewMicFunctionWidget.class);
        registerAction.invoke(LivePreviewCommonMannorWidget.class);
        if (!((Boolean) LivePreviewDeleteWidgetOpt.LIZ.getValue()).booleanValue()) {
            registerAction.invoke(LiveFullScreenMallWidget.class);
        }
        registerAction.invoke(C917250Zrs.class);
        registerAction.invoke(LiveHandleInnerBackWidget.class);
    }
}
