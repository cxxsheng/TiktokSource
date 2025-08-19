package X;

import android.view.View;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.livesdk.chatroom.gamestickerv2.GameStickerSetting;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04IH, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04IH extends AbstractC1132304Og<LiveContext> implements C04LD {
    public C1HOP b;

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIJJI(C1116204Ib context) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.LIZJ(C04LD.class, this);
    }

    @Override // X.AbstractC1132304Og
    public final void LJ(C1116204Ib context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Long l = context.LIZJ;
        if (l != null) {
            long jLongValue = l.longValue();
            C1HOP c1hop = this.b;
            if (c1hop != null) {
                c1hop.zh(jLongValue);
            }
        }
    }

    @Override // X.C04LD
    public final void e00(Room room, boolean z) {
        Intrinsics.checkNotNullParameter(room, "room");
        C1HOP c1hop = this.b;
        if (c1hop != null) {
            c1hop.wh(room, "interact", z);
        }
    }

    @Override // X.AbstractC1132304Og
    public final void LJII(C1116204Ib context, C04JD c04jd) {
        C1HOP c1hop;
        Intrinsics.checkNotNullParameter(context, "context");
        Room room = context.LJIJ;
        if (room != null && (c1hop = this.b) != null) {
            c1hop.xh(room);
        }
    }

    @Override // X.AbstractC1132304Og
    public final void LIZLLL(C1116204Ib context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (containerLifecycle == ContainerLifecycle.ON_VIEW_CREATE) {
            RoomSession roomSession = C04IU.LIZJ(context).LIZLLL;
            RecyclableWidgetManager recyclableWidgetManager = C04IU.LJI(context).LIZJ;
            View view = context.LJIIJJI;
            if (roomSession != null && roomSession.LJIIL != 0) {
                GameStickerSetting gameStickerSetting = GameStickerSetting.LIZ;
                Boolean bool = (Boolean) GameStickerSetting.LIZIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(bool, "<get-enableRefactor>(...)");
                if (bool.booleanValue() && recyclableWidgetManager != null && this.b == null && view != null) {
                    C1HOP c1hop = new C1HOP(context.LJII, view, roomSession.LJIIL, roomSession.LIZIZ);
                    this.b = c1hop;
                    recyclableWidgetManager.load(R.id.y2__res_0x7f0aa367, (Widget) c1hop, false);
                }
            }
        }
    }
}
