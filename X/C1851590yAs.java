package X;

import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.ImSearchColorRing;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yAs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1851590yAs {
    public static final LruCache<String, String> LIZ = new LruCache<>(20);

    @JvmStatic
    public static final int LIZ(IMUser iMUser) {
        String uid;
        if (!LIZJ(iMUser) || iMUser == null || (uid = iMUser.getUid()) == null) {
            return 0;
        }
        return PlatformAbility.LIZIZ.getMoment().LIZ(uid);
    }

    @JvmStatic
    public static final void LIZLLL(String str) {
        int i = C1721360ump.LIZ;
        DefaultFlavorService.LIZIZ().LJJIJIIJI();
        if (str == null) {
            Intrinsics.checkNotNullParameter(IMLog.LIZ, "<this>");
        } else {
            LIZ.remove(str);
        }
    }

    @JvmStatic
    public static final boolean LIZJ(IMUser iMUser) {
        String uid;
        int i = C1721360ump.LIZ;
        DefaultFlavorService.LIZIZ().LJJIJIIJI();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if ((!platformAbility.getFriends().LJIIJ()) || !platformAbility.getFamiliar().LIZJ() || iMUser == null || (uid = iMUser.getUid()) == null) {
            return false;
        }
        if (!iMUser.isBlock() && !iMUser.isBlocked() && iMUser.getFollowStatus() == 2) {
            int userNotSee = iMUser.getUserNotSee();
            platformAbility.getProfile().LJIIL();
            if (userNotSee != 1) {
                if (platformAbility.getMoment().LIZ(uid) != 0) {
                    return true;
                }
                return false;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseColorRingViewController user status is not false, user is ");
        sb.append(iMUser);
        sb.append(", \n close status is ");
        IMLog.LIZJ(StringBuilderCache.release(sb));
        return false;
    }

    @JvmStatic
    public static final void LIZIZ(int i, String enterFrom, String uid) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(uid, "uid");
        int i2 = C1721360ump.LIZ;
        DefaultFlavorService.LIZIZ().LJJIJIIJI();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        String strLJIIJ = platformAbility.getMoment().LJIIJ(uid);
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", enterFrom);
        c1849320y7D.LJJIFFI("to_user_id", uid);
        c1849320y7D.LJIL(i, "relation_tag");
        c1849320y7D.LJJIFFI("circle_type", platformAbility.getMoment().getCircleType(uid));
        c1849320y7D.LJJIFFI("circle_source", strLJIIJ);
        c1849320y7D.LJJIFFI("type", "circle");
        if (ImSearchColorRing.LIZJ) {
            c1849320y7D.LJJIFFI("moment_type", platformAbility.getMoment().LJJLIIIIJ(uid));
        }
        c1849320y7D.LJIIZILJ(platformAbility.getMoment().LJJJZ(uid));
        C1866710yZG.LJFF("story_circle_show", c1849320y7D.builder());
    }
}
