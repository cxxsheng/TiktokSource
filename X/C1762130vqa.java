package X;

import android.hardware.SensorEvent;
import com.ss.android.vesdk.VEConfigCenter;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.algorithm.IVEAlgorithmParam;
import com.ss.android.vesdk.algorithm.VEBachAlgorithmParam;
import com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam;
import com.ss.android.vesdk.lens.VEBaseRecorderLensParams;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.0vqa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1762130vqa implements InterfaceC1763600vsx {
    public C1761670vpq LIZ;
    public C1762360vqx LIZIZ;
    public final AbstractC1762040vqR LIZJ;
    public final C1763750vtC<InterfaceC1763260vsP> LIZLLL = new C1763750vtC<>();
    public final List<IVEAlgorithmParam> LJ = new ArrayList();
    public final C1762780vrd LJFF = new C1762780vrd();
    public C698840RMp LJI = new C698850RMq().LIZ;

    public final void LIZIZ(C1762540vrF c1762540vrF) {
        this.LIZJ.setScanListener(c1762540vrF, this.LJFF);
        if (c1762540vrF == null) {
            C1762780vrd c1762780vrd = this.LJFF;
            synchronized (c1762780vrd) {
                ((LinkedList) c1762780vrd.LIZ).clear();
            }
        }
    }

    public C1762130vqa(AbstractC1762040vqR abstractC1762040vqR) {
        this.LIZJ = abstractC1762040vqR;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1763260vsP
    public final void onSensorChanged(SensorEvent sensorEvent) {
        for (InterfaceC1763260vsP interfaceC1763260vsP : this.LIZLLL.LIZJ()) {
            interfaceC1763260vsP.onSensorChanged(sensorEvent);
            C1762360vqx c1762360vqx = this.LIZIZ;
            if (interfaceC1763260vsP == c1762360vqx) {
                C1761670vpq c1761670vpq = this.LIZ;
                c1761670vpq.LIZJ = c1762360vqx.LIZJ;
                if (c1761670vpq.getUsage() == IVEAlgorithmParam.Usage.LENS) {
                    this.LIZJ.updateLensParams(c1761670vpq);
                } else if (c1761670vpq.getAlgorithmType() == 11) {
                    VEBachAlgorithmParam vEBachAlgorithmParam = (VEBachAlgorithmParam) c1761670vpq;
                    vEBachAlgorithmParam.LJFF = true;
                    this.LIZJ.enableBachScan(true, vEBachAlgorithmParam);
                }
            }
        }
    }

    public final boolean LIZ(IVEAlgorithmParam iVEAlgorithmParam) {
        if (iVEAlgorithmParam == null) {
            return false;
        }
        if (((ArrayList) this.LJ).isEmpty()) {
            this.LIZJ.setRecordScanSettings(this.LJI, true);
        }
        ((ArrayList) this.LJ).add(iVEAlgorithmParam);
        if (iVEAlgorithmParam.getUsage() == IVEAlgorithmParam.Usage.DEFAULT) {
            VEBaseAlgorithmParam vEBaseAlgorithmParam = (VEBaseAlgorithmParam) iVEAlgorithmParam;
            if (vEBaseAlgorithmParam.getAlgorithmType() == 11) {
                this.LIZJ.enableBachScan(true, (VEBachAlgorithmParam) iVEAlgorithmParam);
            } else {
                if (vEBaseAlgorithmParam.getAlgorithmType() == 12) {
                    this.LIZJ.enableBachScan(true, (VEBachAlgorithmParam) iVEAlgorithmParam);
                    return true;
                }
                if (vEBaseAlgorithmParam.getAlgorithmType() == 13) {
                    this.LIZJ.enableBachScan(true, (VEBachAlgorithmParam) iVEAlgorithmParam);
                    if (VEConfigCenter.getInstance().getValue("ve_enable_hms_qr_scan", false).booleanValue()) {
                        C1762920vrr c1762920vrr = new C1762920vrr();
                        c1762920vrr.LJI = ((C1762190vqg) iVEAlgorithmParam).LJI;
                        c1762920vrr.LJII = VEConfigCenter.getInstance().getValue("ve_enable_hms_scan_types", 0);
                        LIZ(c1762920vrr);
                        return true;
                    }
                } else {
                    if (vEBaseAlgorithmParam.getAlgorithmType() == 16) {
                        this.LIZJ.enableBachScan(true, (VEBachAlgorithmParam) iVEAlgorithmParam);
                        return true;
                    }
                    throw new IllegalArgumentException("Params is not supported now!");
                }
            }
        } else {
            VEBaseRecorderLensParams vEBaseRecorderLensParams = (VEBaseRecorderLensParams) iVEAlgorithmParam;
            vEBaseRecorderLensParams.enable = true;
            this.LIZJ.setLensParams(vEBaseRecorderLensParams, (VERecorder.VERecorderLensCallback) vEBaseRecorderLensParams.resultCallback);
            if (vEBaseRecorderLensParams.algorithmFlag == 34) {
                this.LIZ = (C1761670vpq) iVEAlgorithmParam;
                C1762360vqx c1762360vqx = new C1762360vqx();
                this.LIZIZ = c1762360vqx;
                this.LIZLLL.LIZ(c1762360vqx);
                return true;
            }
        }
        return true;
    }
}
