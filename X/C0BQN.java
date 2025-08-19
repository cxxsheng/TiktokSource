package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BQN, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BQN {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(IRoom iRoom) {
        Map<String, String> anchorABMap;
        String str;
        if (iRoom != null && (anchorABMap = iRoom.getAnchorABMap()) != null && (str = anchorABMap.get("guest_honor_show")) != null && str.length() > 0) {
            return Intrinsics.areEqual(str, "2");
        }
        return ((Boolean) C0Q6W.LJJIZ.getValue(null, C0Q6W.LIZ[37])).booleanValue();
    }
}
