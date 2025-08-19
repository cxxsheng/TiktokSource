package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r0n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576260r0n {
    public static final boolean LIZ(IRoom iRoom) {
        Intrinsics.checkNotNullParameter(iRoom, "<this>");
        if (iRoom.getId() > 0 && iRoom.getOwner() != null) {
            return true;
        }
        return false;
    }
}
