package X;

import com.bytedance.android.live.platformplayer.depend.ILivePlatformPlayerRoomDepend;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Km, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1122504Km implements ILivePlatformPlayerRoomDepend {
    public final RoomSession LIZ;

    @Override // com.bytedance.android.live.platformplayer.depend.ILivePlatformPlayerRoomDepend
    public final int statusBarHeight() {
        C1131204Nv c1131204Nv = this.LIZ.LLIIJLIL;
        if (c1131204Nv != null) {
            return c1131204Nv.LIZJ;
        }
        return 0;
    }

    public C1122504Km(RoomSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.LIZ = session;
    }
}
