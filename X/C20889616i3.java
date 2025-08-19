package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16i3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20889616i3 {
    public static String LIZ(InterfaceC20889516i2 interfaceC20889516i2, String receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        IAnchorLinkUser guestInfo = interfaceC20889516i2.getContext().LJJLJLI().getGuestInfo(receiver, receiver);
        if (guestInfo != null) {
            return guestInfo.getInteractId();
        }
        return null;
    }

    public static String LIZIZ(InterfaceC20889516i2 interfaceC20889516i2, String receiver) {
        IBaseUser user;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        IAnchorLinkUser guestInfo = interfaceC20889516i2.getContext().LJJLJLI().getGuestInfo(receiver, receiver);
        if (guestInfo != null && (user = guestInfo.getUser()) != null) {
            return C1639270seQ.LIZ(user);
        }
        return null;
    }
}
