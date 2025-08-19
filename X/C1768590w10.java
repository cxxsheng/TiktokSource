package X;

import android.os.Bundle;
import android.os.Handler;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttvecamera.TECameraFrame;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.android.ttvecamera.TEFocusSettings;
import com.ss.android.ttvecamera.TEFrameRateRange;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ttvecamera.cameraalgorithm.TECameraAlgorithmParam;
import com.ss.android.ttvecamera.provider.TECameraProviderManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.0w10, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1768590w10 implements InterfaceC1767730vzc {
    public static int LJIILLIIL;
    public final InterfaceC1768760w1H LIZ;
    public final InterfaceC1766290vxI LIZIZ;
    public final List<AbstractC1768600w11> LIZJ;
    public final ConcurrentHashMap<AbstractC1768600w11, C1768640w15> LJFF;
    public TECameraSettings LJII;
    public TECameraProviderManager LJIIIIZZ;
    public Object LJIILL;
    public HashSet<AbstractC1768600w11> LIZLLL = new HashSet<>();
    public final HashSet<InterfaceC1767730vzc> LJ = new HashSet<>();
    public int LJI = 0;
    public boolean LJIIIZ = false;
    public boolean LJIIJ = false;
    public boolean LJIIJJI = true;
    public long LJIIL = 0;
    public long LJIILIIL = 0;
    public long LJIILJJIL = 0;

    @Override // X.InterfaceC1767730vzc
    public final TECameraSettings LIZ() {
        return null;
    }

    @Override // X.InterfaceC1767730vzc
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.InterfaceC1767730vzc
    public final float LJ() {
        return 0.0f;
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJFF(int i) {
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJII(int i) {
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJIIIIZZ() {
    }

    @Override // X.InterfaceC1767730vzc
    public final int LJIIIZ() {
        return 0;
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJIIJ(float f, InterfaceC1768770w1I interfaceC1768770w1I) {
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJIIL() {
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJIILJJIL(TECameraAlgorithmParam tECameraAlgorithmParam) {
    }

    @Override // X.InterfaceC1767730vzc
    public final int LJIILL() {
        return 0;
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJIIZILJ(Bundle bundle) {
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJIJ(String str) {
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJIJI(float f) {
    }

    @Override // X.InterfaceC1767730vzc
    public final TECameraFrame LJIJJ(TECameraFrame tECameraFrame) {
        return null;
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJIJJLI(float f) {
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJ() {
    }

    @Override // X.InterfaceC1767730vzc
    public final boolean LJJI() {
        return false;
    }

    @Override // X.InterfaceC1767730vzc
    public final List<TEFrameSizei> LJJIFFI() {
        return null;
    }

    @Override // X.InterfaceC1767730vzc
    public final int LJJII() {
        return 0;
    }

    @Override // X.InterfaceC1767730vzc
    public final float[] LJJIII() {
        return new float[0];
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJIIJZLJL(int i) {
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJIIZ() {
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJIJIL() {
    }

    @Override // X.InterfaceC1767730vzc
    public final boolean LJJIJLIJ() {
        return false;
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJIL(InterfaceC1768170w0K interfaceC1768170w0K) {
    }

    @Override // X.InterfaceC1767730vzc
    public final boolean LJJIZ() {
        return false;
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJJ() {
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJJI(InterfaceC1766640vxr interfaceC1766640vxr) {
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJJIL(int i) {
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJJJ(InterfaceC1767470vzC interfaceC1767470vzC) {
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJJJIZL(long j) {
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJJJJ() {
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJJJJL(TECameraAlgorithmParam tECameraAlgorithmParam) {
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJJJLI(boolean z) {
    }

    @Override // X.InterfaceC1767730vzc
    public final Bundle LJJJJLL(String str) {
        return null;
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJJJZ(int i) {
    }

    @Override // X.InterfaceC1767730vzc
    public final TEFrameSizei LJJJJZI(float f, TEFrameSizei tEFrameSizei) {
        return null;
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJJLL(int i, int i2) {
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJJLZIJ(boolean z) {
    }

    @Override // X.InterfaceC1767730vzc
    public final JSONObject LJJJZ() {
        return null;
    }

    @Override // X.InterfaceC1767730vzc
    public final float LJJLI() {
        return 0.0f;
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJLIIIIJ(InterfaceC1768130w0G interfaceC1768130w0G, C1768190w0M c1768190w0M) {
    }

    @Override // X.InterfaceC1767730vzc
    public final boolean LJJLIIIJ(long j) {
        return false;
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJLIIIJILLIZJL(C1767420vz7 c1767420vz7) {
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJLIIIJJI() {
    }

    @Override // X.InterfaceC1767730vzc
    public final int LJJLIIIJJIZ() {
        return 0;
    }

    @Override // X.InterfaceC1767730vzc
    public final boolean LJJLIIIJL() {
        return false;
    }

    @Override // X.InterfaceC1767730vzc
    public final int[] LJJLIIIJLJLI() {
        return new int[0];
    }

    @Override // X.InterfaceC1767730vzc
    public final float[] LJJLIIIJLLLLLLLZ() {
        return new float[0];
    }

    @Override // X.InterfaceC1767730vzc
    public final HashMap<String, Object> LJJLJLI() {
        return null;
    }

    @Override // X.InterfaceC1767730vzc
    public final List<TEFrameSizei> LJJLL() {
        return null;
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJZ(boolean z) {
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJZZI(TEFrameRateRange tEFrameRateRange) {
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJZZIII() {
    }

    @Override // X.InterfaceC1767730vzc
    public final boolean LJLI() {
        return false;
    }

    @Override // X.InterfaceC1767730vzc
    public final long[] LJLIIIL() {
        return new long[0];
    }

    @Override // X.InterfaceC1767730vzc
    public final int[] LJLIIL() {
        return new int[0];
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJLIL(InterfaceC1768770w1I interfaceC1768770w1I) {
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJLILLLLZI(boolean z) {
    }

    @Override // X.InterfaceC1767730vzc
    public final long getAvgExpTime(boolean z) {
        return 0L;
    }

    @Override // X.InterfaceC1767730vzc
    public final C632030Oju getCameraECInfo() {
        return null;
    }

    @Override // X.InterfaceC1767730vzc
    public final int getCameraType() {
        return 0;
    }

    @Override // X.InterfaceC1767730vzc
    public final int getFrameRotation() {
        return 0;
    }

    @Override // X.InterfaceC1767730vzc
    public final Handler getHandler() {
        return null;
    }

    @Override // X.InterfaceC1767730vzc
    public final int[] getPreviewFps() {
        return new int[0];
    }

    @Override // X.InterfaceC1767730vzc
    public final int i0() {
        return 0;
    }

    @Override // X.InterfaceC1767730vzc
    public final boolean setExposureCompensation(int i) {
        return false;
    }

    @Override // X.InterfaceC1767730vzc
    public final int stopRecording() {
        return 0;
    }

    @Override // X.InterfaceC1767730vzc
    public final TECameraProviderManager LJIL() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC1767730vzc
    public final int LJL() {
        return this.LJII.d;
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJIIZI() {
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            ((AbstractC1768600w11) it.next()).LJJIIZI();
        }
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJIJIIJIL() {
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            ((AbstractC1768600w11) it.next()).LJJIJIIJIL();
        }
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJLJ() {
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            ((AbstractC1768600w11) it.next()).LJJLJ();
        }
    }

    @Override // X.InterfaceC1767730vzc
    public final void destroy() {
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            ((AbstractC1768600w11) it.next()).destroy();
        }
    }

    @Override // X.InterfaceC1767730vzc
    public final void stopCapture() {
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            ((AbstractC1768600w11) it.next()).stopCapture();
        }
    }

    public final List<AbstractC1768600w11> LIZJ() {
        ArrayList arrayList = new ArrayList();
        int i = this.LJI;
        if (i != 1) {
            if (i != 7) {
                arrayList.add(((ArrayList) this.LIZJ).get(0));
                return arrayList;
            }
            arrayList.addAll(this.LIZJ);
            return arrayList;
        }
        arrayList.add(((ArrayList) this.LIZJ).get(1));
        return arrayList;
    }

    @Override // X.InterfaceC1767730vzc
    public final int[] LJJLIL() {
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            AbstractC1768600w11 abstractC1768600w11 = (AbstractC1768600w11) it.next();
            if (abstractC1768600w11.LJII == this.LJI) {
                return abstractC1768600w11.LJJLIL();
            }
        }
        return new int[0];
    }

    @Override // X.InterfaceC1767730vzc
    public final void startCapture() {
        this.LJIILIIL = System.currentTimeMillis();
        if (this.LJII.G) {
            AbstractC1768600w11 abstractC1768600w11 = (AbstractC1768600w11) ((ArrayList) this.LIZJ).get(0);
            this.LJIIIZ = false;
            abstractC1768600w11.startCapture();
        } else {
            Iterator it = ((ArrayList) this.LIZJ).iterator();
            while (it.hasNext()) {
                ((AbstractC1768600w11) it.next()).startCapture();
            }
            this.LJIIIZ = false;
            this.LJIIJ = false;
        }
    }

    @Override // X.InterfaceC1767730vzc
    public final int LJIILLIIL(int i) {
        return ((AbstractC1768600w11) ((ArrayList) this.LIZJ).get(i)).getFrameRotation();
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJI(int i) {
        Iterator it = ((ArrayList) LIZJ()).iterator();
        while (it.hasNext()) {
            ((AbstractC1768600w11) it.next()).LJI(i);
        }
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJIIJJI(TEFocusSettings tEFocusSettings) {
        Iterator it = ((ArrayList) LIZJ()).iterator();
        while (it.hasNext()) {
            ((AbstractC1768600w11) it.next()).LJIIJJI(tEFocusSettings);
        }
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJIIJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeCurrentControlCam to ");
        sb.append(i);
        C1766350vxO.LIZLLL("TEMultiCamera", StringBuilderCache.release(sb));
        this.LJI = i;
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJIJL(Cert cert) {
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            ((AbstractC1768600w11) it.next()).LJJIJL(cert);
        }
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJLIIJ(boolean z) {
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            ((AbstractC1768600w11) it.next()).LJJLIIJ(z);
        }
    }

    public final int LIZLLL(AbstractC1768600w11 abstractC1768600w11) {
        TECameraSettings tECameraSettings = (TECameraSettings) this.LJII.clone();
        tECameraSettings.d = abstractC1768600w11.LIZIZ.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("opening camera = ");
        sb.append(abstractC1768600w11);
        sb.append(", facing = ");
        sb.append(tECameraSettings.d);
        C1766350vxO.LIZLLL("TEMultiCamera", StringBuilderCache.release(sb));
        if (tECameraSettings.d == 1) {
            tECameraSettings.C2 = 1.0f;
        }
        return abstractC1768600w11.LJJL(tECameraSettings, this.LJIILL);
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJIILIIL(TECameraProviderManager tECameraProviderManager) {
        C1766350vxO.LIZLLL("TEMultiCamera", "setProviderManager");
        this.LJIIIIZZ = tECameraProviderManager;
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            ((AbstractC1768600w11) it.next()).LJIILIIL(tECameraProviderManager);
        }
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJJJL(C1767830vzm c1767830vzm) {
        int i = this.LJI;
        if (i != 0) {
            if (i != 1) {
                if (i != 7) {
                    ((AbstractC1768600w11) ((ArrayList) this.LIZJ).get(0)).LJJJJL(c1767830vzm);
                    return;
                }
                Iterator it = ((ArrayList) this.LIZJ).iterator();
                while (it.hasNext()) {
                    ((AbstractC1768600w11) it.next()).LJJJJL(c1767830vzm);
                }
                return;
            }
            ((AbstractC1768600w11) ((ArrayList) this.LIZJ).get(1)).LJJJJL(c1767830vzm);
            return;
        }
        ((AbstractC1768600w11) ((ArrayList) this.LIZJ).get(0)).LJJJJL(c1767830vzm);
    }

    @Override // X.InterfaceC1767730vzc
    public final int close(Object obj) {
        this.LJIILJJIL = System.currentTimeMillis();
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        int i = 0;
        while (it.hasNext()) {
            AbstractC1768600w11 abstractC1768600w11 = (AbstractC1768600w11) it.next();
            int iClose = abstractC1768600w11.close(obj);
            if (iClose != 0) {
                i = iClose;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("te_record_camera_close_cost_multi_");
            sb.append(abstractC1768600w11.LJII);
            C1767520vzH.LIZ(System.currentTimeMillis() - this.LJIILJJIL, StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("multicamera ");
            sb2.append(abstractC1768600w11.LJII);
            sb2.append("close cost ");
            sb2.append(System.currentTimeMillis() - this.LJIILJJIL);
            C1766350vxO.LIZ("TEMultiCamera", StringBuilderCache.release(sb2));
        }
        C1767520vzH.LIZ(i, "te_record_dual_camera_close_ret");
        return i;
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJIJ(int i) {
        InterfaceC1768760w1H interfaceC1768760w1H;
        if (i == 0) {
            if (!this.LJIIIZ) {
                this.LJIIIZ = true;
            } else {
                return;
            }
        } else if (i != 1 || this.LJIIJ) {
            return;
        } else {
            this.LJIIJ = true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LJIILIIL;
        Object obj = ((ArrayList) this.LIZJ).get(0);
        if (obj != null && this.LJFF.get(obj) != null && (interfaceC1768760w1H = this.LJFF.get(obj).LIZ) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Camera first frame captured, multi camera, facing: ");
            sb.append(i);
            interfaceC1768760w1H.LJI(3, 0, StringBuilderCache.release(sb), this);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Camera first frame captured，multi camera, facing = ");
        sb2.append(i);
        sb2.append(", start preview cost time = ");
        sb2.append(jCurrentTimeMillis);
        C1766350vxO.LIZLLL("TEMultiCamera", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("te_record_camera_preview_first_frame_cost_multi_");
        sb3.append(i);
        C1767520vzH.LIZ(jCurrentTimeMillis, StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("te_record_camera_preview_first_frame_cost_multi_");
        sb4.append(i);
        StringBuilderCache.release(sb4);
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJJJI(float f, InterfaceC1768770w1I interfaceC1768770w1I) {
        Iterator it = ((ArrayList) LIZJ()).iterator();
        while (it.hasNext()) {
            ((AbstractC1768600w11) it.next()).LJJJJI(f, interfaceC1768770w1I);
        }
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJJLIIL(InterfaceC1768770w1I interfaceC1768770w1I, boolean z) {
        Iterator it = ((ArrayList) LIZJ()).iterator();
        while (it.hasNext()) {
            ((AbstractC1768600w11) it.next()).LJJJLIIL(interfaceC1768770w1I, z);
        }
    }

    @Override // X.InterfaceC1767730vzc
    public final int LJJL(TECameraSettings tECameraSettings, Object obj) {
        this.LJIILL = obj;
        this.LJII = tECameraSettings;
        this.LJIIJJI = true;
        this.LJIIL = System.currentTimeMillis();
        int iLIZLLL = 0;
        for (int i = 0; i < ((ArrayList) this.LIZJ).size(); i++) {
            AbstractC1768600w11 abstractC1768600w11 = (AbstractC1768600w11) ((ArrayList) this.LIZJ).get(i);
            if (abstractC1768600w11 != null) {
                TECameraSettings tECameraSettings2 = abstractC1768600w11.LIZIZ;
                tECameraSettings2.H = tECameraSettings.H;
                tECameraSettings2.d = i;
            }
        }
        this.LIZLLL = new HashSet<>(this.LIZJ);
        if (this.LJII.G) {
            AbstractC1768600w11 abstractC1768600w112 = (AbstractC1768600w11) ((ArrayList) this.LIZJ).get(0);
            if (abstractC1768600w112 == null) {
                C1766350vxO.LIZIZ("TEMultiCamera", "failed to open, first camera is null");
                return -1;
            }
            iLIZLLL = LIZLLL(abstractC1768600w112);
            if (iLIZLLL != 0) {
                C1766350vxO.LIZIZ("TEMultiCamera", "failed to open camera");
            }
        } else {
            Iterator it = ((ArrayList) this.LIZJ).iterator();
            while (it.hasNext()) {
                AbstractC1768600w11 abstractC1768600w113 = (AbstractC1768600w11) it.next();
                if (abstractC1768600w113 != null && (iLIZLLL = LIZLLL(abstractC1768600w113)) != 0) {
                    C1766350vxO.LIZIZ("TEMultiCamera", "failed to open camera");
                    return iLIZLLL;
                }
            }
        }
        return iLIZLLL;
    }

    @Override // X.InterfaceC1767730vzc
    public final void LJJIJIIJI(int i, int i2, InterfaceC1768430w0k interfaceC1768430w0k) {
        Iterator it = ((ArrayList) LIZJ()).iterator();
        while (it.hasNext()) {
            ((AbstractC1768600w11) it.next()).LJJIJIIJI(i, i2, interfaceC1768430w0k);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00be  */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.0w12, X.0w1H] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1768590w10(int r23, android.content.Context r24, X.InterfaceC1768760w1H r25, android.os.Handler r26, X.InterfaceC1766290vxI r27) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1768590w10.<init>(int, android.content.Context, X.0w1H, android.os.Handler, X.0vxI):void");
    }
}
