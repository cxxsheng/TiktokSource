package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rFr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1585600rFr {
    public static final void LIZ(Function1 action, RoomContext roomContext) {
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC1702406ep<ViewModel> interfaceC1702406epSl1 = roomContext.Sl1();
        if (interfaceC1702406epSl1 != null) {
            interfaceC1702406epSl1.LIZ(new ALambdaS916S0100000_32(action, 467));
        }
    }
}
