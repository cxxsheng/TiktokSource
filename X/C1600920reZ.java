package X;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0reZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1600920reZ {
    public C1600670reA LIZ;
    public final ArrayList<AbstractC1600940reb> LIZIZ;
    public final ArrayList<Integer> LIZJ;
    public final C593902De LIZLLL;

    public C1600920reZ(C1600670reA danmakuConfig) {
        Intrinsics.checkNotNullParameter(danmakuConfig, "danmakuConfig");
        this.LIZ = danmakuConfig;
        this.LIZIZ = new ArrayList<>();
        this.LIZJ = new ArrayList<>();
        this.LIZLLL = C593902De.a;
        C1600670reA danmakuConfig2 = this.LIZ;
        Intrinsics.checkNotNullParameter(danmakuConfig2, "danmakuConfig");
        int i = danmakuConfig2.LIZJ;
        for (int i2 = 0; i2 < i; i2++) {
            this.LIZIZ.add(new C1600810reO(i2, true, false, null));
        }
    }

    public static void LIZ(C1600910reY danmaku) {
        float fLIZJ;
        AbstractC1600940reb abstractC1600940reb;
        C1600910reY c1600910reY;
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        float fLIZJ2 = danmaku.LIZJ();
        AbstractC1600940reb abstractC1600940reb2 = danmaku.LJ;
        if (abstractC1600940reb2 != null && (c1600910reY = abstractC1600940reb2.LJFF) != null) {
            fLIZJ = c1600910reY.LIZJ();
        } else {
            fLIZJ = 0.0f;
        }
        if (fLIZJ2 > fLIZJ && (abstractC1600940reb = danmaku.LJ) != null) {
            abstractC1600940reb.LJFF = danmaku;
        }
    }
}
