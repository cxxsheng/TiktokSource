package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.panel.FeedFragmentPanelServiceImpl;
import com.ss.android.ugc.aweme.feed.service.RecommendFeedComponentServiceImpl;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgFrequentLimit;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgNewFeedPendant;
import com.ss.android.ugc.aweme.specact.pendant.IRecommendFeedComponentService;
import com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FPq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2310591FPq {
    public static final /* synthetic */ int LJI = 0;
    public C1115960f2N LIZJ;
    public final Map<String, Keva> LIZ = new LinkedHashMap();
    public final Map<String, C1115960f2N> LIZIZ = new LinkedHashMap();
    public final Map<String, C19920512q8> LIZLLL = new LinkedHashMap();
    public final Map<String, Map<Integer, C19920512q8>> LJ = new LinkedHashMap();
    public final Keva LJFF = Keva.getRepo("fission_sp");

    public final Keva LJIIL() {
        Keva defalutKeva = this.LJFF;
        Intrinsics.checkNotNullExpressionValue(defalutKeva, "defalutKeva");
        return defalutKeva;
    }

    public static UniversalPendantManager LJIILJJIL() {
        C1FQA lastFissionFeedPendantManager;
        FeedFragmentPanelServiceImpl feedFragmentPanelServiceImplLIZ;
        IRecommendFeedComponentService iRecommendFeedComponentServiceLIZIZ = RecommendFeedComponentServiceImpl.LIZIZ();
        if (iRecommendFeedComponentServiceLIZIZ != null && (feedFragmentPanelServiceImplLIZ = iRecommendFeedComponentServiceLIZIZ.LIZ()) != null) {
            lastFissionFeedPendantManager = feedFragmentPanelServiceImplLIZ.getLastFissionFeedPendantManager();
        } else {
            lastFissionFeedPendantManager = null;
        }
        if (!(lastFissionFeedPendantManager instanceof UniversalPendantManager)) {
            return null;
        }
        return (UniversalPendantManager) lastFissionFeedPendantManager;
    }

    public final C1115960f2N LJIIIZ() {
        C1115960f2N c1115960f2N = this.LIZJ;
        if (c1115960f2N == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pendant_close_day_list");
            sb.append("_global");
            c1115960f2N = new C1115960f2N(StringBuilderCache.release(sb));
        }
        this.LIZJ = c1115960f2N;
        return c1115960f2N;
    }

    public C2310591FPq() {
        new C1115960f2N("pendant_close_day_list");
    }

    public static String LIZIZ() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(C14HQ.LIZ());
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return String.valueOf(calendar.getTimeInMillis());
    }

    public final int LJIIJJI() {
        if (Intrinsics.areEqual(LIZIZ(), LJIIL().getString("current_day", ""))) {
            return LJIIL().getInt("today_showed_time", 0);
        }
        LJIIL().storeString("current_day", LIZIZ());
        LJIIL().storeInt("today_showed_time", 0);
        return 0;
    }

    public static long LIZ() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(C14HQ.LIZ());
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("calCurDayLong: calendar.timeInMillis=");
        sb.append(calendar.getTimeInMillis());
        sb.append(", calendar.timeInMillis.toString()=");
        sb.append(LIZIZ());
        campaignLogger.d("FissionSPManager", StringBuilderCache.release(sb));
        return calendar.getTimeInMillis();
    }

    public static String LJIILL(String str) {
        UgAwemeActivitySetting ugAwemeActivitySetting;
        UgNewFeedPendant newFeedPendant;
        UniversalPendantManager universalPendantManagerLJIILJJIL = LJIILJJIL();
        if (universalPendantManagerLJIILJJIL != null && (ugAwemeActivitySetting = universalPendantManagerLJIILJJIL.c) != null && (newFeedPendant = ugAwemeActivitySetting.getNewFeedPendant()) != null && newFeedPendant.isFrequentAndMobMaterial()) {
            return str;
        }
        return "";
    }

    public final C1115960f2N LJIIJ(String str) {
        C1115960f2N c1115960f2N = (C1115960f2N) ((LinkedHashMap) this.LIZIZ).get(str);
        if (c1115960f2N == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pendant_close_day_list");
            sb.append('_');
            sb.append(str);
            c1115960f2N = new C1115960f2N(StringBuilderCache.release(sb));
        }
        this.LIZIZ.put(str, c1115960f2N);
        return c1115960f2N;
    }

    public final Keva LJIILIIL(String actId) {
        Intrinsics.checkNotNullParameter(actId, "actId");
        Keva repo = (Keva) ((LinkedHashMap) this.LIZ).get(actId);
        if (repo == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fission_sp");
            sb.append('_');
            sb.append(actId);
            repo = Keva.getRepo(StringBuilderCache.release(sb));
        }
        this.LIZ.put(actId, repo);
        Intrinsics.checkNotNull(repo);
        return repo;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0058 A[PHI: r4
      0x0058: PHI (r4v1 int) = (r4v0 int), (r4v5 int), (r4v5 int), (r4v5 int) binds: [B:31:0x0055, B:12:0x001d, B:14:0x0023, B:16:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005c A[PHI: r4 r5
      0x005c: PHI (r4v2 int) = (r4v1 int), (r4v4 int), (r4v4 int), (r4v4 int) binds: [B:34:0x0059, B:19:0x0033, B:21:0x0039, B:23:0x003f] A[DONT_GENERATE, DONT_INLINE]
      0x005c: PHI (r5v1 int) = (r5v0 int), (r5v3 int), (r5v3 int), (r5v3 int) binds: [B:34:0x0059, B:19:0x0033, B:21:0x0039, B:23:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting r6, java.lang.String r7, java.lang.String r8) throws com.bytedance.ies.NullValueException {
        /*
            r3 = 0
            if (r6 == 0) goto L54
            com.ss.android.ugc.aweme.global.config.settings.pojo.UgNewFeedPendant r0 = r6.getNewFeedPendant()
            if (r0 == 0) goto L54
            com.ss.android.ugc.aweme.global.config.settings.pojo.UgFrequentLimit r0 = r0.getFrequentLimit()
            if (r0 == 0) goto L54
            java.lang.Integer r0 = r0.getDaysWindow()
            if (r0 == 0) goto L54
            int r4 = r0.intValue()
        L19:
            com.ss.android.ugc.aweme.global.config.settings.pojo.UgNewFeedPendant r0 = r6.getNewFeedPendant()
            if (r0 == 0) goto L58
            com.ss.android.ugc.aweme.global.config.settings.pojo.UgFrequentLimit r0 = r0.getFrequentLimit()
            if (r0 == 0) goto L58
            java.lang.Integer r0 = r0.getMaxClose()
            if (r0 == 0) goto L58
            int r5 = r0.intValue()
        L2f:
            com.ss.android.ugc.aweme.global.config.settings.pojo.UgNewFeedPendant r0 = r6.getNewFeedPendant()
            if (r0 == 0) goto L5c
            com.ss.android.ugc.aweme.global.config.settings.pojo.UgFrequentLimit r0 = r0.getFrequentLimit()
            if (r0 == 0) goto L5c
            java.lang.Integer r0 = r0.getDaysNoShow()
            if (r0 == 0) goto L5c
            int r6 = r0.intValue()
        L45:
            if (r4 == 0) goto L5e
            if (r5 == 0) goto L5e
            if (r6 == 0) goto L5e
            X.1FPq r3 = X.C19920412q7.LIZ
            boolean r0 = r3.LIZLLL(r4, r5, r6, r7, r8)
            r0 = r0 ^ 1
            return r0
        L54:
            r4 = 0
            if (r6 == 0) goto L58
            goto L19
        L58:
            r5 = 0
            if (r6 == 0) goto L5c
            goto L2f
        L5c:
            r6 = 0
            goto L45
        L5e:
            com.ss.android.ugc.campaign.log.CampaignLogger r2 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "checkBigPendantCloseLimit 频控数据异常！判断连续不点击频控limit:, repoKey="
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " z="
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", y="
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = ", n="
            r1.append(r0)
            r1.append(r6)
            r0 = 41
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "newpendant"
            r2.e(r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2310591FPq.LIZJ(com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting, java.lang.String, java.lang.String):boolean");
    }

    public final boolean LJFF(Integer num, Integer num2, UgFrequentLimit ugFrequentLimit) throws NullValueException {
        long j;
        UgAwemeActivitySetting ugAwemeActivitySetting;
        String strLJJIJ;
        if (num != null && num2 != null) {
            C1115960f2N c1115960f2NLJIIIZ = LJIIIZ();
            int size = c1115960f2NLJIIIZ.LIZJ().size();
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkInPendantGlobalCloseLimit 累计关闭挂件次数 ");
            sb.append(size);
            sb.append(", 频控次数=");
            sb.append(num);
            campaignLogger.d("FissionSPManager", StringBuilderCache.release(sb));
            if (size >= num.intValue()) {
                try {
                    j = Long.parseLong((String) CollectionsKt___CollectionsKt.last((List) c1115960f2NLJIIIZ.LIZJ()));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.uti.tim36", "glascloti", "java/lang/Throwable", ProfileManager.VERSION);
                    j = 0;
                }
                long jIntValue = (num2.intValue() * 86400000) + j;
                long jLIZ = LIZ();
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("checkInPendantGlobalCloseLimit 最后一次关闭时间=");
                long j2 = 1000;
                sb2.append(C1149970fvE.LIZLLL(j / j2));
                sb2.append(", deadline=");
                sb2.append(C1149970fvE.LIZLLL(jIntValue / j2));
                sb2.append(", curTime=");
                sb2.append(C1149970fvE.LIZLLL(jLIZ / j2));
                campaignLogger2.d("FissionSPManager", StringBuilderCache.release(sb2));
                if (jLIZ < jIntValue) {
                    String str = C2310571FPo.LIZ;
                    UniversalPendantManager universalPendantManagerLJIILJJIL = LJIILJJIL();
                    FragmentActivity fragmentActivity = null;
                    if (universalPendantManagerLJIILJJIL != null) {
                        ugAwemeActivitySetting = universalPendantManagerLJIILJJIL.c;
                    } else {
                        ugAwemeActivitySetting = null;
                    }
                    UniversalPendantManager universalPendantManagerLJIILJJIL2 = LJIILJJIL();
                    if (universalPendantManagerLJIILJJIL2 != null) {
                        fragmentActivity = universalPendantManagerLJIILJJIL2.a;
                    }
                    UniversalPendantManager universalPendantManagerLJIILJJIL3 = LJIILJJIL();
                    if (universalPendantManagerLJIILJJIL3 != null) {
                        strLJJIJ = universalPendantManagerLJIILJJIL3.LJJIJ();
                    } else {
                        strLJJIJ = "";
                    }
                    Integer daysWindow = ugFrequentLimit.getDaysWindow();
                    Intrinsics.checkNotNullExpressionValue(daysWindow, "getDaysWindow(...)");
                    C2310571FPo.LIZLLL("", ugAwemeActivitySetting, fragmentActivity, strLJJIJ, "", "", 3, daysWindow.intValue(), num2.intValue(), num.intValue());
                    return true;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("checkInPendantGlobalCloseLimit 频控时间已过，清空关闭记录, 频控次数=");
                sb3.append(num);
                campaignLogger2.d("FissionSPManager", StringBuilderCache.release(sb3));
                c1115960f2NLJIIIZ.LIZLLL(new ArrayList());
            }
        }
        return false;
    }

    public static boolean LJ(UgFrequentLimit ugFrequentLimit, String actId, String cycleId) throws NullValueException {
        UgAwemeActivitySetting ugAwemeActivitySetting;
        String strLJJIJ;
        Integer daysWindow = ugFrequentLimit.getDaysWindow();
        Integer maxClose = ugFrequentLimit.getMaxClose();
        Integer daysNoShow = ugFrequentLimit.getDaysNoShow();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("判断单活动关闭频控limit:, repoKey=");
        sb.append(actId);
        sb.append(" type=");
        sb.append(ugFrequentLimit.getLimitType());
        sb.append(" (z=");
        sb.append(ugFrequentLimit.getDaysWindow());
        sb.append(", y=");
        sb.append(ugFrequentLimit.getMaxClose());
        sb.append(", n=");
        sb.append(ugFrequentLimit.getDaysNoShow());
        sb.append(')');
        campaignLogger.d("newpendant", StringBuilderCache.release(sb));
        C2310591FPq c2310591FPq = C19920412q7.LIZ;
        Integer limitType = ugFrequentLimit.getLimitType();
        Intrinsics.checkNotNullExpressionValue(limitType, "getLimitType(...)");
        int iIntValue = limitType.intValue();
        c2310591FPq.getClass();
        Intrinsics.checkNotNullParameter(actId, "actId");
        Intrinsics.checkNotNullParameter(cycleId, "cycleId");
        if (daysWindow != null && maxClose != null && daysNoShow != null) {
            if (iIntValue != 1 && iIntValue != 2) {
                return false;
            }
            Map<Integer, C19920512q8> linkedHashMap = (Map) ((LinkedHashMap) c2310591FPq.LJ).get(actId);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            linkedHashMap.put(Integer.valueOf(iIntValue), new C19920512q8(daysWindow.intValue(), maxClose.intValue(), daysNoShow.intValue()));
            c2310591FPq.LJ.put(actId, linkedHashMap);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("close_limit_deadline");
            sb2.append('_');
            sb2.append(iIntValue);
            String strRelease = StringBuilderCache.release(sb2);
            long j = c2310591FPq.LJIILIIL(actId).getLong(strRelease, -1L);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("checkSingleActivityCloseLimit key=");
            sb3.append(strRelease);
            sb3.append(" limitType=");
            sb3.append(iIntValue);
            sb3.append(" 的deadline为 ");
            long j2 = 1000;
            long j3 = j / j2;
            sb3.append(C1149970fvE.LIZLLL(j3));
            campaignLogger.d("FissionSPManager", StringBuilderCache.release(sb3));
            if (j <= 0) {
                return false;
            }
            long jLIZ = LIZ();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("在此dd=");
            sb4.append(C1149970fvE.LIZLLL(j3));
            sb4.append(" 之前不能显示, curDay=");
            sb4.append(C1149970fvE.LIZLLL(jLIZ / j2));
            campaignLogger.d("FissionSPManager", StringBuilderCache.release(sb4));
            if (jLIZ >= j) {
                Keva kevaLJIILIIL = c2310591FPq.LJIILIIL(actId);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("close_limit_deadline");
                sb5.append('_');
                sb5.append(iIntValue);
                kevaLJIILIIL.storeLong(StringBuilderCache.release(sb5), -1L);
                return false;
            }
            String str = C2310571FPo.LIZ;
            UniversalPendantManager universalPendantManagerLJIILJJIL = LJIILJJIL();
            FragmentActivity fragmentActivity = null;
            if (universalPendantManagerLJIILJJIL != null) {
                ugAwemeActivitySetting = universalPendantManagerLJIILJJIL.c;
            } else {
                ugAwemeActivitySetting = null;
            }
            UniversalPendantManager universalPendantManagerLJIILJJIL2 = LJIILJJIL();
            if (universalPendantManagerLJIILJJIL2 != null) {
                fragmentActivity = universalPendantManagerLJIILJJIL2.a;
            }
            UniversalPendantManager universalPendantManagerLJIILJJIL3 = LJIILJJIL();
            if (universalPendantManagerLJIILJJIL3 != null) {
                strLJJIJ = universalPendantManagerLJIILJJIL3.LJJIJ();
            } else {
                strLJJIJ = "";
            }
            C2310571FPo.LIZLLL(actId, ugAwemeActivitySetting, fragmentActivity, strLJJIJ, LJIILL(actId), cycleId, 1, daysWindow.intValue(), daysNoShow.intValue(), maxClose.intValue());
            return true;
        }
        return false;
    }

    public static boolean LJI(int i, int i2, String str, String str2) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("判断连续不点击频控limit:, repoKey=");
        sb.append(str);
        sb.append(" z=");
        sb.append(i);
        sb.append(", n=");
        sb.append(i2);
        sb.append(')');
        campaignLogger.d("newpendant", StringBuilderCache.release(sb));
        if (i != 0 && i2 != 0) {
            return !C19920412q7.LIZ.LJII(i, i2, str, str2);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("checkNoClickLimit 频控数据异常！判断连续不点击频控limit:, repoKey=");
        sb2.append(str);
        sb2.append(" z=");
        sb2.append(i);
        sb2.append(", n=");
        sb2.append(i2);
        sb2.append(')');
        campaignLogger.e("newpendant", StringBuilderCache.release(sb2));
        return false;
    }

    public final boolean LJII(int i, int i2, String actId, String cycleId) {
        UgAwemeActivitySetting ugAwemeActivitySetting;
        String strLJJIJ;
        Intrinsics.checkNotNullParameter(actId, "actId");
        Intrinsics.checkNotNullParameter(cycleId, "cycleId");
        long jLIZ = LIZ();
        Keva kevaLJIILIIL = LJIILIIL(actId);
        long j = kevaLJIILIIL.getLong("frequent_limit_no_click_stamp", -1L);
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkPendantNoClickLimit: actId=");
        sb.append(actId);
        sb.append(", z=");
        sb.append(i);
        sb.append(", n=");
        sb.append(i2);
        sb.append(", cl=");
        long j2 = 1000;
        long j3 = jLIZ / j2;
        sb.append(C1149970fvE.LIZLLL(j3));
        sb.append(", deadline=");
        long j4 = j / j2;
        sb.append(C1149970fvE.LIZLLL(j4));
        campaignLogger.d("FissionSPManager", StringBuilderCache.release(sb));
        if (jLIZ < j) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkPendantNoClickLimit: 未过被频控时间，cl=");
            sb2.append(jLIZ);
            sb2.append(", deadline=");
            sb2.append(j);
            sb2.append(", curDay=");
            sb2.append(C1149970fvE.LIZLLL(j3));
            campaignLogger.d("FissionSPManager", StringBuilderCache.release(sb2));
            String str = C2310571FPo.LIZ;
            UniversalPendantManager universalPendantManagerLJIILJJIL = LJIILJJIL();
            FragmentActivity fragmentActivity = null;
            if (universalPendantManagerLJIILJJIL != null) {
                ugAwemeActivitySetting = universalPendantManagerLJIILJJIL.c;
            } else {
                ugAwemeActivitySetting = null;
            }
            UniversalPendantManager universalPendantManagerLJIILJJIL2 = LJIILJJIL();
            if (universalPendantManagerLJIILJJIL2 != null) {
                fragmentActivity = universalPendantManagerLJIILJJIL2.a;
            }
            UniversalPendantManager universalPendantManagerLJIILJJIL3 = LJIILJJIL();
            if (universalPendantManagerLJIILJJIL3 != null) {
                strLJJIJ = universalPendantManagerLJIILJJIL3.LJJIJ();
            } else {
                strLJJIJ = "";
            }
            C2310571FPo.LIZLLL(actId, ugAwemeActivitySetting, fragmentActivity, strLJJIJ, LJIILL(actId), cycleId, 2, i, i2, 0);
            return false;
        }
        kevaLJIILIIL.storeLong("frequent_limit_no_click_stamp", -1L);
        if (i > 0 && i2 > 0) {
            long j5 = kevaLJIILIIL.getLong("latest_continuous_show_day_start", -1L);
            long j6 = kevaLJIILIIL.getLong("latest_continuous_show_day_end", -1L);
            long j7 = kevaLJIILIIL.getLong("latest_click_or_close_day", -1L);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("checkPendantNoClickLimit: start=");
            sb3.append(j5);
            sb3.append(", end=");
            sb3.append(j6);
            sb3.append(", clickOrClose=");
            sb3.append(j7);
            sb3.append(", curDay=");
            sb3.append(jLIZ);
            sb3.append(", curDay=");
            sb3.append(C1149970fvE.LIZLLL(j3));
            campaignLogger.d("FissionSPManager", StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("checkPendantNoClickLimit: start=");
            sb4.append(C1149970fvE.LIZLLL(j5 / j2));
            sb4.append(", end=");
            sb4.append(C1149970fvE.LIZLLL(j6 / j2));
            sb4.append(", clickOrClose=");
            sb4.append(C1149970fvE.LIZLLL(j7 / j2));
            sb4.append(", deadline=");
            sb4.append(C1149970fvE.LIZLLL(j4));
            sb4.append(", curDay=");
            sb4.append(C1149970fvE.LIZLLL(j3));
            campaignLogger.d("FissionSPManager", StringBuilderCache.release(sb4));
            if (jLIZ - j6 <= 86400000) {
                long j8 = i * 86400000;
                if (jLIZ - j5 >= j8 && jLIZ - j7 > j8) {
                    long j9 = jLIZ + (i2 * 86400000);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("checkPendantNoClickLimit: 满足频控条件，被频控 newDeadline=");
                    sb5.append(C1149970fvE.LIZLLL(j9 / j2));
                    campaignLogger.d("FissionSPManager", StringBuilderCache.release(sb5));
                    kevaLJIILIIL.storeLong("frequent_limit_no_click_stamp", j9);
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("new deadline: ");
                    sb6.append(j9);
                    campaignLogger.d("FissionSPManager", StringBuilderCache.release(sb6));
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x036a A[Catch: NullValueException -> 0x038d, TryCatch #5 {NullValueException -> 0x038d, blocks: (B:111:0x0364, B:113:0x036a, B:104:0x034e, B:106:0x0354, B:108:0x035a, B:110:0x0360, B:97:0x0338, B:99:0x033e, B:101:0x0344, B:103:0x034a), top: B:129:0x0338 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0236 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0336 A[PHI: r1
      0x0336: PHI (r1v7 int) = (r1v3 int), (r1v3 int), (r1v3 int), (r1v8 int) binds: [B:105:0x0352, B:107:0x0358, B:109:0x035e, B:94:0x0333] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIIIIZZ(java.lang.String r16, X.C2184391AUg r17, com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 955
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2310591FPq.LJIIIIZZ(java.lang.String, X.1AUg, com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting, java.lang.String):boolean");
    }

    public final boolean LIZLLL(int i, int i2, int i3, String actId, String cycleId) {
        UgAwemeActivitySetting ugAwemeActivitySetting;
        String strLJJIJ;
        Intrinsics.checkNotNullParameter(actId, "actId");
        Intrinsics.checkNotNullParameter(cycleId, "cycleId");
        this.LIZLLL.put(actId, new C19920512q8(i, i2, i3));
        long j = LJIILIIL(actId).getLong("not_show_before_stamp", -1L);
        if (j > 0) {
            long jLIZ = LIZ();
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("在此dd之前不能显示");
            sb.append(j);
            campaignLogger.d("FissionSPManager", StringBuilderCache.release(sb));
            if (jLIZ >= j) {
                LJIILIIL(actId).storeLong("not_show_before_stamp", -1L);
                return true;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("仍然处在不能显示的时期 ");
            sb2.append(j);
            campaignLogger.d("FissionSPManager", StringBuilderCache.release(sb2));
            String str = C2310571FPo.LIZ;
            UniversalPendantManager universalPendantManagerLJIILJJIL = LJIILJJIL();
            FragmentActivity fragmentActivity = null;
            if (universalPendantManagerLJIILJJIL != null) {
                ugAwemeActivitySetting = universalPendantManagerLJIILJJIL.c;
            } else {
                ugAwemeActivitySetting = null;
            }
            UniversalPendantManager universalPendantManagerLJIILJJIL2 = LJIILJJIL();
            if (universalPendantManagerLJIILJJIL2 != null) {
                fragmentActivity = universalPendantManagerLJIILJJIL2.a;
            }
            UniversalPendantManager universalPendantManagerLJIILJJIL3 = LJIILJJIL();
            if (universalPendantManagerLJIILJJIL3 != null) {
                strLJJIJ = universalPendantManagerLJIILJJIL3.LJJIJ();
            } else {
                strLJJIJ = "";
            }
            C2310571FPo.LIZLLL(actId, ugAwemeActivitySetting, fragmentActivity, strLJJIJ, LJIILL(actId), cycleId, 1, i, i3, i2);
            return false;
        }
        return true;
    }
}
