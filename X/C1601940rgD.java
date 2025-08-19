package X;

import com.bytedance.live.zdanmaku.DanmakuController;
import com.bytedance.live.zdanmaku.data.Danmaku;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* JADX INFO: Add missing generic type declarations: [T] */
/* renamed from: X.0rgD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1601940rgD<T> implements InterfaceC1602200rgd<T> {
    public final /* synthetic */ DanmakuController LIZ;

    public C1601940rgD(DanmakuController danmakuController) {
        this.LIZ = danmakuController;
    }

    /* JADX WARN: Incorrect types in method signature: (TT;)V */
    @Override // X.InterfaceC1602200rgd
    public final void LIZ(final Danmaku danmaku) {
        this.LIZ.LIZIZ.post(new Runnable() { // from class: X.0rgE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1601960rgF<T> interfaceC1601960rgF = this.a.LIZ.LJII;
                if (interfaceC1601960rgF != 0) {
                    interfaceC1601960rgF.LIZIZ(danmaku);
                }
            }
        });
    }

    /* JADX WARN: Incorrect types in method signature: (TT;)V */
    @Override // X.InterfaceC1602200rgd
    public final void LIZIZ(Danmaku danmaku) {
        this.LIZ.LIZIZ.post(new RunnableC1601930rgC(this, danmaku));
    }
}
