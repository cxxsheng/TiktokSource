package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0r10, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576390r10 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZIZ() {
        Integer value = C083B.LIZ.getValue();
        if (value != null && value.intValue() == 2) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZJ(IRoom iRoom, boolean z) {
        if (!z || ((iRoom != null && (iRoom.isMediaRoom() || iRoom.isMergeVSRoom())) || !LIZIZ())) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZ(IRoom iRoom, boolean z) {
        Integer value;
        if (!z || ((iRoom != null && (iRoom.isMediaRoom() || iRoom.isMergeVSRoom())) || (value = C083B.LIZ.getValue()) == null || value.intValue() != 1)) {
            return false;
        }
        return true;
    }
}
