package com.bytedance.android.livesdk.interactivity.chatchannel.widget;

import X.C1575390qzO;
import X.C1576740r1Z;
import X.C1578920r55;
import X.InterfaceC1162204Zt;
import X.InterfaceC1579360r5n;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.interactivity.api.comment.event.OpenInputSource;
import com.bytedance.android.livesdk.rxbus.RxBus;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS916S0100000_32;

/* loaded from: classes27.dex */
public final class ChatChannelCommentWidget extends AbsChatChannelCommentWidget {
    @Override // com.bytedance.android.livesdk.interactivity.chatchannel.widget.AbsChatChannelCommentWidget, com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.interactivity.chatchannel.widget.AbsChatChannelCommentWidget
    public final void Jg() {
        InterfaceC1162204Zt<C1578920r55> state;
        Disposable disposableLIZ;
        InterfaceC1579360r5n interfaceC1579360r5nLJII = ChatChannelUtils.LJII(getRoomContext());
        if (interfaceC1579360r5nLJII != null && (state = interfaceC1579360r5nLJII.getState()) != null && (disposableLIZ = DataContextExtensionKt.LIZ(state, new ALambdaS916S0100000_32(this, 613))) != null) {
            RxUtilKt.LIZIZ(disposableLIZ, this.f);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.chatchannel.widget.AbsChatChannelCommentWidget
    public final void Kg(boolean z) {
        C1578920r55 value;
        InterfaceC1162204Zt<C1578920r55> state;
        InterfaceC1579360r5n interfaceC1579360r5nLJII = ChatChannelUtils.LJII(getRoomContext());
        if (interfaceC1579360r5nLJII != null && (state = interfaceC1579360r5nLJII.getState()) != null) {
            value = state.getValue();
        } else {
            value = null;
        }
        if (C1576740r1Z.LIZ(value)) {
            long jLIZLLL = ChatChannelUtils.LIZLLL(getDataContext());
            C1575390qzO c1575390qzO = new C1575390qzO();
            c1575390qzO.LIZLLL = z;
            c1575390qzO.LJIIL = 1;
            c1575390qzO.LJIILIIL = jLIZLLL;
            c1575390qzO.LJIIJJI = OpenInputSource.ChatChannel;
            RxBus.LIZJ().LIZ(c1575390qzO);
        }
    }
}
