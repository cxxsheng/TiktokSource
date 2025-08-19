package X;

import Y.AObserverS263S0100000_33;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.util.HorizonExecutors;
import com.bytedance.android.horizon.viewmodel.HorizonItemViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tFe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1662350tFe extends AbstractC1662360tFf {
    public boolean A;
    public long B;
    public final RunnableC1662400tFj w;
    public final RunnableC1662510tFu x;
    public long y;
    public long z;

    public final void LJJIJIL() {
        TransmitHandler transmitHandler = HorizonExecutors.LIZ;
        QmiHandler.removeCallbacks2(transmitHandler, this.w);
        QmiHandler.removeCallbacks2(transmitHandler, this.x);
    }

    public final boolean LJJIJLIJ() {
        return this.f3593m.LIZIZ().LJIJJLI;
    }

    @Override // X.AbstractC1662370tFg
    public final C1660930tDM LJJIII() {
        this.h = 0L;
        LJJIJIL();
        if (LJJIJLIJ()) {
            this.z = -1L;
            this.y = -1L;
            return new C1660930tDM(true, "fullFillProgress is true");
        }
        return C1660930tDM.LIZJ;
    }

    public final boolean LJJIJL() {
        if (this.f3593m.LIZIZ().LJII && this.u.f) {
            return true;
        }
        return false;
    }

    public final void LJJIL() {
        TransmitHandler transmitHandler = HorizonExecutors.LIZ;
        QmiHandler.removeCallbacks2(transmitHandler, this.w);
        transmitHandler.postDelayed(this.w, this.f3593m.LIZIZ().LJIJ);
    }

    @Override // X.AbstractC1662370tFg, X.InterfaceC1661290tDw
    public final C1660930tDM start() {
        C1660930tDM c1660930tDMStart = super.start();
        if (this.n <= 0 && c1660930tDMStart.LIZ) {
            LJIILL(true);
        }
        return c1660930tDMStart;
    }

    @Override // X.AbstractC1662360tFf
    public final long LJJIIZ() {
        if (this.r != 0) {
            this.u.getClass();
            return this.f3593m.LIZIZ().LJIIL + this.f3593m.LIZIZ().LJIILIIL;
        }
        return this.f3593m.LIZIZ().LJIIL;
    }

    @Override // X.AbstractC1662370tFg
    public final C1660930tDM LJIJI() {
        LJJIJIL();
        if (!LJJIJL()) {
            return new C1660930tDM(false, "autoPlayEnable is false");
        }
        if (this.u.dl1()) {
            return new C1660930tDM(true, "stopLoopByDrag is true");
        }
        if (LJJIJLIJ()) {
            long jCurrentTimeMillis = (this.y + this.z) - System.currentTimeMillis();
            if (this.y > 0 && this.z != -1 && jCurrentTimeMillis > 0) {
                this.y = jCurrentTimeMillis;
                this.z = -1L;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fullFillProgress is true, remainTime: ");
                sb.append(this.y);
                return new C1660930tDM(true, StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("time is invalid, remainTime: ");
            sb2.append(this.y);
            sb2.append(", startTime: ");
            sb2.append(this.z);
            sb2.append(", newRemainTime: ");
            sb2.append(jCurrentTimeMillis);
            return new C1660930tDM(false, StringBuilderCache.release(sb2));
        }
        return C1660930tDM.LIZJ;
    }

    @Override // X.AbstractC1662370tFg
    public final C1660930tDM LJJIFFI() {
        if (!LJJIJL()) {
            return new C1660930tDM(false, "autoPlayEnable is false");
        }
        if (this.u.dl1()) {
            return new C1660930tDM(true, "stopLoopByDrag is true");
        }
        if (LJJIJLIJ()) {
            if (this.y <= 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("time is invalid, remainTime: ");
                sb.append(this.y);
                return new C1660930tDM(false, StringBuilderCache.release(sb));
            }
            this.z = System.currentTimeMillis();
            long j = this.y;
            TransmitHandler transmitHandler = HorizonExecutors.LIZ;
            QmiHandler.removeCallbacks2(transmitHandler, this.x);
            transmitHandler.postDelayed(this.x, j);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fullFillProgress is true, remainTime: ");
            sb2.append(this.y);
            return new C1660930tDM(true, StringBuilderCache.release(sb2));
        }
        if (this.h >= duration()) {
            LJI();
            return new C1660930tDM(true, "progress >= duration");
        }
        LJJIL();
        return C1660930tDM.LIZJ;
    }

    public /* synthetic */ C1662350tFe(C1662890tGW c1662890tGW) {
        this(c1662890tGW, 0L);
    }

    @Override // X.AbstractC1662370tFg, X.InterfaceC1661290tDw
    public final C1660930tDM setSpeed(float f) {
        return super.setSpeed(f);
    }

    public final void LJJIZ(long j) {
        if (this.h == j) {
            return;
        }
        LJIILIIL(j);
        if (j == duration()) {
            LJI();
            this.h = -1L;
        }
    }

    @Override // X.AbstractC1662360tFf, X.InterfaceC1663610tHg, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        if (i == 0 && this.u.dl1() && this.s && !LJJIJLIJ()) {
            if (this.c || this.e) {
                if (this.A) {
                    this.A = false;
                } else {
                    LJJIJIL();
                    LJJIZ(duration());
                }
            }
        }
    }

    @Override // X.InterfaceC1660870tDG
    public final void seek(float f) {
        if (LJJIJLIJ()) {
            return;
        }
        long jDuration = duration();
        long jMin = Math.min(jDuration, (long) ((f * jDuration) / 100));
        if (!this.c && !this.e) {
            this.B = jMin;
            return;
        }
        LJJIZ(jMin);
        if (!this.c) {
            return;
        }
        LJJIL();
    }

    @Override // X.AbstractC1662370tFg
    public final C1660930tDM LJJII(HorizonStruct data) {
        Intrinsics.checkNotNullParameter(data, "data");
        long j = this.B;
        this.B = 0L;
        LJJIJIL();
        if (!LJJIJL()) {
            LJIILIIL(duration());
            return new C1660930tDM(false, "autoPlayEnable is false");
        }
        if (this.u.dl1()) {
            this.A = true;
            LJIILIIL(duration());
            return new C1660930tDM(true, "stopLoopByDrag is true");
        }
        if (LJJIJLIJ()) {
            final long jDuration = duration();
            this.y = jDuration;
            this.z = System.currentTimeMillis();
            TransmitHandler transmitHandler = HorizonExecutors.LIZ;
            transmitHandler.post(new Runnable() { // from class: X.0tFv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIILIIL(jDuration);
                }
            });
            QmiHandler.removeCallbacks2(transmitHandler, this.x);
            transmitHandler.postDelayed(this.x, jDuration);
            return new C1660930tDM(true, "fullFillProgress is true");
        }
        LJJIZ(j);
        LJJIL();
        return C1660930tDM.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0tFj] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0tFu] */
    public C1662350tFe(C1662890tGW vhContext, long j) {
        super(vhContext, j);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.w = new Runnable() { // from class: X.0tFj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long j2;
                long jDuration = this.a.duration();
                C1662350tFe c1662350tFe = this.a;
                float f = c1662350tFe.h;
                float f2 = c1662350tFe.f3593m.LIZIZ().LJIJ;
                C1662350tFe c1662350tFe2 = this.a;
                long j3 = (long) (f + (f2 * c1662350tFe2.g));
                if (j3 > jDuration) {
                    j2 = jDuration - c1662350tFe2.h;
                } else {
                    j2 = c1662350tFe2.f3593m.LIZIZ().LJIJ;
                }
                this.a.LJJIZ(Math.min(jDuration, j3));
                C1662350tFe c1662350tFe3 = this.a;
                if (c1662350tFe3.h < jDuration && !c1662350tFe3.f && !c1662350tFe3.e) {
                    HorizonExecutors.LIZ.postDelayed(this, j2);
                }
            }
        };
        this.x = new Runnable() { // from class: X.0tFu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJI();
            }
        };
        this.y = -1L;
        this.z = -1L;
        InterfaceC1661310tDy horizonListPlayer = this.a.getHorizonListPlayer();
        Intrinsics.checkNotNull(horizonListPlayer);
        if (horizonListPlayer instanceof InterfaceC1660890tDI) {
            LJIL((InterfaceC1661360tE3) horizonListPlayer);
        }
        LJJIJIIJIL();
        LJJIJIIJI();
        HorizonItemViewModel horizonItemViewModel = this.u;
        AObserverS263S0100000_33 aObserverS263S0100000_33 = new AObserverS263S0100000_33(this, 17);
        horizonItemViewModel.getClass();
        horizonItemViewModel.g.LJ(aObserverS263S0100000_33);
    }
}
