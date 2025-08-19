package X;

import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.ReplayMessageTracer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07SK, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07SK extends C07QI<C07SM> {
    public final C07SL d = new InterfaceC1744306la() { // from class: X.07SL
        @Override // X.InterfaceC1744306la
        public final void LIZJ(long j) {
        }

        @Override // X.InterfaceC1744306la
        public final void LJ(long j) {
        }

        @Override // X.InterfaceC1744306la
        public final void LIZ(long j) {
            ReplayMessageTracer.LIZIZ("video play resume, resume all danmaku");
            C07SM c07sm = (C07SM) this.LIZ.a;
            if (c07sm != null) {
                c07sm.LLJJJJJIL();
            }
        }

        @Override // X.InterfaceC1744306la
        public final void LIZIZ(long j) {
            ReplayMessageTracer.LIZIZ("video play pause, stop all danmaku");
            C07SM c07sm = (C07SM) this.LIZ.a;
            if (c07sm != null) {
                c07sm.vs0();
            }
        }

        @Override // X.InterfaceC1744306la
        public final void LIZLLL(long j) {
            ReplayMessageTracer.LIZIZ("video seek start, clear all danmaku");
            C07SM c07sm = (C07SM) this.LIZ.a;
            if (c07sm != null) {
                c07sm.LLLFFI();
            }
        }
    };

    @Override // X.C07QI
    public final void LJFF() {
        super.LJFF();
        ReplayMessageTracer.LIZIZ("unregister video progress listener");
        C07SL listener = this.d;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C07YZ.LIZLLL.remove(listener);
    }
}
