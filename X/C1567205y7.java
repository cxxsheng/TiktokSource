package X;

import android.content.Context;
import com.bytedance.android.live.core.tetris.componentx.ability.AbilityCenter;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05y7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1567205y7 extends MiddlewareBaseLayerContext {
    public final InterfaceC1572905z2 LJIIIZ;

    @Override // com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext, com.bytedance.android.live.core.tetris.layer.LayerContext
    public InterfaceC1572905z2 LIZ() {
        return this.LJIIIZ;
    }

    public final RoomContext LIZIZ() {
        MiddlewareRoomContext middlewareRoomContext = this.LJI;
        if (middlewareRoomContext instanceof RoomContext) {
            return (RoomContext) middlewareRoomContext;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1567205y7(Context context, DataCenter dataCenter, AbilityCenter abilityCenter) {
        super(context, dataCenter, abilityCenter);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(abilityCenter, "abilityCenter");
        this.LJIIIZ = abilityCenter;
    }
}
