package X;

import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.ml.feature.portrait.nearline.DailyInfo;
import com.ss.android.ugc.aweme.ml.feature.portrait.nearline.NearLineInfo;
import com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SessionInfo;
import com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineClientInfo;
import com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineConfig;
import com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineRequestBody;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0IRf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470720IRf {
    public static final C470720IRf LIZ = new C470720IRf();
    public static final SolariaNearLineConfig LIZIZ;
    public static final boolean LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static final ConcurrentLinkedQueue<C409260FuT> LJFF;
    public static final RunnableC470790IRm LJI;
    public static volatile boolean LJII;
    public static final ConcurrentLinkedQueue<C470740IRh> LJIIIIZZ;
    public static final RunnableC470780IRl LJIIIZ;

    static {
        SolariaNearLineConfig solariaNearLineConfig = C470700IRd.LIZ;
        LIZIZ = solariaNearLineConfig;
        LIZJ = solariaNearLineConfig.getEnable();
        LJ = true;
        LJFF = new ConcurrentLinkedQueue<>();
        LJI = RunnableC470790IRm.a;
        LJIIIIZZ = new ConcurrentLinkedQueue<>();
        LJIIIZ = RunnableC470780IRl.a;
    }

    public final void onEventReal(C19948512ue c19948512ue) {
        C19948512ue c19948512ue2;
        String strLJIIIZ = c19948512ue.LJIIIZ("event");
        if (strLJIIIZ == null) {
            return;
        }
        long jLJII = c19948512ue.LJII("now");
        Object objLIZIZ = c19948512ue.LIZIZ("eventParams");
        if (objLIZIZ instanceof C19948512ue) {
            c19948512ue2 = (C19948512ue) objLIZIZ;
        } else {
            c19948512ue2 = null;
        }
        C0IRZ.LIZ.onEvent(jLJII, strLJIIIZ, c19948512ue2);
    }

    public final void onEvent(String event, C19948512ue c19948512ue) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!LIZJ) {
            return;
        }
        C19948512ue c19948512ue2 = new C19948512ue();
        c19948512ue2.LJIIJJI(Long.valueOf(System.currentTimeMillis()), "now");
        c19948512ue2.LJIIJJI(event, "event");
        c19948512ue2.LJIIJJI(c19948512ue, "eventParams");
        LIZIZ(4, c19948512ue2);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001d A[PHI: r1 r4
      0x001d: PHI (r1v5 long) = (r1v2 long), (r1v8 long) binds: [B:22:0x004f, B:10:0x001b] A[DONT_GENERATE, DONT_INLINE]
      0x001d: PHI (r4v1 long) = (r4v0 long), (r4v2 long) binds: [B:22:0x004f, B:10:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(int r9, X.C19948512ue r10) {
        /*
            r6 = 1
            r7 = 0
            if (r9 == r6) goto L38
            r0 = 4
            if (r9 != r0) goto L56
            long r4 = com.ss.android.ugc.aweme.ml.common.MLConstants.LIZ()
            com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineConfig r0 = X.C470720IRf.LIZIZ
            int r1 = r0.getColdDelay()
            int r0 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r0 <= 0) goto L56
            if (r1 <= 0) goto L56
            long r1 = (long) r1
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 >= 0) goto L56
        L1d:
            long r1 = r1 - r4
        L1e:
            java.util.concurrent.ConcurrentLinkedQueue<X.0IRh> r3 = X.C470720IRf.LJIIIIZZ
            X.0IRh r0 = new X.0IRh
            r0.<init>(r9, r10)
            r3.add(r0)
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 <= 0) goto L59
            boolean r0 = X.C470720IRf.LJII
            if (r0 != 0) goto L37
            X.C470720IRf.LJII = r6
            X.0IRl r0 = X.C470720IRf.LJIIIZ
            X.C20011913Bq.LIZIZ(r1, r0)
        L37:
            return
        L38:
            long r4 = com.ss.android.ugc.aweme.ml.common.MLConstants.LIZ()
            com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineConfig r0 = X.C470720IRf.LIZIZ
            int r1 = r0.getColdDelay()
            int r3 = r0.getWormDelay()
            int r0 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r0 <= 0) goto L52
            if (r1 <= 0) goto L52
            long r1 = (long) r1
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 >= 0) goto L52
            goto L1d
        L52:
            if (r3 <= 0) goto L56
            long r1 = (long) r3
            goto L1e
        L56:
            r1 = 0
            goto L1e
        L59:
            X.0IRl r0 = X.C470720IRf.LJIIIZ
            X.C20011913Bq.LIZIZ(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C470720IRf.LIZIZ(int, X.12ue):void");
    }

    public static void LIZ(long j, String type) {
        long jNextInt;
        Map<String, Integer> extraFeatureList;
        String strCurrentShowTab;
        String strCurrentShowTab2;
        boolean z;
        boolean z2;
        boolean z3 = LJ;
        LJ = false;
        SolariaNearLineConfig solariaNearLineConfig = LIZIZ;
        int offPeak = solariaNearLineConfig.getOffPeak();
        List<String> offPeakSupport = solariaNearLineConfig.getOffPeakSupport();
        if (offPeakSupport != null && offPeakSupport.contains(type) && offPeak > 0) {
            jNextInt = Random.Default.nextInt(offPeak);
        } else {
            jNextInt = 0;
        }
        if (z3) {
            String strLJIIZILJ = RouteMonitor.LJJJJLL().LJIIZILJ();
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility == null || (strCurrentShowTab = topTabAbility.currentShowTab()) == null) {
                strCurrentShowTab = "";
            }
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility == null || (strCurrentShowTab2 = bottomTabAbility.currentShowTab()) == null) {
                strCurrentShowTab2 = "";
            }
            boolean zIsHomeActivityTop = AppMonitor.INSTANCE.isHomeActivityTop();
            if (strLJIIZILJ.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z || !(!StringsKt__StringsKt.isBlank(strLJIIZILJ)) || (StringsKt__StringsKt.contains$default((CharSequence) strLJIIZILJ, (CharSequence) "aweme.splash.SplashActivity", false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) strCurrentShowTab, (CharSequence) "homepage_hot", false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) strCurrentShowTab2, (CharSequence) "homepage_home", false, 2, (Object) null))) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (zIsHomeActivityTop && strCurrentShowTab.length() > 0 && strCurrentShowTab2.length() > 0 && (!StringsKt__StringsKt.contains$default((CharSequence) strCurrentShowTab, (CharSequence) "homepage_hot", false, 2, (Object) null) || !StringsKt__StringsKt.contains$default((CharSequence) strCurrentShowTab2, (CharSequence) "homepage_home", false, 2, (Object) null))) {
                z2 = true;
            }
            C0IRZ c0irz = C0IRZ.LIZ;
            if (z2) {
                C0IRY c0iry = C0IRZ.LJII;
                C470670IRa c470670IRa = c0iry.LIZ.LIZJ;
                c470670IRa.LIZJ("launch_landing_page", Long.valueOf(c470670IRa.LIZ));
                C0IRT c0irt = c0iry.LIZIZ.LIZJ;
                c0irt.LIZJ("launch_landing_page", Long.valueOf(c0irt.LIZ));
            } else {
                C0IRY c0iry2 = C0IRZ.LJII;
                C470670IRa c470670IRa2 = c0iry2.LIZ.LIZJ;
                c470670IRa2.getClass();
                c470670IRa2.LIZLLL.remove("launch_landing_page");
                C0IRT c0irt2 = c0iry2.LIZIZ.LIZJ;
                c0irt2.getClass();
                c0irt2.LIZLLL.remove("launch_landing_page");
            }
        }
        C0IRZ c0irz2 = C0IRZ.LIZ;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "init")) {
            C0IRZ.LIZLLL = 0;
        }
        C0IRZ.LIZJ++;
        C0IRZ.LIZLLL++;
        C0IRZ.LJ++;
        C0IRX c0irx = C0IRZ.LJII.LIZ;
        c0irx.getClass();
        int iHashCode = type.hashCode();
        if (iHashCode != -1039745817) {
            if (iHashCode != 3237136) {
                if (iHashCode == 2035990113 && type.equals("terminate")) {
                    C470670IRa c470670IRa3 = c0irx.LIZJ;
                    if (c470670IRa3.LIZJ == 1) {
                        c470670IRa3.LIZIZ = j;
                        String currentSessionId = AppLog.getCurrentSessionId();
                        if (currentSessionId == null) {
                            currentSessionId = "unknown";
                        }
                        c470670IRa3.LIZJ("session_id", currentSessionId);
                        synchronized (c0irx.LIZIZ) {
                            c0irx.LIZIZ.add(c0irx.LIZJ);
                        }
                        c0irx.LIZ();
                        c0irx.LIZJ = new C470670IRa();
                        C19946012uF.LIZ(new C0IRV(c0irx));
                    }
                }
            } else if (type.equals("init")) {
                C470670IRa c470670IRa4 = c0irx.LIZJ;
                if (c470670IRa4.LIZJ == 0) {
                    c470670IRa4.LIZ = j;
                    c470670IRa4.LIZJ = 1;
                }
            }
        } else if (type.equals(LiveAudienceAvatarConfig.DEFAULT)) {
            C470670IRa c470670IRa5 = c0irx.LIZJ;
            if (c470670IRa5.LIZJ == 1) {
                c470670IRa5.LIZIZ = j;
                String currentSessionId2 = AppLog.getCurrentSessionId();
                if (currentSessionId2 == null) {
                    currentSessionId2 = "unknown";
                }
                c470670IRa5.LIZJ("session_id", currentSessionId2);
                synchronized (c0irx.LIZIZ) {
                    c0irx.LIZIZ.add(c0irx.LIZJ);
                }
                c0irx.LIZ();
                C470670IRa c470670IRa6 = new C470670IRa();
                c0irx.LIZJ = c470670IRa6;
                c470670IRa6.LIZ = j;
                c470670IRa6.LIZJ = 1;
            }
        }
        ArrayList arrayList = new ArrayList();
        synchronized (c0irx.LIZIZ) {
            Iterator<C470670IRa> it = c0irx.LIZIZ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C470670IRa next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                C470670IRa c470670IRa7 = next;
                int i = c470670IRa7.LIZJ;
                if (i == 1 || i == 4) {
                    long j2 = c470670IRa7.LIZIZ;
                    arrayList.add(new NearLineInfo(j2, j2 - c470670IRa7.LIZ, c470670IRa7.LJ()));
                    c470670IRa7.LIZJ = 2;
                }
            }
        }
        if (z3) {
            C470670IRa c470670IRa8 = c0irx.LIZJ;
            long j3 = c470670IRa8.LIZ;
            c470670IRa8.LIZIZ = j3;
            arrayList.add(new NearLineInfo(j3, j3 - j3, c470670IRa8.LJ()));
        }
        C0IRY c0iry3 = C0IRZ.LJII;
        ArrayList<SessionInfo> arrayListLIZ = c0iry3.LIZIZ.LIZ(j, type);
        ArrayList<DailyInfo> arrayListLIZ2 = c0iry3.LIZJ.LIZ(j, type);
        HashMap map = new HashMap();
        map.put("cold_launch_rpt_cnt", String.valueOf(C0IRZ.LIZJ));
        map.put("launch_rpt_cnt", String.valueOf(C0IRZ.LIZLLL));
        map.put("daily_launch_rpt_cnt", String.valueOf(C0IRZ.LJ));
        map.put("timestamp", String.valueOf(j));
        SolariaNearLineConfig solariaNearLineConfig2 = C0IRZ.LIZIZ;
        List<String> extraSupport = solariaNearLineConfig2.getExtraSupport();
        if (extraSupport != null && extraSupport.contains(type) && (extraFeatureList = solariaNearLineConfig2.getExtraFeatureList()) != null) {
            for (Map.Entry<String, Integer> entry : extraFeatureList.entrySet()) {
                String key = entry.getKey();
                if (entry.getValue().intValue() > 0) {
                    Object objLJFF = C595102Dq.LIZ().LJFF(key, null);
                    if (objLJFF != null) {
                        map.put(key, objLJFF.toString());
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("buildExtraInfo reBuild:");
                    sb.append(false);
                    sb.append(", ");
                    sb.append(key);
                    sb.append(": ");
                    sb.append(objLJFF);
                    StringBuilderCache.release(sb);
                }
            }
        }
        LJFF.add(new C409260FuT(j, type, new SolariaNearLineRequestBody(new SolariaNearLineClientInfo(type, arrayList, arrayListLIZ, arrayListLIZ2, map)), jNextInt));
        C20011913Bq.LIZIZ(jNextInt, LJI);
    }
}
