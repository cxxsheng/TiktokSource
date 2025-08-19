package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16rC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20946316rC {
    public static final boolean LIZ(IRoom iRoom) {
        Intrinsics.checkNotNullParameter(iRoom, "<this>");
        if (iRoom.getId() > 0 && iRoom.getOwner() != null) {
            return true;
        }
        return false;
    }
}
