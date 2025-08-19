package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdk.chatroom.viewmodel.UserRoomActionContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Aky, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C275970Aky {
    public static UserRoomActionContext LIZ() {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("UserRoomActionContext");
        if (!(c1627510sLSLJFF instanceof UserRoomActionContext)) {
            c1627510sLSLJFF = null;
        }
        return (UserRoomActionContext) c1627510sLSLJFF;
    }

    public static void LIZIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (LIZ() == null) {
            C183P.LIZLLL("UserRoomActionContext", C183P.LIZJ(activity, null).LIZ(UserRoomActionContext.class));
        }
    }
}
