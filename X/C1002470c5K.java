package X;

import com.bytedance.locallife.aweme.groupon.basic.utils.ApplicationUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.GrouponDevicePerfLevel;
import com.ss.android.ugc.aweme.pythia.PythiaPerfLevel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c5K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1002470c5K {
    public static C995630buI LIZ(C1002460c5J config) {
        GrouponDevicePerfLevel grouponDevicePerfLevel;
        C995630buI c995630buILIZJ;
        Integer numLJFF;
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.LJIIIIZZ == null) {
            C1002550c5S c1002550c5S = GrouponDevicePerfLevel.Companion;
            int iLJ = config.LJ();
            float fLJI = config.LJI();
            float fLJFF = config.LJFF();
            c1002550c5S.getClass();
            PythiaPerfLevel.Companion.getClass();
            PythiaPerfLevel level = C1017460cTV.LIZ(iLJ);
            Intrinsics.checkNotNullParameter(level, "level");
            if (!C987630bhO.LIZ) {
                C987630bhO.LIZ = true;
                C199997136y.LIZJ(ApplicationUtil.LIZ());
            }
            float fLIZ = C1017470cTW.LIZ(level);
            if (fLIZ <= 0.0f) {
                PythiaPerfLevel level2 = PythiaPerfLevel.INSTANT;
                Intrinsics.checkNotNullParameter(level2, "level");
                if (!C987630bhO.LIZ) {
                    C987630bhO.LIZ = true;
                    C199997136y.LIZJ(ApplicationUtil.LIZ());
                }
                fLIZ = C1017470cTW.LIZ(level2);
            }
            if (fLIZ >= fLJFF) {
                grouponDevicePerfLevel = GrouponDevicePerfLevel.High;
            } else if (fLIZ >= fLJI) {
                grouponDevicePerfLevel = GrouponDevicePerfLevel.Medium;
            } else {
                grouponDevicePerfLevel = GrouponDevicePerfLevel.Low;
            }
            Pair pair = new Pair(grouponDevicePerfLevel, Float.valueOf(fLIZ));
            int i = C1002500c5N.LIZ[((GrouponDevicePerfLevel) pair.getFirst()).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        c995630buILIZJ = config.LIZIZ();
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    c995630buILIZJ = config.LIZLLL();
                }
            } else {
                c995630buILIZJ = config.LIZJ();
            }
            config.LJIIIIZZ = c995630buILIZJ;
            config.LJIIIZ = ((Number) pair.getSecond()).floatValue();
            config.LJIIJ = (GrouponDevicePerfLevel) pair.getFirst();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getCurDeviceConfig: ");
            C995640buJ c995640buJ = C995620buH.LIZ;
            if (c995640buJ != null) {
                numLJFF = c995640buJ.LJFF();
            } else {
                numLJFF = null;
            }
            sb.append(numLJFF);
            sb.append(" config:  ");
            sb.append(config.LJIIIIZZ);
            sb.append(' ');
            StringBuilderCache.release(sb);
        }
        return config.LJIIIIZZ;
    }
}
