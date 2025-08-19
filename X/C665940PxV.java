package X;

import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "已废弃，后续请使用LayoutConfigGeckoResManager")
/* renamed from: X.0PxV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C665940PxV {
    public static final List<String> LIZ = (List) C0Q6W.LIZJ.getValue(null, C0Q6W.LIZ[1]);

    public static int LIZ(int i) {
        if (i != 7 && i != 25 && i != 29) {
            C315230CHe c315230CHe = C0C3A.LIZ;
            if (!C0C3A.LJII(0, Integer.valueOf(i)) && !C0C3A.LJFF(0, Integer.valueOf(i)) && i != 4 && !C311630C3i.LJ(i) && i != 21 && i != 22 && i != 27 && i != 26) {
                Float value = new SSettingKey<Float>() { // from class: X.01jd
                    {
                        Float.valueOf(0.5f);
                    }
                }.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                return C1621630sBy.LIZJ(value.floatValue());
            }
        }
        return 0;
    }

    public static C666380PyD LIZIZ(LinkWindowLayoutConfig layoutConfig, int i, int i2) {
        int iLIZJ;
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        if (C0BP5.LIZ(0, Integer.valueOf(layoutConfig.LJIJJ()))) {
            if (layoutConfig.LJI() == 0) {
                int iLIZJ2 = C1621630sBy.LIZJ(95.0f);
                int iLIZJ3 = C1621630sBy.LIZJ(93.0f);
                int iLIZJ4 = (i - iLIZJ2) - C1621630sBy.LIZJ(12.0f);
                int i3 = iLIZJ3 * 2;
                int iLIZJ5 = (i2 - i3) - C1621630sBy.LIZJ(87.0f);
                C666380PyD c666380PyD = new C666380PyD();
                c666380PyD.LIZ = iLIZJ4;
                c666380PyD.LIZIZ = iLIZJ5;
                c666380PyD.LIZJ = iLIZJ2;
                c666380PyD.LIZLLL = i3;
                return c666380PyD;
            }
            int iLIZJ6 = C1621630sBy.LIZJ(90.0f);
            int iLIZJ7 = C1621630sBy.LIZJ(90.0f);
            int iLIZJ8 = C1621630sBy.LIZJ(14.0f);
            if (PadConfigUtils.LIZJ()) {
                iLIZJ = C1621630sBy.LIZJ(230.0f);
            } else {
                iLIZJ = C1621630sBy.LIZJ(65.0f);
            }
            int i4 = iLIZJ7 * 2;
            int i5 = (i2 - i4) - iLIZJ;
            C666380PyD c666380PyD2 = new C666380PyD();
            c666380PyD2.LIZ = iLIZJ8;
            c666380PyD2.LIZIZ = i5;
            c666380PyD2.LIZJ = iLIZJ6;
            c666380PyD2.LIZLLL = i4;
            return c666380PyD2;
        }
        C666380PyD c666380PyD3 = new C666380PyD();
        c666380PyD3.LIZ = 0;
        c666380PyD3.LIZIZ = 0;
        c666380PyD3.LIZJ = 0;
        c666380PyD3.LIZLLL = 0;
        return c666380PyD3;
    }
}
