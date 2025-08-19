package X;

import com.bytedance.android.xr.statemachine.RoomState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xDk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1814930xDk {
    public static boolean LIZIZ(RoomState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return RoomState.endStateList.contains(state);
    }

    public static boolean LIZ(RoomState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (!RoomState.endStateList.contains(state) && state != RoomState.WAITCLOSE) {
            return false;
        }
        return true;
    }
}
