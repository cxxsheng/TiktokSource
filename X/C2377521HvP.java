package X;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1HvP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2377521HvP {
    public static final C1095770eVo LIZ(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        C1095770eVo c1095770eVo = new C1095770eVo();
        JSONObject jSONObjectLJI = C1F6D.LJI("data", jsonObject, C1F6D.LIZLLL());
        long j = 0;
        C1F6D.LJIIIZ(0L, "update_time", jSONObjectLJI);
        C1F6D.LJFF(jSONObjectLJI, "duration", 0);
        c1095770eVo.LIZIZ = C1F6D.LJIIIZ(0L, "setting_id", jSONObjectLJI);
        long jLJIIIZ = C1F6D.LJIIIZ(0L, "enable_switch", jSONObjectLJI);
        C2377441HvH.LJIIJJI.getClass();
        int i = 0;
        while (true) {
            boolean z = true;
            if (i > C2377441HvH.LJIIJ) {
                break;
            }
            if (i != 0) {
                jLJIIIZ >>= 1;
            }
            C0UOA c0uoa = (C0UOA) ((LinkedHashMap) C2377441HvH.LJIIIZ).get(Integer.valueOf(i));
            if (c0uoa != null) {
                if (jLJIIIZ % 2 == 0) {
                    z = false;
                }
                c0uoa.LIZ = z;
            }
            i++;
        }
        Map<String, Integer> mapLIZ = C471600IUp.LIZ(C1F6D.LJI("all_event_sample", jSONObjectLJI, C1F6D.LIZLLL()));
        Intrinsics.checkNotNullParameter(mapLIZ, "<set-?>");
        c1095770eVo.LIZJ = mapLIZ;
        JSONObject bidObject = C1F6D.LJI("bid_info", jSONObjectLJI, C1F6D.LIZLLL());
        long j2 = c1095770eVo.LIZIZ;
        Intrinsics.checkNotNullParameter(bidObject, "bidObject");
        C1095750eVm c1095750eVm = new C1095750eVm();
        JSONObject jSONObjectLIZLLL = C1F6D.LIZLLL();
        Intrinsics.checkNotNull(jSONObjectLIZLLL, "null cannot be cast to non-null type org.json.JSONObject{ com.bytedance.salamander.bdfoundation.InterfaceBasicTypeKt.SLJSONObject }");
        Iterator it = C1F6D.LJIIIIZZ(bidObject).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.Any");
            JSONObject jSONObjectLJI2 = C1F6D.LJI(str, bidObject, jSONObjectLIZLLL);
            long jLJIIIZ2 = C1F6D.LJIIIZ(j, "hit_sample", jSONObjectLJI2);
            C2377531HvQ c2377531HvQ = new C2377531HvQ(str);
            c2377531HvQ.LIZIZ = jLJIIIZ2;
            c2377531HvQ.LIZJ = j2;
            Map<String, Integer> mapLIZ2 = C471600IUp.LIZ(C1F6D.LJI("event_name_sample", jSONObjectLJI2, jSONObjectLIZLLL));
            Intrinsics.checkNotNullParameter(mapLIZ2, "<set-?>");
            c2377531HvQ.LIZLLL = mapLIZ2;
            Map<String, C2377531HvQ> map = c1095750eVm.LIZ;
            int i2 = 0;
            do {
                if (i2 != 0) {
                    jLJIIIZ2 >>= 1;
                }
                if (jLJIIIZ2 % 2 == C1701250uGO.LIZIZ(IntCompanionObject.INSTANCE, 1)) {
                    switch (i2) {
                        case 9:
                            c2377531HvQ.LJ = true;
                            break;
                        case 10:
                            c2377531HvQ.LJFF = true;
                            break;
                        case 11:
                            c2377531HvQ.LJI = true;
                            break;
                        case 12:
                            c2377531HvQ.LJII = true;
                            break;
                        case 13:
                            c2377531HvQ.LJIIIIZZ = true;
                            break;
                        case 14:
                            c2377531HvQ.LJIIIZ = true;
                            break;
                        case 15:
                            c2377531HvQ.LJIIJ = true;
                            break;
                        case 16:
                            c2377531HvQ.LJIIJJI = true;
                            break;
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                            c2377531HvQ.LJIIL = true;
                            break;
                        case 19:
                            c2377531HvQ.LJIILIIL = true;
                            break;
                        case 20:
                            c2377531HvQ.LJIILJJIL = true;
                            break;
                        case 21:
                            c2377531HvQ.LJIILL = true;
                            break;
                        case MotionEventCompat.AXIS_GAS /* 22 */:
                            c2377531HvQ.LJIILLIIL = true;
                            break;
                        case MotionEventCompat.AXIS_BRAKE /* 23 */:
                            c2377531HvQ.LJIIZILJ = true;
                            break;
                        case 24:
                            c2377531HvQ.LJIJ = true;
                            break;
                        case MotionEventCompat.AXIS_TILT /* 25 */:
                            c2377531HvQ.LJIJI = true;
                            break;
                        case 26:
                            c2377531HvQ.LJIJJ = true;
                            break;
                        case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                            c2377531HvQ.LJIJJLI = true;
                            break;
                        case 28:
                            c2377531HvQ.LJIL = true;
                            break;
                        case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                            c2377531HvQ.LJJ = true;
                            break;
                        case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                            c2377531HvQ.LJJI = true;
                            break;
                        case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                            c2377531HvQ.LJJIFFI = true;
                            break;
                        case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                            c2377531HvQ.LJJII = true;
                            break;
                        case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                            c2377531HvQ.LJJIIJ = true;
                            break;
                        case 40:
                            c2377531HvQ.LJJIII = true;
                            break;
                        case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                            c2377531HvQ.LJJIIJZLJL = true;
                            break;
                        case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                            c2377531HvQ.LJJIIZ = true;
                            break;
                        case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                            c2377531HvQ.LJJIJ = true;
                            break;
                        case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                            c2377531HvQ.LJJIIZI = true;
                            break;
                        case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                            c2377531HvQ.LJJIJIIJI = true;
                            break;
                        case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                            c2377531HvQ.LJJIJIIJIL = true;
                            break;
                    }
                }
                i2++;
            } while (i2 < 47);
            C950360ajH.LJ(map, str, c2377531HvQ);
            j = 0;
        }
        c1095770eVo.LIZ = c1095750eVm;
        return c1095770eVo;
    }
}
