package X;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttvecamera.TECameraFrame;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.android.ttvecamera.TEFocusSettings;
import com.ss.android.ttvecamera.TEFrameRateRange;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ttvecamera.cameraalgorithm.TECameraAlgorithmInterface;
import com.ss.android.ttvecamera.cameraalgorithm.TECameraAlgorithmParam;
import com.ss.android.ttvecamera.cameracapabilitycollector.TECameraCapabilityCollector;
import com.ss.android.ttvecamera.provider.TECameraProviderManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0w11, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1768600w11 implements InterfaceC1767730vzc {
    public boolean LIZ;
    public TECameraSettings LIZIZ;
    public boolean LIZJ;
    public final InterfaceC1768760w1H LIZLLL;
    public final Handler LJ;
    public final Context LJFF;
    public int LJII;
    public int LJIIIIZZ;
    public float LJIIJJI;
    public final InterfaceC1766290vxI LJIILIIL;
    public Object LJIJ;
    public final TECameraCapabilityCollector LJIJI;
    public final JSONObject LJIJJ;
    public boolean LJIJJLI;
    public TECameraAlgorithmInterface LJIL;
    public long LJJ;
    public int LJJI;
    public long LJJIFFI;
    public boolean LJJII;
    public int LJJIII;
    public volatile boolean LJJIIJ;
    public final Object LJJIIJZLJL;
    public boolean LJJIIZ;
    public boolean LJJIIZI;
    public boolean LJJIJ;
    public long LJJIJIIJI;
    public final C1768630w14 LJJIJIIJIL;
    public final C1764120vtn LJJIJIL;
    public HashMap<TECameraSettings.TECameraPrivacyCertType, Cert> LJJIJL;
    public final RunnableC1768620w13 LJJIJLIJ;
    public TECameraProviderManager LJI = new TECameraProviderManager();
    public int LJIIIZ = -1;
    public int LJIIJ = -1;
    public int LJIIL = 0;
    public InterfaceC1768170w0K LJIILJJIL = null;
    public InterfaceC1768150w0I LJIILL = null;
    public final AtomicBoolean LJIILLIIL = new AtomicBoolean(false);
    public final Map<String, Bundle> LJIIZILJ = new HashMap();

    @Override // X.InterfaceC1767730vzc
    public abstract void LJI(int i);

    @Override // X.InterfaceC1767730vzc
    public abstract void LJIIJJI(TEFocusSettings tEFocusSettings);

    @Override // X.InterfaceC1767730vzc
    public final void LJIIL() {
        this.LJIILL = null;
    }

    @Override // X.InterfaceC1767730vzc
    public int LJIILL() {
        return -1;
    }

    @Override // X.InterfaceC1767730vzc
    public void LJIIZILJ(Bundle bundle) {
    }

    @Override // X.InterfaceC1767730vzc
    public void LJIJI(float f) {
    }

    @Override // X.InterfaceC1767730vzc
    public void LJIJJLI(float f) {
    }

    @Override // X.InterfaceC1767730vzc
    public int LJJII() {
        return -1;
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJIIJ(int i) {
    }

    @Override // X.InterfaceC1767730vzc
    public void LJJIIZ() {
    }

    @Override // X.InterfaceC1767730vzc
    public abstract void LJJIJIIJI(int i, int i2, InterfaceC1768430w0k interfaceC1768430w0k);

    @Override // X.InterfaceC1767730vzc
    public void LJJIJIIJIL() {
    }

    @Override // X.InterfaceC1767730vzc
    public void LJJIJL(Cert cert) {
    }

    @Override // X.InterfaceC1767730vzc
    public boolean LJJIJLIJ() {
        return false;
    }

    @Override // X.InterfaceC1767730vzc
    public void LJJJ() {
    }

    @Override // X.InterfaceC1767730vzc
    public abstract void LJJJJI(float f, InterfaceC1768770w1I interfaceC1768770w1I);

    @Override // X.InterfaceC1767730vzc
    public void LJJJJIZL(long j) {
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJJJJ() {
    }

    @Override // X.InterfaceC1767730vzc
    public abstract void LJJJJL(C1767830vzm c1767830vzm);

    @Override // X.InterfaceC1767730vzc
    public void LJJJJZ(int i) {
    }

    @Override // X.InterfaceC1767730vzc
    public abstract void LJJJLIIL(InterfaceC1768770w1I interfaceC1768770w1I, boolean z);

    @Override // X.InterfaceC1767730vzc
    public void LJJJLL(int i, int i2) {
    }

    @Override // X.InterfaceC1767730vzc
    public void LJJJLZIJ(boolean z) {
    }

    @Override // X.InterfaceC1767730vzc
    public JSONObject LJJJZ() {
        return null;
    }

    @Override // X.InterfaceC1767730vzc
    public float LJJLI() {
        return -1.0f;
    }

    @Override // X.InterfaceC1767730vzc
    public void LJJLJ() {
    }

    @Override // X.InterfaceC1767730vzc
    public void LJJZ(boolean z) {
    }

    @Override // X.InterfaceC1767730vzc
    public void LJJZZI(TEFrameRateRange tEFrameRateRange) {
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJZZIII() {
    }

    @Override // X.InterfaceC1767730vzc
    public int[] LJLIIL() {
        return null;
    }

    public abstract int LJLJL();

    public String LJLJLJ() {
        return null;
    }

    @Override // X.InterfaceC1767730vzc
    public abstract int getCameraType();

    @Override // X.InterfaceC1767730vzc
    public int[] getPreviewFps() {
        return null;
    }

    @Override // X.InterfaceC1767730vzc
    public int i0() {
        return -1;
    }

    @Override // X.InterfaceC1767730vzc
    public abstract void stopCapture();

    @Override // X.InterfaceC1767730vzc
    public int stopRecording() {
        return -1;
    }

    @Override // X.InterfaceC1767730vzc
    public final TECameraSettings LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1767730vzc
    public final float LJ() {
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC1767730vzc
    public final TECameraProviderManager LJIL() {
        return this.LJI;
    }

    @Override // X.InterfaceC1767730vzc
    public final int LJJLIIIJJIZ() {
        return this.LJIIL;
    }

    @Override // X.InterfaceC1767730vzc
    public final int LJL() {
        return this.LJII;
    }

    @Override // X.InterfaceC1767730vzc
    public final Handler getHandler() {
        return this.LJ;
    }

    @Override // X.InterfaceC1767730vzc
    public final HashMap<String, Object> LJJLJLI() {
        return this.LJJIJIL.LIZ();
    }

    @Override // X.InterfaceC1767730vzc
    public final C632030Oju getCameraECInfo() {
        return this.LIZIZ.M;
    }

    @Override // X.InterfaceC1767730vzc
    public boolean LIZIZ() {
        C632030Oju c632030Oju = this.LIZIZ.M;
        if (c632030Oju != null && c632030Oju.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1767730vzc
    public final int LJIIIZ() {
        C632030Oju c632030Oju = this.LIZIZ.M;
        if (c632030Oju != null) {
            return c632030Oju.LIZIZ;
        }
        return 0;
    }

    @Override // X.InterfaceC1767730vzc
    public List<TEFrameSizei> LJJIFFI() {
        C1766350vxO.LIZIZ("TECameraBase", "getSupportedPictureSizes error");
        return null;
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJIJIL() {
        int i = this.LJIIL;
        if (i > 0) {
            this.LJIIL = i - 1;
        }
    }

    @Override // X.InterfaceC1767730vzc
    public float[] LJJLIIIJLLLLLLLZ() {
        return new float[]{-1.0f, -1.0f};
    }

    @Override // X.InterfaceC1767730vzc
    public int[] LJJLIL() {
        return new int[]{-1, -1};
    }

    @Override // X.InterfaceC1767730vzc
    public List<TEFrameSizei> LJJLL() {
        C1766350vxO.LIZIZ("TECameraBase", "getSupportedPreviewSizes error");
        return null;
    }

    @Override // X.InterfaceC1767730vzc
    public final int getFrameRotation() {
        if (this.LJIILLIIL.getAndSet(false)) {
            LJLJL();
        }
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC1767730vzc
    public void startCapture() {
        this.LJJIIZ = false;
        this.LJJIIZI = false;
        this.LJJIJ = false;
        this.LJJIJIIJI = System.currentTimeMillis();
    }

    public final boolean LIZLLL() {
        TECameraSettings tECameraSettings = this.LIZIZ;
        int i = tECameraSettings.g2;
        if (i == 3) {
            return true;
        }
        if (i == 1) {
            if (tECameraSettings.d == 1) {
                return true;
            }
            return false;
        }
        if (i == 2 && tECameraSettings.d == 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1767730vzc
    public int[] LJJLIIIJLJLI() {
        TEFrameSizei tEFrameSizei = this.LIZIZ.w;
        return new int[]{tEFrameSizei.a, tEFrameSizei.b};
    }

    @Override // X.InterfaceC1767730vzc
    public long[] LJLIIIL() {
        return new long[]{-1, -1};
    }

    @Override // X.InterfaceC1767730vzc
    public void destroy() {
        TECameraAlgorithmInterface tECameraAlgorithmInterface = this.LJIL;
        if (tECameraAlgorithmInterface != null) {
            tECameraAlgorithmInterface.destroy();
        }
        TECameraProviderManager tECameraProviderManager = this.LJI;
        if (tECameraProviderManager != null) {
            tECameraProviderManager.LJI();
            C1766350vxO.LIZLLL("TECameraBase", "release provider");
        }
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJIIZI() {
        C1766350vxO.LIZLLL("TECameraBase", "releaseSurfaceTexture");
        synchronized (this.LJJIIJZLJL) {
            if (this.LJJIIJ) {
                C1766350vxO.LIZ("TECameraBase", "need releaseSurfaceTexture");
                this.LJJIIJ = false;
                AbstractC1768330w0a abstractC1768330w0a = this.LJI.LIZ;
                if (abstractC1768330w0a != null) {
                    abstractC1768330w0a.LJIJ();
                }
            }
        }
    }

    @Override // X.InterfaceC1767730vzc
    public void LJJLIIIJJI() {
        C1766350vxO.LIZLLL("TECameraBase", "updateSurface");
        TECameraProviderManager tECameraProviderManager = this.LJI;
        if (tECameraProviderManager != null && tECameraProviderManager.LIZLLL() != null) {
            if (C1767610vzQ.LIZ[this.LJI.LIZLLL().LJFF().ordinal()] != 1) {
                C1766350vxO.LJ("TECameraBase", "not support!");
                return;
            } else {
                this.LJI.LIZLLL().LJIJJ();
                return;
            }
        }
        C1766350vxO.LIZIZ("TECameraBase", "can not update provider");
    }

    public Bundle LJLJJL() {
        Bundle bundle;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ.b);
        sb.append("_");
        sb.append(this.LIZIZ.d);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("fillFeatures key = ");
        sb2.append(strRelease);
        C1766350vxO.LIZ("TECameraBase", StringBuilderCache.release(sb2));
        if (((HashMap) this.LJIIZILJ).containsKey(strRelease)) {
            bundle = (Bundle) ((HashMap) this.LJIIZILJ).get(strRelease);
            if (bundle != null) {
            }
            return bundle;
        }
        bundle = new Bundle();
        ((HashMap) this.LJIIZILJ).put(strRelease, bundle);
        bundle.putInt("facing", this.LIZIZ.d);
        return bundle;
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJIL(InterfaceC1768170w0K interfaceC1768170w0K) {
        this.LJIILJJIL = interfaceC1768170w0K;
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJIILIIL(TECameraProviderManager tECameraProviderManager) {
        if (this.LJI == null) {
            this.LJI = tECameraProviderManager;
        }
    }

    @Override // X.InterfaceC1767730vzc
    public final int LJIILLIIL(int i) {
        return getFrameRotation();
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJIIJZLJL(int i) {
        TECameraAlgorithmInterface tECameraAlgorithmInterface = this.LJIL;
        if (tECameraAlgorithmInterface != null) {
            tECameraAlgorithmInterface.removeCameraAlgorithm(i);
        }
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJJI(InterfaceC1766640vxr interfaceC1766640vxr) {
        TECameraAlgorithmInterface tECameraAlgorithmInterface = this.LJIL;
        if (tECameraAlgorithmInterface != null) {
            tECameraAlgorithmInterface.setLensCallback(interfaceC1766640vxr);
        }
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJJJJL(TECameraAlgorithmParam tECameraAlgorithmParam) {
        TECameraAlgorithmInterface tECameraAlgorithmInterface = this.LJIL;
        if (tECameraAlgorithmInterface != null) {
            tECameraAlgorithmInterface.updateCameraAlgorithmParam(tECameraAlgorithmParam);
        }
    }

    @Override // X.InterfaceC1767730vzc
    public final long getAvgExpTime(boolean z) {
        long j = this.LJJ;
        this.LJJII = z;
        return j;
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJFF(int i) {
        this.LJIIJ = i;
        this.LJIILLIIL.set(true);
    }

    @Override // X.InterfaceC1767730vzc
    public final TECameraFrame LJIJJ(TECameraFrame tECameraFrame) {
        TECameraAlgorithmInterface tECameraAlgorithmInterface = this.LJIL;
        if (tECameraAlgorithmInterface != null) {
            return tECameraAlgorithmInterface.processAlgorithm(tECameraFrame);
        }
        return null;
    }

    @Override // X.InterfaceC1767730vzc
    public final Bundle LJJJJLL(String str) {
        return (Bundle) ((HashMap) this.LJIIZILJ).get(str);
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJLIIIJILLIZJL(C1767420vz7 c1767420vz7) {
        if (c1767420vz7 != null && c1767420vz7.LIZ == 2) {
            this.LJIILLIIL.set(true);
        }
    }

    @Override // X.InterfaceC1767730vzc
    public int close(Object obj) {
        System.currentTimeMillis();
        C1766350vxO.LIZ("TECameraBase", "close...");
        return 0;
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJIILJJIL(TECameraAlgorithmParam tECameraAlgorithmParam) {
        if (this.LJIL == null) {
            TECameraAlgorithmInterface tECameraAlgorithmInterface = new TECameraAlgorithmInterface(this);
            this.LJIL = tECameraAlgorithmInterface;
            tECameraAlgorithmInterface.init();
        }
        this.LJIL.addCameraAlgorithm(tECameraAlgorithmParam);
    }

    @Override // X.InterfaceC1767730vzc
    public void LJJJIL(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene mode: ");
        sb.append(i);
        C1766350vxO.LIZLLL("TECameraBase", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJLIIJ(boolean z) {
        synchronized (this.LJJIIJZLJL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("needRelease is ");
            sb.append(z);
            C1766350vxO.LIZLLL("TECameraBase", StringBuilderCache.release(sb));
            this.LJJIIJ = z;
        }
    }

    public final Cert LJLJJLL(TECameraSettings.TECameraPrivacyCertType tECameraPrivacyCertType) {
        HashMap<TECameraSettings.TECameraPrivacyCertType, Cert> map = this.LJJIJL;
        if (map != null && !map.isEmpty() && this.LJJIJL.containsKey(tECameraPrivacyCertType)) {
            return this.LJJIJL.get(tECameraPrivacyCertType);
        }
        return null;
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJIJ(int i) {
        int i2 = this.LIZIZ.d;
        if (i2 != 7) {
            this.LJJIII++;
        }
        if (i2 != 7) {
            if (!this.LJJIIZ) {
                this.LJJIIZ = true;
                long jCurrentTimeMillis = System.currentTimeMillis() - this.LJJIJIIJI;
                InterfaceC1768760w1H interfaceC1768760w1H = this.LIZLLL;
                if (interfaceC1768760w1H != null) {
                    int i3 = (int) jCurrentTimeMillis;
                    interfaceC1768760w1H.LJIIIIZZ(3, i3, System.currentTimeMillis(), "Camera first frame captured");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("track for TET_CAMERA_FIRST_FRAME_CAPTURED timeStamp:");
                    sb.append(System.currentTimeMillis());
                    C1766350vxO.LIZLLL("TECameraBase", StringBuilderCache.release(sb));
                    interfaceC1768760w1H.LJI(3, i3, "Camera first frame captured", this);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Camera first frame captured，single camera, start preview cost time = ");
                sb2.append(jCurrentTimeMillis);
                C1766350vxO.LIZLLL("TECameraBase", StringBuilderCache.release(sb2));
                C1767520vzH.LIZ(jCurrentTimeMillis, "te_record_camera_preview_first_frame_cost");
                return;
            }
            if (i2 != 7) {
                return;
            }
        }
        if (i == 0) {
            if (this.LJJIIZI) {
                return;
            } else {
                this.LJJIIZI = true;
            }
        } else if (i != 1 || this.LJJIJ) {
            return;
        } else {
            this.LJJIJ = true;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - this.LJJIJIIJI;
        InterfaceC1768760w1H interfaceC1768760w1H2 = this.LIZLLL;
        if (interfaceC1768760w1H2 != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Camera first frame captured, multi camera, facing: ");
            sb3.append(i);
            interfaceC1768760w1H2.LJIIIIZZ(3, 0, System.currentTimeMillis(), StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("track for TET_CAMERA_FIRST_FRAME_CAPTURED timeStamp:");
            sb4.append(System.currentTimeMillis());
            C1766350vxO.LIZLLL("TECameraBase", StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("Camera first frame captured, multi camera, facing: ");
            sb5.append(i);
            interfaceC1768760w1H2.LJI(3, 0, StringBuilderCache.release(sb5), this);
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("Camera first frame captured，multi camera, facing = ");
        sb6.append(i);
        sb6.append(", start preview cost time = ");
        sb6.append(jCurrentTimeMillis2);
        C1766350vxO.LIZLLL("TECameraBase", StringBuilderCache.release(sb6));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("te_record_camera_preview_first_frame_cost_multi_");
        sb7.append(i);
        C1767520vzH.LIZ(jCurrentTimeMillis2, StringBuilderCache.release(sb7));
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("te_record_camera_preview_first_frame_cost_multi_");
        sb8.append(i);
        StringBuilderCache.release(sb8);
    }

    @Override // X.InterfaceC1767730vzc
    public void LJJLIIIIJ(InterfaceC1768130w0G interfaceC1768130w0G, C1768190w0M c1768190w0M) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unsupport capture burst, camera type:");
        sb.append(getCameraType());
        new UnsupportedOperationException(StringBuilderCache.release(sb));
        interfaceC1768130w0G.onError();
    }

    public static Exception LJLJJI(int i, Exception exc) {
        String message = exc.getMessage();
        if (message == null) {
            message = "Exception message";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(message);
        sb.append(", errorCode=");
        sb.append(i);
        return new Exception(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1767730vzc
    public int LJJL(TECameraSettings tECameraSettings, Object obj) {
        this.LJIIL = tECameraSettings.z;
        System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set start preview retry count: ");
        sb.append(this.LJIIL);
        C1766350vxO.LIZLLL("TECameraBase", StringBuilderCache.release(sb));
        this.LJJIJL = tECameraSettings.k4;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("set mCameraPrivacyCertMap: ");
        sb2.append(this.LJJIJL);
        C1766350vxO.LIZLLL("TECameraBase", StringBuilderCache.release(sb2));
        return 0;
    }

    public final void LJLJI(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkIfNeedCbCameraInfo type=");
        sb.append(i);
        sb.append(", msg=");
        sb.append(str);
        C1766350vxO.LIZ("TECameraBase", StringBuilderCache.release(sb));
        this.LIZLLL.LJI(i, 0, str, null);
    }

    public final void LIZJ(int i, int i2, String str) {
        InterfaceC1768760w1H interfaceC1768760w1H = this.LIZLLL;
        if (interfaceC1768760w1H != null) {
            interfaceC1768760w1H.LJIIIIZZ(i, i2, System.currentTimeMillis(), str);
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0w13] */
    public AbstractC1768600w11(Context context, InterfaceC1768760w1H interfaceC1768760w1H, Handler handler, InterfaceC1766290vxI interfaceC1766290vxI) {
        new HashMap();
        this.LJIJ = null;
        TECameraCapabilityCollector tECameraCapabilityCollector = new TECameraCapabilityCollector();
        this.LJIJI = tECameraCapabilityCollector;
        this.LJIJJ = new JSONObject();
        this.LJIJJLI = false;
        this.LJIL = null;
        this.LJJ = 0L;
        this.LJJI = 0;
        this.LJJIFFI = 0L;
        this.LJJII = false;
        this.LJJIII = 0;
        this.LJJIIJ = false;
        this.LJJIIJZLJL = new Object();
        this.LJJIIZ = false;
        this.LJJIIZI = false;
        this.LJJIJ = false;
        this.LJJIJIIJI = 0L;
        this.LJJIJIIJIL = new C1768630w14();
        this.LJJIJIL = new C1764120vtn();
        this.LJJIJL = null;
        this.LJJIJLIJ = new Runnable() { // from class: X.0w13
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                TECameraSettings tECameraSettings;
                AbstractC1768600w11 abstractC1768600w11 = this.a;
                C1768630w14 c1768630w14 = abstractC1768600w11.LJJIJIIJIL;
                if (c1768630w14 != null && (tECameraSettings = abstractC1768600w11.LIZIZ) != null && abstractC1768600w11.LJ != null) {
                    c1768630w14.LIZIZ = abstractC1768600w11.LJJ;
                    float f = abstractC1768600w11.LJJIII;
                    long j = tECameraSettings.mRuntimeInfoMonitorPeriod;
                    c1768630w14.LIZ = (f / j) * 1000.0f;
                    c1768630w14.LIZJ = abstractC1768600w11.LJJI;
                    c1768630w14.LIZLLL = (abstractC1768600w11.LJJIFFI / j) * 1000.0f;
                    c1768630w14.getClass();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("AvgFps", c1768630w14.LIZ);
                        jSONObject.put("avgExposureTime", c1768630w14.LIZIZ);
                        jSONObject.put("AvgISO", c1768630w14.LIZJ);
                        jSONObject.put("AvgCaptureResultFPS", c1768630w14.LIZLLL);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECameraResult$TECameraRuntimeInfo", "tjstr", "java/lang/Exception", ProfileManager.VERSION);
                        C1766350vxO.LIZJ("TECameraRuntimeInfo", "Catch exception! ", e);
                    }
                    C1767520vzH.LIZIZ("te_record_camera_runtime_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    AbstractC1768600w11 abstractC1768600w112 = this.a;
                    abstractC1768600w112.LJJIFFI = 0L;
                    abstractC1768600w112.LJJIII = 0;
                    abstractC1768600w112.LJJ = 0L;
                    abstractC1768600w112.LJJI = 0;
                    abstractC1768600w112.LJ.postDelayed(this, abstractC1768600w112.LIZIZ.mRuntimeInfoMonitorPeriod);
                }
            }
        };
        this.LJFF = context;
        this.LIZLLL = interfaceC1768760w1H;
        this.LJ = handler;
        this.LJIILIIL = interfaceC1766290vxI;
        C1768740w1F c1768740w1F = new C1768740w1F();
        if (!tECameraCapabilityCollector.LIZJ) {
            if (tECameraCapabilityCollector.LIZ == null) {
                tECameraCapabilityCollector.LIZ = new ArrayList();
            }
            if (tECameraCapabilityCollector.LIZIZ == null) {
                tECameraCapabilityCollector.LIZIZ = c1768740w1F;
            }
            tECameraCapabilityCollector.LIZJ = true;
        }
    }
}
