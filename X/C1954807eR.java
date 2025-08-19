package X;

import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07eR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1954807eR implements C07VH, C17NW {
    public final InterfaceC1936107bQ a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C17NW
    public final boolean JK0() {
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epIn1;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        MiddlewareRoomContext middlewareRoomContext = (MiddlewareRoomContext) this.a.LIZ().LIZJ(C1936007bP.LIZ);
        if (middlewareRoomContext == null || (interfaceC1702406epIn1 = middlewareRoomContext.in1()) == null || (value = interfaceC1702406epIn1.getValue()) == null || (c312290C5wLJJIII = value.LJJIII()) == null || c312290C5wLJJIII.LIZ != 9) {
            return false;
        }
        return true;
    }

    public C1954807eR(InterfaceC1936107bQ inst) {
        Intrinsics.checkNotNullParameter(inst, "inst");
        this.a = inst;
    }
}
