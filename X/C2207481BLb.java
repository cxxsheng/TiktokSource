package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EntryReturnStrongExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendEntryWeakAB;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.quick.helper.WeakStatus;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BLb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2207481BLb {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("c2_recommend_entry_weak", 1);
    public static volatile boolean LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;

    public static void LJI() {
        C2207551BLi.LIZ();
        long jCurrentTimeMillis = System.currentTimeMillis();
        LJII(jCurrentTimeMillis);
        LIZ(false);
        C2207471BLa.LIZ.getClass();
        C2207471BLa.LIZ(jCurrentTimeMillis);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.feed.quick.helper.WeakStatus LIZIZ() {
        /*
            com.ss.android.ugc.aweme.feed.quick.helper.WeakStatus r2 = com.ss.android.ugc.aweme.feed.quick.helper.WeakStatus.NORMAL
            boolean r0 = X.C2207481BLb.LIZJ
            r3 = 0
            if (r0 != 0) goto L16
            r0 = 1
            X.C2207481BLb.LIZJ = r0
            com.bytedance.keva.Keva r1 = X.C2207481BLb.LIZ
            if (r1 == 0) goto L69
            java.lang.String r0 = "c2_interactive_entry_force_fold"
            boolean r0 = r1.getBoolean(r0, r3)
        L14:
            X.C2207481BLb.LIZLLL = r0
        L16:
            boolean r0 = X.C2207481BLb.LIZLLL
            if (r0 == 0) goto L1c
            com.ss.android.ugc.aweme.feed.quick.helper.WeakStatus r2 = com.ss.android.ugc.aweme.feed.quick.helper.WeakStatus.FORCE_WEAK
        L1c:
            boolean r0 = com.ss.android.ugc.aweme.c2recommend.experiment.C2EntryEasyQuitExp.LIZ()
            java.lang.String r1 = "c2_entry_is_auto_weak"
            if (r0 == 0) goto L51
            X.1BL6 r0 = X.C1BL6.LIZJ
            X.1BLx r0 = r0.LIZIZ
            com.bytedance.keva.Keva r0 = r0.LIZ
            if (r0 == 0) goto L38
            boolean r0 = r0.getBoolean(r1, r3)
        L30:
            if (r0 == 0) goto L38
            com.ss.android.ugc.aweme.feed.quick.helper.WeakStatus r0 = com.ss.android.ugc.aweme.feed.quick.helper.WeakStatus.FORCE_WEAK
            if (r2 != r0) goto L4e
            com.ss.android.ugc.aweme.feed.quick.helper.WeakStatus r2 = com.ss.android.ugc.aweme.feed.quick.helper.WeakStatus.AUTO_AND_FORCE_WEAK
        L38:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "currentStatus: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "entry_weak"
            com.ss.android.agilelogger.ALog.i(r0, r1)
            return r2
        L4e:
            com.ss.android.ugc.aweme.feed.quick.helper.WeakStatus r2 = com.ss.android.ugc.aweme.feed.quick.helper.WeakStatus.AUTO_WEAK
            goto L38
        L51:
            boolean r0 = com.ss.android.ugc.aweme.c2recommend.experiment.C2EntryRoundQuitExp.LIZ()
            if (r0 == 0) goto L64
            X.1BLe r0 = X.C2207511BLe.LIZJ
            X.1BLx r0 = r0.LIZIZ
            com.bytedance.keva.Keva r0 = r0.LIZ
            if (r0 == 0) goto L38
            boolean r0 = r0.getBoolean(r1, r3)
            goto L30
        L64:
            boolean r0 = LIZLLL()
            goto L30
        L69:
            r0 = 0
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2207481BLb.LIZIZ():com.ss.android.ugc.aweme.feed.quick.helper.WeakStatus");
    }

    public static float LIZJ() {
        List<Integer> listEmptyList;
        int iIntValue;
        if (C2EntryReturnStrongExp.LIZ()) {
            C2207501BLd.LIZ.getClass();
            int iLIZ = C2207501BLd.LIZ();
            if (!C2EntryReturnStrongExp.LIZ() || (listEmptyList = C2EntryReturnStrongExp.LIZIZ().LIZJ()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (!listEmptyList.isEmpty() && iLIZ <= C2EntryReturnStrongExp.LIZJ()) {
                Integer num = (Integer) CollectionsKt___CollectionsKt.getOrNull(listEmptyList, iLIZ);
                int iIntValue2 = 3;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 3;
                }
                if (C2EntryReturnStrongExp.LIZJ() == 0) {
                    Integer num2 = (Integer) CollectionsKt___CollectionsKt.getOrNull(listEmptyList, 0);
                    if (num2 != null) {
                        iIntValue2 = num2.intValue();
                    }
                    iIntValue = iIntValue2;
                }
                return iIntValue;
            }
            return C2RecommendEntryWeakAB.LIZIZ().LIZJ();
        }
        return C2RecommendEntryWeakAB.LIZIZ().LIZJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZLLL() {
        /*
            long r2 = java.lang.System.currentTimeMillis()
            com.bytedance.keva.Keva r1 = X.C2207481BLb.LIZ
            r5 = 0
            if (r1 == 0) goto L14
            java.lang.String r0 = "c2_last_enter_time"
            long r0 = r1.getLong(r0, r5)
            int r4 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r4 != 0) goto L18
        L14:
            LJII(r2)
            r0 = r2
        L18:
            long r2 = r2 - r0
            float r7 = LIZJ()
            boolean r4 = com.ss.android.ugc.aweme.c2recommend.experiment.C2EntryKeepStrongExp.LIZ()
            r5 = 0
            if (r4 == 0) goto L7b
            X.1BLa r4 = X.C2207471BLa.LIZ
            r4.getClass()
            com.bytedance.keva.Keva r6 = X.C2207471BLa.LIZJ
            if (r6 == 0) goto L7b
            java.lang.String r4 = "c2_keep_strong_status"
            boolean r4 = r6.getBoolean(r4, r5)
        L33:
            java.lang.StringBuilder r8 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r6 = "last enter in "
            r8.append(r6)
            r8.append(r0)
            java.lang.String r0 = ", timePast: "
            r8.append(r0)
            r6 = 86400000(0x5265c00, float:7.82218E-36)
            long r0 = (long) r6
            long r0 = r2 / r0
            r8.append(r0)
            java.lang.String r0 = " day(s), strongDay: "
            r8.append(r0)
            r8.append(r7)
            java.lang.String r0 = "，isKeepStrong: "
            r8.append(r0)
            r8.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r8)
            java.lang.String r0 = "entry_weak"
            com.ss.android.agilelogger.ALog.i(r0, r1)
            float r1 = (float) r2
            float r0 = (float) r6
            float r7 = r7 * r0
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 < 0) goto L7a
            boolean r0 = X.C2207481BLb.LIZIZ
            if (r0 != 0) goto L7a
            boolean r0 = com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendEntryWeakAB.LIZ()
            if (r0 == 0) goto L7a
            if (r4 != 0) goto L7a
            r5 = 1
        L7a:
            return r5
        L7b:
            r4 = 0
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2207481BLb.LIZLLL():boolean");
    }

    public static boolean LJIIIIZZ() {
        boolean z;
        if (LIZIZ() != WeakStatus.NORMAL) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C2207501BLd c2207501BLd = C2207501BLd.LIZ;
            if (!C2207501BLd.LIZIZ) {
                c2207501BLd.getClass();
                Keva keva = C2207501BLd.LIZJ;
                if (keva == null || keva.getLong("c2_weak_start_time", 0L) == 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (keva != null) {
                        keva.storeLong("c2_weak_start_time", jCurrentTimeMillis);
                    }
                }
                C2207501BLd.LIZIZ = true;
            } else {
                c2207501BLd.getClass();
            }
        } else {
            C2207471BLa c2207471BLa = C2207471BLa.LIZ;
            if (!C2207471BLa.LIZIZ) {
                c2207471BLa.getClass();
                Keva keva2 = C2207471BLa.LIZJ;
                if (keva2 == null || keva2.getLong("c2_strong_start_time", 0L) == 0) {
                    C2207471BLa.LIZ(System.currentTimeMillis());
                }
                C2207471BLa.LIZIZ = true;
            } else {
                c2207471BLa.getClass();
            }
        }
        Keva keva3 = LIZ;
        if (keva3 != null) {
            keva3.storeBoolean("c2_last_weak_status", z);
        }
        return z;
    }

    public static void LIZ(boolean z) {
        if (LIZLLL != z) {
            LIZLLL = z;
            Keva keva = LIZ;
            if (keva != null) {
                keva.storeBoolean("c2_interactive_entry_force_fold", z);
            }
        }
    }

    public static void LJII(long j) {
        Keva keva = LIZ;
        if (keva != null) {
            keva.storeLong("c2_last_enter_time", j);
        }
    }

    public static void LJ(String reportReason, Map map, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(reportReason, "reportReason");
        if (LJIIIIZZ()) {
            str = "weaken";
        } else {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("entrance_type", "interacted_button");
        eventMapBuilderNewBuilder.appendParam("report_reason", reportReason);
        if (z) {
            str = "hide";
        }
        eventMapBuilderNewBuilder.appendParam("entrance_to_status", str);
        C2207391BKs.LIZ(eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_square_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.helper.C2RecommendEntryWeakHelper", "com.ss.android.ugc.aweme.feed.quick.helper.C2RecommendEntryWeakHelper", "mobEntryShow", "(Ljava/lang/String;Ljava/util/Map;Z)V", "0");
    }
}
