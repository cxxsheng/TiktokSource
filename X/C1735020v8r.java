package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.ImSceneHelloSaveUserExperiment;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.ImSceneHelloUserHandleExperiment;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.List;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0v8r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1735020v8r {
    public static C1735030v8s LIZIZ;
    public static long LIZLLL;
    public static boolean LJ;
    public static final float LIZ = ((Number) ImSceneHelloUserHandleExperiment.LIZ.getValue()).floatValue() * 3600000;
    public static final int LIZJ = ((Number) ImSceneHelloSaveUserExperiment.LIZ.getValue()).intValue();

    public static void LIZ() {
        int size;
        C1735030v8s c1735030v8s;
        List<C1735010v8q> listLIZ;
        List<C1735010v8q> listLIZ2;
        List<C1735010v8q> listLIZ3;
        Integer numValueOf;
        List<C1735010v8q> listLIZ4;
        List<C1735010v8q> listLIZ5;
        List<C1735010v8q> listLIZ6;
        long jLongValue;
        Long longOrNull;
        try {
            if (System.currentTimeMillis() - LIZLLL < 120000) {
                IMLog.i(" no need to clearOverTimeData");
                return;
            }
            C1735030v8s c1735030v8s2 = LIZIZ;
            if (c1735030v8s2 != null && (listLIZ3 = c1735030v8s2.LIZ()) != null && listLIZ3.size() > 15) {
                ArrayList arrayList = new ArrayList();
                C1735030v8s c1735030v8s3 = LIZIZ;
                if (c1735030v8s3 != null && (listLIZ6 = c1735030v8s3.LIZ()) != null) {
                    for (C1735010v8q c1735010v8q : listLIZ6) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        String strLIZ = c1735010v8q.LIZ();
                        if (strLIZ != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZ)) != null) {
                            jLongValue = longOrNull.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        if (jCurrentTimeMillis - jLongValue > LIZ) {
                            arrayList.add(c1735010v8q);
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" clearOverTimeData origin  data ");
                    C1735030v8s c1735030v8s4 = LIZIZ;
                    if (c1735030v8s4 != null && (listLIZ5 = c1735030v8s4.LIZ()) != null) {
                        numValueOf = Integer.valueOf(listLIZ5.size());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(",remove size ");
                    sb.append(arrayList.size());
                    StringBuilderCache.release(sb);
                    C1735030v8s c1735030v8s5 = LIZIZ;
                    if (c1735030v8s5 != null && (listLIZ4 = c1735030v8s5.LIZ()) != null) {
                        listLIZ4.removeAll(arrayList);
                    }
                }
            }
            C1735030v8s c1735030v8s6 = LIZIZ;
            if (c1735030v8s6 != null && (listLIZ2 = c1735030v8s6.LIZ()) != null) {
                size = listLIZ2.size();
            } else {
                size = 0;
            }
            int i = LIZJ;
            if (size > i && (c1735030v8s = LIZIZ) != null && (listLIZ = c1735030v8s.LIZ()) != null) {
                listLIZ.subList(0, i);
            }
            LIZLLL = System.currentTimeMillis();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.lig2.sce7", "cleovetid", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("clearOverTimeData ");
            sb2.append(e);
            C559630LqQ.LJFF(StringBuilderCache.release(sb2), false, false, false, 14);
        }
    }

    public static void LIZIZ() {
        C1735030v8s c1735030v8s;
        Integer numValueOf;
        List<C1735010v8q> listLIZ;
        if (((Number) ImSceneHelloUserHandleExperiment.LIZ.getValue()).floatValue() == 0.0f) {
            IMLog.i(" !isHitExp,no need to initData");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            LIZIZ = (C1735030v8s) GsonUtil.LJ(C1735030v8s.class, C1754050vdY.LJ().LIZ.getString("key_scene_user_info", ""));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initData suc,size ");
            C1735030v8s c1735030v8s2 = LIZIZ;
            if (c1735030v8s2 != null && (listLIZ = c1735030v8s2.LIZ()) != null) {
                numValueOf = Integer.valueOf(listLIZ.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            IMLog.i(StringBuilderCache.release(sb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.lig2.sce7", "ind", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initData error ");
            sb2.append(e);
            C559630LqQ.LJFF(StringBuilderCache.release(sb2), false, false, false, 14);
        }
        if (LIZIZ == null) {
            IMLog.i("default initData");
            LIZIZ = new C1735030v8s();
        }
        C1735030v8s c1735030v8s3 = LIZIZ;
        if ((c1735030v8s3 == null || c1735030v8s3.LIZ() == null) && (c1735030v8s = LIZIZ) != null) {
            c1735030v8s.LIZIZ(new ArrayList());
        }
        LIZ();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        IMModuleTag iMModuleTag = IMModuleTag.INIT;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("start SceneLight initData coast ");
        sb3.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
        LJ = true;
    }

    public static void LIZJ(C1735010v8q c1735010v8q) {
        Integer numValueOf;
        if (LIZIZ == null) {
            LIZIZ = new C1735030v8s();
        }
        C1735030v8s c1735030v8s = LIZIZ;
        if (c1735030v8s != null) {
            if (c1735030v8s.LIZ() == null) {
                c1735030v8s.LIZIZ(new ArrayList());
            }
            List<C1735010v8q> listLIZ = c1735030v8s.LIZ();
            if (listLIZ != null) {
                listLIZ.add(c1735010v8q);
            }
            LIZ();
            try {
                C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                c1754050vdYLJ.LIZ.storeString("key_scene_user_info", GsonUtil.LJIIJJI(LIZIZ));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("add ");
                sb.append(c1735010v8q);
                sb.append(", size ");
                List<C1735010v8q> listLIZ2 = c1735030v8s.LIZ();
                if (listLIZ2 != null) {
                    numValueOf = Integer.valueOf(listLIZ2.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                StringBuilderCache.release(sb);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.lig2.sce7", "recus", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJFF(e.toString(), false, false, false, 14);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("add error ");
                sb2.append(e);
                IMLog.i(StringBuilderCache.release(sb2));
            }
        }
    }
}
