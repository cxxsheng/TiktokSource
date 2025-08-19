package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import kotlin.jvm.JvmStatic;

/* renamed from: X.07et, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1957607et {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final int LIZ(UserProfileEvent userProfileEvent) {
        IBaseUser iBaseUser;
        IBaseUser iBaseUser2;
        if (userProfileEvent == null) {
            return 0;
        }
        if (userProfileEvent.mysteryMan == 2 || (((iBaseUser = userProfileEvent.user) != null && iBaseUser.getMysteryMan() == 2) || ((iBaseUser2 = userProfileEvent.user) != null && iBaseUser2.isAnonymous()))) {
            return 2;
        }
        if (userProfileEvent.mysteryMan != 1) {
            IBaseUser iBaseUser3 = userProfileEvent.user;
            if (iBaseUser3 == null || iBaseUser3.getMysteryMan() != 1) {
                return 0;
            }
            return 1;
        }
        return 1;
    }
}
