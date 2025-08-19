package X;

import com.ss.android.ttve.nativePort.TEImageInterface;
import com.ss.android.vesdk.VEImage;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wF9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1777360wF9 extends AbstractC972770bJQ {
    public final C1777280wF1 LIZ;
    public final boolean LIZIZ;

    public C1777360wF9(C1777280wF1 translateCache, boolean z) {
        Intrinsics.checkNotNullParameter(translateCache, "translateCache");
        this.LIZ = translateCache;
        this.LIZIZ = z;
    }

    @Override // X.AbstractC972770bJQ
    public final Object LIZ(C1777330wF6 c1777330wF6, Continuation continuation) {
        float fMax;
        float fMin;
        VEImage vEImage;
        TEImageInterface tEImageInterface;
        C1777350wF8 c1777350wF8LIZ = c1777330wF6.LIZ.LIZ();
        C1777180wEr c1777180wEr = c1777350wF8LIZ.LJFF;
        C1777440wFH c1777440wFHLIZJ = c1777330wF6.LIZIZ.LIZJ(false, true);
        if (c1777440wFHLIZJ != null) {
            C1777280wF1 c1777280wF1 = this.LIZ;
            boolean z = this.LIZIZ;
            synchronized (c1777280wF1) {
                c1777280wF1.LIZJ = false;
                if (z || Math.abs(c1777280wF1.LIZ) >= 1.0f || Math.abs(c1777280wF1.LIZIZ) >= 1.0f) {
                    float f = c1777280wF1.LIZ;
                    float f2 = c1777280wF1.LIZIZ;
                    c1777280wF1.LIZ = 0.0f;
                    c1777280wF1.LIZIZ = 0.0f;
                    Pair pair = new Pair(Float.valueOf(f), Float.valueOf(f2));
                    float fFloatValue = ((Number) pair.getFirst()).floatValue();
                    float fFloatValue2 = ((Number) pair.getSecond()).floatValue();
                    if (fFloatValue < 0.0f) {
                        float f3 = 2;
                        fMax = Math.min(-fFloatValue, (((c1777180wEr.LIZ - c1777180wEr.LIZLLL) - (c1777440wFHLIZJ.LIZ * f3)) + c1777440wFHLIZJ.LJI) / f3);
                    } else if (fFloatValue > 0.0f) {
                        float f4 = 2;
                        fMax = Math.max(-fFloatValue, (((c1777180wEr.LIZ + c1777180wEr.LIZLLL) - (c1777440wFHLIZJ.LIZ * f4)) - c1777440wFHLIZJ.LJI) / f4);
                    } else {
                        int i = c1777180wEr.LIZ;
                        int i2 = c1777180wEr.LIZLLL;
                        float f5 = 2;
                        float f6 = c1777440wFHLIZJ.LIZ * f5;
                        float f7 = c1777440wFHLIZJ.LJI;
                        fMax = (((i - i2) - f6) + f7) / f5;
                        if (fMax >= 0.0f) {
                            fMax = (((i + i2) - f6) - f7) / f5;
                            if (fMax <= 0.0f) {
                                fMax = 0.0f;
                            }
                        }
                    }
                    if (fFloatValue2 < 0.0f) {
                        float f8 = 2;
                        fMin = Math.max(fFloatValue2, (((c1777180wEr.LIZIZ + c1777180wEr.LJ) - (c1777440wFHLIZJ.LIZIZ * f8)) - c1777440wFHLIZJ.LIZJ) / f8);
                    } else if (fFloatValue2 > 0.0f) {
                        float f9 = 2;
                        fMin = Math.min(fFloatValue2, (((c1777180wEr.LIZIZ - c1777180wEr.LJ) - (c1777440wFHLIZJ.LIZIZ * f9)) + c1777440wFHLIZJ.LIZJ) / f9);
                    } else {
                        int i3 = c1777180wEr.LIZIZ;
                        int i4 = c1777180wEr.LJ;
                        float f10 = 2;
                        float f11 = c1777440wFHLIZJ.LIZIZ * f10;
                        float f12 = c1777440wFHLIZJ.LIZJ;
                        fMin = (((i3 + i4) - f11) - f12) / f10;
                        if (fMin <= 0.0f) {
                            fMin = (((i3 - i4) - f11) + f12) / f10;
                            if (fMin >= 0.0f) {
                                fMin = 0.0f;
                            }
                        }
                    }
                    if (fMax != 0.0f || fMin != 0.0f) {
                        C1777420wFF c1777420wFF = c1777350wF8LIZ.LJII;
                        c1777420wFF.LIZ += fMax;
                        c1777420wFF.LIZIZ += fMin;
                        C1777560wFT c1777560wFT = c1777330wF6.LIZIZ.LIZ;
                        if (c1777560wFT != null && (vEImage = c1777560wFT.LIZIZ) != null && (tEImageInterface = vEImage.LJIIIZ) != null) {
                            tEImageInterface.translate("translate", fMax, fMin);
                        }
                        c1777330wF6.LIZIZ.LIZIZ();
                    }
                }
            }
        }
        return new C1777240wEx();
    }
}
