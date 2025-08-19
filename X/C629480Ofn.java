package X;

import android.os.Handler;
import com.bytedance.android.live.core.log.ALogger;
import com.ss.android.ttvecamera.TECameraServer;
import com.ss.android.ttvecamera.cameraalgorithm.TECameraAlgorithmParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ofn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C629480Ofn extends AbstractC629520Ofr {
    public final C1767280vyt LIZLLL;
    public final Handler LJ;

    @Override // X.AbstractC629520Ofr
    public final JSONObject LIZIZ() {
        return null;
    }

    @Override // X.AbstractC629520Ofr
    public final void LIZLLL() {
        this.LJ.post(new Runnable() { // from class: X.0Ofp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ALogger.i(this.a.LIZIZ, "stop LiveRhythmMotion");
                this.a.LIZLLL.getClass();
                C1767280vyt.LJII(8);
                this.a.LIZLLL.getClass();
                C1767280vyt.LJII(2);
                C629480Ofn c629480Ofn = this.a;
                InterfaceC629540Oft interfaceC629540Oft = c629480Ofn.LIZJ;
                if (interfaceC629540Oft != null) {
                    interfaceC629540Oft.onStopped(c629480Ofn.LIZ);
                }
            }
        });
    }

    @Override // X.AbstractC629520Ofr
    public final boolean LIZ(AbstractC629150OfG param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return param instanceof C628860Oen;
    }

    @Override // X.AbstractC629520Ofr
    public final void LIZJ(final AbstractC629150OfG param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LJ.post(new Runnable() { // from class: X.0Ofm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ALogger.i(this.a.LIZIZ, "startCameraRhythmAlgorithm");
                TECameraAlgorithmParam tECameraAlgorithmParam = new TECameraAlgorithmParam();
                tECameraAlgorithmParam.type = 2;
                TECameraAlgorithmParam tECameraAlgorithmParam2 = new TECameraAlgorithmParam();
                tECameraAlgorithmParam2.type = 8;
                this.a.LIZLLL.getClass();
                C1767280vyt.LIZ(tECameraAlgorithmParam);
                this.a.LIZLLL.getClass();
                C1767280vyt.LIZ(tECameraAlgorithmParam2);
                C1767280vyt c1767280vyt = this.a.LIZLLL;
                TECameraAlgorithmParam tECameraAlgorithmParamLIZ = param.LIZ();
                c1767280vyt.getClass();
                TECameraServer.INSTANCE.updateCameraAlgorithmParam(tECameraAlgorithmParamLIZ);
                C629480Ofn c629480Ofn = this.a;
                InterfaceC629540Oft interfaceC629540Oft = c629480Ofn.LIZJ;
                if (interfaceC629540Oft != null) {
                    interfaceC629540Oft.onStarted(c629480Ofn.LIZ);
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C629480Ofn(C1767280vyt capture, Handler handle, InterfaceC629540Oft interfaceC629540Oft) {
        super(1, "LiveRhythmicMotion", interfaceC629540Oft);
        Intrinsics.checkNotNullParameter(capture, "capture");
        Intrinsics.checkNotNullParameter(handle, "handle");
        this.LIZLLL = capture;
        this.LJ = handle;
    }
}
