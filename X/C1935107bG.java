package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBubble;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07bG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1935107bG implements InterfaceC1644080smB, C07VH {
    public final RoomContext a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public final InterfaceC1473450oKy<IconBubbleCommand> LIZ() {
        InterfaceC1702406ep<InterfaceC1473450oKy<IconBubbleCommand>> interfaceC1702406epBn1;
        RoomContext roomContext = this.a;
        if (roomContext != null && (interfaceC1702406epBn1 = roomContext.bn1()) != null) {
            return interfaceC1702406epBn1.getValue();
        }
        return null;
    }

    @Override // X.InterfaceC1644080smB
    public final void ld(Object holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        InterfaceC1473450oKy<IconBubbleCommand> interfaceC1473450oKyLIZ = LIZ();
        if (interfaceC1473450oKyLIZ != null) {
            interfaceC1473450oKyLIZ.ld(holder);
        }
    }

    @Override // X.InterfaceC1644080smB
    public final void unlock(Object holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        InterfaceC1473450oKy<IconBubbleCommand> interfaceC1473450oKyLIZ = LIZ();
        if (interfaceC1473450oKyLIZ != null) {
            interfaceC1473450oKyLIZ.unlock(holder);
        }
    }

    public C1935107bG(InterfaceC1936107bQ inst) {
        Intrinsics.checkNotNullParameter(inst, "inst");
        this.a = (RoomContext) inst.LIZ().LIZJ(C1936007bP.LIZ);
    }

    @Override // X.InterfaceC1644080smB
    public final void f51(C1933507b0 command, int i, Context context, View anchorView, Function0<Unit> onClickButtonArea) {
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(onClickButtonArea, "onClickButtonArea");
        InterfaceC1473450oKy<IconBubbleCommand> interfaceC1473450oKyLIZ = LIZ();
        if (interfaceC1473450oKyLIZ != null) {
            interfaceC1473450oKyLIZ.cf0(new IconBubbleCommand(command.LIZ, command.LIZIZ, command.LIZJ, command.LIZLLL, command.LJ, command.LJFF, command.LJI, command.LJII, command.LJIIIIZZ, command.LJIIIZ, null, null, null), i, new ToolbarBubble(context, anchorView), onClickButtonArea);
        }
    }
}
