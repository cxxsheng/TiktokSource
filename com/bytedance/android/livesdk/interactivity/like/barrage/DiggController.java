package com.bytedance.android.livesdk.interactivity.like.barrage;

import X.C1607210roi;
import X.C1609420rsH;
import X.C1609440rsJ;
import X.C1609560rsV;
import X.C669060Q6b;
import android.graphics.Path;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.interactivity.api.base.utils.InteractivityOpt;
import com.bytedance.android.livesdk.interactivity.like.barrage.DiggController;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.barrage.barrage.AbsBarrage;
import com.ss.ugc.live.barrage.controller.AbsBarrageController;
import com.ss.ugc.live.barrage.view.BarrageLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Random;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes27.dex */
public final class DiggController extends AbsBarrageController {
    public final BarrageLayout LJIILIIL;
    public final int LJIILJJIL;
    public final ArrayList<C1609560rsV> LJIILL;
    public final Random LJIILLIIL;
    public float LJIIZILJ;
    public final TransmitHandler LJIJ;
    public final Boolean LJIJI;

    @Override // com.ss.ugc.live.barrage.controller.AbsBarrageController
    public final void LJIIL() {
        QmiHandler.removeCallbacksAndMessages2(this.LJIJ, null);
        LJIILL();
        Iterator<C1609560rsV> it = this.LJIILL.iterator();
        while (it.hasNext()) {
            it.next().LJIIL();
        }
        super.LJIIL();
    }

    public final int LJIJ() {
        int size = this.LIZ.size() + ((LinkedList) this.LIZJ).size() + ((LinkedList) this.LIZIZ).size();
        Iterator it = SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(this.LJIILL), AFLambdaS390S0000000_32.get$arr$(274)).iterator();
        if (it.hasNext()) {
            Object next = it.next();
            while (it.hasNext()) {
                next = Integer.valueOf(((Number) next).intValue() + ((Number) it.next()).intValue());
            }
            return size + ((Number) next).intValue();
        }
        throw new UnsupportedOperationException("Empty sequence can't be reduced.");
    }

    public final void LJIIZILJ(Path path) {
        Intrinsics.checkNotNullParameter(path, "path");
        C1609560rsV c1609560rsV = new C1609560rsV(this.LJIILIIL, path, this.LJIILJJIL);
        if (this.LJIJI.booleanValue()) {
            c1609560rsV.LJII = true;
        }
        Boolean value = C669060Q6b.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        c1609560rsV.LJI = value.booleanValue();
        this.LJIILL.add(c1609560rsV);
        this.LJIILIIL.LIZIZ(c1609560rsV);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiggController(BarrageLayout barrageView, int i) {
        super(barrageView);
        Intrinsics.checkNotNullParameter(barrageView, "barrageView");
        this.LJIILIIL = barrageView;
        this.LJIILJJIL = i;
        this.LJIILL = new ArrayList<>();
        this.LJIILLIIL = new Random();
        this.LJIIZILJ = 1.0f;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DiggController_<init>_diggHandler");
        this.LJIJ = transmitHandler;
        Boolean value = C1609420rsH.LIZ.getValue();
        this.LJIJI = value;
        if (value.booleanValue()) {
            this.LJII = true;
        }
        Boolean value2 = C669060Q6b.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        this.LJI = value2.booleanValue();
    }

    @Override // com.ss.ugc.live.barrage.controller.AbsBarrageController
    public final void LJIIIZ(float f, C1607210roi runningBarrageList) {
        Intrinsics.checkNotNullParameter(runningBarrageList, "runningBarrageList");
        float f2 = this.LJIIZILJ + (f / this.LJIILJJIL);
        this.LJIIZILJ = f2;
        if (f2 <= 0.2f || kotlin.random.Random.Default.nextInt(1, 100) < ((Number) InteractivityOpt.LIZJ(C1609440rsJ.LIZ)).floatValue() * 100) {
            return;
        }
        int iNextInt = this.LJIILLIIL.nextInt(2) + 1;
        long jMax = 0;
        for (int i = 0; i < iNextInt; i++) {
            Runnable runnable = new Runnable() { // from class: X.0rsU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AbsBarrage absBarrageLJI = this.a.LJI();
                    if (absBarrageLJI != null) {
                        DiggController diggController = this.a;
                        diggController.LJIILL.get(diggController.LJIILLIIL.nextInt(diggController.LJIILL.size())).LIZ(absBarrageLJI, false);
                    }
                }
            };
            if (jMax <= 0) {
                this.LJIJ.post(runnable);
            } else {
                this.LJIJ.postDelayed(runnable, jMax);
            }
            jMax += Math.max(200L, this.LJIILLIIL.nextInt((int) ((this.LJIILJJIL * 0.2f) / iNextInt)));
        }
        this.LJIIZILJ = 0.0f;
    }
}
