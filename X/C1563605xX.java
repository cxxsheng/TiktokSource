package X;

import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.event.LinkCrossRoomEvent;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05xX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1563605xX {
    public static final float LIZ;
    public static final int LIZIZ;

    static {
        C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b9e);
        LIZ = C1621630sBy.LIZIZ(150.0f);
        LIZIZ = UtilityKotlinExtentionsKt.LJIIJ(80);
    }

    @JvmStatic
    public static final void LIZ(LinkCrossRoomEvent event, int i) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 0) {
            Object obj = event.LIZIZ;
            if (obj instanceof Integer) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = i - ((int) (((Integer) obj).intValue() + C1621630sBy.LIZIZ(26.0f)));
                if (iIntValue < C1621630sBy.LIZIZ(90.0f)) {
                    iIntValue = (int) C1621630sBy.LIZIZ(90.0f);
                }
                C1640606Nt.e.getClass();
                C1640606Nt c1640606NtLIZ = C1532905sa.LIZ();
                if (c1640606NtLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1640606NtLIZ.d.LIZ(c1640606NtLIZ, C1640606Nt.f[2])) != null) {
                    interfaceC1162304Zu.setValue(Integer.valueOf(iIntValue));
                }
            }
        }
    }
}
