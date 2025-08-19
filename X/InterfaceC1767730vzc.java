package X;

import android.os.Bundle;
import android.os.Handler;
import com.bytedance.bpea.basics.Cert;
import com.ss.android.ttvecamera.TECameraFrame;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.android.ttvecamera.TEFocusSettings;
import com.ss.android.ttvecamera.TEFrameRateRange;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ttvecamera.cameraalgorithm.TECameraAlgorithmParam;
import com.ss.android.ttvecamera.provider.TECameraProviderManager;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0vzc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public interface InterfaceC1767730vzc {
    TECameraSettings LIZ();

    boolean LIZIZ();

    float LJ();

    void LJFF(int i);

    void LJI(int i);

    void LJII(int i);

    void LJIIIIZZ();

    int LJIIIZ();

    void LJIIJ(float f, InterfaceC1768770w1I interfaceC1768770w1I);

    void LJIIJJI(TEFocusSettings tEFocusSettings);

    void LJIIL();

    void LJIILIIL(TECameraProviderManager tECameraProviderManager);

    void LJIILJJIL(TECameraAlgorithmParam tECameraAlgorithmParam);

    int LJIILL();

    int LJIILLIIL(int i);

    void LJIIZILJ(Bundle bundle);

    void LJIJ(String str);

    void LJIJI(float f);

    TECameraFrame LJIJJ(TECameraFrame tECameraFrame);

    void LJIJJLI(float f);

    TECameraProviderManager LJIL();

    void LJJ();

    boolean LJJI();

    List<TEFrameSizei> LJJIFFI();

    int LJJII();

    float[] LJJIII();

    void LJJIIJ(int i);

    void LJJIIJZLJL(int i);

    void LJJIIZ();

    void LJJIIZI();

    void LJJIJ(int i);

    void LJJIJIIJI(int i, int i2, InterfaceC1768430w0k interfaceC1768430w0k);

    void LJJIJIIJIL();

    void LJJIJIL();

    void LJJIJL(Cert cert);

    boolean LJJIJLIJ();

    void LJJIL(InterfaceC1768170w0K interfaceC1768170w0K);

    boolean LJJIZ();

    void LJJJ();

    void LJJJI(InterfaceC1766640vxr interfaceC1766640vxr);

    void LJJJIL(int i);

    void LJJJJ(InterfaceC1767470vzC interfaceC1767470vzC);

    void LJJJJI(float f, InterfaceC1768770w1I interfaceC1768770w1I);

    void LJJJJIZL(long j);

    void LJJJJJ();

    void LJJJJJL(TECameraAlgorithmParam tECameraAlgorithmParam);

    void LJJJJL(C1767830vzm c1767830vzm);

    void LJJJJLI(boolean z);

    Bundle LJJJJLL(String str);

    void LJJJJZ(int i);

    TEFrameSizei LJJJJZI(float f, TEFrameSizei tEFrameSizei);

    void LJJJLIIL(InterfaceC1768770w1I interfaceC1768770w1I, boolean z);

    void LJJJLL(int i, int i2);

    void LJJJLZIJ(boolean z);

    JSONObject LJJJZ();

    int LJJL(TECameraSettings tECameraSettings, Object obj);

    float LJJLI();

    void LJJLIIIIJ(InterfaceC1768130w0G interfaceC1768130w0G, C1768190w0M c1768190w0M);

    boolean LJJLIIIJ(long j);

    void LJJLIIIJILLIZJL(C1767420vz7 c1767420vz7);

    void LJJLIIIJJI();

    int LJJLIIIJJIZ();

    boolean LJJLIIIJL();

    int[] LJJLIIIJLJLI();

    float[] LJJLIIIJLLLLLLLZ();

    void LJJLIIJ(boolean z);

    int[] LJJLIL();

    void LJJLJ();

    HashMap<String, Object> LJJLJLI();

    List<TEFrameSizei> LJJLL();

    void LJJZ(boolean z);

    void LJJZZI(TEFrameRateRange tEFrameRateRange);

    void LJJZZIII();

    int LJL();

    boolean LJLI();

    long[] LJLIIIL();

    int[] LJLIIL();

    void LJLIL(InterfaceC1768770w1I interfaceC1768770w1I);

    void LJLILLLLZI(boolean z);

    int close(Object obj);

    void destroy();

    long getAvgExpTime(boolean z);

    C632030Oju getCameraECInfo();

    int getCameraType();

    int getFrameRotation();

    Handler getHandler();

    int[] getPreviewFps();

    int i0();

    boolean setExposureCompensation(int i);

    void startCapture();

    void stopCapture();

    int stopRecording();
}
