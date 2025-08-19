package X;

import com.bytedance.live.artist.render.EntityState;
import com.bytedance.live.artist.render.RenderEntity;
import com.bytedance.live.zdanmaku.data.Danmaku;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rgC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1601930rgC implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1601940rgD a;
    public final /* synthetic */ Danmaku b;

    public RunnableC1601930rgC(C1601940rgD c1601940rgD, Danmaku danmaku) {
        this.a = c1601940rgD;
        this.b = danmaku;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC1601960rgF<T> interfaceC1601960rgF = this.a.LIZ.LJII;
        if (interfaceC1601960rgF != 0) {
            interfaceC1601960rgF.LIZ(this.b);
        }
        InterfaceC1602090rgS interfaceC1602090rgS = this.a.LIZ.LIZ;
        if (interfaceC1602090rgS != null) {
            interfaceC1602090rgS.ia(new Runnable() { // from class: X.0rgB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RenderEntity renderEntity = this.a.b.LIZJ;
                    if (renderEntity == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("renderEntity");
                    }
                    renderEntity.getClass();
                    renderEntity.LJI(EntityState.WaitDestroy);
                }
            });
        }
    }
}
