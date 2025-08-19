package X;

import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageSource;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nnt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1452940nnt {
    public static C1457080nuZ LIZ() {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C1457080nuZ.class);
        if (c1627510sLSLJFF != null && (c1627510sLSLJFF instanceof C1457080nuZ)) {
            return (C1457080nuZ) c1627510sLSLJFF;
        }
        return null;
    }

    @JvmStatic
    public static void LIZIZ(final MessageSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        MainThreadPostUtils.LJ(new Runnable() { // from class: X.0nnu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1162304Zu interfaceC1162304Zu;
                C1457080nuZ c1457080nuZLIZ = C1452940nnt.LIZ();
                if (c1457080nuZLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1457080nuZLIZ.o.LIZ(c1457080nuZLIZ, C1457080nuZ.E[13])) != null) {
                    interfaceC1162304Zu.setValue(new C1452970nnw(source));
                }
            }
        });
    }

    @JvmStatic
    public static void LIZJ(final AbstractC1456330ntM message) {
        Intrinsics.checkNotNullParameter(message, "message");
        MainThreadPostUtils.LJ(new Runnable() { // from class: X.0nnv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1162304Zu interfaceC1162304Zu;
                C1457080nuZ c1457080nuZLIZ = C1452940nnt.LIZ();
                if (c1457080nuZLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1457080nuZLIZ.o.LIZ(c1457080nuZLIZ, C1457080nuZ.E[13])) != null) {
                    interfaceC1162304Zu.setValue(message);
                }
            }
        });
    }
}
