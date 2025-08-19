package X;

import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenConfig;
import com.bytedance.lighten.core.config.DefaultLightenConfig;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0zDe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1891750zDe {
    public static boolean LIZ;

    public static AbstractC1892140zEH LIZ() {
        if (LIZ) {
            DefaultLightenConfig.LJLJI.getClass();
            Lazy lazy = DefaultLightenConfig.LJIJJLI;
            KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
            return (AbstractC1892140zEH) lazy.getValue();
        }
        LightenConfig lightenConfigLIZIZ = Lighten.LIZIZ();
        Intrinsics.checkExpressionValueIsNotNull(lightenConfigLIZIZ, "Lighten.getDefaultConfig()");
        return lightenConfigLIZIZ.LJIJJ;
    }

    public static ImagePiplinePriority LIZIZ() {
        if (LIZ) {
            DefaultLightenConfig.LJLJI.getClass();
            Lazy lazy = DefaultLightenConfig.LJJZZI;
            KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
            return (ImagePiplinePriority) lazy.getValue();
        }
        LightenConfig lightenConfigLIZIZ = Lighten.LIZIZ();
        Intrinsics.checkExpressionValueIsNotNull(lightenConfigLIZIZ, "Lighten.getDefaultConfig()");
        return lightenConfigLIZIZ.LJJLJ;
    }

    public static boolean LJFF() {
        if (LIZ) {
            DefaultLightenConfig.LJLJI.getClass();
            Lazy lazy = DefaultLightenConfig.LJJIIJ;
            KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
            return ((Boolean) lazy.getValue()).booleanValue();
        }
        return Lighten.LIZIZ().LJJIII;
    }

    public static Integer LIZJ() {
        if (LIZ) {
            DefaultLightenConfig.LJLJI.getClass();
            Lazy lazy = DefaultLightenConfig.LJJJIL;
            KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
            return Integer.valueOf(((Number) lazy.getValue()).intValue());
        }
        LightenConfig lightenConfigLIZIZ = Lighten.LIZIZ();
        Intrinsics.checkExpressionValueIsNotNull(lightenConfigLIZIZ, "Lighten.getDefaultConfig()");
        return Integer.valueOf(lightenConfigLIZIZ.LJJIZ);
    }

    public static boolean LIZLLL() {
        if (LIZ) {
            DefaultLightenConfig.LJLJI.getClass();
            Lazy lazy = DefaultLightenConfig.LJJJ;
            KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
            return ((Boolean) lazy.getValue()).booleanValue();
        }
        LightenConfig lightenConfigLIZIZ = Lighten.LIZIZ();
        Intrinsics.checkExpressionValueIsNotNull(lightenConfigLIZIZ, "Lighten.getDefaultConfig()");
        return lightenConfigLIZIZ.LJJIJLIJ;
    }

    public static boolean LJ() {
        if (LIZ) {
            DefaultLightenConfig.LJLJI.getClass();
            Lazy lazy = DefaultLightenConfig.LJJJLL;
            KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
            return ((Boolean) lazy.getValue()).booleanValue();
        }
        LightenConfig lightenConfigLIZIZ = Lighten.LIZIZ();
        Intrinsics.checkExpressionValueIsNotNull(lightenConfigLIZIZ, "Lighten.getDefaultConfig()");
        return lightenConfigLIZIZ.LJJJJZ;
    }
}
