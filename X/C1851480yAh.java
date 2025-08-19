package X;

import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.familiar.CloseFriendsMsgPullCoexist;

/* renamed from: X.0yAh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1851480yAh {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getFriends().LJIIJ()) {
            if (((Boolean) CloseFriendsMsgPullCoexist.LIZ.getValue()).booleanValue() || !platformAbility.getFriends().isExperimentOn() || platformAbility.getMoment().LJJLIIIJJI()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
