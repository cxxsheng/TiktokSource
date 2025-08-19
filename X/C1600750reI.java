package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.interactivity.api.seek.EpisodeInteractivityTracer;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS32S0010000_22;

/* renamed from: X.0reI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1600750reI extends RoomRecyclableWidget {
    public final C1600760reJ a = new InterfaceC902620ZMj() { // from class: X.0reJ
        @Override // X.InterfaceC902620ZMj
        public final void LJFF(long j) {
        }

        @Override // X.InterfaceC902620ZMj
        public final void LIZJ(long j) {
            C2398511IoA c2398511IoA;
            if (C902570ZMe.LIZ(this.LIZ.dataCenter) && (c2398511IoA = this.LIZ.b) != null) {
                c2398511IoA.LIZ();
            }
        }

        @Override // X.InterfaceC902620ZMj
        public final void LIZ(long j) {
            C2398511IoA c2398511IoA;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("first show play resume, time point: ");
            sb.append(j);
            EpisodeInteractivityTracer.LIZJ(StringBuilderCache.release(sb));
            if (C902570ZMe.LIZ(this.LIZ.dataCenter) && (c2398511IoA = this.LIZ.b) != null) {
                c2398511IoA.LIZ();
            }
        }

        @Override // X.InterfaceC902620ZMj
        public final void LIZIZ(long j) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("first show play pause, try stop, time point: ");
            sb.append(j);
            EpisodeInteractivityTracer.LIZJ(StringBuilderCache.release(sb));
            C2398511IoA c2398511IoA = this.LIZ.b;
            if (c2398511IoA != null) {
                c2398511IoA.LIZIZ.transition(new C2398581IoH(false), null);
            }
        }

        @Override // X.InterfaceC902620ZMj
        public final void LIZLLL(long j) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("first show seek start, try stop, time point: ");
            sb.append(j);
            EpisodeInteractivityTracer.LIZJ(StringBuilderCache.release(sb));
            C2398511IoA c2398511IoA = this.LIZ.b;
            if (c2398511IoA != null) {
                c2398511IoA.LIZIZ.transition(new C2398581IoH(true), null);
            }
        }

        @Override // X.InterfaceC902620ZMj
        public final void LJI(long j) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("first show back to latest, try stop, time point: ");
            sb.append(j);
            EpisodeInteractivityTracer.LIZJ(StringBuilderCache.release(sb));
            C2398511IoA c2398511IoA = this.LIZ.b;
            if (c2398511IoA != null) {
                c2398511IoA.LIZIZ.transition(new C2398581IoH(true), null);
            }
        }

        @Override // X.InterfaceC902620ZMj
        public final void LJII(boolean z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on message fetch mode switch, seek: ");
            sb.append(z);
            EpisodeInteractivityTracer.LIZJ(StringBuilderCache.release(sb));
            if (z && C902570ZMe.LIZJ(this.LIZ.dataCenter)) {
                C2398511IoA c2398511IoA = this.LIZ.b;
                if (c2398511IoA != null) {
                    c2398511IoA.LIZ();
                    return;
                }
                return;
            }
            C2398511IoA c2398511IoA2 = this.LIZ.b;
            if (c2398511IoA2 == null) {
                return;
            }
            c2398511IoA2.LIZIZ.transition(new C2398581IoH(true), null);
        }

        @Override // X.InterfaceC902620ZMj
        public final void LJ(long j) {
            C2398511IoA c2398511IoA;
            InterfaceC1702406ep<IMessageManager> interfaceC1702406epJm1;
            IMessageManager value;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("first show play success, try start, time point: ");
            sb.append(j);
            EpisodeInteractivityTracer.LIZJ(StringBuilderCache.release(sb));
            C1600750reI c1600750reI = this.LIZ;
            c1600750reI.getClass();
            long j2 = 1000 * j;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((j * 1000) + j2);
            sb2.append('_');
            sb2.append(j2 + ((j + 1) * 1000));
            String strRelease = StringBuilderCache.release(sb2);
            RoomContext roomContext = c1600750reI.getRoomContext();
            if (roomContext != null && (interfaceC1702406epJm1 = roomContext.Jm1()) != null && (value = interfaceC1702406epJm1.getValue()) != null) {
                C1601010rei.LIZ(value, strRelease);
            }
            if (C902570ZMe.LIZ(this.LIZ.dataCenter) && (c2398511IoA = this.LIZ.b) != null) {
                c2398511IoA.LIZ();
            }
        }
    };
    public C2398511IoA b;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.b = null;
        EpisodeInteractivityTracer.LIZJ("unregister first show listener");
        C07YZ.LIZIZ(this.a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0reh] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        this.b = new C2398511IoA(new InterfaceC2398521IoB() { // from class: X.0reh
            @Override // X.InterfaceC2398521IoB
            public final void start() {
                InterfaceC1702406ep<IMessageManager> interfaceC1702406epJm1;
                RoomContext roomContext = this.LIZ.getRoomContext();
                if (roomContext != null && (interfaceC1702406epJm1 = roomContext.Jm1()) != null) {
                    interfaceC1702406epJm1.LIZ(AFLambdaS388S0000000_30.get$arr$(315));
                }
            }

            @Override // X.InterfaceC2398521IoB
            public final void stop(boolean z) {
                InterfaceC1702406ep<IMessageManager> interfaceC1702406epJm1;
                RoomContext roomContext = this.LIZ.getRoomContext();
                if (roomContext != null && (interfaceC1702406epJm1 = roomContext.Jm1()) != null) {
                    interfaceC1702406epJm1.LIZ(new ALambdaS32S0010000_22(z, 2));
                }
            }
        });
        RoomContext roomContext = getRoomContext();
        if (roomContext != null && roomContext.x0()) {
            EpisodeInteractivityTracer.LIZJ("register first show listener");
            C07YZ.LIZ(this.a);
        }
    }
}
