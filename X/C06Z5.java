package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.progressbar.IProgressCastService;
import com.bytedance.android.livesdk.widget.LiveThumbProcessViewHolder;
import com.bytedance.android.livesdk.widget.LiveThumbProcessWidget;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Z5, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06Z5 extends LiveThumbProcessWidget {
    @Override // com.bytedance.android.livesdk.widget.LiveThumbProcessWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.widget.LiveThumbProcessWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        super.onUnload();
    }

    @Override // com.bytedance.android.livesdk.widget.LiveThumbProcessWidget
    public final IProgressCastService Ig() {
        return new C06Z4();
    }

    @Override // com.bytedance.android.livesdk.widget.LiveThumbProcessWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        boolean z;
        int iLIZJ;
        InterfaceC1162704Zy<Function0<Boolean>> interfaceC1162704ZySn1;
        Function0<Boolean> value;
        super.onLoad(objArr);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && DataCenterExtensionsKt.isPortrait(dataCenter, true)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
            if (roomContextLIZLLL != null && (interfaceC1162704ZySn1 = roomContextLIZLLL.Sn1()) != null && (value = interfaceC1162704ZySn1.getValue()) != null && value.invoke().booleanValue()) {
                iLIZJ = C1621630sBy.LIZJ(52.0f);
            } else {
                iLIZJ = C1621630sBy.LIZJ(112.0f);
            }
        } else {
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
            if (roomContextLIZLLL2 != null && roomContextLIZLLL2.isMediaRoom()) {
                iLIZJ = C1621630sBy.LIZJ(60.0f);
            } else {
                iLIZJ = C1621630sBy.LIZJ(127.0f);
            }
        }
        LiveThumbProcessViewHolder liveThumbProcessViewHolder = this.c;
        if (liveThumbProcessViewHolder != null) {
            Object value2 = liveThumbProcessViewHolder.LJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            View view = (View) value2;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = iLIZJ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
    }
}
