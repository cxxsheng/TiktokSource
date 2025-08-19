package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.event.RoomStatusEvent;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aUZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C941240aUZ implements InterfaceC941250aUa {
    public static final C941240aUZ LIZ = new C941240aUZ();

    @Override // X.InterfaceC941250aUa
    public final C10PY LIZ(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C10PY(context);
    }

    @Override // X.InterfaceC941250aUa
    public final void LIZIZ(List<? extends User> list) throws NumberFormatException {
        LiveOuterService.LLLLLLIL().LLIFFJFJJ().LJIIIIZZ(list, new C634802Sx(list));
    }

    public static void LIZJ(User user) {
        RoomStatusEvent roomStatusEvent = new RoomStatusEvent();
        String uid = user.getUid();
        if (uid == null) {
            uid = "";
        }
        roomStatusEvent.b = Long.parseLong(uid);
        roomStatusEvent.a = user.roomId;
        roomStatusEvent.d = !user.isLive();
        EventBusWrapper.post(roomStatusEvent);
    }
}
