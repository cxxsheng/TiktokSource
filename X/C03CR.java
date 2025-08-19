package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.RelationMob$TrackingOptions;
import com.ss.android.ugc.aweme.utils.SocialLog;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03CR, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03CR implements C032Q {
    public static final C03CR LIZ = new C03CR();

    @Override // X.C032Q
    public final Map<String, String> LIZ(User user, C8209032m trackingContext) {
        Object next;
        Intrinsics.checkNotNullParameter(trackingContext, "trackingContext");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = trackingContext.LIZ.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (next != RelationMob$TrackingOptions.IS_FRIENDS);
        if (next != null) {
            String strLJFF = C404380Fmb.LJFF(C1DCZ.LIZIZ.LIZ().LJI(user, "getRelationTrackingMobParams"));
            SocialLog socialLog = SocialLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getRelationTrackingMobParams: IS_FRIEND ");
            sb.append(user.getUid());
            sb.append(", ");
            sb.append(strLJFF);
            socialLog.LIZLLL("RelationMobServiceImpl", StringBuilderCache.release(sb));
            linkedHashMap.put("is_friend", strLJFF);
        }
        Iterator<T> it2 = trackingContext.LIZ.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (next2 == RelationMob$TrackingOptions.RELATION_TAG) {
                if (next2 != null) {
                    String string = Integer.valueOf(user.getFollowStatus()).toString();
                    if (string == null) {
                        string = "";
                    }
                    SocialLog socialLog2 = SocialLog.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getRelationTrackingMobParams: relation_tag ");
                    sb2.append(user.getUid());
                    sb2.append(", ");
                    sb2.append(string);
                    socialLog2.LIZLLL("RelationMobServiceImpl", StringBuilderCache.release(sb2));
                    linkedHashMap.put("relation_tag", string);
                }
            }
        }
        Iterator<T> it3 = trackingContext.LIZ.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next3 = it3.next();
            if (next3 == RelationMob$TrackingOptions.IS_REAL_RELATION) {
                if (next3 != null) {
                    String strLJFF2 = C404380Fmb.LJFF(C1DCZ.LIZIZ.LIZ().LIZJ(user, "mobFriendCardEvent"));
                    SocialLog socialLog3 = SocialLog.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("getRelationTrackingMobParams: IS_REAL_RELATION ");
                    sb3.append(user.getUid());
                    sb3.append(", ");
                    sb3.append(strLJFF2);
                    socialLog3.LIZLLL("RelationMobServiceImpl", StringBuilderCache.release(sb3));
                    linkedHashMap.put("is_real_relation", strLJFF2);
                }
            }
        }
        return linkedHashMap;
    }
}
