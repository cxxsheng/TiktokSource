package X;

import com.im.platform.PlatformAbility;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y30, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1846710y30 extends AbstractC1846960y3P {
    public static final C1846710y30 LIZ = new C1846710y30();
    public static boolean LIZIZ;

    @Override // X.AbstractC1846960y3P
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.AbstractC1846960y3P
    public final C1846730y32 LIZ(C1846740y33 fontMode) {
        Intrinsics.checkNotNullParameter(fontMode, "fontMode");
        if (LIZIZ) {
            return new C1846730y32(1.0f, 1.15f);
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        float bigFontScale = platformAbility.getShare().getBigFontScale();
        if (bigFontScale == platformAbility.getFont().LJ()) {
            return new C1846730y32(1.0f, 1.3f);
        }
        if (bigFontScale == platformAbility.getFont().LIZLLL()) {
            return new C1846730y32(1.0f, 1.15f);
        }
        return C1846930y3M.LIZ.LIZ(fontMode);
    }
}
