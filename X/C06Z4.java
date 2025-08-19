package X;

import com.bytedance.android.livehostapi.business.IHostLiveByteCast;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceImpl;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIManager;
import com.bytedance.android.livesdk.chatroom.progressbar.IProgressCastService;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.06Z4, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06Z4 implements IProgressCastService {
    @Override // com.bytedance.android.livesdk.chatroom.progressbar.IProgressCastService
    public final InterfaceC1715406gv getProgressCastStreamShiftService() {
        return new InterfaceC1715406gv() { // from class: X.06pR
            public final C1768106pQ LIZ;

            @Override // X.InterfaceC1715406gv
            public final InterfaceC1162204Zt<C1715306gu> LIZIZ() {
                return this.LIZ.Zk1();
            }

            @Override // X.InterfaceC1715406gv
            public final InterfaceC1162204Zt<Boolean> LIZJ() {
                return this.LIZ.dl1();
            }

            @Override // X.InterfaceC1715406gv
            public final InterfaceC1162204Zt<Boolean> LIZLLL() {
                return this.LIZ.cl1();
            }

            @Override // X.InterfaceC1715406gv
            public final InterfaceC1162204Zt<Long> getCurrentTime() {
                return this.LIZ.al1();
            }

            {
                String str = LiveByteCastUIManager.LIZ;
                this.LIZ = LiveByteCastUIManager.LJI;
            }

            @Override // X.InterfaceC1715406gv
            public final InterfaceC1162204Zt<Long> E() {
                C1768106pQ c1768106pQ = this.LIZ;
                return (InterfaceC1162204Zt) c1768106pQ.h.LIZ(c1768106pQ, C1768106pQ.f1224m[1]);
            }

            @Override // X.InterfaceC1715406gv
            public final InterfaceC1162204Zt<Long> LIZ() {
                C1768106pQ c1768106pQ = this.LIZ;
                return (InterfaceC1162204Zt) c1768106pQ.i.LIZ(c1768106pQ, C1768106pQ.f1224m[2]);
            }
        };
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.IProgressCastService
    public final void liveGoRealTime() {
        IHostLiveByteCast iHostLiveByteCastLJIIIIZZ = LiveByteCastUIManager.LJIIIIZZ();
        if (iHostLiveByteCastLJIIIIZZ != null) {
            iHostLiveByteCastLJIIIIZZ.liveGoRealTime();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.IProgressCastService
    public final void pause() {
        ILiveCastSourceImpl castSourceImpl;
        IHostLiveByteCast iHostLiveByteCastLJIIIIZZ = LiveByteCastUIManager.LJIIIIZZ();
        if (iHostLiveByteCastLJIIIIZZ != null && (castSourceImpl = iHostLiveByteCastLJIIIIZZ.getCastSourceImpl()) != null) {
            castSourceImpl.pause();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.IProgressCastService
    public final void resume() {
        ILiveCastSourceImpl castSourceImpl;
        IHostLiveByteCast iHostLiveByteCastLJIIIIZZ = LiveByteCastUIManager.LJIIIIZZ();
        if (iHostLiveByteCastLJIIIIZZ != null && (castSourceImpl = iHostLiveByteCastLJIIIIZZ.getCastSourceImpl()) != null) {
            castSourceImpl.resume();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.IProgressCastService
    public final boolean isByteMatchCasting(DataCenter dataCenter) {
        LiveByteCastUIManager.LJIIIZ(dataCenter);
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.IProgressCastService
    public final InterfaceC1162204Zt<Boolean> castScreenMode(DataCenter dataCenter) {
        C1641006Nx.h.getClass();
        C1641006Nx c1641006NxLIZIZ = C06HH.LIZIZ(dataCenter);
        if (c1641006NxLIZIZ != null) {
            return c1641006NxLIZIZ.Zk1();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.IProgressCastService
    public final void seekTo(long j) {
        ILiveCastSourceImpl castSourceImpl;
        IHostLiveByteCast iHostLiveByteCastLJIIIIZZ = LiveByteCastUIManager.LJIIIIZZ();
        if (iHostLiveByteCastLJIIIIZZ != null && (castSourceImpl = iHostLiveByteCastLJIIIIZZ.getCastSourceImpl()) != null) {
            castSourceImpl.seekTo(j, true);
        }
    }
}
