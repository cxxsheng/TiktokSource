package com.bytedance.android.live.core.gl.camera;

import X.C1895370zJU;
import com.bytedance.android.live.core.gl.primitive.Align;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes32.dex */
public abstract class BaseCamera {
    public float LJIIIZ;
    public final int[] LIZ = new int[4];
    public final float[] LIZIZ = new float[16];
    public final float[] LIZJ = new float[16];
    public final C1895370zJU LIZLLL = new C1895370zJU(0.0f, 0.0f, 10.0f);
    public final C1895370zJU LJ = new C1895370zJU(0.0f, 0.0f, 0.0f);
    public final C1895370zJU LJFF = new C1895370zJU(0.0f, 1.0f, 0.0f);
    public float LJI = 1.0f;
    public Align LJII = Align.CENTER;
    public float LJIIIIZZ = 10.0f;
    public ClampType LJIIJ = ClampType.NONE;

    public abstract void LIZ();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ClampType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ClampType[] $VALUES;
        public static final ClampType HORIZONTAL;
        public static final ClampType INNER_BORDER;
        public static final ClampType NONE;
        public static final ClampType OUTER_BORDER;
        public static final ClampType VERTICAL;

        public static EnumEntries<ClampType> getEntries() {
            return $ENTRIES;
        }

        public static ClampType[] values() {
            return (ClampType[]) $VALUES.clone();
        }

        static {
            ClampType clampType = new ClampType("NONE", 0);
            NONE = clampType;
            ClampType clampType2 = new ClampType("HORIZONTAL", 1);
            HORIZONTAL = clampType2;
            ClampType clampType3 = new ClampType("VERTICAL", 2);
            VERTICAL = clampType3;
            ClampType clampType4 = new ClampType("INNER_BORDER", 3);
            INNER_BORDER = clampType4;
            ClampType clampType5 = new ClampType("OUTER_BORDER", 4);
            OUTER_BORDER = clampType5;
            ClampType[] clampTypeArr = {clampType, clampType2, clampType3, clampType4, clampType5};
            $VALUES = clampTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(clampTypeArr);
        }

        public static ClampType valueOf(String str) {
            return (ClampType) Enum.valueOf(ClampType.class, str);
        }

        public ClampType(String str, int i) {
        }
    }
}
