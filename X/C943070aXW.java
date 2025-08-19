package X;

import Y.ACallableS15S0100100_22;
import Y.ACallableS409S0100000_22;
import bolts.Task;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aXW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C943070aXW implements InterfaceC942950aXK, InterfaceC942990aXO {
    public final C942930aXI a;
    public int b;
    public long c;
    public long d;
    public long e;

    @Override // X.InterfaceC942990aXO
    public final void LIZ() {
    }

    @Override // X.InterfaceC942950aXK
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC942950aXK
    public final void LIZLLL(long j, long j2) {
    }

    @Override // X.InterfaceC942990aXO
    public final void LJIIJJI() {
    }

    @Override // X.InterfaceC942950aXK
    public final void LJIIL(long j, boolean z) {
    }

    @Override // X.InterfaceC942990aXO
    public final void LJIILJJIL() {
    }

    @Override // X.InterfaceC942950aXK
    public final void onDestroy() {
    }

    @Override // X.InterfaceC942950aXK
    public final void onError(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
    }

    @Override // X.InterfaceC942950aXK
    public final void onFinish() {
    }

    @Override // X.InterfaceC942950aXK
    public final void onIdle() {
    }

    @Override // X.InterfaceC942950aXK
    public final void onStop() {
    }

    @Override // X.InterfaceC942950aXK
    public final void onBind() {
        this.e = System.currentTimeMillis();
    }

    @Override // X.InterfaceC942950aXK
    public final void onInit() {
        this.d = 0L;
        this.e = 0L;
    }

    @Override // X.InterfaceC942950aXK
    public final void onPlaying() {
        this.d = System.currentTimeMillis();
    }

    @Override // X.InterfaceC942990aXO
    public final void LJI() {
        Task.call(new ACallableS409S0100000_22(this, 14), MobClickHelper.getExecutorService());
    }

    @Override // X.InterfaceC942950aXK
    public final void LIZJ() {
        C875950YHu c875950YHu;
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.b);
        if (c0yd0LIZIZ != null && (c875950YHu = c0yd0LIZIZ.LJIIJJI) != null) {
            c875950YHu.LIZ();
        }
        this.c = System.currentTimeMillis();
    }

    @Override // X.InterfaceC942950aXK
    public final void LJ() {
        if (this.a.i && this.d > 0) {
            onPause();
        }
    }

    @Override // X.InterfaceC942950aXK
    public final void LJFF() {
        Task.call(new ACallableS409S0100000_22(this, 15), MobClickHelper.getExecutorService());
        Task.call(new ACallableS409S0100000_22(this, 16), MobClickHelper.getExecutorService());
    }

    @Override // X.InterfaceC942950aXK
    public final void onFirstFrame() {
        C875950YHu c875950YHu;
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.b);
        if (c0yd0LIZIZ != null && (c875950YHu = c0yd0LIZIZ.LJIIJJI) != null) {
            c875950YHu.onFirstFrame();
        }
        if (this.c >= 0) {
            Task.call(new ACallableS409S0100000_22(this, 17), MobClickHelper.getExecutorService());
            this.c = -1L;
        }
    }

    @Override // X.InterfaceC942950aXK
    public final void onPause() {
        C875950YHu c875950YHu;
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.b);
        if (c0yd0LIZIZ != null && (c875950YHu = c0yd0LIZIZ.LJIIJJI) != null) {
            c875950YHu.LIZJ();
        }
        if (this.a.i && this.d > 0) {
            Task.call(new ACallableS15S0100100_22(this, System.currentTimeMillis() - this.d, 2), MobClickHelper.getExecutorService());
        }
        this.d = 0L;
        if (this.a.i && this.e > 0) {
            Task.call(new ACallableS15S0100100_22(this, System.currentTimeMillis() - this.e, 1), MobClickHelper.getExecutorService());
        }
        this.e = 0L;
    }

    public C943070aXW(C942930aXI dataProvider) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        this.a = dataProvider;
        this.b = -1;
        this.c = -1L;
    }
}
