package X;

import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayConditionOpt;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayFirstVideoOpt;
import com.ss.android.ugc.aweme.continueplay.IContinuePlayService;
import com.ss.android.ugc.aweme.continueplay.OptAllSceneStrategy;
import com.ss.android.ugc.aweme.continueplay.RevisitSceneStrategy;
import com.ss.android.ugc.aweme.continueplay.SameSceneStrategy;
import com.ss.android.ugc.aweme.feed.experiment.FollowUpPlaybackSequenceExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u3f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1693360u3f {
    public static String LIZIZ;
    public static String LIZJ;
    public static boolean LIZLLL;
    public static String LJ;
    public static String LIZ = "";
    public static final Map<String, String> LJFF = new LinkedHashMap();
    public static final C1693390u3i LJI = new C1693390u3i();
    public static final LruCache<String, Integer> LJII = new LruCache<>(100);

    public static void LJIIIZ(String str) {
        if (str != null) {
            LJFF.remove(str);
        }
    }

    public static int LIZIZ(String str) {
        Integer num;
        if (str == null || (num = LJII.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    public static String LJI(String str) {
        if (Intrinsics.areEqual(str, "personal_homepage") && !TextUtils.isEmpty(LIZ)) {
            return LIZ;
        }
        return str;
    }

    @JvmStatic
    public static final void LIZ(String str) {
        String strLJI = LJI(str);
        if (ContinuePlayConditionOpt.LIZ()) {
            OptAllSceneStrategy.LIZ.getClass();
            LJIIIZ(strLJI);
            return;
        }
        if (strLJI != null) {
            SameSceneStrategy.LIZ.remove(strLJI);
        }
        RevisitSceneStrategy.LIZ.getClass();
        if (strLJI == null) {
            return;
        }
        Map<String, HashSet<String>> map = RevisitSceneStrategy.LIZIZ;
        HashSet hashSet = (HashSet) ((LinkedHashMap) map).get(strLJI);
        if (hashSet != null) {
            hashSet.clear();
        }
        map.remove(strLJI);
        RevisitSceneStrategy.LIZLLL.clear();
        RevisitSceneStrategy.LIZJ.clear();
    }

    public static boolean LJII(String str, String str2) {
        if (str != null && str2 != null) {
            return Intrinsics.areEqual(((LinkedHashMap) LJFF).get(str), str2);
        }
        return false;
    }

    public static void LJIIIIZZ(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        LJFF.put(str, str2);
        C1693390u3i c1693390u3i = LJI;
        c1693390u3i.LIZIZ = str;
        c1693390u3i.LIZ = str2;
    }

    public static Pair LJ(Aweme aweme, String str) {
        String strLJI = LJI(str);
        long j = 0;
        if (ContinuePlayConditionOpt.LIZ()) {
            OptAllSceneStrategy.LIZ.getClass();
            C960980b0P c960980b0PLIZIZ = OptAllSceneStrategy.LIZIZ(aweme, strLJI, "seek_bar");
            if (c960980b0PLIZIZ != null) {
                j = c960980b0PLIZIZ.LIZ;
            }
            return new Pair(Long.valueOf(j), 2);
        }
        RevisitSceneStrategy.LIZ.getClass();
        long jLIZIZ = RevisitSceneStrategy.LIZIZ(aweme, strLJI);
        if (jLIZIZ == 0) {
            long jLIZ = SameSceneStrategy.LIZ(aweme, strLJI);
            if (jLIZ == 0) {
                return new Pair(0L, 0);
            }
            return new Pair(Long.valueOf(jLIZ), 1);
        }
        return new Pair(Long.valueOf(jLIZIZ), 2);
    }

    @JvmStatic
    public static final void LJIIJJI(Aweme aweme, String str) {
        String aid;
        String aid2;
        String strLJI = LJI(str);
        if (ContinuePlayConditionOpt.LIZ()) {
            OptAllSceneStrategy.LIZ.getClass();
            return;
        }
        if (strLJI != null && aweme != null && (aid2 = aweme.getAid()) != null) {
            HashMap map = (HashMap) ((LinkedHashMap) SameSceneStrategy.LIZ).get(strLJI);
            if (map != null) {
                map.remove(aid2);
            }
            SameSceneStrategy.LIZIZ.remove(aid2);
        }
        RevisitSceneStrategy.LIZ.getClass();
        if (!FollowUpPlaybackSequenceExperiment.LIZIZ() || aweme == null || (aid = aweme.getAid()) == null) {
            return;
        }
        RevisitSceneStrategy.LIZLLL.add(aid);
        RevisitSceneStrategy.LIZLLL(aweme, 0L, strLJI);
    }

    public static long LJFF(Aweme aweme, String str, String str2) {
        String aid;
        ServiceManager.get();
        Set<IContinuePlayService> setCom_ss_android_ugc_aweme_continueplay_IContinuePlayService = MonsterSingleTon.com_ss_android_ugc_aweme_continueplay_IContinuePlayService(false);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_continueplay_IContinuePlayService, "getServices(...)");
        for (IContinuePlayService iContinuePlayService : setCom_ss_android_ugc_aweme_continueplay_IContinuePlayService) {
            long jLIZIZ = iContinuePlayService.LIZIZ(aweme, str, str2);
            if (jLIZIZ != -1) {
                iContinuePlayService.LIZ(aweme, str);
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(iContinuePlayService.getClass().getSimpleName());
                sb.append(" force play position: ");
                sb.append(jLIZIZ);
                String strRelease = StringBuilderCache.release(sb);
                if (aweme == null || (aid = aweme.getAid()) == null) {
                    aid = "";
                }
                DPlayerLogger.LJIIIZ("ContinuePlayHelper", "getContinueTime", strRelease, aid, str, null);
                return jLIZIZ;
            }
        }
        return -1L;
    }

    @JvmStatic
    public static final long LIZLLL(Aweme aweme, String str, String enterMethod) {
        char c;
        String str2;
        long j;
        String aid;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (((Boolean) ContinuePlayFirstVideoOpt.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(str, "homepage_hot") && !Lego.INSTANCE.isBootFinish()) {
            return 0L;
        }
        long jLJFF = LJFF(aweme, str, enterMethod);
        if (jLJFF != -1) {
            return jLJFF;
        }
        String strLJI = LJI(str);
        String str3 = "";
        if (ContinuePlayConditionOpt.LIZ()) {
            OptAllSceneStrategy.LIZ.getClass();
            C960980b0P c960980b0PLIZIZ = OptAllSceneStrategy.LIZIZ(aweme, strLJI, enterMethod);
            if (c960980b0PLIZIZ != null) {
                j = c960980b0PLIZIZ.LIZ;
            } else {
                j = 0;
            }
            Integer numValueOf2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (c960980b0PLIZIZ != null) {
                numValueOf = Integer.valueOf(c960980b0PLIZIZ.LIZIZ);
            } else {
                numValueOf = null;
            }
            C1693400u3j.LIZ(numValueOf, aid);
            if (j != 0) {
                Integer numValueOf3 = Integer.valueOf((int) j);
                if (Intrinsics.areEqual(str, "personal_homepage")) {
                    str3 = LIZ;
                }
                if (c960980b0PLIZIZ != null) {
                    numValueOf2 = Integer.valueOf(c960980b0PLIZIZ.LIZIZ);
                }
                C1693400u3j.LIZIZ(aweme, str, enterMethod, numValueOf3, "", str3, numValueOf2);
            }
            return j;
        }
        RevisitSceneStrategy.LIZ.getClass();
        long jLIZIZ = RevisitSceneStrategy.LIZIZ(aweme, strLJI);
        if (jLIZIZ == -1) {
            jLIZIZ = SameSceneStrategy.LIZ(aweme, strLJI);
            if (jLIZIZ != 0) {
                c = 1;
            }
            return jLIZIZ;
        }
        c = 2;
        Integer numValueOf4 = Integer.valueOf((int) jLIZIZ);
        if (c == 2) {
            str2 = "3";
        } else {
            str2 = ProfileManager.VERSION;
        }
        if (Intrinsics.areEqual(str, "personal_homepage")) {
            str3 = LIZ;
        }
        C1693400u3j.LIZIZ(aweme, str, enterMethod, numValueOf4, str2, str3, null);
        return jLIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d6  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme r18, java.lang.String r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1693360u3f.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, boolean):long");
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0227  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIIJ(java.lang.String r9, com.ss.android.ugc.aweme.feed.model.Aweme r10, java.lang.String r11, long r12) {
        /*
            Method dump skipped, instructions count: 591
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1693360u3f.LJIIJ(java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, long):void");
    }
}
