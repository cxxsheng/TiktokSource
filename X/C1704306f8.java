package X;

import android.content.Context;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;

/* renamed from: X.06f8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1704306f8 {
    public static boolean LIZ;
    public static long LIZIZ = -1;
    public static boolean LIZJ;
    public static boolean LIZLLL;

    public static boolean LIZ() {
        InterfaceC1819206xf interfaceC1819206xfLIZJ;
        InterfaceC1702406ep<InterfaceC1732506jg> interfaceC1702406epEl1;
        InterfaceC1732506jg value;
        if (AnonymousClass0701.LIZLLL().isSaas() || ((interfaceC1819206xfLIZJ = C1704906fE.LIZJ()) != null && !interfaceC1819206xfLIZJ.LJIJ(null, PaidInteractEntry.CONTROL_ENTRY_FLOAT_WINDOW))) {
            return false;
        }
        ReplayDataContext.Q.getClass();
        ReplayDataContext replayDataContextLIZ = C1704406f9.LIZ();
        if (replayDataContextLIZ != null && (interfaceC1702406epEl1 = replayDataContextLIZ.el1()) != null && (value = interfaceC1702406epEl1.getValue()) != null && value.LIZJ(Boolean.FALSE, Boolean.FALSE, false)) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(Context context) {
        if (LIZ() && AnonymousClass0731.LJI.LIZ().booleanValue() && C1704206f7.LIZ().LIZIZ(context)) {
            return true;
        }
        return false;
    }
}
