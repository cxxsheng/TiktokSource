package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttvecamera.TECameraServer;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.android.ttvecamera.systemresmanager.TESystemResManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0vzd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class RunnableC1767740vzd implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ InterfaceC1768430w0k a;
    public final /* synthetic */ TECameraServer b;

    @Override // java.lang.Runnable
    public final void run() {
        C1766350vxO.LIZLLL("TECameraServer", "takePicture");
        synchronized (this.b.mStateLock) {
            C1767830vzm c1767830vzm = new C1767830vzm(this);
            if (this.b.mCurrentCameraState != 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Can not takePicture on state : ");
                sb.append(this.b.mCurrentCameraState);
                String strRelease = StringBuilderCache.release(sb);
                this.b.mCameraObserver.onError(-105, strRelease);
                C1766350vxO.LIZIZ("TECameraServer", strRelease);
                c1767830vzm.LIZ(new Exception(strRelease));
                return;
            }
            TECameraServer tECameraServer = this.b;
            TECameraSettings tECameraSettings = tECameraServer.mCameraSettings;
            if (tECameraSettings.C3 && tECameraSettings.b != 2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Not support takePicture on camera type=");
                sb2.append(this.b.mCameraSettings.b);
                String strRelease2 = StringBuilderCache.release(sb2);
                InterfaceC1768430w0k interfaceC1768430w0k = this.a;
                if (interfaceC1768430w0k != null) {
                    interfaceC1768430w0k.LIZ(new Exception(strRelease2));
                }
                return;
            }
            if (tECameraSettings.b == 1) {
                tECameraServer.updateCameraState(2);
            }
            TECameraServer tECameraServer2 = this.b;
            if (tECameraServer2.mEnableVBoost) {
                tECameraServer2.mSystemResManager.LIZ(new C1762800vrf(TESystemResManager.ActionType.BOOST_CPU, tECameraServer2.mVBoostTimeoutMS));
            }
            if (this.b.mCameraInstance != null) {
                this.b.mCameraInstance.LJJJJL(c1767830vzm);
            }
        }
    }

    public RunnableC1767740vzd(TECameraServer tECameraServer, InterfaceC1768430w0k interfaceC1768430w0k) {
        this.b = tECameraServer;
        this.a = interfaceC1768430w0k;
    }
}
