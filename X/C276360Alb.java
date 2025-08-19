package X;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.rxbus.RxBus;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS837S0100000_6;

/* renamed from: X.0Alb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C276360Alb {
    @JvmStatic
    public static final void LIZ(Function0 function0) {
        InterfaceC1162704Zy<Function2<Function0<Unit>, Function0<Unit>, Unit>> interfaceC1162704ZyEl1;
        Function2<Function0<Unit>, Function0<Unit>, Unit> value;
        RoomContext.R9.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(0L, null);
        if (roomContextLIZ != null && (interfaceC1162704ZyEl1 = roomContextLIZ.El1()) != null && interfaceC1162704ZyEl1.getValue() != null) {
            InterfaceC1162704Zy<Function2<Function0<Unit>, Function0<Unit>, Unit>> interfaceC1162704ZyEl12 = roomContextLIZ.El1();
            if (interfaceC1162704ZyEl12 != null && (value = interfaceC1162704ZyEl12.getValue()) != null) {
                value.invoke(new ALambdaS837S0100000_6(function0, (Function0<String>) 181), new ALambdaS837S0100000_6(function0, (Function0<String>) 182));
                return;
            }
            return;
        }
        RxBus.LIZJ().LIZ(new C275940Akv(function0));
    }
}
