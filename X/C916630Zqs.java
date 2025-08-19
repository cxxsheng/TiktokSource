package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.base.NoPriority;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.widget.LiveVoipPreviewNikeNameWidget;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zqs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C916630Zqs extends AbstractC916820ZrB {
    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
    }

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "PreviewVoipLeftAreaGroupWidget";
    }

    @Override // X.AbstractC916820ZrB, X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.o60;
    }

    @Override // X.AbstractC916820ZrB
    public final InterfaceC916870ZrG ui() {
        return NoPriority.NO_PRIORITY;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void li(Function1<? super Class<? extends VHWidget>, Unit> registerAction) {
        Intrinsics.checkNotNullParameter(registerAction, "registerAction");
        registerAction.invoke(C923440a1r.class);
        registerAction.invoke(C0ZOI.class);
        registerAction.invoke(LiveVoipPreviewNikeNameWidget.class);
    }
}
