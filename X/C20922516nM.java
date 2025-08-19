package X;

import com.bytedance.android.livesdk.link.model.IBattleRival;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16nM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20922516nM {
    public static final boolean LIZ(IBattleRival iBattleRival) {
        List<IRoom> participantRooms;
        Intrinsics.checkNotNullParameter(iBattleRival, "<this>");
        if (iBattleRival.getParticipantRooms() == null || (((participantRooms = iBattleRival.getParticipantRooms()) != null && participantRooms.isEmpty()) || (iBattleRival.getRoomScene() != 1 && iBattleRival.getRoomScene() != 7))) {
            return false;
        }
        return true;
    }
}
