package X;

import android.graphics.RenderEffect;

/* renamed from: X.0F8g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C389350F8g {
    public static final C389350F8g LIZ = new C389350F8g();

    public final RenderEffect LIZIZ(AbstractC389370F8i abstractC389370F8i, long j) {
        if (abstractC389370F8i == null) {
            return RenderEffect.createOffsetEffect(C0EYM.LIZLLL(j), C0EYM.LJ(j));
        }
        float fLIZLLL = C0EYM.LIZLLL(j);
        float fLJ = C0EYM.LJ(j);
        RenderEffect renderEffectLIZ = abstractC389370F8i.LIZ;
        if (renderEffectLIZ == null) {
            renderEffectLIZ = abstractC389370F8i.LIZ();
            abstractC389370F8i.LIZ = renderEffectLIZ;
        }
        return RenderEffect.createOffsetEffect(fLIZLLL, fLJ, renderEffectLIZ);
    }

    public final RenderEffect LIZ(AbstractC389370F8i abstractC389370F8i, float f, float f2, int i) {
        if (abstractC389370F8i == null) {
            return RenderEffect.createBlurEffect(f, f2, C1CIZ.LIZ(i));
        }
        RenderEffect renderEffectLIZ = abstractC389370F8i.LIZ;
        if (renderEffectLIZ == null) {
            renderEffectLIZ = abstractC389370F8i.LIZ();
            abstractC389370F8i.LIZ = renderEffectLIZ;
        }
        return RenderEffect.createBlurEffect(f, f2, renderEffectLIZ, C1CIZ.LIZ(i));
    }
}
