package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.ss.android.ugc.aweme.feed.widget.widgetgroup.PreviewLayerRootAreaWidget;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ze7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C908720Ze7 extends PreviewLayerRootAreaWidget {
    @Override // com.ss.android.ugc.aweme.feed.widget.widgetgroup.PreviewLayerRootAreaWidget, com.bytedance.livesdk.preview.base.VHWidget
    public final void li(Function1<? super Class<? extends VHWidget>, Unit> registerAction) {
        Intrinsics.checkNotNullParameter(registerAction, "registerAction");
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.widgetgroup.PreviewLayerRootAreaWidget, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }
}
