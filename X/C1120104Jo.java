package X;

import com.bytedance.android.livesdkapi.player.ISetSurfaceInterceptor;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Jo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1120104Jo {
    public static final C1130804Nr LIZLLL = new ISetSurfaceInterceptor() { // from class: X.04Nr
        @Override // com.bytedance.android.livesdkapi.player.ISetSurfaceInterceptor
        public final ISetSurfaceInterceptor.MODE LIZ(ILivePlayerClient client) {
            Intrinsics.checkNotNullParameter(client, "client");
            if (client.isPlaying() && Intrinsics.areEqual(client.getEventHub().getFirstFrame().getValue(), Boolean.TRUE)) {
                return ISetSurfaceInterceptor.MODE.ADD;
            }
            return ISetSurfaceInterceptor.MODE.DEFAULT;
        }
    };
    public final ILivePlayerClient LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;

    public C1120104Jo(ILivePlayerClient iLivePlayerClient) {
        this.LIZ = iLivePlayerClient;
    }

    public final void LIZ(boolean z) {
        this.LIZIZ = z;
        if (z) {
            ILivePlayerClient iLivePlayerClient = this.LIZ;
            if (iLivePlayerClient != null) {
                iLivePlayerClient.setSetSurfaceInterceptor(LIZLLL);
                return;
            }
            return;
        }
        ILivePlayerClient iLivePlayerClient2 = this.LIZ;
        if (iLivePlayerClient2 == null) {
            return;
        }
        iLivePlayerClient2.setSetSurfaceInterceptor(null);
    }

    public final void LIZIZ(boolean z) {
        this.LIZJ = z;
        if (z) {
            ILivePlayerClient iLivePlayerClient = this.LIZ;
            if (iLivePlayerClient != null) {
                iLivePlayerClient.setSetSurfaceInterceptor(LIZLLL);
                return;
            }
            return;
        }
        ILivePlayerClient iLivePlayerClient2 = this.LIZ;
        if (iLivePlayerClient2 == null) {
            return;
        }
        iLivePlayerClient2.setSetSurfaceInterceptor(null);
    }
}
