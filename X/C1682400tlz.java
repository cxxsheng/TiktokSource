package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.sticker.StickerServiceImpl;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tlz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1682400tlz implements InterfaceC19351910gc {
    public static final C1682400tlz LIZ = new C1682400tlz();
    public static final Map<Integer, String> LIZIZ = new LinkedHashMap();
    public static final int LIZJ;

    public static String LJII() {
        return RelationService.INSTANCE.getRecUserBigCardTypeKey("homepage_familiar");
    }

    public final FamiliarFeed LJ() {
        Aweme awemeLIZIZ = RelationService.INSTANCE.familiarFeedInsertRecommendUserCardManager().LIZIZ(LIZ(LJII()));
        if (awemeLIZIZ == null) {
            return null;
        }
        FamiliarFeed familiarFeed = new FamiliarFeed();
        familiarFeed.setAweme(awemeLIZIZ);
        return familiarFeed;
    }

    static {
        int iLIZLLL;
        if (IMProxy.get().getExperimentService().LIZ()) {
            iLIZLLL = IMProxy.get().getMiscService().LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("朋友feed非视频内容统一管理 一次feed可以展示 ");
            sb.append(iLIZLLL);
            C1023800cdj.LIZ(StringBuilderCache.release(sb));
        } else {
            iLIZLLL = C1682440tm3.LIZ.LIZLLL();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("正常路径 朋友feed非视频内容统一管理 一次feed可以展示 ");
            sb2.append(iLIZLLL);
            C1023800cdj.LIZ(StringBuilderCache.release(sb2));
        }
        LIZJ = iLIZLLL;
    }

    public static double LJIIL() {
        int curUserDoubleFollowCount = RelationService.INSTANCE.getCurUserDoubleFollowCount();
        if (curUserDoubleFollowCount >= 0) {
            if (curUserDoubleFollowCount < 6) {
                double dLJIIIIZZ = C2247381Cqz.LJIIIIZZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getIMGreetProbability 命中 0~20 ");
                sb.append(dLJIIIIZZ);
                C1682500tm9.LIZ(StringBuilderCache.release(sb));
                return dLJIIIIZZ;
            }
            if (curUserDoubleFollowCount < 61) {
                double dLJII = C2247381Cqz.LJII();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getIMGreetProbability 命中 6 ~ 60 ");
                sb2.append(dLJII);
                sb2.append(' ');
                C1682500tm9.LIZ(StringBuilderCache.release(sb2));
                return dLJII;
            }
            double dLJIIIZ = C2247381Cqz.LJIIIZ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getIMGreetProbability 命中 61 +  ");
            sb3.append(dLJIIIZ);
            C1682500tm9.LIZ(StringBuilderCache.release(sb3));
            return dLJIIIZ;
        }
        return 0.0d;
    }

    @Override // X.InterfaceC19351910gc
    public final boolean LIZJ() {
        if (C3207016c.LIZ) {
            int i = C1682410tm0.LIZLLL.getInt("once_show_times", 0);
            int i2 = C1682410tm0.LIZIZ;
            if (i >= i2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("FamiliarFeedNonVideoContentControlKeva.isOnceCanShowStatus: 一次进入朋友页浏览的非视频内容=");
                sb.append(i);
                sb.append(" 超过 ");
                sb.append(i2);
                sb.append(", return");
                C1023800cdj.LIZ(StringBuilderCache.release(sb));
            } else {
                int iLIZIZ = C1682410tm0.LIZIZ();
                int i3 = C1682410tm0.LIZ;
                if (iLIZIZ >= i3) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("FamiliarFeedNonVideoContentControlKeva.isTodayCanShowStatus: 今天展示的非视频内容次数=");
                    sb2.append(iLIZIZ);
                    sb2.append(" 超过了 ");
                    sb2.append(i3);
                    C1023800cdj.LIZ(StringBuilderCache.release(sb2));
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public static boolean LJIIIZ(FamiliarFeed familiarFeed) {
        Aweme aweme;
        if (familiarFeed != null) {
            aweme = familiarFeed.getAweme();
        } else {
            aweme = null;
        }
        return LJIIJ(aweme);
    }

    public static boolean LJIIJJI(FamiliarFeed familiarFeed) {
        Aweme aweme;
        String authorUid;
        if (familiarFeed != null && (aweme = familiarFeed.getAweme()) != null && aweme.getFollowStatus() == 0) {
            Aweme aweme2 = familiarFeed.getAweme();
            if (aweme2 != null) {
                authorUid = aweme2.getAuthorUid();
            } else {
                authorUid = null;
            }
            if (!Intrinsics.areEqual(authorUid, AccountProxyService.userService().getCurUserId()) && LJIIIZ(familiarFeed)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC19351910gc
    public final int LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map<Integer, String> map = LIZIZ;
        int i = 0;
        if (!map.isEmpty()) {
            Iterator it = ((LinkedHashMap) map).entrySet().iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((Map.Entry) it.next()).getValue(), key)) {
                    i++;
                }
            }
        }
        return i;
    }

    public static boolean LJIIJ(Aweme aweme) {
        Integer numValueOf;
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        } else {
            numValueOf = null;
        }
        if (!RelationService.INSTANCE.isRecUserBigCard(aweme) && !C1675580taz.LIZ(aweme)) {
            if ((numValueOf == null || numValueOf.intValue() != 4008) && !C19362310iI.LIZIZ.LJIL(aweme) && !C19343610fH.LIZIZ.LJIIJ(aweme)) {
                if (numValueOf != null && numValueOf.intValue() == 4022) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // X.InterfaceC19351910gc
    public final void LIZIZ(String str) {
        Keva keva = C1682410tm0.LIZLLL;
        keva.storeInt("once_show_times", keva.getInt("once_show_times", 0) + 1);
        if (str != null) {
            Set<String> set = C1682410tm0.LIZJ;
            if (!set.contains(str)) {
                set.add(str);
                String str2 = new SimpleDateFormat("yyyy-MM-dd").format(Calendar.getInstance().getTime());
                if (Intrinsics.areEqual(keva.getString("today_calendar", ""), str2)) {
                    keva.storeInt("today_show_times", C1682410tm0.LIZIZ() + 1);
                } else {
                    keva.storeString("today_calendar", str2);
                    keva.storeInt("today_show_times", 1);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateTodayShowTimes: uniqueKey=");
                sb.append(str);
                sb.append(", today show times=");
                sb.append(C1682410tm0.LIZIZ());
                C1023800cdj.LIZ(StringBuilderCache.release(sb));
            }
        }
    }

    public final boolean LJIIIIZZ(List<? extends FamiliarFeed> familiarFeedList) {
        int i;
        Intrinsics.checkNotNullParameter(familiarFeedList, "familiarFeedList");
        if (!C3207016c.LIZ) {
            CrashlyticsWrapper.log("FamiliarFeedModel", "non video card switch close");
            return false;
        }
        if (C012J.LIZ || StickerServiceImpl.LJFF().LIZJ()) {
            return true;
        }
        if (!LIZJ()) {
            return false;
        }
        if ((familiarFeedList instanceof Collection) && familiarFeedList.isEmpty()) {
            i = 0;
        } else {
            i = 0;
            for (FamiliarFeed familiarFeed : familiarFeedList) {
                LIZ.getClass();
                if (LJIIIZ(familiarFeed) && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        int i2 = LIZJ;
        if (i < i2) {
            return true;
        }
        C1023800cdj.LIZ("FamiliarFeedNonVideoContentControlManager.isMatchFamiliarFeedNonVideoInsertCondition: 当前一刷中非视频内容个数=" + i + " 超过 " + i2);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<com.ss.android.ugc.aweme.feed.data.processor.FTFeedCustomInsertDataPriority, com.ss.android.ugc.aweme.feed.bean.FamiliarFeed> LIZLLL(int r13) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1682400tlz.LIZLLL(int):kotlin.Pair");
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x003a, code lost:
    
        r3 = r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LJI(int r9, java.util.List r10, boolean r11) {
        /*
            java.lang.String r0 = "familiarFeedList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            X.0tm2 r0 = X.C1682440tm3.LIZ
            int r8 = r0.LJ()
            r7 = 1
            int r8 = r8 - r7
            int r5 = r0.LIZ()
            int r5 = r5 - r7
            int r5 = r5 * r9
            int r4 = r10.size()
            java.util.Iterator r6 = r10.iterator()
            r1 = 0
            r3 = 0
        L1d:
            boolean r0 = r6.hasNext()
            r2 = -1
            if (r0 == 0) goto L3a
            java.lang.Object r0 = r6.next()
            com.ss.android.ugc.aweme.feed.bean.FamiliarFeed r0 = (com.ss.android.ugc.aweme.feed.bean.FamiliarFeed) r0
            int r0 = r0.getSource()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = X.C1023980ce1.LIZ(r0)
            if (r0 == 0) goto Lf2
            if (r3 != r2) goto L3b
        L3a:
            r3 = r4
        L3b:
            if (r3 != 0) goto L55
            int r2 = LJFF(r10, r4, r11, r8)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getInsertIndex: 全是历史，insertIndex="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1023800cdj.LIZ(r0)
        L54:
            return r2
        L55:
            java.util.List r1 = r10.subList(r1, r3)
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L7e
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L7e
        L66:
            int r2 = LJFF(r10, r4, r11, r5)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getInsertIndex: 未读全是未关注熟人，insertIndex="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1023800cdj.LIZ(r0)
            return r2
        L7e:
            java.util.Iterator r6 = r1.iterator()
        L82:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L66
            java.lang.Object r1 = r6.next()
            com.ss.android.ugc.aweme.feed.bean.FamiliarFeed r1 = (com.ss.android.ugc.aweme.feed.bean.FamiliarFeed) r1
            X.0tlz r0 = X.C1682400tlz.LIZ
            r0.getClass()
            boolean r0 = LJIIJJI(r1)
            if (r0 != 0) goto L82
            int r1 = X.AnonymousClass0183.LIZ
            r0 = 2
            if (r1 != r0) goto Ld6
            if (r3 == r4) goto La1
            r7 = 0
        La1:
            int r2 = LJFF(r10, r3, r7, r5)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getInsertIndex: 策略2&有未读，insertIndex="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = "  indexOfHistory = "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = " insertIndexOfUnread = "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = " listSize = "
            r1.append(r0)
            r1.append(r4)
            r0 = 32
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1023800cdj.LIZ(r0)
            return r2
        Ld6:
            if (r3 == r4) goto Lec
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getInsertIndex: 策略1&有未读，insertIndex="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1023800cdj.LIZ(r0)
            return r3
        Lec:
            boolean r0 = X.C012J.LIZ
            if (r0 == 0) goto L54
            r2 = 5
            return r2
        Lf2:
            int r3 = r3 + 1
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1682400tlz.LJI(int, java.util.List, boolean):int");
    }

    public static int LJFF(List list, int i, boolean z, int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            if (!LJIIJJI((FamiliarFeed) list.get(i4)) && (i3 = i3 + 1) == i2) {
                return i4 + 1;
            }
        }
        if (z) {
            return -1;
        }
        return i;
    }
}
