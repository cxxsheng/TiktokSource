package X;

import android.os.Bundle;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttvecamera.TECameraServer;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.android.ttvecamera.cameraalgorithm.TECameraAlgorithmParam;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0vyt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1767280vyt {
    public TECameraSettings LIZ;
    public final InterfaceC1768100w0D LIZIZ;
    public final InterfaceC1766280vxH LIZJ;
    public InterfaceC628420Oe5 LIZLLL = null;
    public final Map<String, Bundle> LJ = new HashMap();

    public static int LIZLLL() {
        return TECameraServer.INSTANCE.getCameraState();
    }

    public final int LJIIIIZZ() {
        return TECameraServer.INSTANCE.start(this);
    }

    public final void LJIIIZ() {
        TECameraServer.INSTANCE.stop(this, false);
    }

    public static void LIZ(TECameraAlgorithmParam tECameraAlgorithmParam) {
        TECameraServer.INSTANCE.addCameraAlgorithm(tECameraAlgorithmParam);
    }

    public static void LJII(int i) {
        TECameraServer.INSTANCE.removeCameraAlgorithm(i);
    }

    public final int LIZIZ(C1767700vzZ c1767700vzZ) {
        return TECameraServer.INSTANCE.addCameraProvider(this, c1767700vzZ);
    }

    public final int LJ(InterfaceC629670Og6 interfaceC629670Og6) {
        return TECameraServer.INSTANCE.getISO(this, interfaceC629670Og6);
    }

    public static void LJI(InterfaceC1767530vzI interfaceC1767530vzI) {
        if (interfaceC1767530vzI == null) {
            C1767520vzH.LIZ = new C1767370vz2();
        } else {
            C1767520vzH.LIZ = interfaceC1767530vzI;
        }
    }

    public C1767280vyt(InterfaceC1768100w0D interfaceC1768100w0D) {
        this.LIZIZ = C1767390vz4.LIZ();
        this.LIZIZ = interfaceC1768100w0D;
    }

    public final int LIZJ(TECameraSettings tECameraSettings, Cert cert) {
        TECameraServer tECameraServer = TECameraServer.INSTANCE;
        tECameraServer.registerFpsConfigListener(null);
        tECameraServer.registerPreviewSizeListener(this.LIZLLL);
        int iConnect = tECameraServer.connect(this, this.LIZIZ, tECameraSettings, this.LIZJ, cert);
        if (iConnect == 0) {
            this.LIZ = tECameraSettings;
        }
        return iConnect;
    }

    public C1767280vyt(InterfaceC1768100w0D interfaceC1768100w0D, C1766270vxG c1766270vxG) {
        this.LIZIZ = C1767390vz4.LIZ();
        this.LIZIZ = interfaceC1768100w0D;
        this.LIZJ = c1766270vxG;
        synchronized (C1768300w0X.class) {
            C1768300w0X.LIZ = false;
        }
    }

    public static void LJFF(byte b, InterfaceC1766140vx3 interfaceC1766140vx3) {
        if (interfaceC1766140vx3 != null) {
            C1766350vxO.LIZJ = interfaceC1766140vx3;
        } else {
            C1766350vxO.LIZJ = new C1766360vxP();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VESDK");
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        C1766350vxO.LIZ = StringBuilderCache.release(sb);
        C1766350vxO.LIZIZ = b;
    }
}
