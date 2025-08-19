package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C3i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C311630C3i {
    public static final boolean LIZIZ(int i, int i2) {
        if (i2 == 51) {
            if (i == 0 || i == 1 || i == 4 || i == 5 || i == 8 || i == 9) {
                return false;
            }
        } else if (i <= 5) {
            return false;
        }
        return true;
    }

    public static final boolean LJ(int i) {
        return i == 51 || i == 56 || i == 57 || i == 58;
    }

    public static boolean LIZJ() {
        if (C309430Bxq.LJ() == 16) {
            return true;
        }
        return false;
    }

    public static boolean LJI() {
        int iIntValue;
        int iLJ = C309430Bxq.LJ();
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = 0;
        }
        if (iLJ != 16) {
            return false;
        }
        if (iIntValue != 58 && iIntValue != 56) {
            return false;
        }
        return true;
    }

    public static final boolean LIZ(IRoom iRoom) {
        String str;
        Map<String, String> anchorABMap;
        if (iRoom != null && (anchorABMap = iRoom.getAnchorABMap()) != null) {
            str = anchorABMap.get("cross_link_support_enlarge_guest");
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, ProfileManager.VERSION);
    }

    public static final boolean LIZLLL(Integer num) {
        if (num != null) {
            if (num.intValue() == 17 || num.intValue() == 31 || num.intValue() == 32 || num.intValue() == 33) {
                return true;
            }
            return false;
        }
        return false;
    }
}
