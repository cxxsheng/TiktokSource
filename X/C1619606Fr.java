package X;

import Y.AConsumerS91S0100000_3;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.widgetdescriptor.template.container.Landscape1_2Container;
import com.bytedance.ies.bullet.core.device.UIUtils;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Fr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1619606Fr extends ViewLayerDelegate<C1567305y8> {
    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void LJII(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate, com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [com.bytedance.android.live.core.tetris.layer.LayerContext] */
    @Override // com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate
    public final void LJI(Element<?> element) {
        InterfaceC1162204Zt interfaceC1162204Zt;
        Observable observableOnValueChanged;
        InterfaceC1162304Zu interfaceC1162304Zu;
        Intrinsics.checkNotNullParameter(element, "element");
        if (Intrinsics.areEqual(element.e, C1612306Cw.LJIIZILJ)) {
            RoomContext roomContextLIZIZ = ((C1567205y7) LJFF()).LIZIZ();
            if (roomContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZIZ.a8.LIZ(roomContextLIZIZ, MiddlewareRoomContext.z8[280])) != null) {
                if (((Number) interfaceC1162304Zu.getValue()).floatValue() > 0.0f) {
                    LJIIIZ(element.e, Landscape1_2Container.Companion.LIZ(UIUtils.INSTANCE.px2dip(LJFF().LIZ, r2), (C1567305y8) LJFF()));
                }
            }
            RoomContext roomContextLIZIZ2 = ((C1567205y7) LJFF()).LIZIZ();
            if (roomContextLIZIZ2 != null && (interfaceC1162204Zt = (InterfaceC1162204Zt) roomContextLIZIZ2.a8.LIZ(roomContextLIZIZ2, MiddlewareRoomContext.z8[280])) != null && (observableOnValueChanged = interfaceC1162204Zt.onValueChanged()) != null) {
                ((InterfaceC918970Zue) observableOnValueChanged.as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, (C1619606Fr) element, (Element<?>) MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), 636));
            }
        }
    }
}
