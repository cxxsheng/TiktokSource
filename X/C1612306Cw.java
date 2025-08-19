package X;

import com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerType;
import com.bytedance.android.live.core.widget.layer.TemplateConstants$ContainerId;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.06Cw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1612306Cw {
    public static final Map<String, ContainerType> LIZ = new LinkedHashMap();
    public static final Map<String, ContainerType> LIZIZ = new LinkedHashMap();
    public static final ContainerType LIZJ;
    public static final ContainerType LIZLLL;
    public static final ContainerType LJ;
    public static final ContainerType LJFF;
    public static final ContainerType LJI;
    public static final ContainerType LJII;
    public static final ContainerType LJIIIIZZ;
    public static final ContainerType LJIIIZ;
    public static final ContainerType LJIIJ;
    public static final ContainerType LJIIJJI;
    public static final ContainerType LJIIL;
    public static final ContainerType LJIILIIL;
    public static final ContainerType LJIILJJIL;
    public static final ContainerType LJIILL;
    public static final ContainerType LJIILLIIL;
    public static final ContainerType LJIIZILJ;
    public static final ContainerType LJIJ;
    public static final ContainerType LJIJI;
    public static final ContainerType LJIJJ;
    public static final ContainerType LJIJJLI;
    public static final ContainerType LJIL;
    public static final ContainerType LJJ;
    public static final ContainerType LJJI;

    static {
        ContainerType containerType = new ContainerType("竖屏1行1列坑位", "con_1_1");
        LIZ(containerType, true);
        LIZJ = containerType;
        ContainerType containerType2 = new ContainerType("竖屏1行10列坑位", "con_1_10");
        LIZ(containerType2, true);
        LIZLLL = containerType2;
        ContainerType containerType3 = new ContainerType("竖屏2行1列坑位", "con_2_1");
        LIZ(containerType3, true);
        LJ = containerType3;
        ContainerType containerType4 = new ContainerType("竖屏2行2列坑位", "con_2_2");
        LIZ(containerType4, true);
        LJFF = containerType4;
        ContainerType containerType5 = new ContainerType("竖屏2行10列坑位", "con_2_10");
        LIZ(containerType5, true);
        LJI = containerType5;
        ContainerType containerType6 = new ContainerType("竖屏3行1列坑位", "con_3_1");
        LIZ(containerType6, true);
        LJII = containerType6;
        ContainerType containerType7 = new ContainerType("竖屏3行9列坑位", "con_3_9");
        LIZ(containerType7, true);
        LJIIIIZZ = containerType7;
        ContainerType containerType8 = new ContainerType("竖屏3行10列坑位", "con_3_10");
        LIZ(containerType8, true);
        LJIIIZ = containerType8;
        TemplateConstants$ContainerId.INSTANCE.getClass();
        ContainerType containerType9 = new ContainerType("竖屏6行1列坑位", TemplateConstants$ContainerId.LIZJ);
        LIZ(containerType9, true);
        LJIIJ = containerType9;
        ContainerType containerType10 = new ContainerType("竖屏9行10列坑位", "con_9_10");
        LIZ(containerType10, true);
        LJIIJJI = containerType10;
        ContainerType containerType11 = new ContainerType("竖屏10行1列坑位，位置在流下方, 宽度为MATCH_CONTRAINT", "con_10_1");
        LIZ(containerType11, true);
        LJIIL = containerType11;
        ContainerType containerType12 = new ContainerType("竖屏19行1列坑位置，进场消息使用", "con_19_1");
        LIZ(containerType12, true);
        LJIILIIL = containerType12;
        ContainerType containerType13 = new ContainerType("竖屏20行1列坑位，左下角", "con_20_1");
        LIZ(containerType13, true);
        LJIILJJIL = containerType13;
        ContainerType containerType14 = new ContainerType("竖屏20行10列坑位，右下角", "con_20_10");
        LIZ(containerType14, true);
        LJIILL = containerType14;
        LIZ(new ContainerType("竖屏30行10列坑位,屏幕最底端", "con_30_10"), true);
        ContainerType containerType15 = new ContainerType("横屏1行1列坑位", "con_1_1");
        LIZ(containerType15, false);
        LJIILLIIL = containerType15;
        ContainerType containerType16 = new ContainerType("横屏1行2列坑位", "con_1_2");
        LIZ(containerType16, false);
        LJIIZILJ = containerType16;
        ContainerType containerType17 = new ContainerType("横屏2行1列坑位", "con_2_1");
        LIZ(containerType17, false);
        LJIJ = containerType17;
        ContainerType containerType18 = new ContainerType("横屏2行2列坑位", "con_2_2");
        LIZ(containerType18, false);
        LJIJI = containerType18;
        ContainerType containerType19 = new ContainerType("横屏2行3列坑位", "con_2_3");
        LIZ(containerType19, false);
        LJIJJ = containerType19;
        ContainerType containerType20 = new ContainerType("横屏2行8列坑位", "con_2_8");
        LIZ(containerType20, false);
        LJIJJLI = containerType20;
        ContainerType containerType21 = new ContainerType("横屏2行9列坑位", "con_2_9");
        LIZ(containerType21, false);
        LJIL = containerType21;
        ContainerType containerType22 = new ContainerType("横屏2行20列坑位", "con_2_10");
        LIZ(containerType22, false);
        LJJ = containerType22;
        LIZ(new ContainerType("横屏分屏模式下，右侧扩展区域", "con_2_20"), false);
        ContainerType containerType23 = new ContainerType("横屏20行10列坑位，右下角", "con_20_10");
        LIZ(containerType23, false);
        LJJI = containerType23;
        LIZ(new ContainerType("横屏30行10列坑位，右下角", "con_30_10"), false);
    }

    public static void LIZ(ContainerType containerType, boolean z) {
        if (z) {
            LIZ.put(containerType.getTag(), containerType);
        } else {
            LIZIZ.put(containerType.getTag(), containerType);
        }
    }
}
