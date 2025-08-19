package X;

import com.ss.android.ugc.aweme.friends.service.MateRelationBtn;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.10YW, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10YW {
    public static final Map<String, C10YZ> LIZ = new LinkedHashMap();
    public static final Map<Integer, List<MateRelationBtn>> LIZIZ;

    static {
        MateRelationBtn mateRelationBtn = MateRelationBtn.DRGA;
        MateRelationBtn mateRelationBtn2 = MateRelationBtn.FOLLOWING;
        MateRelationBtn mateRelationBtn3 = MateRelationBtn.FOLLOWER;
        LIZIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(1, CollectionsKt__CollectionsKt.mutableListOf(mateRelationBtn, mateRelationBtn2, mateRelationBtn3, MateRelationBtn.FRIENDS)), TuplesKt.to(2, CollectionsKt__CollectionsKt.mutableListOf(mateRelationBtn, mateRelationBtn2, mateRelationBtn3)), TuplesKt.to(3, CollectionsKt__CollectionsKt.mutableListOf(mateRelationBtn, MateRelationBtn.MUTUAL, mateRelationBtn2, mateRelationBtn3)));
    }

    public static C10YZ LIZ(User user) {
        String uid = user.getUid();
        if (uid == null) {
            return null;
        }
        Map<String, C10YZ> map = LIZ;
        C10YZ c10yz = (C10YZ) ((LinkedHashMap) map).get(uid);
        if (c10yz == null || C035V.LIZ()) {
            C10YZ c10yz2 = new C10YZ();
            c10yz2.LIZIZ = Integer.valueOf(user.relationTabOrder);
            c10yz2.LIZ = Integer.valueOf(user.profileFriendsEntranceType);
            map.put(uid, c10yz2);
            return c10yz2;
        }
        return c10yz;
    }

    public static List LIZIZ(User user) {
        C10YZ c10yzLIZ;
        Integer num;
        int iIntValue;
        List<MateRelationBtn> list;
        if (user == null || (c10yzLIZ = LIZ(user)) == null || (num = c10yzLIZ.LIZ) == null || (iIntValue = num.intValue()) <= 0 || (list = LIZIZ.get(Integer.valueOf(iIntValue))) == null) {
            return null;
        }
        return list;
    }
}
