package X;

import android.graphics.Path;
import android.graphics.PathMeasure;
import com.ss.ugc.live.barrage.barrage.AbsBarrage;
import com.ss.ugc.live.barrage.controller.AbsBarrageController;
import com.ss.ugc.live.barrage.view.BarrageLayout;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rsV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1609560rsV extends AbsBarrageController {
    public final int LJIILIIL;
    public final float[] LJIILJJIL;
    public final ArrayList<Float> LJIILL;
    public final PathMeasure LJIILLIIL;

    @Override // com.ss.ugc.live.barrage.controller.AbsBarrageController
    public final void LJIIL() {
        LJIILL();
        this.LJIILL.clear();
        super.LJIIL();
    }

    @Override // com.ss.ugc.live.barrage.controller.AbsBarrageController
    public final void LJIIIIZZ(AbsBarrage barrage) {
        Intrinsics.checkNotNullParameter(barrage, "barrage");
        LJIILJJIL();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00c8  */
    @Override // com.ss.ugc.live.barrage.controller.AbsBarrageController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(float r16, X.C1607210roi r17) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1609560rsV.LJIIIZ(float, X.0roi):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1609560rsV(BarrageLayout barrageView, Path path, int i) {
        super(barrageView);
        Intrinsics.checkNotNullParameter(barrageView, "barrageView");
        Intrinsics.checkNotNullParameter(path, "path");
        this.LJIILIIL = i;
        float[] fArr = new float[2];
        this.LJIILJJIL = fArr;
        this.LJIILL = new ArrayList<>();
        PathMeasure pathMeasure = new PathMeasure();
        pathMeasure.setPath(path, false);
        pathMeasure.getPosTan(0.0f, fArr, null);
        this.LJIILLIIL = pathMeasure;
    }
}
