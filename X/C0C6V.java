package X;

import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C6V, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C6V {
    public static final boolean LIZ;

    static {
        C0CJQ c0cjq = C0CJQ.LIZ;
        c0cjq.getValue().LIZJ();
        LIZ = c0cjq.getValue().LIZLLL();
    }

    public static boolean LIZ(IRoom room, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(room, "room");
        String anchorAbValue = room.getAnchorAbValue("live_backup_sei_enable");
        if (z) {
            z2 = true;
        } else {
            z2 = LIZ;
        }
        if (TextUtils.equals(anchorAbValue, "true") && z2) {
            return true;
        }
        return false;
    }
}
