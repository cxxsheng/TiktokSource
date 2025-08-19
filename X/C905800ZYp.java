package X;

import Y.AObjectS160S0100000_22;
import android.os.SystemClock;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdkapi.view.IRenderView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZYp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C905800ZYp extends C0ZY7 {
    public final LivePlayerClient a;
    public volatile long b;
    public int c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f2673m;
    public final AObjectS160S0100000_22 n;
    public final AObjectS160S0100000_22 o;
    public final AObjectS160S0100000_22 p;
    public final AObjectS160S0100000_22 q;
    public final AObjectS160S0100000_22 r;
    public final AObjectS160S0100000_22 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS160S0100000_22 f2674t;
    public final AObjectS160S0100000_22 u;

    public static long LJIILIIL(long j) {
        if (j < 0) {
            return 0L;
        }
        return j;
    }

    @Override // X.C0ZY7, X.InterfaceC905580ZXt
    public final void LIZ() {
        this.o.LIZ$6(Boolean.TRUE);
    }

    @Override // X.C0ZY7, X.InterfaceC905580ZXt
    public final void LJII() {
        this.u.LIZ$5(Boolean.TRUE);
    }

    @Override // X.C0ZY7, X.InterfaceC905580ZXt
    public final void onFirstFrame() {
        this.q.LIZ$4(Boolean.TRUE);
    }

    @Override // X.C0ZY7, X.InterfaceC905580ZXt
    public final void onPlaying() {
        AObjectS160S0100000_22 aObjectS160S0100000_22 = this.r;
        Boolean bool = Boolean.TRUE;
        aObjectS160S0100000_22.getClass();
        if (bool != null && !Intrinsics.areEqual(bool, Boolean.FALSE)) {
            ((C905800ZYp) aObjectS160S0100000_22.l0).h = SystemClock.elapsedRealtime();
        }
    }

    @Override // X.C0ZY7, X.InterfaceC905580ZXt
    public final void onPrepare() {
        AObjectS160S0100000_22 aObjectS160S0100000_22 = this.p;
        Boolean bool = Boolean.TRUE;
        aObjectS160S0100000_22.getClass();
        if (bool != null && !Intrinsics.areEqual(bool, Boolean.FALSE)) {
            ((C905800ZYp) aObjectS160S0100000_22.l0).f = SystemClock.elapsedRealtime();
        }
    }

    @Override // X.C0ZY7, X.InterfaceC905580ZXt
    public final void onRelease() {
        AObjectS160S0100000_22 aObjectS160S0100000_22 = this.f2674t;
        Boolean bool = Boolean.TRUE;
        aObjectS160S0100000_22.getClass();
        if (Intrinsics.areEqual(bool, bool)) {
            ((C905800ZYp) aObjectS160S0100000_22.l0).b = 0L;
        }
    }

    @Override // X.C0ZY7, X.InterfaceC905580ZXt
    public final void onStop() {
        AObjectS160S0100000_22 aObjectS160S0100000_22 = this.s;
        Boolean bool = Boolean.TRUE;
        aObjectS160S0100000_22.getClass();
        if (Intrinsics.areEqual(bool, bool)) {
            ((C905800ZYp) aObjectS160S0100000_22.l0).b = 0L;
        }
    }

    @Override // X.C0ZY7, X.InterfaceC905580ZXt
    public final void LJIIJ(IRenderView iRenderView) {
        AObjectS160S0100000_22 aObjectS160S0100000_22 = this.n;
        if (iRenderView == null) {
            aObjectS160S0100000_22.getClass();
        } else {
            ((C905800ZYp) aObjectS160S0100000_22.l0).d = SystemClock.elapsedRealtime();
        }
    }

    public C905800ZYp(LivePlayerClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.a = client;
        this.n = new AObjectS160S0100000_22(this, 275);
        this.o = new AObjectS160S0100000_22(this, 282);
        this.p = new AObjectS160S0100000_22(this, 278);
        this.q = new AObjectS160S0100000_22(this, 276);
        this.r = new AObjectS160S0100000_22(this, 277);
        this.s = new AObjectS160S0100000_22(this, 281);
        this.f2674t = new AObjectS160S0100000_22(this, 279);
        this.u = new AObjectS160S0100000_22(this, 280);
    }
}
