package X;

import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aeB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947200aeB {
    public final LiveEndInfo LIZ;
    public final Room LIZIZ;
    public final C0B27 LIZJ;
    public final ArrayList<String> LIZLLL;

    public C947200aeB(LiveEndInfo liveEndInfo, Room anchorRoomInfo, C0B27 c0b27, ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(liveEndInfo, "liveEndInfo");
        Intrinsics.checkNotNullParameter(anchorRoomInfo, "anchorRoomInfo");
        this.LIZ = liveEndInfo;
        this.LIZIZ = anchorRoomInfo;
        this.LIZJ = c0b27;
        this.LIZLLL = arrayList;
    }
}
