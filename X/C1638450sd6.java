package X;

import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sd6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1638450sd6 {
    public static final boolean LIZ(NormalGiftMessage normalGiftMessage, NormalGiftMessage newMsg) {
        Intrinsics.checkNotNullParameter(newMsg, "newMsg");
        if (normalGiftMessage == null) {
            return false;
        }
        String strLJIJI = normalGiftMessage.LJIJI();
        if ((strLJIJI != null && !strLJIJI.equals(newMsg.LJIJI())) || normalGiftMessage.p || newMsg.p) {
            return false;
        }
        return true;
    }
}
