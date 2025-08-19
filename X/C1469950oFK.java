package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oFK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1469950oFK {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        if (!LIZIZ(room.getRoomStamps()) || C06KA.LIZ.getValue().LJIIL() != 1) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(List list) {
        C0C2R c0c2r;
        if (list == null || (c0c2r = (C0C2R) CollectionsKt___CollectionsKt.getOrNull(list, 0)) == null || c0c2r.LJ() != 4 || (c0c2r.LIZLLL() != 0 && c0c2r.LIZLLL() != 1)) {
            return false;
        }
        return true;
    }
}
