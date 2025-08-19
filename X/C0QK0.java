package X;

import android.view.SurfaceView;
import com.bytedance.android.live.broadcast.monitor.LiveBroadcastBaseMonitor;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.setting.NewShellFragmentConfig;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QK0, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QK0 extends C0PM3 implements C0QJP {
    public final C0QK6 a;
    public final C0QK2 b;
    public final LiveMode c;

    @Override // X.C0QJP
    public final void onDestroy() {
    }

    @Override // X.C0PM3, X.InterfaceC631080OiN
    public final void onStreamStart() {
        InterfaceC638270Oty interfaceC638270OtyLJ;
        ALogger.i("LiveBroadcastFunctionBridge", "StreamCallback onStreamStart");
        LiveBroadcastBaseMonitor.LIZIZ(this.c, "stream_started", this.b.ti());
        if (NewShellFragmentConfig.LIZ()) {
            C0QK6 c0qk6 = this.a;
            if (c0qk6 == null) {
                interfaceC638270OtyLJ = null;
            } else {
                interfaceC638270OtyLJ = c0qk6.LJ(InterfaceC672660QJx.class, this);
            }
            InterfaceC672660QJx interfaceC672660QJx = (InterfaceC672660QJx) interfaceC638270OtyLJ;
            if (interfaceC672660QJx != null) {
                interfaceC672660QJx.onSurfaceRenderReady();
                return;
            }
            return;
        }
        this.b.onSurfaceRenderReady();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0057  */
    @Override // X.C0PM3, X.InterfaceC631080OiN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onReconnect() {
        /*
            r6 = this;
            boolean r0 = com.bytedance.android.livesdk.config.setting.NewShellFragmentConfig.LIZ()
            r5 = 0
            r2 = 0
            if (r0 == 0) goto L8a
            X.0QK6 r1 = r6.a
            if (r1 != 0) goto L83
            r0 = r5
        Ld:
            X.0QJx r0 = (X.InterfaceC672660QJx) r0
            if (r0 == 0) goto L14
            r0.onLiveStreamPushKbps(r2)
        L14:
            boolean r0 = com.bytedance.android.livesdk.config.setting.NewShellFragmentConfig.LIZ()
            r4 = 0
            if (r0 == 0) goto L7c
            X.0QK6 r1 = r6.a
            if (r1 != 0) goto L75
            r0 = r5
        L20:
            X.0QJx r0 = (X.InterfaceC672660QJx) r0
            if (r0 == 0) goto L2a
            boolean r0 = r0.LJJJIL()
        L28:
            if (r0 != 0) goto L74
        L2a:
            X.06GQ r0 = X.C06GQ.LIZ
            java.lang.Object r0 = r0.getValue()
            X.0ngb r0 = (X.C1448420ngb) r0
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto L57
            X.04YG r3 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r1 = 0
            r0 = 3
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r3, r5, r1, r0)
            if (r0 == 0) goto L57
            X.04Zy r0 = r0.po1()
            if (r0 == 0) goto L57
            java.lang.Object r0 = r0.getValue()
            X.0BVO r0 = (X.C0BVO) r0
            if (r0 == 0) goto L57
            boolean r0 = r0.isEngineOn()
            if (r0 != 0) goto L5d
        L57:
            r0 = 2131862527(0x7f11a3ff, float:1.9358958E38)
            X.C1422740n1B.LIZ(r0)
        L5d:
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.lang.String r1 = "error_type"
            java.lang.String r0 = "1"
            r3.put(r1, r0)
            com.bytedance.android.livesdk.log.ILiveLogger r2 = X.C2359291HGy.LIZLLL()
            java.lang.String r1 = "livesdk_anchor_network_error"
            java.lang.Object[] r0 = new java.lang.Object[r4]
            r2.sendLog(r1, r3, r0)
        L74:
            return
        L75:
            java.lang.Class<X.0QJx> r0 = X.InterfaceC672660QJx.class
            X.0Oty r0 = r1.LJ(r0, r6)
            goto L20
        L7c:
            X.0QK2 r0 = r6.b
            boolean r0 = r0.LJJJIL()
            goto L28
        L83:
            java.lang.Class<X.0QJx> r0 = X.InterfaceC672660QJx.class
            X.0Oty r0 = r1.LJ(r0, r6)
            goto Ld
        L8a:
            X.0QK2 r0 = r6.b
            r0.onLiveStreamPushKbps(r2)
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0QK0.onReconnect():void");
    }

    @Override // X.C0QJP
    public final void LIZIZ(SurfaceView view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.C0QJP
    public final void LJJLIIIJJIZ(C0PH9 roomDelegate) {
        Intrinsics.checkNotNullParameter(roomDelegate, "roomDelegate");
    }

    @Override // X.C0QJP
    public final void LIZ(InterfaceC639050OvE controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        controller.LJIIJ(this);
    }

    @Override // X.C0PM3, X.InterfaceC631080OiN
    public final void onInfo(float f) {
        InterfaceC638270Oty interfaceC638270OtyLJ;
        if (NewShellFragmentConfig.LIZ()) {
            C0QK6 c0qk6 = this.a;
            if (c0qk6 == null) {
                interfaceC638270OtyLJ = null;
            } else {
                interfaceC638270OtyLJ = c0qk6.LJ(InterfaceC672660QJx.class, this);
            }
            InterfaceC672660QJx interfaceC672660QJx = (InterfaceC672660QJx) interfaceC638270OtyLJ;
            if (interfaceC672660QJx != null) {
                interfaceC672660QJx.onLiveStreamPushKbps(f);
                return;
            }
            return;
        }
        this.b.onLiveStreamPushKbps(f);
    }

    public C0QK0(C0QK6 scene, C0QK2 mBroadcastShellFragment, LiveMode liveMode) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(mBroadcastShellFragment, "mBroadcastShellFragment");
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        this.a = scene;
        this.b = mBroadcastShellFragment;
        this.c = liveMode;
    }

    @Override // X.C0PM3, X.InterfaceC631080OiN
    public final void onStreamEndWithReason(int i, C0QJA c0qja, int i2, String str, int i3) {
        InterfaceC638270Oty interfaceC638270OtyLJ;
        if (i > 0) {
            if (NewShellFragmentConfig.LIZ()) {
                C0QK6 c0qk6 = this.a;
                InterfaceC638270Oty interfaceC638270OtyLJ2 = null;
                if (c0qk6 == null) {
                    interfaceC638270OtyLJ = null;
                } else {
                    interfaceC638270OtyLJ = c0qk6.LJ(InterfaceC672660QJx.class, this);
                }
                InterfaceC672660QJx interfaceC672660QJx = (InterfaceC672660QJx) interfaceC638270OtyLJ;
                if (interfaceC672660QJx != null) {
                    interfaceC672660QJx.LJJIIZI(i3);
                }
                C0QK6 c0qk62 = this.a;
                if (c0qk62 != null) {
                    interfaceC638270OtyLJ2 = c0qk62.LJ(InterfaceC672660QJx.class, this);
                }
                InterfaceC672660QJx interfaceC672660QJx2 = (InterfaceC672660QJx) interfaceC638270OtyLJ2;
                if (interfaceC672660QJx2 != null) {
                    interfaceC672660QJx2.LJJJJIZL(i3);
                    return;
                }
                return;
            }
            this.b.LJJIIZI(i3);
            this.b.LJJJJIZL(i3);
        }
    }
}
