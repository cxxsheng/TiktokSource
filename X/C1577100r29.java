package X;

import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.interactivity.api.comment.event.OpenInputSource;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.AbsChatChannelCommentWidget;
import com.bytedance.android.livesdk.rxbus.RxBus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r29, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1577100r29 extends AbsChatChannelCommentWidget {
    @Override // com.bytedance.android.livesdk.interactivity.chatchannel.widget.AbsChatChannelCommentWidget, com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.interactivity.chatchannel.widget.AbsChatChannelCommentWidget
    public final void Jg() {
        ViewGroup containerView = this.containerView;
        Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
        UtilityKotlinExtentionsKt.LJIL(containerView);
    }

    @Override // com.bytedance.android.livesdk.interactivity.chatchannel.widget.AbsChatChannelCommentWidget
    public final void Kg(boolean z) {
        long jLIZLLL = ChatChannelUtils.LIZLLL(getDataContext());
        C1575390qzO c1575390qzO = new C1575390qzO();
        c1575390qzO.LIZLLL = z;
        c1575390qzO.LJIIL = 1;
        c1575390qzO.LJIILIIL = jLIZLLL;
        c1575390qzO.LJIIJJI = OpenInputSource.ChatChannel;
        RxBus.LIZJ().LIZ(c1575390qzO);
    }
}
