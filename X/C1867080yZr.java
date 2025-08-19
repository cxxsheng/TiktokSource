package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.experiment.AwemeNoticeIssueFixSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0yZr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1867080yZr {
    public static final List<InterfaceC1867210ya4> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1867210ya4[]{new AbstractC1867060yZp() { // from class: X.0yZm
        public final ConcurrentHashMap<Integer, Integer> LIZ = new ConcurrentHashMap<>();

        @Override // X.InterfaceC1867210ya4
        public final String getTag() {
            return "IM";
        }

        @Override // X.InterfaceC1867210ya4
        public final int LIZ() {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1861440yQl awemeNotice = platformAbility.getAwemeNotice();
            platformAbility.getSocialNotice().LJJZZIII();
            return awemeNotice.getNoticeCountByGroup(99);
        }

        @Override // X.InterfaceC1867210ya4
        public final String getGroups() {
            if (Intrinsics.areEqual(((C2248281CsR) AwemeNoticeIssueFixSetting.LIZIZ.getValue()).LIZ(), Boolean.TRUE)) {
                Map<Integer, Integer> imUnreadGroupAndCount = PlatformAbility.LIZIZ.getAwemeNotice().getImUnreadGroupAndCount();
                ConcurrentHashMap<Integer, Integer> concurrentHashMap = this.LIZ;
                Set setPlus = SetsKt___SetsKt.plus((Set) concurrentHashMap.keySet(), (Iterable) imUnreadGroupAndCount.keySet());
                ArrayList arrayList = new ArrayList();
                for (Object obj : setPlus) {
                    int iIntValue = ((Number) obj).intValue();
                    if (!concurrentHashMap.containsKey(Integer.valueOf(iIntValue)) || !imUnreadGroupAndCount.containsKey(Integer.valueOf(iIntValue)) || !Intrinsics.areEqual(concurrentHashMap.get(Integer.valueOf(iIntValue)), imUnreadGroupAndCount.get(Integer.valueOf(iIntValue)))) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    PlatformAbility.LIZIZ.getSocialNotice().LJJZZIII();
                    return String.valueOf(99);
                }
                return arrayList.toString();
            }
            PlatformAbility.LIZIZ.getSocialNotice().LJJZZIII();
            return String.valueOf(99);
        }

        @Override // X.InterfaceC1867210ya4
        public final int LIZIZ(Collection<C1867040yZn> unreadCountInfoList) {
            int iIntValue;
            Intrinsics.checkNotNullParameter(unreadCountInfoList, "unreadCountInfoList");
            int i = 0;
            if (Intrinsics.areEqual(((C2248281CsR) AwemeNoticeIssueFixSetting.LIZIZ.getValue()).LIZ(), Boolean.TRUE)) {
                AtomicInteger atomicInteger = C1862000yRf.LIZ;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (C1867040yZn c1867040yZn : unreadCountInfoList) {
                    int i2 = c1867040yZn.LIZ;
                    if (i2 > 0) {
                        int i3 = c1867040yZn.LIZIZ;
                        if (i3 != 44 && i3 != 45) {
                            Conversation conversationLJII = C1723450uqC.LIZ().LJII(c1867040yZn.LIZJ);
                            AtomicInteger atomicInteger2 = C1862000yRf.LIZ;
                            if (conversationLJII == null) {
                                C1862000yRf.LIZLLL(i2, linkedHashMap);
                            } else if (conversationLJII.isGroupChat()) {
                                C1862000yRf.LIZIZ(conversationLJII, i2, linkedHashMap);
                            } else {
                                C1862000yRf.LIZJ(i2, linkedHashMap);
                            }
                        } else {
                            Integer num = (Integer) linkedHashMap.get(99003);
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            linkedHashMap.put(99003, Integer.valueOf(iIntValue + i2));
                        }
                    }
                }
                this.LIZ.clear();
                this.LIZ.putAll(linkedHashMap);
            }
            Set set = ArraysKt___ArraysKt.toSet(new Integer[]{0, 20, 44, 45});
            for (C1867040yZn c1867040yZn2 : unreadCountInfoList) {
                if (set.contains(Integer.valueOf(c1867040yZn2.LIZIZ))) {
                    i += c1867040yZn2.LIZ;
                }
            }
            return i;
        }
    }, new AbstractC1867060yZp() { // from class: X.0yZx
        @Override // X.InterfaceC1867210ya4
        public final String getTag() {
            return "SYSTEM_NOTICE";
        }

        @Override // X.InterfaceC1867210ya4
        public final int LIZ() {
            return AbstractC1867060yZp.LIZLLL(PlatformAbility.LIZIZ.getSocialNotice().LJJJLZIJ());
        }

        @Override // X.InterfaceC1867210ya4
        public final String getGroups() {
            return String.valueOf(PlatformAbility.LIZIZ.getSocialNotice().LJJJLZIJ());
        }

        @Override // X.InterfaceC1867210ya4
        public final int LIZIZ(Collection<C1867040yZn> unreadCountInfoList) {
            Intrinsics.checkNotNullParameter(unreadCountInfoList, "unreadCountInfoList");
            int i = 0;
            for (C1867040yZn c1867040yZn : unreadCountInfoList) {
                if (c1867040yZn.LIZIZ == 1000 && Intrinsics.areEqual("general_notice_84", c1867040yZn.LIZJ)) {
                    i += c1867040yZn.LIZ;
                }
            }
            return i;
        }
    }, new AbstractC1867060yZp() { // from class: X.0ya0
        @Override // X.InterfaceC1867210ya4
        public final String getTag() {
            return "WALLET_NOTICE";
        }

        @Override // X.InterfaceC1867210ya4
        public final int LIZ() {
            return AbstractC1867060yZp.LIZLLL(PlatformAbility.LIZIZ.getSocialNotice().LJLLJ());
        }

        @Override // X.InterfaceC1867210ya4
        public final String getGroups() {
            return String.valueOf(PlatformAbility.LIZIZ.getSocialNotice().LJLLJ());
        }

        @Override // X.InterfaceC1867210ya4
        public final int LIZIZ(Collection<C1867040yZn> unreadCountInfoList) {
            Intrinsics.checkNotNullParameter(unreadCountInfoList, "unreadCountInfoList");
            int i = 0;
            for (C1867040yZn c1867040yZn : unreadCountInfoList) {
                if (c1867040yZn.LIZIZ == 1000 && Intrinsics.areEqual("general_notice_86", c1867040yZn.LIZJ)) {
                    i += c1867040yZn.LIZ;
                }
            }
            return i;
        }
    }, new AbstractC1867060yZp() { // from class: X.0yZz
        @Override // X.InterfaceC1867210ya4
        public final String getTag() {
            return "NOTIFICATION_FOLD";
        }

        @Override // X.InterfaceC1867210ya4
        public final int LIZ() {
            return AbstractC1867060yZp.LIZLLL(PlatformAbility.LIZIZ.getSocialNotice().LJJLIIIJLLLLLLLZ());
        }

        @Override // X.InterfaceC1867210ya4
        public final String getGroups() {
            return String.valueOf(PlatformAbility.LIZIZ.getSocialNotice().LJJLIIIJLLLLLLLZ());
        }

        @Override // X.InterfaceC1867210ya4
        public final int LIZIZ(Collection<C1867040yZn> unreadCountInfoList) {
            Intrinsics.checkNotNullParameter(unreadCountInfoList, "unreadCountInfoList");
            int i = 0;
            for (C1867040yZn c1867040yZn : unreadCountInfoList) {
                if (c1867040yZn.LIZIZ == 1000 && Intrinsics.areEqual("general_notice_600", c1867040yZn.LIZJ)) {
                    i += c1867040yZn.LIZ;
                }
            }
            return i;
        }
    }, new AbstractC1867060yZp() { // from class: X.0yZw
        @Override // X.InterfaceC1867210ya4
        public final String getTag() {
            return "SHOP_SERVICE";
        }

        @Override // X.InterfaceC1867210ya4
        public final int LIZ() {
            return AbstractC1867060yZp.LIZLLL(PlatformAbility.LIZIZ.getSocialNotice().LJJJLZIJ());
        }

        @Override // X.InterfaceC1867210ya4
        public final String getGroups() {
            return String.valueOf(PlatformAbility.LIZIZ.getSocialNotice().LJJJLZIJ());
        }

        @Override // X.InterfaceC1867210ya4
        public final int LIZIZ(Collection<C1867040yZn> unreadCountInfoList) {
            Intrinsics.checkNotNullParameter(unreadCountInfoList, "unreadCountInfoList");
            int i = 0;
            for (C1867040yZn c1867040yZn : unreadCountInfoList) {
                if (c1867040yZn.LIZIZ == 1000 && Intrinsics.areEqual("general_notice_59", c1867040yZn.LIZJ)) {
                    i += c1867040yZn.LIZ;
                }
            }
            return i;
        }
    }, new AbstractC1867060yZp() { // from class: X.0ya2
        @Override // X.InterfaceC1867210ya4
        public final String getTag() {
            return "WORK_BENCH";
        }

        @Override // X.InterfaceC1867210ya4
        public final int LIZ() {
            return AbstractC1867060yZp.LIZLLL(PlatformAbility.LIZIZ.getSocialNotice().LJJIII());
        }

        @Override // X.InterfaceC1867210ya4
        public final String getGroups() {
            return String.valueOf(PlatformAbility.LIZIZ.getSocialNotice().LJJIII());
        }

        @Override // X.InterfaceC1867210ya4
        public final int LIZIZ(Collection<C1867040yZn> unreadCountInfoList) {
            Intrinsics.checkNotNullParameter(unreadCountInfoList, "unreadCountInfoList");
            return AbstractC1867060yZp.LIZJ(33, unreadCountInfoList);
        }
    }, new AbstractC1867060yZp() { // from class: X.0ya1
        public final Integer[] LIZ;

        @Override // X.InterfaceC1867210ya4
        public final String getTag() {
            return "ENTER_GROUP";
        }

        @Override // X.InterfaceC1867210ya4
        public final String getGroups() {
            return this.LIZ.toString();
        }

        @Override // X.InterfaceC1867210ya4
        public final int LIZ() {
            Integer[] noticeTypes = this.LIZ;
            Intrinsics.checkNotNullParameter(noticeTypes, "noticeTypes");
            if (noticeTypes.length == 0) {
                return 0;
            }
            int iLIZLLL = 0;
            for (Integer num : noticeTypes) {
                iLIZLLL += AbstractC1867060yZp.LIZLLL(num.intValue());
            }
            return iLIZLLL;
        }

        {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            this.LIZ = new Integer[]{Integer.valueOf(platformAbility.getSocialNotice().LJJIJL()), Integer.valueOf(platformAbility.getSocialNotice().LJJJJJ())};
        }

        @Override // X.InterfaceC1867210ya4
        public final int LIZIZ(Collection<C1867040yZn> unreadCountInfoList) {
            Intrinsics.checkNotNullParameter(unreadCountInfoList, "unreadCountInfoList");
            return AbstractC1867060yZp.LIZJ(32, unreadCountInfoList);
        }
    }, new AbstractC1867060yZp() { // from class: X.0ya3
        @Override // X.InterfaceC1867210ya4
        public final String getTag() {
            return "URGE_NOTICE";
        }

        @Override // X.InterfaceC1867210ya4
        public final int LIZ() {
            PlatformAbility.LIZIZ.getSocialNotice().LJJI();
            return AbstractC1867060yZp.LIZLLL(52);
        }

        @Override // X.InterfaceC1867210ya4
        public final String getGroups() {
            PlatformAbility.LIZIZ.getSocialNotice().LJJI();
            return String.valueOf(52);
        }

        @Override // X.InterfaceC1867210ya4
        public final int LIZIZ(Collection<C1867040yZn> unreadCountInfoList) {
            Intrinsics.checkNotNullParameter(unreadCountInfoList, "unreadCountInfoList");
            return AbstractC1867060yZp.LIZJ(23, unreadCountInfoList);
        }
    }, new AbstractC1867060yZp() { // from class: X.0yZt
        @Override // X.InterfaceC1867210ya4
        public final String getTag() {
            return "INTERACTIVE_SESSION_NOTICE";
        }

        @Override // X.InterfaceC1867210ya4
        public final int LIZ() {
            return AbstractC1867060yZp.LIZLLL(PlatformAbility.LIZIZ.getSocialNotice().LJJIIJZLJL());
        }

        @Override // X.InterfaceC1867210ya4
        public final String getGroups() {
            return String.valueOf(PlatformAbility.LIZIZ.getSocialNotice().LJJIIJZLJL());
        }

        @Override // X.InterfaceC1867210ya4
        public final int LIZIZ(Collection<C1867040yZn> unreadCountInfoList) {
            Intrinsics.checkNotNullParameter(unreadCountInfoList, "unreadCountInfoList");
            int i = 0;
            for (C1867040yZn c1867040yZn : unreadCountInfoList) {
                if (c1867040yZn.LIZIZ == 27 && (Intrinsics.areEqual("interactive_session", c1867040yZn.LIZJ) || Intrinsics.areEqual("fans_interaction", c1867040yZn.LIZJ))) {
                    i += c1867040yZn.LIZ;
                }
            }
            return i;
        }
    }, new AbstractC1867060yZp() { // from class: X.0yZv
        @Override // X.InterfaceC1867210ya4
        public final String getTag() {
            return "FANS_NOTICE";
        }

        @Override // X.InterfaceC1867210ya4
        public final int LIZ() {
            return AbstractC1867060yZp.LIZLLL(PlatformAbility.LIZIZ.getSocialNotice().LJJJLL());
        }

        @Override // X.InterfaceC1867210ya4
        public final String getGroups() {
            return String.valueOf(PlatformAbility.LIZIZ.getSocialNotice().LJJJLL());
        }

        @Override // X.InterfaceC1867210ya4
        public final int LIZIZ(Collection<C1867040yZn> unreadCountInfoList) {
            Intrinsics.checkNotNullParameter(unreadCountInfoList, "unreadCountInfoList");
            int i = 0;
            for (C1867040yZn c1867040yZn : unreadCountInfoList) {
                if (c1867040yZn.LIZIZ == 27 && Intrinsics.areEqual("fans_session", c1867040yZn.LIZJ)) {
                    i += c1867040yZn.LIZ;
                }
            }
            return i;
        }
    }, new AbstractC1867060yZp() { // from class: X.0yZy
        @Override // X.InterfaceC1867210ya4
        public final String getTag() {
            return "FLAME_NOTICE";
        }

        @Override // X.InterfaceC1867210ya4
        public final int LIZ() {
            return AbstractC1867060yZp.LIZLLL(PlatformAbility.LIZIZ.getSocialNotice().LJJJZ());
        }

        @Override // X.InterfaceC1867210ya4
        public final String getGroups() {
            return String.valueOf(PlatformAbility.LIZIZ.getSocialNotice().LJJJZ());
        }

        @Override // X.InterfaceC1867210ya4
        public final int LIZIZ(Collection<C1867040yZn> unreadCountInfoList) {
            Intrinsics.checkNotNullParameter(unreadCountInfoList, "unreadCountInfoList");
            int i = 0;
            for (C1867040yZn c1867040yZn : unreadCountInfoList) {
                if (c1867040yZn.LIZIZ == 27 && Intrinsics.areEqual("flame_session", c1867040yZn.LIZJ)) {
                    i += c1867040yZn.LIZ;
                }
            }
            return i;
        }
    }, new AbstractC1867060yZp() { // from class: X.0yZq
        @Override // X.InterfaceC1867210ya4
        public final String getTag() {
            return "CSB_BOX";
        }

        @Override // X.InterfaceC1867210ya4
        public final int LIZ() {
            PlatformAbility.LIZIZ.getSocialNotice().LJLJJL();
            return AbstractC1867060yZp.LIZLLL(99201);
        }

        @Override // X.InterfaceC1867210ya4
        public final String getGroups() {
            PlatformAbility.LIZIZ.getSocialNotice().LJLJJL();
            return String.valueOf(99201);
        }

        @Override // X.InterfaceC1867210ya4
        public final int LIZIZ(Collection<C1867040yZn> unreadCountInfoList) {
            Intrinsics.checkNotNullParameter(unreadCountInfoList, "unreadCountInfoList");
            return AbstractC1867060yZp.LIZJ(58, unreadCountInfoList);
        }
    }, new AbstractC1867060yZp() { // from class: X.0yZo
        @Override // X.InterfaceC1867210ya4
        public final String getGroups() {
            return "9901";
        }

        @Override // X.InterfaceC1867210ya4
        public final String getTag() {
            return "Flow";
        }

        @Override // X.InterfaceC1867210ya4
        public final int LIZ() {
            return AbstractC1867060yZp.LIZLLL(9901);
        }

        @Override // X.InterfaceC1867210ya4
        public final int LIZIZ(Collection<C1867040yZn> unreadCountInfoList) {
            List<Integer> list;
            Integer num;
            Intrinsics.checkNotNullParameter(unreadCountInfoList, "unreadCountInfoList");
            int i = 0;
            for (C1867040yZn c1867040yZn : unreadCountInfoList) {
                if (c1867040yZn.LIZIZ == 49 && (list = c1867040yZn.LIZLLL) != null && (num = (Integer) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null && num.intValue() == 9901) {
                    i += c1867040yZn.LIZ;
                }
            }
            return i;
        }
    }});
    public static final Map<String, C1867040yZn> LIZIZ = new ConcurrentHashMap();

    public static C1861740yRF LIZ(boolean z) {
        Iterator<T> it = LIZ.iterator();
        while (it.hasNext()) {
            Pair pairLIZIZ = LIZIZ(z, (InterfaceC1867210ya4) it.next());
            if (((Boolean) pairLIZIZ.getFirst()).booleanValue()) {
                return (C1861740yRF) pairLIZIZ.getSecond();
            }
        }
        Collection<C1867040yZn> collectionValues = ((ConcurrentHashMap) LIZIZ).values();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (C1867040yZn c1867040yZn : collectionValues) {
            if (c1867040yZn.LIZIZ == 1000) {
                try {
                    Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(StringsKt__StringsKt.substringAfter$default(c1867040yZn.LIZJ, "general_notice_", (String) null, 2, (Object) null));
                    if (intOrNull != null) {
                        linkedHashSet.add(Integer.valueOf(intOrNull.intValue()));
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ut.rep1.unr6", "ggennotgrsebunrcouli", "java/lang/Throwable", ProfileManager.VERSION);
                    C559630LqQ.LJI(th, false, false, 14);
                }
            }
        }
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            final int iIntValue = ((Number) it2.next()).intValue();
            Pair pairLIZIZ2 = LIZIZ(z, new AbstractC1867060yZp(iIntValue) { // from class: X.0yZu
                public final int LIZ;

                @Override // X.InterfaceC1867210ya4
                public final int LIZ() {
                    return AbstractC1867060yZp.LIZLLL(this.LIZ);
                }

                @Override // X.InterfaceC1867210ya4
                public final String getGroups() {
                    return String.valueOf(this.LIZ);
                }

                @Override // X.InterfaceC1867210ya4
                public final String getTag() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("GENERAL_NOTICE_");
                    sb.append(this.LIZ);
                    return StringBuilderCache.release(sb);
                }

                {
                    this.LIZ = iIntValue;
                }

                @Override // X.InterfaceC1867210ya4
                public final int LIZIZ(Collection<C1867040yZn> unreadCountInfoList) {
                    Intrinsics.checkNotNullParameter(unreadCountInfoList, "unreadCountInfoList");
                    int i = 0;
                    for (C1867040yZn c1867040yZn2 : unreadCountInfoList) {
                        if (c1867040yZn2.LIZIZ == 1000) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("general_notice_");
                            sb.append(this.LIZ);
                            if (Intrinsics.areEqual(StringBuilderCache.release(sb), c1867040yZn2.LIZJ)) {
                                i += c1867040yZn2.LIZ;
                            }
                        }
                    }
                    return i;
                }
            });
            if (((Boolean) pairLIZIZ2.getFirst()).booleanValue()) {
                return (C1861740yRF) pairLIZIZ2.getSecond();
            }
        }
        Collection collectionValues2 = ((ConcurrentHashMap) LIZIZ).values();
        if (collectionValues2 != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues2) {
                C1867040yZn c1867040yZn2 = (C1867040yZn) obj;
                if (c1867040yZn2.LIZIZ == -11 && c1867040yZn2.LIZLLL != null) {
                    arrayList.add(obj);
                }
            }
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                C1867040yZn c1867040yZn3 = (C1867040yZn) it3.next();
                final String str = c1867040yZn3.LIZJ;
                final List<Integer> listEmptyList = c1867040yZn3.LIZLLL;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                Pair pairLIZIZ3 = LIZIZ(z, new AbstractC1867060yZp(str, listEmptyList) { // from class: X.0yZs
                    public final String LIZ;
                    public final List<Integer> LIZIZ;

                    @Override // X.InterfaceC1867210ya4
                    public final String getGroups() {
                        return this.LIZIZ.toString();
                    }

                    @Override // X.InterfaceC1867210ya4
                    public final String getTag() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Social_");
                        sb.append(this.LIZ);
                        return StringBuilderCache.release(sb);
                    }

                    @Override // X.InterfaceC1867210ya4
                    public final int LIZ() {
                        int iLIZLLL = 0;
                        if (this.LIZIZ.isEmpty()) {
                            return 0;
                        }
                        Iterator<T> it4 = this.LIZIZ.iterator();
                        while (it4.hasNext()) {
                            iLIZLLL += AbstractC1867060yZp.LIZLLL(((Number) it4.next()).intValue());
                        }
                        return iLIZLLL;
                    }

                    @Override // X.InterfaceC1867210ya4
                    public final int LIZIZ(Collection<C1867040yZn> unreadCountInfoList) {
                        Intrinsics.checkNotNullParameter(unreadCountInfoList, "unreadCountInfoList");
                        int i = 0;
                        for (C1867040yZn c1867040yZn4 : unreadCountInfoList) {
                            if (c1867040yZn4.LIZIZ == -11 && Intrinsics.areEqual(this.LIZ, c1867040yZn4.LIZJ)) {
                                i += c1867040yZn4.LIZ;
                            }
                        }
                        return i;
                    }

                    {
                        Intrinsics.checkNotNullParameter(str, "sessionId");
                        Intrinsics.checkNotNullParameter(listEmptyList, "groups");
                        this.LIZ = str;
                        this.LIZIZ = listEmptyList;
                    }
                });
                if (((Boolean) pairLIZIZ3.getFirst()).booleanValue()) {
                    return (C1861740yRF) pairLIZIZ3.getSecond();
                }
            }
        }
        return null;
    }

    public static Pair LIZIZ(boolean z, InterfaceC1867210ya4 interfaceC1867210ya4) {
        boolean z2;
        int iLIZ = interfaceC1867210ya4.LIZ();
        int iLIZIZ = interfaceC1867210ya4.LIZIZ(((ConcurrentHashMap) LIZIZ).values());
        if (!z ? iLIZ < iLIZIZ : iLIZ != iLIZIZ) {
            z2 = true;
        } else {
            z2 = false;
        }
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "UnreadCountReportHelper_checkUnreadCountDetailByCalculator", MapsKt__MapsKt.mapOf(TuplesKt.to("isLoadAll", String.valueOf(z)), TuplesKt.to("calculator.getTag", String.valueOf(interfaceC1867210ya4.getTag())), TuplesKt.to("tabUnreadCount", String.valueOf(iLIZ)), TuplesKt.to("sessionUnreadCount", String.valueOf(iLIZIZ)), TuplesKt.to("isErrorModule", String.valueOf(z2))));
        if (z2) {
            return new Pair(Boolean.TRUE, new C1861740yRF(interfaceC1867210ya4.getTag(), iLIZIZ, iLIZ, interfaceC1867210ya4.getGroups()));
        }
        return new Pair(Boolean.FALSE, null);
    }

    public static void LIZJ(int i, int i2, String sessionId, boolean z, List list) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (i > 0 && z) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZIZ;
            C1867040yZn c1867040yZn = (C1867040yZn) concurrentHashMap.get(sessionId);
            if (c1867040yZn != null && c1867040yZn.LIZ == i) {
                return;
            }
            concurrentHashMap.put(sessionId, new C1867040yZn(i, i2, sessionId, list));
            return;
        }
        ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) LIZIZ;
        if (concurrentHashMap2.containsKey(sessionId)) {
            concurrentHashMap2.remove(sessionId);
        }
    }
}
