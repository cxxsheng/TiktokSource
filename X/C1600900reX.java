package X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0reX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1600900reX {
    public final ArrayList<AbstractC1600940reb> LIZ;
    public final ArrayList<Integer> LIZIZ;
    public C1600980ref LIZJ;

    public final C1600910reY LIZJ(int i) {
        if (i < this.LIZ.size() && i >= 0) {
            return this.LIZ.get(i).LJFF;
        }
        return null;
    }

    public C1600900reX(C1600980ref initialConfig) {
        Intrinsics.checkNotNullParameter(initialConfig, "initialConfig");
        this.LIZ = new ArrayList<>();
        this.LIZIZ = new ArrayList<>();
        this.LIZJ = initialConfig;
        int i = initialConfig.LJI;
        for (int i2 = 0; i2 < i; i2++) {
            this.LIZ.add(new C1600810reO(i2, true, false, null));
        }
    }

    public final float LIZIZ(int i) {
        boolean z;
        if (i < this.LIZ.size() && i >= 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return 0.0f;
        }
        if (this.LIZJ.LJFF) {
            C1600910reY c1600910reYLIZJ = LIZJ(i);
            if (c1600910reYLIZJ == null) {
                return 0.0f;
            }
            return c1600910reYLIZJ.LIZ();
        }
        C1600910reY c1600910reYLIZJ2 = LIZJ(i);
        if (c1600910reYLIZJ2 == null) {
            return 0.0f;
        }
        return c1600910reYLIZJ2.LIZJ();
    }

    public final void LJ(C1600980ref newDanmakuConfig) {
        Intrinsics.checkNotNullParameter(newDanmakuConfig, "newDanmakuConfig");
        int i = newDanmakuConfig.LJI;
        this.LIZJ = newDanmakuConfig;
        this.LIZ.clear();
        for (int i2 = 0; i2 < i; i2++) {
            this.LIZ.add(new C1600810reO(i2, true, false, null));
        }
        this.LIZ.add(new C1600810reO(i + 1, true, true, null));
    }

    public final ArrayList<Integer> LIZ(Comparator<Integer> comparator) {
        float fLIZ;
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        this.LIZIZ.clear();
        int i = this.LIZJ.LIZ;
        int i2 = 0;
        while (i2 < this.LIZJ.LJI) {
            C1600910reY c1600910reYLIZJ = LIZJ(i2);
            if (!this.LIZ.get(i2).LIZJ) {
                if (c1600910reYLIZJ == null) {
                    this.LIZIZ.add(Integer.valueOf(i2));
                } else {
                    float fLIZ2 = 0.0f;
                    if (this.LIZJ.LJFF) {
                        float fLIZIZ = LIZIZ(i2);
                        float f = c1600910reYLIZJ.LJIIIIZZ;
                        InterfaceC1601360rfH interfaceC1601360rfH = c1600910reYLIZJ.LJII;
                        if (interfaceC1601360rfH != null) {
                            fLIZ = interfaceC1601360rfH.LIZ(c1600910reYLIZJ);
                        } else {
                            fLIZ = 0.0f;
                        }
                        if (fLIZIZ - (f + fLIZ) > 0.0f) {
                            this.LIZIZ.add(Integer.valueOf(i2));
                        }
                    } else {
                        float fLIZIZ2 = LIZIZ(i2);
                        float f2 = c1600910reYLIZJ.LJIIIIZZ;
                        InterfaceC1601360rfH interfaceC1601360rfH2 = c1600910reYLIZJ.LJII;
                        if (interfaceC1601360rfH2 != null) {
                            fLIZ2 = interfaceC1601360rfH2.LIZ(c1600910reYLIZJ);
                        }
                        if (fLIZIZ2 + f2 + fLIZ2 < i) {
                            this.LIZIZ.add(Integer.valueOf(i2));
                        }
                    }
                }
                i2++;
            }
        }
        Collections.sort(this.LIZIZ, comparator);
        return this.LIZIZ;
    }

    public final void LJFF(int i, C1600910reY danmaku) {
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        if (i < this.LIZ.size() && i >= 0) {
            if (this.LIZJ.LJFF) {
                if (danmaku.LIZ() < LIZIZ(i)) {
                    this.LIZ.get(i).LJFF = danmaku;
                }
            } else {
                if (danmaku.LIZJ() <= LIZIZ(i)) {
                    return;
                }
                this.LIZ.get(i).LJFF = danmaku;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(int r9, X.C1600910reY r10) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1600900reX.LIZLLL(int, X.0reY):void");
    }
}
