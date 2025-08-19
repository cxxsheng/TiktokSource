package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewLoadingLineWidget;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewPaidLiveWidget;
import com.ss.android.ugc.aweme.feed.widget.gamesticker.LivePreviewGameStickerWidgetV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zqx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C916680Zqx extends VHWidget {
    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
    }

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "PreviewLayerOneAreaWidget";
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
        return R.id.o51;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        if (C916650Zqu.LIZ) {
            return R.layout.__res_0x7f0d2208;
        }
        return 0;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void li(Function1<? super Class<? extends VHWidget>, Unit> registerAction) {
        Intrinsics.checkNotNullParameter(registerAction, "registerAction");
        if (!C916650Zqu.LIZ) {
            registerAction.invoke(C916640Zqt.class);
        }
        registerAction.invoke(LivePreviewPaidLiveWidget.class);
        registerAction.invoke(LivePreviewLoadingLineWidget.class);
        registerAction.invoke(LivePreviewGameStickerWidgetV2.class);
        registerAction.invoke(C927040a7f.class);
        registerAction.invoke(C953130ank.class);
        registerAction.invoke(C930090aCa.class);
    }
}
