package X;

import com.bytedance.ies.ugc.nunki.pythia.DegradePythiaOptAB;
import com.bytedance.ies.ugc.nunki.pythia.JudgeType;
import com.bytedance.ies.ugc.nunki.pythia.MainPerfLevelExp;
import com.bytedance.keva.Keva;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jE8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1277010jE8 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZJ() {
        InterfaceC1013140cMX interfaceC1013140cMXLIZIZ;
        InterfaceC1279060jHR interfaceC1279060jHRLIZ = AnonymousClass1373.LIZ();
        if (interfaceC1279060jHRLIZ != null) {
            interfaceC1013140cMXLIZIZ = interfaceC1279060jHRLIZ.LIZIZ();
        } else {
            interfaceC1013140cMXLIZIZ = null;
        }
        if (interfaceC1013140cMXLIZIZ == null) {
            return false;
        }
        Keva keva = MainPerfLevelExp.LIZ;
        int iIntValue = ((Number) MainPerfLevelExp.LIZJ.getValue()).intValue();
        if (iIntValue == JudgeType.INSTANT.getValue()) {
            interfaceC1013140cMXLIZIZ.LIZJ();
            if (interfaceC1013140cMXLIZIZ.LIZJ() >= ((Number) MainPerfLevelExp.LIZLLL.getValue()).floatValue()) {
                return false;
            }
        } else if (iIntValue == JudgeType.RECENT.getValue()) {
            interfaceC1013140cMXLIZIZ.LIZIZ();
            if (interfaceC1013140cMXLIZIZ.LIZIZ() >= ((Number) MainPerfLevelExp.LJFF.getValue()).floatValue()) {
                return false;
            }
        } else {
            if (iIntValue != JudgeType.STABLE.getValue()) {
                return false;
            }
            interfaceC1013140cMXLIZIZ.LIZ();
            if (interfaceC1013140cMXLIZIZ.LIZ() >= ((Number) MainPerfLevelExp.LJ.getValue()).floatValue()) {
                return false;
            }
        }
        return true;
    }

    @JvmStatic
    public static final <T> T LIZ(T t2, T t3) {
        if (DegradePythiaOptAB.LIZ() && !LIZJ()) {
            return t3;
        }
        return t2;
    }

    @JvmStatic
    public static final <T> T LIZIZ(T t2, Function0<? extends T> nunkiBlock) {
        Intrinsics.checkNotNullParameter(nunkiBlock, "nunkiBlock");
        if (DegradePythiaOptAB.LIZ() && !LIZJ()) {
            return nunkiBlock.invoke();
        }
        return t2;
    }

    @JvmStatic
    public static final <R> void LIZLLL(Function0<? extends R> normalBlock, Function0<? extends R> degradeBlock) {
        Intrinsics.checkNotNullParameter(normalBlock, "normalBlock");
        Intrinsics.checkNotNullParameter(degradeBlock, "degradeBlock");
        if (!DegradePythiaOptAB.LIZ()) {
            degradeBlock.invoke();
        } else if (LIZJ()) {
            degradeBlock.invoke();
        } else {
            normalBlock.invoke();
        }
    }
}
