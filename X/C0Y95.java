package X;

import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import java.util.List;

/* renamed from: X.0Y95, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y95 {
    public static final String LIZ(SearchUser searchUser) {
        if (searchUser == null) {
            return "";
        }
        int iCardType = searchUser.cardType();
        if (iCardType != 1) {
            if (iCardType != 2) {
                if (iCardType != 3) {
                    return "person";
                }
                return "artist";
            }
            return "musician";
        }
        return "stardom";
    }

    public static final boolean LIZIZ(SearchUser searchUser) {
        if (searchUser == null || searchUser.cardType() == 0 || searchUser.getHotSpot() != null) {
            return false;
        }
        List<MixStruct> mixStructList = searchUser.getMixStructList();
        if (mixStructList != null && !mixStructList.isEmpty()) {
            return false;
        }
        return true;
    }
}
