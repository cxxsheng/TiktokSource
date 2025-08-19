package X;

import com.bytedance.android.horizon.api.IHorizonView;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.player.MediaErrorException;
import com.bytedance.android.horizon.util.HorizonExecutors;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tFg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1662370tFg<Data> implements InterfaceC1661290tDw<Data> {
    public final IHorizonView a;
    public Data b;
    public boolean c;
    public Boolean d;
    public boolean e;
    public boolean f;
    public float g;
    public long h;
    public boolean i;
    public final ArrayList<InterfaceC1662410tFk<Data>> j;
    public final RunnableC1662530tFw k;
    public final List<InterfaceC1661360tE3> l;

    /* renamed from: m, reason: collision with root package name */
    public final HorizonParams f3593m;
    public final long n;

    public abstract C1660930tDM LJIJI();

    public abstract C1660930tDM LJJIFFI();

    public abstract C1660930tDM LJJII(Data data);

    public abstract C1660930tDM LJJIII();

    @Override // X.InterfaceC1661290tDw
    public void setMute(boolean z) {
    }

    @Override // X.InterfaceC1661290tDw
    public final float getSpeed() {
        return this.g;
    }

    @Override // X.InterfaceC1661290tDw
    public final boolean isPaused() {
        return this.e;
    }

    @Override // X.InterfaceC1661290tDw
    public final boolean isPlaying() {
        return this.c;
    }

    @Override // X.InterfaceC1661290tDw
    public final C1660930tDM auto() {
        return C1661320tDz.LIZ(this);
    }

    public final void LJI() {
        for (Object obj : this.j.toArray(new InterfaceC1662410tFk[0])) {
            ((InterfaceC1662410tFk) obj).onComplete(this.b);
        }
    }

    @Override // X.InterfaceC1661290tDw
    public final C1660930tDM pause() {
        C1660930tDM c1660930tDMLJ;
        if (!this.c) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("not played yet, playing: false, paused: ");
            sb.append(this.e);
            c1660930tDMLJ = new C1660930tDM(false, StringBuilderCache.release(sb));
        } else {
            c1660930tDMLJ = LJ(new AbstractC1662500tFt(this) { // from class: X.0tFl
                public final InterfaceC1661290tDw<Data> LIZ;

                {
                    Intrinsics.checkNotNullParameter(this, "player");
                    this.LIZ = this;
                }
            });
            if (c1660930tDMLJ.LIZ) {
                c1660930tDMLJ = LJIJI();
            }
        }
        if (c1660930tDMLJ.LIZ) {
            this.e = true;
            this.c = false;
        }
        for (Object obj : this.j.toArray(new InterfaceC1662410tFk[0])) {
            ((InterfaceC1662410tFk) obj).LIZIZ(this.b, c1660930tDMLJ);
        }
        return c1660930tDMLJ;
    }

    @Override // X.InterfaceC1661290tDw
    public final C1660930tDM resume() {
        C1660930tDM c1660930tDMLJ;
        if (!this.e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("not paused yet, playing: ");
            sb.append(this.c);
            sb.append(", paused: false");
            c1660930tDMLJ = new C1660930tDM(false, StringBuilderCache.release(sb));
        } else {
            c1660930tDMLJ = LJ(new AbstractC1662500tFt(this) { // from class: X.0tFm
                public final InterfaceC1661290tDw<Data> LIZ;

                {
                    Intrinsics.checkNotNullParameter(this, "player");
                    this.LIZ = this;
                }
            });
            if (c1660930tDMLJ.LIZ) {
                c1660930tDMLJ = LJJIFFI();
            }
        }
        if (c1660930tDMLJ.LIZ) {
            this.e = false;
            this.c = true;
        }
        for (Object obj : this.j.toArray(new InterfaceC1662410tFk[0])) {
            ((InterfaceC1662410tFk) obj).LJ(this.b, c1660930tDMLJ);
        }
        return c1660930tDMLJ;
    }

    @Override // X.InterfaceC1661290tDw
    public final C1660930tDM stop() {
        C1660930tDM c1660930tDMLJ;
        if (!this.c && !this.e) {
            c1660930tDMLJ = new C1660930tDM(false, "not started yet, playing: false, paused: false");
        } else {
            c1660930tDMLJ = LJ(new AbstractC1662500tFt(this) { // from class: X.0tFo
                public final InterfaceC1661290tDw<Data> LIZ;

                {
                    Intrinsics.checkNotNullParameter(this, "player");
                    this.LIZ = this;
                }
            });
            if (c1660930tDMLJ.LIZ) {
                c1660930tDMLJ = LJJIII();
            }
        }
        if (c1660930tDMLJ.LIZ) {
            this.e = false;
            this.c = false;
            this.f = true;
            this.h = -1L;
            LJFF(false);
            QmiHandler.removeCallbacks2(HorizonExecutors.LIZ, this.k);
        }
        for (Object obj : this.j.toArray(new InterfaceC1662410tFk[0])) {
            ((InterfaceC1662410tFk) obj).LIZ(this.b, c1660930tDMLJ);
        }
        return c1660930tDMLJ;
    }

    @Override // X.InterfaceC1661290tDw
    public C1660930tDM start() {
        C1660930tDM c1660930tDM;
        if (!this.c && !this.e) {
            Data data = this.b;
            if (data == null) {
                c1660930tDM = new C1660930tDM(false, "playData is null");
            } else {
                c1660930tDM = LJ(new AbstractC1662500tFt(this) { // from class: X.0tFn
                    public final InterfaceC1661290tDw<Data> LIZ;

                    {
                        Intrinsics.checkNotNullParameter(this, "player");
                        this.LIZ = this;
                    }
                });
                if (c1660930tDM.LIZ) {
                    c1660930tDM = LJJII(data);
                }
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("already start, playing: ");
            sb.append(this.c);
            sb.append(", paused: ");
            sb.append(this.e);
            c1660930tDM = new C1660930tDM(false, StringBuilderCache.release(sb));
        }
        if (c1660930tDM.LIZ) {
            this.e = false;
            this.f = false;
            this.c = true;
            if (this.n > 0) {
                TransmitHandler transmitHandler = HorizonExecutors.LIZ;
                QmiHandler.removeCallbacks2(transmitHandler, this.k);
                transmitHandler.postDelayed(this.k, this.n);
            }
        }
        for (Object obj : this.j.toArray(new InterfaceC1662410tFk[0])) {
            ((InterfaceC1662410tFk) obj).LIZJ(this.b, c1660930tDM);
        }
        return c1660930tDM;
    }

    @Override // X.InterfaceC1661290tDw
    public final void setData(Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.b = data;
    }

    public final void LJII(Throwable th) {
        for (Object obj : this.j.toArray(new InterfaceC1662410tFk[0])) {
            ((InterfaceC1662410tFk) obj).LJI(this.b, (MediaErrorException) th);
        }
    }

    @Override // X.InterfaceC1661290tDw
    public final void LJIL(InterfaceC1661360tE3 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        if (((ArrayList) this.l).contains(interceptor)) {
            return;
        }
        ((ArrayList) this.l).add(interceptor);
    }

    public C1660930tDM LJ(AbstractC1662500tFt operate) {
        Intrinsics.checkNotNullParameter(operate, "operate");
        Iterator it = ((ArrayList) this.l).iterator();
        while (it.hasNext()) {
            C1660930tDM c1660930tDMLJIIJ = ((InterfaceC1661360tE3) it.next()).LJIIJ(operate);
            if (!c1660930tDMLJIIJ.LIZ) {
                return c1660930tDMLJIIJ;
            }
        }
        return C1660930tDM.LIZJ;
    }

    public final void LJFF(boolean z) {
        if (this.i == z) {
            return;
        }
        this.i = z;
        int i = 0;
        if (z) {
            Object[] array = this.j.toArray(new InterfaceC1662410tFk[0]);
            int length = array.length;
            while (i < length) {
                ((InterfaceC1662410tFk) array[i]).LJII(this.b);
                i++;
            }
            return;
        }
        Object[] array2 = this.j.toArray(new InterfaceC1662410tFk[0]);
        int length2 = array2.length;
        while (i < length2) {
            ((InterfaceC1662410tFk) array2[i]).LIZLLL(this.b);
            i++;
        }
    }

    public final void LJIILIIL(long j) {
        Data data = this.b;
        if (data == null) {
            return;
        }
        this.h = j;
        for (Object obj : this.j.toArray(new InterfaceC1662410tFk[0])) {
            ((InterfaceC1662410tFk) obj).LJIIIIZZ(j, duration(), data);
        }
    }

    public final void LJIILL(boolean z) {
        if (Intrinsics.areEqual(this.d, Boolean.valueOf(z))) {
            return;
        }
        if (z) {
            QmiHandler.removeCallbacks2(HorizonExecutors.LIZ, this.k);
        }
        this.d = Boolean.valueOf(z);
        for (Object obj : this.j.toArray(new InterfaceC1662410tFk[0])) {
            ((InterfaceC1662410tFk) obj).LJFF(this.b, z);
        }
    }

    @Override // X.InterfaceC1661290tDw
    public C1660930tDM setSpeed(float f) {
        if (this.g == f) {
            return C1660930tDM.LIZJ;
        }
        C1660930tDM c1660930tDMLJ = LJ(new AbstractC1662500tFt(this) { // from class: X.0tFp
            public final InterfaceC1661290tDw<Data> LIZ;

            {
                Intrinsics.checkNotNullParameter(this, "player");
                this.LIZ = this;
            }
        });
        if (!c1660930tDMLJ.LIZ) {
            return c1660930tDMLJ;
        }
        this.g = f;
        for (Object obj : this.j.toArray(new InterfaceC1662410tFk[0])) {
            ((InterfaceC1662410tFk) obj).LJIIIZ(f, this.b);
        }
        return C1660930tDM.LIZJ;
    }

    public final void LIZJ(InterfaceC1662410tFk<Data> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.j.contains(listener)) {
            return;
        }
        this.j.add(listener);
        if (this.c || this.e) {
            listener.LIZJ(this.b, C1660930tDM.LIZJ);
        }
        if (Intrinsics.areEqual(this.d, Boolean.TRUE)) {
            listener.LJFF(this.b, true);
        }
        if (this.e) {
            listener.LIZIZ(this.b, C1660930tDM.LIZJ);
        }
        if (this.i) {
            listener.LJII(this.b);
        }
        Data data = this.b;
        if (!this.c && !this.e) {
            listener.LJIIIIZZ(0L, UserPublishActiveness.INVALID_VALUE, data);
        } else {
            listener.LJIIIIZZ(this.h, duration(), data);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0tFw] */
    public AbstractC1662370tFg(HorizonParams params, long j) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.f3593m = params;
        this.n = j;
        IHorizonView iHorizonView = params.LJIIIZ;
        Intrinsics.checkNotNull(iHorizonView);
        this.a = iHorizonView;
        this.g = 1.0f;
        this.h = -1L;
        this.j = new ArrayList<>();
        this.k = new Runnable() { // from class: X.0tFw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1662370tFg abstractC1662370tFg = this.a;
                if (abstractC1662370tFg.d == null) {
                    abstractC1662370tFg.LJIILL(false);
                }
            }
        };
        this.l = new ArrayList();
    }
}
