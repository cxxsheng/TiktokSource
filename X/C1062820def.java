package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0def, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1062820def {
    public static final C1062820def LIZ = new C1062820def();
    public static final Map<String, Set<String>> LIZIZ = new LinkedHashMap();
    public static final List<String> LIZJ = new ArrayList();

    /* JADX WARN: Removed duplicated region for block: B:34:0x0072 A[Catch: all -> 0x007c, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0012, B:7:0x0018, B:10:0x0020, B:12:0x002c, B:15:0x0032, B:17:0x0038, B:20:0x003d, B:22:0x0041, B:24:0x0047, B:26:0x004d, B:28:0x0051, B:30:0x0064, B:32:0x006a, B:34:0x0072), top: B:40:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZIZ(X.C1062850dei r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)     // Catch: java.lang.Throwable -> L7c
            kotlin.Lazy<com.ss.android.ugc.aweme.social.at.statistics.AtFriendLogPbManager> r0 = com.ss.android.ugc.aweme.social.at.statistics.AtFriendLogPbManager.LIZIZ     // Catch: java.lang.Throwable -> L7c
            java.lang.Object r2 = r0.getValue()     // Catch: java.lang.Throwable -> L7c
            com.ss.android.ugc.aweme.social.at.statistics.AtFriendLogPbManager r2 = (com.ss.android.ugc.aweme.social.at.statistics.AtFriendLogPbManager) r2     // Catch: java.lang.Throwable -> L7c
            X.0dep r0 = r4.LJIIJ     // Catch: java.lang.Throwable -> L7c
            if (r0 == 0) goto L1e
            X.0zug r0 = r0.LIZ()     // Catch: java.lang.Throwable -> L7c
            if (r0 == 0) goto L1e
            java.lang.String r1 = r0.LJIILL()     // Catch: java.lang.Throwable -> L7c
            if (r1 != 0) goto L20
        L1e:
            java.lang.String r1 = ""
        L20:
            java.lang.String r0 = r4.LIZLLL     // Catch: java.lang.Throwable -> L7c
            java.lang.String r0 = r2.LIZ(r1, r0)     // Catch: java.lang.Throwable -> L7c
            r4.LJ = r0     // Catch: java.lang.Throwable -> L7c
            X.0dep r0 = r4.LJIIJ     // Catch: java.lang.Throwable -> L7c
            if (r0 == 0) goto L2f
            java.util.List<X.0dep> r0 = r0.LIZJ     // Catch: java.lang.Throwable -> L7c
            goto L30
        L2f:
            r0 = 0
        L30:
            if (r0 == 0) goto L3d
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L7c
            if (r0 != 0) goto L3d
            LIZJ(r4)     // Catch: java.lang.Throwable -> L7c
            monitor-exit(r3)
            return
        L3d:
            X.0dep r0 = r4.LJIIJ     // Catch: java.lang.Throwable -> L7c
            if (r0 == 0) goto L7a
            X.0zug r0 = r0.LIZ()     // Catch: java.lang.Throwable -> L7c
            if (r0 == 0) goto L7a
            java.lang.String r2 = r0.LJIILL()     // Catch: java.lang.Throwable -> L7c
            if (r2 == 0) goto L7a
            boolean r0 = r4.LJI     // Catch: java.lang.Throwable -> L7c
            if (r0 != 0) goto L72
            java.lang.String r1 = r4.LIZLLL     // Catch: java.lang.Throwable -> L7c
            java.lang.String r0 = "keyword"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)     // Catch: java.lang.Throwable -> L7c
            java.util.Map<java.lang.String, java.util.Set<java.lang.String>> r0 = X.C1062820def.LIZIZ     // Catch: java.lang.Throwable -> L7c
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0     // Catch: java.lang.Throwable -> L7c
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Throwable -> L7c
            java.util.Set r0 = (java.util.Set) r0     // Catch: java.lang.Throwable -> L7c
            if (r0 == 0) goto L6a
            boolean r0 = r0.contains(r2)     // Catch: java.lang.Throwable -> L7c
            if (r0 != 0) goto L7a
        L6a:
            X.0dep r0 = r4.LJIIJ     // Catch: java.lang.Throwable -> L7c
            X.0zug r0 = r0.LIZ()     // Catch: java.lang.Throwable -> L7c
            if (r0 == 0) goto L7a
        L72:
            X.C1062810dee.LJII(r4)     // Catch: java.lang.Throwable -> L7c
            java.lang.String r0 = r4.LIZLLL     // Catch: java.lang.Throwable -> L7c
            LIZ(r2, r0)     // Catch: java.lang.Throwable -> L7c
        L7a:
            monitor-exit(r3)
            return
        L7c:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1062820def.LIZIZ(X.0dei):void");
    }

    public static void LIZJ(C1062850dei params) {
        List<C1062920dep> list;
        String str;
        String uid;
        String strLJIILL;
        User userLIZIZ;
        String strLJIILL2;
        Intrinsics.checkNotNullParameter(params, "params");
        C1062920dep c1062920dep = params.LJIIJ;
        if (c1062920dep != null && (list = c1062920dep.LIZJ) != null) {
            ArrayList arrayList = (ArrayList) LIZJ;
            if (list.size() == arrayList.size()) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    C1918430zug c1918430zugLIZ = ((C1062920dep) it.next()).LIZ();
                    if (c1918430zugLIZ != null) {
                        strLJIILL2 = c1918430zugLIZ.LJIILL();
                    } else {
                        strLJIILL2 = null;
                    }
                    arrayList2.add(strLJIILL2);
                }
                Iterator it2 = arrayList2.iterator();
                int i = 0;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    if (Intrinsics.areEqual(next, arrayList.get(i))) {
                        i = i2;
                    }
                }
                return;
            }
            String str2 = params.LIZ;
            String showType = params.LIZIZ;
            CommentRoot<?> commentRoot = params.LIZJ;
            String keyword = params.LIZLLL;
            int i3 = params.LJFF;
            boolean z = params.LJI;
            int i4 = params.LJII;
            String str3 = params.LJIIIIZZ;
            InterfaceC1051350dMA interfaceC1051350dMA = params.LJIIIZ;
            C1062920dep c1062920dep2 = params.LJIIJ;
            C1918430zug c1918430zug = params.LJIIJJI;
            Intrinsics.checkNotNullParameter(showType, "showType");
            Intrinsics.checkNotNullParameter(keyword, "keyword");
            C1062850dei c1062850dei = new C1062850dei(str2, showType, commentRoot, keyword, "", i3, z, i4, str3, interfaceC1051350dMA, c1062920dep2, c1918430zug);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", c1062850dei.LJIIIIZZ);
            eventMapBuilderNewBuilder.appendParam("show_type", "recent_aggregate");
            eventMapBuilderNewBuilder.appendParam("impr_id", c1062850dei.LJ);
            CommentRoot<?> commentRoot2 = c1062850dei.LIZJ;
            if (commentRoot2 != null) {
                str = commentRoot2.LIZ;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", str);
            CommentRoot<?> commentRoot3 = c1062850dei.LIZJ;
            if (commentRoot3 != null && (userLIZIZ = commentRoot3.LIZIZ()) != null) {
                uid = userLIZIZ.getUid();
            } else {
                uid = null;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", uid);
            eventMapBuilderNewBuilder.appendParam("impr_position", c1062850dei.LJFF);
            eventMapBuilderNewBuilder.appendParam("enter_method", c1062850dei.LIZ);
            int i5 = c1062850dei.LJII;
            if (i5 == 1) {
                eventMapBuilderNewBuilder.appendParam("is_fullpage", i5);
            }
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            C1053220dPB.LIZ(eventMapBuilderNewBuilder, c1062850dei.LJIIIZ, SupportedCmtTrackChainEvents.COMMENT_AT_SHOW);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_at_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart1", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart1", "sendSearchUserShowPageForRecentAggregate", "(Lcom/ss/android/ugc/aweme/comment/statistics/SearchUserShowPageMobParams;)V", "0");
            ArrayList arrayList3 = (ArrayList) LIZJ;
            arrayList3.clear();
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it3 = list.iterator();
            while (it3.hasNext()) {
                C1918430zug c1918430zugLIZ2 = ((C1062920dep) it3.next()).LIZ();
                if (c1918430zugLIZ2 == null || (strLJIILL = c1918430zugLIZ2.LJIILL()) == null) {
                    strLJIILL = "";
                }
                arrayList4.add(strLJIILL);
            }
            arrayList3.addAll(arrayList4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(String uid, String keyword) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Map<String, Set<String>> map = LIZIZ;
        Object linkedHashSet = ((LinkedHashMap) map).get(keyword);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet();
        }
        map.put(keyword, linkedHashSet);
        Set set = (Set) ((LinkedHashMap) map).get(keyword);
        if (set != null) {
            set.add(uid);
        }
    }
}
