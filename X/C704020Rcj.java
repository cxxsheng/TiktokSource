package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.VERecorder;

/* renamed from: X.0Rcj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C704020Rcj implements VERecorder.VERecorderLensCallback {
    public final /* synthetic */ boolean LIZ;
    public final /* synthetic */ C694510R5y LIZIZ;
    public final /* synthetic */ C703870RcU LIZJ;

    @Override // com.ss.android.vesdk.VERecorder.VERecorderLensCallback
    public final void onError(int i, int i2, String str) {
    }

    public C704020Rcj(C703870RcU c703870RcU, boolean z, C694510R5y c694510R5y) {
        this.LIZJ = c703870RcU;
        this.LIZ = z;
        this.LIZIZ = c694510R5y;
    }

    @Override // com.ss.android.vesdk.VERecorder.VERecorderLensCallback
    public final void onSuccess(int i, final float f, int i2) {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraLogicComponent detectLuma onSuccess: result = ");
        sb.append(f);
        sb.append(" flag = ");
        sb.append(i);
        sb.append(" isTakePhoto");
        sb.append(this.LIZ);
        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
        if (i != 27) {
            return;
        }
        HandlerC285110Azi handlerC285110Azi = this.LIZJ.T;
        final boolean z = this.LIZ;
        final C694510R5y c694510R5y = this.LIZIZ;
        handlerC285110Azi.post(new Runnable() { // from class: X.0Rcn
            @Override // java.lang.Runnable
            public final void run() {
                C704020Rcj c704020Rcj = this.a;
                float f2 = f;
                boolean z2 = z;
                C694510R5y c694510R5y2 = c694510R5y;
                boolean z3 = true;
                if (f2 == 0.0f) {
                    C703870RcU c703870RcU = c704020Rcj.LIZJ;
                    if (c703870RcU.getCameraFacing() == 1) {
                        c703870RcU.n8();
                    } else {
                        c703870RcU.NM0(2);
                    }
                } else {
                    c704020Rcj.getClass();
                }
                if (z2) {
                    if (f2 != 0.0f) {
                        z3 = false;
                    }
                    c694510R5y2.LJI(new C693820R3h(LiveAudienceAvatarConfig.DEFAULT, z3));
                }
            }
        });
    }

    @Override // com.ss.android.vesdk.VERecorder.VERecorderLensCallback
    public final void onInfo(int i, int i2, int i3, String str) {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraLogicComponent detectLuma onInfo: msg = ");
        sb.append(str);
        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
    }
}
