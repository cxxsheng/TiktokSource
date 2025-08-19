package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.ProfileTabInfoStruct;
import com.ss.android.ugc.aweme.profile.model.ProfileTabItem;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.storytab.exp.StoryTabIncludePrivateDemotionSettings;
import com.ss.android.ugc.aweme.storytab.exp.StoryTabSettings;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D01, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D01 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LJFF() {
        if (!((Boolean) StoryTabIncludePrivateDemotionSettings.LIZ.getValue()).booleanValue() && C435401fx.LIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LJ(Aweme aweme) {
        if (C435401fx.LIZ() && C21629519e6.LJJJZ(aweme)) {
            if (!PrivacyPermissionService.LIZIZ.LIZ(aweme) || LJFF()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZJ(User user) {
        ProfileTabInfoStruct profileTabInfoStruct;
        List<ProfileTabItem> profileTabList;
        if (user != null && (profileTabInfoStruct = user.getProfileTabInfoStruct()) != null && (profileTabList = profileTabInfoStruct.getProfileTabList()) != null && (!(profileTabList instanceof Collection) || !profileTabList.isEmpty())) {
            Iterator<T> it = profileTabList.iterator();
            while (it.hasNext()) {
                if (((ProfileTabItem) it.next()).getId() == 38) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean LIZLLL(User user) {
        boolean z = false;
        if (user == null) {
            return false;
        }
        if (user.isBlocked()) {
            return true;
        }
        if (C1D09.LIZIZ.LIZ().LJI()) {
            if (C1DCZ.LIZIZ.LIZ().LJI(user, "isOtherStoryTabShouldLock") || user.storyTabHint != 1) {
                return false;
            }
            return true;
        }
        if (user.getFollowStatus() == 2 || user.storyTabHint == 2) {
            z = true;
        }
        return !z;
    }

    public static boolean LIZ(User user, String scene) {
        List<ProfileTabItem> profileTabList;
        int i;
        List<ProfileTabItem> profileTabList2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (user == null) {
            return false;
        }
        if (LIZJ(user)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addTab scene:");
            sb.append(scene);
            sb.append(", skip story tab exist in user");
            C2253271D1e.LJ("tab_landing", StringBuilderCache.release(sb));
            return false;
        }
        ProfileTabInfoStruct profileTabInfoStruct = user.getProfileTabInfoStruct();
        if (profileTabInfoStruct == null || (profileTabList = profileTabInfoStruct.getProfileTabList()) == null || profileTabList.isEmpty()) {
            return false;
        }
        List<Integer> listLIZIZ = StoryTabSettings.LIZ().LIZIZ();
        if (listLIZIZ == null) {
            listLIZIZ = CollectionsKt__CollectionsKt.emptyList();
        }
        ProfileTabInfoStruct profileTabInfoStruct2 = user.getProfileTabInfoStruct();
        if (profileTabInfoStruct2 != null && (profileTabList2 = profileTabInfoStruct2.getProfileTabList()) != null) {
            Iterator<Integer> it = listLIZIZ.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                Iterator<ProfileTabItem> it2 = profileTabList2.iterator();
                int i2 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (it2.next().getId() == iIntValue) {
                        if (i2 >= 0) {
                            i = i2 + 1;
                            break;
                        }
                    } else {
                        i2++;
                    }
                }
            }
            i = 1;
        } else {
            i = 1;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("addTab scene:");
        sb2.append(scene);
        sb2.append(", real add, ");
        sb2.append(i);
        C2253271D1e.LJ("tab_landing", StringBuilderCache.release(sb2));
        ProfileTabItem profileTabItem = new ProfileTabItem();
        profileTabItem.setId(38);
        profileTabItem.setNameEn("story");
        profileTabList.add(i, profileTabItem);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(com.ss.android.ugc.aweme.profile.model.User r12, java.lang.String r13) {
        /*
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            boolean r6 = LIZJ(r12)
            boolean r0 = com.ss.android.ugc.aweme.storytab.logic.publish.StoryTabPublishManager.LIZJ()
            java.lang.String r5 = ", currentHasStoryTab:"
            java.lang.String r4 = "tab_landing"
            r11 = 0
            if (r0 == 0) goto Lca
            if (r12 == 0) goto Lca
            boolean r0 = com.ss.android.ugc.aweme.storytab.logic.publish.StoryTabPublishManager.LIZJ()
            if (r0 != 0) goto L47
            r3 = 0
        L1d:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "tryAddStoryTab, scene:"
            r1.append(r0)
            r1.append(r13)
            java.lang.String r0 = ", hasPublish:"
            r1.append(r0)
            r1.append(r3)
            r1.append(r5)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C2253271D1e.LJ(r4, r0)
            if (r6 != 0) goto L46
            if (r3 == 0) goto L46
            boolean r11 = LIZ(r12, r13)
        L46:
            return r11
        L47:
            boolean r0 = LJFF()
            r3 = 1
            if (r0 == 0) goto L5a
            java.util.List r0 = com.ss.android.ugc.aweme.storytab.logic.publish.StoryTabPublishManager.LIZIZ()
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 != 0) goto L1d
        L5a:
            java.util.List r1 = com.ss.android.ugc.aweme.storytab.logic.publish.StoryTabPublishManager.LIZIZ()
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto Lab
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lab
        L6b:
            X.1D02 r0 = com.ss.android.ugc.aweme.storytab.exp.StoryTabSettings.LIZ()
            long r9 = r0.LJFF()
            r1 = 0
            int r0 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r0 <= 0) goto Lc7
            kotlin.Pair<java.lang.String, java.lang.Long> r2 = com.ss.android.ugc.aweme.storytab.logic.publish.StoryTabPublishManager.LIZLLL
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r1 = r0.getCurUserId()
            java.lang.Object r0 = r2.getFirst()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lc7
            long r7 = android.os.SystemClock.elapsedRealtime()
            java.lang.Object r0 = r2.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            long r7 = r7 - r0
            long r1 = java.lang.Math.abs(r7)
            int r0 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r0 > 0) goto Lc7
            java.lang.String r0 = "no PublishingTask, but recent have"
            X.C2253271D1e.LIZLLL(r0)
            goto L1d
        Lab:
            java.util.Iterator r2 = r1.iterator()
        Laf:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L6b
            java.lang.Object r1 = r2.next()
            X.1D04 r1 = (X.C1D04) r1
            io.reactivex.subjects.PublishSubject<X.1D06> r0 = com.ss.android.ugc.aweme.storytab.logic.publish.StoryTabPublishManager.LIZ
            com.ss.android.ugc.aweme.shortvideo.publish.PublishModel r0 = r1.LIZIZ
            boolean r0 = com.ss.android.ugc.aweme.storytab.logic.publish.StoryTabPublishManager.LIZLLL(r0)
            if (r0 == 0) goto Laf
            goto L1d
        Lc7:
            r3 = 0
            goto L1d
        Lca:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "tryAddStoryTab skip, scene:"
            r1.append(r0)
            r1.append(r13)
            java.lang.String r0 = ", exp: "
            r1.append(r0)
            boolean r0 = X.C435401fx.LIZ()
            r1.append(r0)
            r1.append(r5)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C2253271D1e.LJ(r4, r0)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1D01.LIZIZ(com.ss.android.ugc.aweme.profile.model.User, java.lang.String):boolean");
    }
}
