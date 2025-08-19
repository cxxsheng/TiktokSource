package X;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0Ahq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C274030Ahq implements InterfaceC272480AfL {
    public final C274040Ahr a;
    public final C271890AeO b;
    public final C1161304Zk c;
    public RunnableC274010Aho d;
    public final TransmitHandler e;
    public final Boolean f;

    @Override // X.InterfaceC272480AfL
    public final void BS0(Long l) {
    }

    @Override // X.InterfaceC272480AfL
    public final void Vj0() {
    }

    @Override // X.InterfaceC272480AfL
    public final void iA() {
    }

    @Override // X.InterfaceC272480AfL
    public final void kO0() {
    }

    @Override // X.InterfaceC272480AfL
    public final void pF() {
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.InterfaceC272480AfL
    public final void Td() {
        C274040Ahr c274040Ahr;
        InterfaceC275220Ajl interfaceC275220Ajl;
        InterfaceC275220Ajl realAction;
        InterfaceC275220Ajl interfaceC275220Ajl2;
        InterfaceC275220Ajl realAction2;
        InterfaceC275220Ajl interfaceC275220Ajl3;
        InterfaceC275220Ajl realAction3;
        ILivePlatformPlayer iLivePlatformPlayerRoomPlayerContext;
        ILivePlayerClient iLivePlayerClientPlayer;
        C274040Ahr c274040Ahr2 = this.a;
        if ((c274040Ahr2 == null || (interfaceC275220Ajl3 = c274040Ahr2.LIZJ) == null || (realAction3 = interfaceC275220Ajl3.getRealAction()) == null || (iLivePlatformPlayerRoomPlayerContext = realAction3.roomPlayerContext()) == null || (iLivePlayerClientPlayer = iLivePlatformPlayerRoomPlayerContext.player()) == null || !iLivePlayerClientPlayer.isPrePrepare()) && (c274040Ahr = this.a) != null && (interfaceC275220Ajl = c274040Ahr.LIZJ) != null && (realAction = interfaceC275220Ajl.getRealAction()) != null) {
            realAction.stopPlayerForNextRoomPrePullStream();
        }
        C274040Ahr c274040Ahr3 = this.a;
        if (c274040Ahr3 != null && (interfaceC275220Ajl2 = c274040Ahr3.LIZJ) != null && (realAction2 = interfaceC275220Ajl2.getRealAction()) != null) {
            realAction2.detachSurfaceView();
        }
    }

    @Override // X.InterfaceC272480AfL
    public final void prePrepare(String str) {
        InterfaceC275220Ajl interfaceC275220Ajl;
        InterfaceC275220Ajl realAction;
        C274040Ahr c274040Ahr = this.a;
        if (c274040Ahr != null && (interfaceC275220Ajl = c274040Ahr.LIZJ) != null && (realAction = interfaceC275220Ajl.getRealAction()) != null) {
            realAction.prePrepare(str);
        }
    }

    @Override // X.InterfaceC272480AfL
    public final void stopRoom(String str) {
        InterfaceC275220Ajl interfaceC275220Ajl;
        if (this.f.booleanValue()) {
            QmiHandler.removeCallbacksAndMessages2(this.e, null);
        }
        C274040Ahr c274040Ahr = this.a;
        if (c274040Ahr != null && (interfaceC275220Ajl = c274040Ahr.LIZJ) != null) {
            interfaceC275220Ajl.stopRoom(str);
        }
    }

    @Override // X.InterfaceC272480AfL
    public final void updateRoomSession(long j) {
        InterfaceC275220Ajl interfaceC275220Ajl;
        InterfaceC275220Ajl realAction;
        C274040Ahr c274040Ahr = this.a;
        if (c274040Ahr != null && (interfaceC275220Ajl = c274040Ahr.LIZJ) != null && (realAction = interfaceC275220Ajl.getRealAction()) != null) {
            realAction.updateRoomSession(j);
        }
    }

    @Override // X.InterfaceC272480AfL
    public final void updateStartTimeForLog(long j) {
        InterfaceC275220Ajl interfaceC275220Ajl;
        InterfaceC275220Ajl realAction;
        C274040Ahr c274040Ahr = this.a;
        if (c274040Ahr != null && (interfaceC275220Ajl = c274040Ahr.LIZJ) != null && (realAction = interfaceC275220Ajl.getRealAction()) != null) {
            realAction.updateStartTimeForLog(j);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005c A[PHI: r3
      0x005c: PHI (r3v2 java.lang.String) = (r3v0 java.lang.String), (r3v3 java.lang.String) binds: [B:11:0x0016, B:9:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC272480AfL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V4(java.lang.String r7, boolean r8) {
        /*
            r6 = this;
            if (r8 == 0) goto L41
            X.04Zk r0 = r6.c
            r5 = 0
            if (r0 == 0) goto L61
            android.os.Bundle r1 = r0.LJIILJJIL
        L9:
            java.lang.String r4 = ""
            if (r1 == 0) goto L15
            java.lang.String r0 = "live.intent.extra.ENTER_LIVE_SOURCE"
            java.lang.String r3 = r1.getString(r0)
            if (r3 != 0) goto L5c
        L15:
            r3 = r4
            if (r1 != 0) goto L5c
            r2 = r5
        L19:
            X.C271640Adz.LIZ(r1)
            X.04Zk r1 = r6.c
            X.0AeO r0 = r6.b
            X.C271450Adg.LIZ(r1, r5, r0, r3, r2)
            com.bytedance.android.livesdk.log.ILiveLogger r1 = X.C2359291HGy.LIZLLL()
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            com.bytedance.android.livesdk.log.filter.ILiveLogFilter r1 = r1.getFilter(r0)
            if (r1 == 0) goto L34
            java.lang.String r0 = "action_type"
            r1.put(r0, r7)
        L34:
            X.0AeO r0 = r6.b
            if (r0 == 0) goto L41
            X.0Ady r0 = r0.LJFF
            if (r0 == 0) goto L41
            if (r7 != 0) goto L3f
            r7 = r4
        L3f:
            r0.LJI = r7
        L41:
            java.lang.Boolean r0 = r6.f
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L54
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = r6.e
            X.0Ahp r0 = new X.0Ahp
            r0.<init>()
            r1.post(r0)
        L53:
            return
        L54:
            X.0Aho r0 = r6.d
            if (r0 == 0) goto L53
            r0.run()
            return
        L5c:
            android.os.Bundle r2 = com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt.getEnterLiveExtra(r1)
            goto L19
        L61:
            r1 = r5
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C274030Ahq.V4(java.lang.String, boolean):void");
    }

    @Override // X.InterfaceC272480AfL
    public final void prePullStream(boolean z, String str) {
        InterfaceC275220Ajl interfaceC275220Ajl;
        InterfaceC275220Ajl realAction;
        InterfaceC275220Ajl interfaceC275220Ajl2;
        InterfaceC275220Ajl realAction2;
        InterfaceC275220Ajl interfaceC275220Ajl3;
        InterfaceC275220Ajl realAction3;
        ILivePlatformPlayer iLivePlatformPlayerRoomPlayerContext;
        ILivePlayerClient iLivePlayerClientPlayer;
        InterfaceC275220Ajl interfaceC275220Ajl4;
        InterfaceC275220Ajl realAction4;
        C274040Ahr c274040Ahr = this.a;
        if (c274040Ahr != null && (interfaceC275220Ajl4 = c274040Ahr.LIZJ) != null && (realAction4 = interfaceC275220Ajl4.getRealAction()) != null) {
            realAction4.attachSurfaceView();
        }
        C274040Ahr c274040Ahr2 = this.a;
        if (c274040Ahr2 != null && (interfaceC275220Ajl3 = c274040Ahr2.LIZJ) != null && (realAction3 = interfaceC275220Ajl3.getRealAction()) != null && (iLivePlatformPlayerRoomPlayerContext = realAction3.roomPlayerContext()) != null && (iLivePlayerClientPlayer = iLivePlatformPlayerRoomPlayerContext.player()) != null && iLivePlayerClientPlayer.isPlaying()) {
            return;
        }
        C274040Ahr c274040Ahr3 = this.a;
        if (c274040Ahr3 != null && (interfaceC275220Ajl2 = c274040Ahr3.LIZJ) != null && (realAction2 = interfaceC275220Ajl2.getRealAction()) != null) {
            realAction2.showPlayerBackground("prePull stream");
        }
        C274040Ahr c274040Ahr4 = this.a;
        if (c274040Ahr4 == null || (interfaceC275220Ajl = c274040Ahr4.LIZJ) == null || (realAction = interfaceC275220Ajl.getRealAction()) == null) {
            return;
        }
        realAction.prePullStream(false, "detail_scroll");
    }

    public C274030Ahq(C274040Ahr c274040Ahr, C271890AeO c271890AeO, C1161304Zk c1161304Zk) {
        this.a = c274040Ahr;
        this.b = c271890AeO;
        this.c = c1161304Zk;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SingleRoomLoadService_<init>_mHandler");
        this.e = transmitHandler;
        this.f = LiveInfraSettingKeys.LIVE_EXTERNAL_START_ROOM_POST.getValue();
    }

    @Override // X.InterfaceC272480AfL
    public final void Mj1(long j, Bundle bundle, C272950Ag6 c272950Ag6, String str, String str2) {
        this.d = new RunnableC274010Aho(this, bundle, c272950Ag6, str, str2);
    }
}
