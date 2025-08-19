package X;

import com.ss.android.ugc.aweme.familiar.repetition.data.FTCacheLevel;
import com.ss.android.ugc.aweme.familiar.repetition.data.VideoRecordDataSource;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.StoryIdStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cds, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023890cds {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0099 A[PHI: r9
      0x0099: PHI (r9v1 java.lang.String) = (r9v0 java.lang.String), (r9v2 java.lang.String) binds: [B:35:0x0090, B:38:0x0097] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r18) {
        /*
            r14 = 0
            r6 = r18
            if (r6 != 0) goto L6
            return r14
        L6:
            java.lang.String r5 = "homepage_familiar"
            com.ss.android.ugc.aweme.familiar.repetition.data.FTCacheLevel r0 = LIZIZ(r6, r5)
            if (r0 != 0) goto Lf
            return r14
        Lf:
            r12 = 0
            java.util.Collection r2 = com.ss.android.ugc.aweme.familiar.repetition.data.VideoRecordDataSource.LIZLLL(r6, r12, r0)
            boolean r0 = X.C21629519e6.LJJLIIIJLJLI(r6)
            r7 = 1
            if (r0 == 0) goto L55
            boolean r0 = r6.isFamiliarGroup()
            if (r0 != 0) goto L55
            r4 = 1
        L22:
            java.lang.String r9 = r6.getAid()
            r3 = 10
            if (r4 == 0) goto L8a
            com.ss.android.ugc.aweme.feed.model.StoryGroupStruct r0 = r6.getStoryGroup()
            if (r0 == 0) goto L57
            java.util.List r0 = r0.getStoryIdList()
            if (r0 == 0) goto L57
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r1 = r0.iterator()
        L3f:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L5b
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.feed.model.StoryIdStruct r0 = (com.ss.android.ugc.aweme.feed.model.StoryIdStruct) r0
            java.lang.String r0 = r0.getStoryId()
            if (r0 == 0) goto L3f
            r10.add(r0)
            goto L3f
        L55:
            r4 = 0
            goto L22
        L57:
            java.util.List r10 = kotlin.collections.CollectionsKt.emptyList()
        L5b:
            java.lang.String r11 = ","
            r17 = 62
            r13 = r12
            r15 = r12
            r16 = r12
            r18 = r12
            java.lang.String r9 = kotlin.collections.CollectionsKt.joinToString$default(r10, r11, r12, r13, r14, r15, r16, r17, r18)
            if (r2 == 0) goto L92
            java.util.ArrayList r8 = new java.util.ArrayList
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r2, r3)
            r8.<init>(r0)
            java.util.Iterator r1 = r2.iterator()
        L78:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L93
            java.lang.Object r0 = r1.next()
            X.1D9S r0 = (X.C1D9S) r0
            java.lang.String r0 = r0.LIZ
            r8.add(r0)
            goto L78
        L8a:
            if (r2 == 0) goto L92
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L99
        L92:
            return r14
        L93:
            boolean r0 = r8.containsAll(r10)
            if (r0 != r7) goto L92
        L99:
            r14 = 1
            if (r2 == 0) goto Lbb
            java.util.ArrayList r12 = new java.util.ArrayList
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r2, r3)
            r12.<init>(r0)
            java.util.Iterator r1 = r2.iterator()
        La9:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lbb
            java.lang.Object r0 = r1.next()
            X.1D9S r0 = (X.C1D9S) r0
            java.lang.String r0 = r0.LIZ
            r12.add(r0)
            goto La9
        Lbb:
            java.util.Objects.toString(r12)
            if (r2 == 0) goto Ld9
            java.lang.Object r3 = kotlin.collections.CollectionsKt.firstOrNull(r2)
            X.1D9S r3 = (X.C1D9S) r3
            if (r3 == 0) goto Ld9
            java.lang.String r2 = r6.getAid()
            int r0 = r6.getAwemeType()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = r3.LIZIZ
            X.C1023900cdt.LIZ(r2, r5, r4, r1, r0)
        Ld9:
            int r0 = r6.getSource()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = X.C1023980ce1.LIZIZ(r0)
            if (r0 == 0) goto L92
            com.ss.android.ugc.aweme.feed.api.AwemeStatsApi.LIZIZ(r9)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1023890cds.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    public static FTCacheLevel LIZIZ(Aweme aweme, String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1289597002) {
            if (iHashCode != -1271119582) {
                if (iHashCode == 1691937916 && str.equals("homepage_hot")) {
                    if (C21629519e6.LJJLIIIJLJLI(aweme)) {
                        return FTCacheLevel.ONLY_MEMORY;
                    }
                    return FTCacheLevel.BOTH_MEMORY_DISK;
                }
            } else {
                if (!str.equals("homepage_follow") || C21629519e6.LJJLIIIJLJLI(aweme)) {
                    return null;
                }
                return FTCacheLevel.BOTH_MEMORY_DISK;
            }
        } else if (str.equals("homepage_familiar")) {
            if (C21629519e6.LJJLIIIJLJLI(aweme)) {
                return FTCacheLevel.ONLY_MEMORY;
            }
            return FTCacheLevel.BOTH_MEMORY_DISK;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    public static boolean LJ(Aweme aweme, List list, String enterFrom, Set filterEnterFromSet) {
        ?? EmptySet;
        ?? EmptySet2;
        StoryGroupStruct storyGroup;
        List<StoryIdStruct> storyIdList;
        List<StoryIdStruct> storyIdList2;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(filterEnterFromSet, "filterEnterFromSet");
        if (aweme == null || !C21629519e6.LJJLIIIJLJLI(aweme)) {
            return false;
        }
        StoryGroupStruct storyGroup2 = aweme.getStoryGroup();
        if (storyGroup2 != null && (storyIdList2 = storyGroup2.getStoryIdList()) != null) {
            EmptySet = new ArrayList();
            Iterator it = storyIdList2.iterator();
            while (it.hasNext()) {
                String storyId = ((StoryIdStruct) it.next()).getStoryId();
                if (storyId != null) {
                    EmptySet.add(storyId);
                }
            }
        } else {
            EmptySet = SetsKt__SetsKt.emptySet();
        }
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (C21629519e6.LJJLIIIJLJLI((Aweme) obj)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Aweme aweme2 = (Aweme) it2.next();
                if (aweme2 != null && (storyGroup = aweme2.getStoryGroup()) != null && (storyIdList = storyGroup.getStoryIdList()) != null) {
                    EmptySet2 = new ArrayList();
                    Iterator it3 = storyIdList.iterator();
                    while (it3.hasNext()) {
                        String storyId2 = ((StoryIdStruct) it3.next()).getStoryId();
                        if (storyId2 != null) {
                            EmptySet2.add(storyId2);
                        }
                    }
                } else {
                    EmptySet2 = SetsKt__SetsKt.emptySet();
                }
                CollectionsKt__MutableCollectionsKt.addAll(arrayList2, (Iterable) EmptySet2);
            }
            Set setIntersect = CollectionsKt___CollectionsKt.intersect(arrayList2, EmptySet);
            if (setIntersect != null && setIntersect.size() == EmptySet.size()) {
                C1023900cdt.LIZ(aweme.getAid(), enterFrom, true, Integer.valueOf(aweme.getSource()), enterFrom);
                return true;
            }
        }
        return LIZJ(aweme, enterFrom, filterEnterFromSet, true, FTCacheLevel.ONLY_MEMORY);
    }

    public static boolean LIZJ(Aweme aweme, String str, Set set, boolean z, FTCacheLevel fTCacheLevel) {
        if (fTCacheLevel == null) {
            return false;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (VideoRecordDataSource.LJIIIIZZ(aweme, str2, fTCacheLevel)) {
                C1023900cdt.LIZ(aweme.getAid(), str, z, Integer.valueOf(aweme.getAwemeType()), str2);
                return true;
            }
        }
        return false;
    }
}
