package com.bytedance.android.livesdk.interactivity.api.publicscreen.utils;

import X.C1480730oWi;
import X.C1480740oWj;
import X.C1587250rIW;
import X.C1593530rSe;
import X.C1621630sBy;
import X.C289910BHu;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PublicScreenStyleHelper {
    public static final int LIZ = UtilityKotlinExtentionsKt.LJIIJ(60);
    public static final int LIZIZ = UtilityKotlinExtentionsKt.LJIIJ(3);
    public static final int LIZJ = UtilityKotlinExtentionsKt.LJIIJ(3);
    public static final int LIZLLL = UtilityKotlinExtentionsKt.LJIIJ(4);
    public static final int LJ = UtilityKotlinExtentionsKt.LJIIJ(5);
    public static final float LJFF = UtilityKotlinExtentionsKt.LJIIIZ(3);
    public static final float LJI = UtilityKotlinExtentionsKt.LJIIIZ(4);
    public static final PluginProperty<Boolean> LJII;
    public static final PluginProperty<Boolean> LJIIIIZZ;
    public static final Lazy LJIIIZ;
    public static long LJIIJ;
    public static int LJIIJJI;
    public static boolean LJIIL;
    public static boolean LJIILIIL;
    public static boolean LJIILJJIL;
    public static final PluginProperty<Integer> LJIILL;
    public static final PluginProperty<Integer> LJIILLIIL;
    public static int LJIIZILJ;
    public static int LJIJ;
    public static final int LJIJI;
    public static final int LJIJJ;

    public static boolean LJI(int i) {
        return i >= 0 && i < 3;
    }

    @JvmStatic
    public static final int LIZJ() {
        if (LJIILJJIL) {
            int i = LJIIZILJ;
            if (LJI(i)) {
                return i;
            }
        }
        return 0;
    }

    public static final C1480740oWj LIZLLL() {
        Object value = LJIIIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (C1480740oWj) value;
    }

    @JvmStatic
    public static final int LJ() {
        if (LJIILJJIL) {
            int i = LJIJ;
            if (LJI(i)) {
                return i;
            }
            return 0;
        }
        return 0;
    }

    static {
        int iLIZ;
        int iLIZIZ;
        int iLIZ2;
        int iLJIIJ;
        Boolean bool = Boolean.TRUE;
        LJII = new PluginProperty<>("live_public_screen_config_start_live_red_dot", bool);
        LJIIIIZZ = new PluginProperty<>("live_public_scree_config_toolbar_red_dot", bool);
        LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(393));
        Class cls = Integer.TYPE;
        PluginProperty<Integer> pluginProperty = new PluginProperty<>("public_screen_font_size_level", (Class<Integer>) cls);
        LJIILL = pluginProperty;
        PluginProperty<Integer> pluginProperty2 = new PluginProperty<>("public_screen_height_level", (Class<Integer>) cls);
        LJIILLIIL = pluginProperty2;
        Integer numLIZ = pluginProperty.LIZ();
        if (numLIZ != null) {
            iLIZ = numLIZ.intValue();
        } else {
            iLIZ = LIZLLL().LIZ();
        }
        int i = 0;
        if (!LJI(iLIZ)) {
            iLIZ = 0;
        }
        LJIIZILJ = iLIZ;
        Integer numLIZ2 = pluginProperty2.LIZ();
        if (numLIZ2 != null) {
            iLIZIZ = numLIZ2.intValue();
        } else {
            iLIZIZ = LIZLLL().LIZIZ();
        }
        if (LJI(iLIZIZ)) {
            i = iLIZIZ;
        }
        LJIJ = i;
        if (PadConfigUtils.LIZJ()) {
            iLIZ2 = (int) (C1621630sBy.LJIL() * 0.28f);
        } else {
            iLIZ2 = C1480730oWi.LIZ();
        }
        LJIJI = iLIZ2;
        if (PadConfigUtils.LIZJ()) {
            iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(64);
        } else {
            iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(60);
        }
        LJIJJ = iLJIIJ;
    }

    @JvmStatic
    public static final void LJIIIIZZ(int i) {
        if (LJI(i)) {
            PluginProperty<Integer> pluginProperty = LJIILLIIL;
            Integer numValueOf = Integer.valueOf(i);
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, numValueOf);
            LJIJ = i;
        }
    }

    @JvmStatic
    public static final void LJII(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request adjust height. source: ");
        sb.append(source);
        ALogger.i("PublicScreenOptHelper", StringBuilderCache.release(sb));
        LJIIJJI++;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = LJIIJ;
        if (j <= 0) {
            LJIIJ = jCurrentTimeMillis;
        } else if (jCurrentTimeMillis - j >= 1000) {
            LJIIJ = jCurrentTimeMillis;
            if (LJIIJJI > 20 && !LJIIL) {
                LJIIL = true;
                SafetyGuard.ensureNotReachHere("request adjust public screen height exception");
            }
            LJIIJJI = 0;
        }
        RxBus.LIZJ().LIZ(new C1587250rIW(false, true, source));
    }

    @JvmStatic
    public static final boolean LIZ(boolean z, LiveMode liveMode) {
        if (!LJIILIIL && z && liveMode == LiveMode.VIDEO && LIZLLL().LIZJ()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LJFF(boolean z, LiveMode liveMode) {
        boolean z2;
        if (!LJIILIIL && z && liveMode == LiveMode.VIDEO && LIZLLL().LIZJ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        LJIILJJIL = z2;
    }

    @JvmStatic
    public static final int LIZIZ(boolean z, Integer num) {
        if (z) {
            if (num != null) {
                int iLJIL = (C1621630sBy.LJIL() - C1621630sBy.LJJII()) - num.intValue();
                C1593530rSe.A.getClass();
                int i = ((iLJIL - C1593530rSe.C) - LJIJI) - LJIJJ;
                if (i <= 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("landscape video bottom too low, bottom pos: ");
                    sb.append(num);
                    sb.append(", height: ");
                    sb.append(i);
                    ALogger.e("helper", StringBuilderCache.release(sb));
                    return 0;
                }
                return i;
            }
            ALogger.e("helper", "null landscape video bottom");
            return 0;
        }
        return (((C1621630sBy.LJIL() - C1621630sBy.LJJII()) - UtilityKotlinExtentionsKt.LJIIJ(322)) - LJIJI) - LJIJJ;
    }
}
