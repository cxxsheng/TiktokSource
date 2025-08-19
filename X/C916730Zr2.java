package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.base.NoPriority;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.widget.ExtendAreaWidget;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewActivitiesWidget;
import com.ss.android.ugc.aweme.feed.widget.PreviewBottomFollowWidget;
import com.ss.android.ugc.aweme.feed.widget.bottomguide.BottomGuideWidget;
import com.ss.android.ugc.aweme.feed.widget.bottomlivetabguide.LiveTabBottomGuideWidget;
import com.ss.android.ugc.aweme.feed.widget.mannor.LivePreviewMannorPinnedWidget;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zr2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C916730Zr2 extends AbstractC916820ZrB {
    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
    }

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LivePreviewExtendGroupWidget";
    }

    @Override // X.AbstractC916820ZrB, X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.uh8;
    }

    @Override // X.AbstractC916820ZrB, com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        super.ti();
    }

    @Override // X.AbstractC916820ZrB
    public final InterfaceC916870ZrG ui() {
        return NoPriority.NO_PRIORITY;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void li(Function1<? super Class<? extends VHWidget>, Unit> registerAction) {
        Intrinsics.checkNotNullParameter(registerAction, "registerAction");
        registerAction.invoke(ExtendAreaWidget.class);
        registerAction.invoke(BottomGuideWidget.class);
        registerAction.invoke(LivePreviewActivitiesWidget.class);
        registerAction.invoke(LivePreviewMannorPinnedWidget.class);
        registerAction.invoke(LiveTabBottomGuideWidget.class);
        registerAction.invoke(PreviewBottomFollowWidget.class);
    }
}
