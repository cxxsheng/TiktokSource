package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.IFollowingListUnreadService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M3l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C566460M3l implements IFollowingListUnreadService {
    public static final C566460M3l LIZ = new C566460M3l();

    @Override // com.ss.android.ugc.aweme.framework.services.IFollowingListUnreadService
    public final void onPlayedAsync(String itemIdList, int i) {
        Intrinsics.checkNotNullParameter(itemIdList, "itemIdList");
        C378110ElK.a.LIZJ(i, itemIdList);
    }

    public static void LIZ(String str, List list) {
        boolean zAreEqual;
        Set<C19470910zo<String>> setQuery = C140Q.b.query(str);
        if (setQuery != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : setQuery) {
                C19470910zo c19470910zo = (C19470910zo) obj;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        Aweme aweme = (Aweme) it.next();
                        if (C0LPM.LIZJ(aweme)) {
                            zAreEqual = C0LPM.LIZ(aweme).contains(c19470910zo.LIZ);
                        } else {
                            zAreEqual = Intrinsics.areEqual(aweme.getAid(), c19470910zo.LIZ);
                        }
                        if (zAreEqual) {
                            break;
                        }
                    }
                }
                arrayList.add(obj);
            }
            ArrayList items = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                items.add(((C19470910zo) it2.next()).LIZ);
            }
            if (!items.isEmpty()) {
                C378110ElK.a.LIZJ(0, CollectionsKt___CollectionsKt.joinToString$default(items, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                C140Q c140q = C140Q.b;
                c140q.getClass();
                Intrinsics.checkNotNullParameter(items, "items");
                c140q.a.LJFF(str, items);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.framework.services.IFollowingListUnreadService
    public final void onFollowingListUnreadFeedRefreshed(String uid, List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(list, "list");
        LIZ(uid, list);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.IFollowingListUnreadService
    public final boolean shouldShowProfilePostLabel(Boolean bool, String str, int i) {
        if (!Intrinsics.areEqual(bool, Boolean.FALSE) || i <= 0) {
            return false;
        }
        return Intrinsics.areEqual(str, "following");
    }

    @Override // com.ss.android.ugc.aweme.framework.services.IFollowingListUnreadService
    public final void onFollowingRecentUpdateUnreadFeedLoadSuccess(String uid, List<String> expectedList, List<? extends Aweme> actualList) {
        boolean zAreEqual;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(expectedList, "expectedList");
        Intrinsics.checkNotNullParameter(actualList, "actualList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : expectedList) {
            if (!(actualList instanceof Collection) || !actualList.isEmpty()) {
                for (Aweme aweme : actualList) {
                    if (C0LPM.LIZJ(aweme)) {
                        zAreEqual = C0LPM.LIZ(aweme).contains(obj);
                    } else {
                        zAreEqual = Intrinsics.areEqual(aweme.getAid(), obj);
                    }
                    if (zAreEqual) {
                        break;
                    }
                }
            }
            arrayList.add(obj);
        }
        if (!arrayList.isEmpty()) {
            C378110ElK.a.LIZJ(0, CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            C140Q c140q = C140Q.b;
            c140q.getClass();
            c140q.a.LJFF(uid, arrayList);
        }
    }

    @Override // com.ss.android.ugc.aweme.framework.services.IFollowingListUnreadService
    public final void onProfilePostFeedRefreshed(User user, List<? extends Aweme> list, String str, boolean z, int i) {
        String uid;
        Intrinsics.checkNotNullParameter(list, "list");
        if (!z && user != null && (uid = user.getUid()) != null) {
            if (Intrinsics.areEqual(str, "following") || Intrinsics.areEqual(str, "recent_update") || Intrinsics.areEqual(str, "follow_recent_update") || (Intrinsics.areEqual(str, "recent_update") && i > 0)) {
                Set<C19470910zo<String>> setQuery = C140Q.b.query(uid);
                if (setQuery != null && setQuery.size() <= 10) {
                    LIZ(uid, list);
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(str, "following")) {
                return;
            }
            LIZ(uid, list);
        }
    }
}
