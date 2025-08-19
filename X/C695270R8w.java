package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.vesdk.VEListener;

/* renamed from: X.0R8w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class C695270R8w implements VEListener.VECallListener {
    public final /* synthetic */ C695260R8v LIZ;
    public final /* synthetic */ C0R91 LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ String LIZLLL;
    public final /* synthetic */ int LJ;

    public /* synthetic */ C695270R8w(C695260R8v c695260R8v, C0R91 c0r91, String str, String str2, int i) {
        this.LIZ = c695260R8v;
        this.LIZIZ = c0r91;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = i;
    }

    @Override // com.ss.android.vesdk.VEListener.VECallListener
    public final void onDone(int i) {
        final C695260R8v c695260R8v = this.LIZ;
        final C0R91 c0r91 = this.LIZIZ;
        final String str = this.LIZJ;
        final String str2 = this.LIZLLL;
        final int i2 = this.LJ;
        c695260R8v.getClass();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CameraVideoRecorder$VideoConcatenationTask_lambda$releaseGPUResource$4");
        transmitHandler.post(new Runnable() { // from class: X.0R8y
            @Override // java.lang.Runnable
            public final void run() {
                C695260R8v c695260R8v2 = c695260R8v;
                c0r91.LIZ(i2, str, str2, c695260R8v2.LIZJ);
            }
        });
    }
}
