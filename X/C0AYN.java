package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.common.utility.Lists;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AYN, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AYN {
    public static final long LIZ(IBaseUser iBaseUser) {
        Intrinsics.checkNotNullParameter(iBaseUser, "<this>");
        C0AGW ownRoom = iBaseUser.getOwnRoom();
        if (ownRoom == null) {
            return 0L;
        }
        C0AGV c0agv = (C0AGV) ownRoom;
        if (Lists.isEmpty(c0agv.LIZ)) {
            return 0L;
        }
        return c0agv.LIZ.get(0).longValue();
    }
}
