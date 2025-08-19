package X;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.like.controller.DoubleLikeManager;
import com.bytedance.android.livesdk.message.model.DoubleLikeUserDetail;
import com.bytedance.android.livesdkapi.message.Text;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rqX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1608340rqX extends AbstractC1588240rK7 implements InterfaceC1608390rqc {
    public static final /* synthetic */ int c = 0;
    public final RoomContext b;

    @Override // X.InterfaceC1608390rqc
    public final void LJII(DoubleLikeManager vm, int i, int i2, Text normalText, Text joinText) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(normalText, "normalText");
        Intrinsics.checkNotNullParameter(joinText, "joinText");
    }

    static {
        new C1587530rIy(C1303410jui.LIZJ(), C1303410jui.LIZIZ());
    }

    @Override // X.AbstractC1588240rK7
    public final void LJIILLIIL() {
        InterfaceC1702406ep<InterfaceC1608350rqY> interfaceC1702406epBl1;
        InterfaceC1608350rqY value;
        C1709906g2 c1709906g2LIZ = C1709506fy.LIZ(this.b);
        if (c1709906g2LIZ != null && (interfaceC1702406epBl1 = c1709906g2LIZ.bl1()) != null && (value = interfaceC1702406epBl1.getValue()) != null) {
            value.Zz0(this);
        }
    }

    public C1608340rqX(RoomContext roomContext) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.b = roomContext;
    }

    @Override // X.AbstractC1588240rK7
    public final void LJIILL(InterfaceC1585630rFu publicScreenContext) {
        InterfaceC1702406ep<InterfaceC1608350rqY> interfaceC1702406epBl1;
        InterfaceC1608350rqY value;
        Intrinsics.checkNotNullParameter(publicScreenContext, "publicScreenContext");
        C1709906g2 c1709906g2LIZ = C1709506fy.LIZ(this.b);
        if (c1709906g2LIZ != null && (interfaceC1702406epBl1 = c1709906g2LIZ.bl1()) != null && (value = interfaceC1702406epBl1.getValue()) != null) {
            value.cV0(this, false);
        }
    }

    @Override // X.InterfaceC1608390rqc
    public final void LIZ(InterfaceC1608350rqY vm, int i) {
        Intrinsics.checkNotNullParameter(vm, "vm");
    }

    @Override // X.InterfaceC1608390rqc
    public final void LJIIIIZZ(DoubleLikeManager vm, C1597420rYv detail) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(detail, "detail");
    }

    @Override // X.InterfaceC1608390rqc
    public final void LJIIIZ(InterfaceC1608350rqY vm, List<? extends DoubleLikeUserDetail> userRank) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(userRank, "userRank");
    }

    @Override // X.InterfaceC1608390rqc
    public final void LJIIJJI(InterfaceC1608350rqY vm, C1597420rYv detail) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(detail, "detail");
    }
}
