package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewAdUniversalWidget;
import com.ss.android.ugc.aweme.feed.widget.barrage.PreviewLongPressGuideWidget;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a69, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C926100a69 extends VHWidget {
    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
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
        return R.id._0y3_res_0x7f0aaf6a;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        if (C916650Zqu.LIZ) {
            return R.layout.__res_0x7f0d226e;
        }
        return 0;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void li(Function1<? super Class<? extends VHWidget>, Unit> registerAction) {
        Intrinsics.checkNotNullParameter(registerAction, "registerAction");
        if (C06K4.LIZ().LJFF() && C916650Zqu.LIZ) {
            ALogger.i("LivePreviewDanmakuUtil", "LivePreviewTopLayerGroupWidget register PreviewLongPressGuideWidget");
            registerAction.invoke(PreviewLongPressGuideWidget.class);
        }
        registerAction.invoke(LivePreviewAdUniversalWidget.class);
    }
}
