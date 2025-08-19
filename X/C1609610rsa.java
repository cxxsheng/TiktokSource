package X;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.ss.ugc.live.barrage.barrage.AbsBarrage;
import com.ss.ugc.live.barrage.controller.AbsBarrageController;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rsa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1609610rsa extends AbsBarrageController {
    public final View LJIILIIL;
    public final C07T6 LJIILJJIL;
    public boolean LJIILL;
    public C1609660rsf LJIILLIIL;
    public final HashMap<AbsBarrage, C1609660rsf> LJIIZILJ;
    public AbsBarrage LJIJ;
    public final RectF LJIJI;
    public final C837680Wmp LJIJJ;

    public final void LJIJ() {
        C1607210roi c1607210roi = this.LIZ;
        if (c1607210roi != null) {
            Iterator<AbsBarrage> it = c1607210roi.iterator();
            while (true) {
                C1607220roj c1607220roj = (C1607220roj) it;
                if (!c1607220roj.hasNext()) {
                    break;
                } else {
                    ((AbsBarrage) c1607220roj.next()).LJIIL();
                }
            }
        }
        Deque<AbsBarrage> deque = this.LIZIZ;
        if (deque != null) {
            Iterator<AbsBarrage> it2 = deque.iterator();
            while (it2.hasNext()) {
                it2.next().LJIIL();
            }
        }
        Deque<AbsBarrage> deque2 = this.LIZJ;
        if (deque2 != null) {
            Iterator<AbsBarrage> it3 = deque2.iterator();
            while (it3.hasNext()) {
                it3.next().LJIIL();
            }
        }
    }

    @Override // com.ss.ugc.live.barrage.controller.AbsBarrageController
    public final void LIZJ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Iterator<AbsBarrage> it = this.LIZ.iterator();
        while (true) {
            C1607220roj c1607220roj = (C1607220roj) it;
            if (c1607220roj.hasNext()) {
                ((AbsBarrage) c1607220roj.next()).LJI(canvas);
            } else {
                return;
            }
        }
    }

    @Override // com.ss.ugc.live.barrage.controller.AbsBarrageController
    public final boolean LJIIJ(MotionEvent event) {
        AbsBarrage absBarrage;
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if ((action != 2 && action != 3) || (absBarrage = this.LIZLLL) == null) {
                    return false;
                }
                LJIIZILJ(this, absBarrage);
                if (!this.LJIJI.contains(event.getX(), event.getY())) {
                    return false;
                }
                return absBarrage.LJIIJJI(event, this.LJIIJ);
            }
            AbsBarrage absBarrage2 = this.LIZLLL;
            if (absBarrage2 == null) {
                return false;
            }
            LJIIZILJ(this, absBarrage2);
            if (!this.LJIJI.contains(event.getX(), event.getY())) {
                return false;
            }
            return absBarrage2.LJIIJJI(event, this.LJIIJ);
        }
        ((ArrayList) this.LJIJJ.LIZ).isEmpty();
        Iterator<AbsBarrage> it = this.LIZ.iterator();
        while (true) {
            C1607220roj c1607220roj = (C1607220roj) it;
            if (!c1607220roj.hasNext()) {
                return false;
            }
            AbsBarrage absBarrage3 = (AbsBarrage) c1607220roj.next();
            LJIIZILJ(this, absBarrage3);
            if (this.LJIJI.contains(event.getX(), event.getY()) && absBarrage3.LJIIJJI(event, this.LJIIJ)) {
                this.LIZLLL = absBarrage3;
                return true;
            }
        }
    }

    public static final void LJIIZILJ(C1609610rsa c1609610rsa, AbsBarrage absBarrage) {
        float f;
        float f2;
        c1609610rsa.LJIJI.set(absBarrage.LJFF);
        RectF rectF = c1609610rsa.LJIJI;
        C1609660rsf c1609660rsf = c1609610rsa.LJIIZILJ.get(absBarrage);
        if (c1609660rsf != null) {
            f = c1609660rsf.LIZJ;
        } else {
            f = c1609610rsa.LJIJI.top;
        }
        rectF.top = f;
        RectF rectF2 = c1609610rsa.LJIJI;
        C1609660rsf c1609660rsf2 = c1609610rsa.LJIIZILJ.get(absBarrage);
        if (c1609660rsf2 != null) {
            f2 = c1609660rsf2.LIZJ + 0 + c1609660rsf2.LIZIZ;
        } else {
            f2 = c1609610rsa.LJIJI.bottom;
        }
        rectF2.bottom = f2;
    }

    @Override // com.ss.ugc.live.barrage.controller.AbsBarrageController
    public final void LJIIIZ(float f, C1607210roi runningBarrageList) {
        float f2;
        RectF rectF;
        float f3;
        RectF rectF2;
        Intrinsics.checkNotNullParameter(runningBarrageList, "runningBarrageList");
        if (this.LJIILL) {
            return;
        }
        int width = this.LJIILIIL.getWidth();
        Iterator<AbsBarrage> it = runningBarrageList.iterator();
        while (true) {
            C1607220roj c1607220roj = (C1607220roj) it;
            f2 = 0.0f;
            if (!c1607220roj.hasNext()) {
                break;
            }
            AbsBarrage absBarrage = (AbsBarrage) c1607220roj.next();
            if (absBarrage.LJFF.right < 0.0f) {
                this.LJIIZILJ.remove(absBarrage);
                c1607220roj.remove();
            } else {
                C1609660rsf c1609660rsf = this.LJIIZILJ.get(absBarrage);
                if (c1609660rsf == null) {
                    c1609660rsf = this.LJIILLIIL;
                }
                float fLIZ = (f / c1609660rsf.LJ) * width * ((C1907407Sj) this.LJIILJJIL).LIZ(absBarrage);
                RectF rectF3 = absBarrage.LJFF;
                float f4 = rectF3.right;
                AbsBarrage absBarrage2 = this.LJIJ;
                if (absBarrage2 != null && (rectF2 = absBarrage2.LJFF) != null) {
                    f3 = rectF2.right;
                } else {
                    f3 = 0.0f;
                }
                if (f4 > f3) {
                    this.LJIJ = absBarrage;
                }
                rectF3.offset(-fLIZ, 0.0f);
            }
        }
        AbsBarrage absBarrage3 = this.LJIJ;
        if (absBarrage3 != null && (rectF = absBarrage3.LJFF) != null) {
            f2 = rectF.right;
        }
        if (f2 > width) {
            return;
        }
        LJI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1609610rsa(View barrageLayout, C1609660rsf initialDanmakuConfig, C1907407Sj speedStrategy) {
        super(barrageLayout);
        Intrinsics.checkNotNullParameter(barrageLayout, "barrageLayout");
        Intrinsics.checkNotNullParameter(initialDanmakuConfig, "initialDanmakuConfig");
        Intrinsics.checkNotNullParameter(speedStrategy, "speedStrategy");
        this.LJIILIIL = barrageLayout;
        this.LJIILJJIL = speedStrategy;
        this.LJIILLIIL = initialDanmakuConfig;
        this.LJIIZILJ = new HashMap<>();
        new Random();
        this.LJIJI = new RectF();
        this.LJIJJ = new C837680Wmp();
    }
}
