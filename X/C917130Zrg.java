package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.experiment.LivePreviewDialogOpt;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewDeleteWidgetOpt;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewFeedbackWidget;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewTipWidget;
import com.ss.android.ugc.aweme.feed.widget.backCard.LivePreviewRoomBackCardWidget;
import com.ss.android.ugc.aweme.feed.widget.desktopguide.TabLiveIconDesktopGuideWidget;
import com.ss.android.ugc.aweme.feed.widget.desktopguide.TabliveFollowDesktopGuideWidget;
import com.ss.android.ugc.aweme.feed.widget.livetabrecom.ComplexPreviewTabLiveGuideWidget;
import com.ss.android.ugc.aweme.feed.widget.livetabrecom.PreviewTabLiveGuideWidget;
import com.ss.android.ugc.aweme.feed.widget.livetabrecom.TablivePintopGuideWidget;
import com.ss.android.ugc.aweme.feed.widget.mannor.LivePreviewMannorExpandWidget;
import com.ss.android.ugc.aweme.feed.widget.pageguide.PreviewBroadcastGuideWidget;
import com.ss.android.ugc.aweme.feed.widget.roomback.promotioncard.LivePreviewRoomBackPromotionCardWidget;
import com.ss.android.ugc.aweme.feed.widget.roombacksearchcard.LivePreviewRoomBackSearchCardWidget;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zrg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C917130Zrg extends VHWidget {
    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
    }

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "PreviewDialogAreaWidget";
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.o50;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        if (C916650Zqu.LIZ) {
            return R.layout.__res_0x7f0d2205;
        }
        return 0;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void li(Function1<? super Class<? extends VHWidget>, Unit> registerAction) {
        Intrinsics.checkNotNullParameter(registerAction, "registerAction");
        if (!((Boolean) LivePreviewDeleteWidgetOpt.LIZ.getValue()).booleanValue()) {
            registerAction.invoke(LivePreviewTipWidget.class);
        }
        registerAction.invoke(LivePreviewRoomBackCardWidget.class);
        registerAction.invoke(LivePreviewRoomBackSearchCardWidget.class);
        registerAction.invoke(LivePreviewRoomBackPromotionCardWidget.class);
        if (LivePreviewDialogOpt.LIZ()) {
            registerAction.invoke(LivePreviewFeedbackWidget.class);
        }
        registerAction.invoke(LivePreviewMannorExpandWidget.class);
        registerAction.invoke(PreviewTabLiveGuideWidget.class);
        registerAction.invoke(ComplexPreviewTabLiveGuideWidget.class);
        registerAction.invoke(PreviewBroadcastGuideWidget.class);
        registerAction.invoke(TabliveFollowDesktopGuideWidget.class);
        registerAction.invoke(TablivePintopGuideWidget.class);
        registerAction.invoke(TabLiveIconDesktopGuideWidget.class);
    }
}
