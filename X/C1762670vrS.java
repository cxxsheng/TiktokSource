package X;

import com.ss.android.vesdk.VERecorderCommonCallBack;
import com.ss.android.vesdk.internal.jni.TERecordBusinessJNI;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.0vrS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1762670vrS implements VERecorderCommonCallBack {
    public final Map<String, AbstractC1762710vrW> mControlInstanceMap = new HashMap();
    public long mBusinessNativeHandle = 0;

    public InterfaceC1762590vrK getAlgorithmControl() {
        InterfaceC1762590vrK interfaceC1762590vrK;
        synchronized (this.mControlInstanceMap) {
            interfaceC1762590vrK = (InterfaceC1762590vrK) this.mControlInstanceMap.get("com.ss.android.vesdk.IVERecAlgorithmControl");
        }
        return interfaceC1762590vrK;
    }

    public InterfaceC1762020vqP getDuetControl() {
        InterfaceC1762020vqP interfaceC1762020vqP;
        synchronized (this.mControlInstanceMap) {
            interfaceC1762020vqP = (InterfaceC1762020vqP) this.mControlInstanceMap.get("com.ss.android.vesdk.IVERecDuetControl");
        }
        return interfaceC1762020vqP;
    }

    public InterfaceC1762160vqd getEffectControl() {
        InterfaceC1762160vqd interfaceC1762160vqd;
        synchronized (this.mControlInstanceMap) {
            interfaceC1762160vqd = (InterfaceC1762160vqd) this.mControlInstanceMap.get("com.ss.android.vesdk.IVERecEffectControl");
        }
        return interfaceC1762160vqd;
    }

    public InterfaceC1762900vrp getMicControl() {
        InterfaceC1762900vrp interfaceC1762900vrp;
        synchronized (this.mControlInstanceMap) {
            interfaceC1762900vrp = (InterfaceC1762900vrp) this.mControlInstanceMap.get("com.ss.android.vesdk.IVERecMicControl");
        }
        return interfaceC1762900vrp;
    }

    public InterfaceC1761380vpN getModelControl() {
        InterfaceC1761380vpN interfaceC1761380vpN;
        synchronized (this.mControlInstanceMap) {
            interfaceC1761380vpN = (InterfaceC1761380vpN) this.mControlInstanceMap.get("com.ss.android.vesdk.IVERecModelControl");
        }
        return interfaceC1761380vpN;
    }

    public InterfaceC1761500vpZ getMotionPhotoControl() {
        InterfaceC1761500vpZ interfaceC1761500vpZ;
        synchronized (this.mControlInstanceMap) {
            interfaceC1761500vpZ = (InterfaceC1761500vpZ) this.mControlInstanceMap.get("com.ss.android.vesdk.IVERecordMotionPhotoControl");
        }
        return interfaceC1761500vpZ;
    }

    public InterfaceC1761390vpO getPlayControl() {
        InterfaceC1761390vpO interfaceC1761390vpO;
        synchronized (this.mControlInstanceMap) {
            interfaceC1761390vpO = (InterfaceC1761390vpO) this.mControlInstanceMap.get("com.ss.android.vesdk.IVERecPlayControl");
        }
        return interfaceC1761390vpO;
    }

    public InterfaceC1762380vqz getPreviewControl() {
        InterfaceC1762380vqz interfaceC1762380vqz;
        synchronized (this.mControlInstanceMap) {
            interfaceC1762380vqz = (InterfaceC1762380vqz) this.mControlInstanceMap.get("com.ss.android.vesdk.IVERecPreviewControl");
        }
        return interfaceC1762380vqz;
    }

    public InterfaceC1760440vnr getRecordControl() {
        InterfaceC1760440vnr interfaceC1760440vnr;
        synchronized (this.mControlInstanceMap) {
            interfaceC1760440vnr = (InterfaceC1760440vnr) this.mControlInstanceMap.get("com.ss.android.vesdk.IVERecEncodeControl");
        }
        return interfaceC1760440vnr;
    }

    public InterfaceC1763710vt8 getScanControl() {
        InterfaceC1763710vt8 interfaceC1763710vt8;
        synchronized (this.mControlInstanceMap) {
            interfaceC1763710vt8 = (InterfaceC1763710vt8) this.mControlInstanceMap.get("com.ss.android.vesdk.IVERecScanControl");
        }
        return interfaceC1763710vt8;
    }

    public void destroyAllControl() {
        synchronized (this.mControlInstanceMap) {
            Iterator<String> it = this.mControlInstanceMap.keySet().iterator();
            while (it.hasNext()) {
                AbstractC1762710vrW abstractC1762710vrW = this.mControlInstanceMap.get(it.next());
                if (abstractC1762710vrW != null) {
                    abstractC1762710vrW.LJJLJLI();
                }
            }
        }
    }

    public synchronized void createAllControl() {
        C1762680vrT c1762680vrT = new C1762680vrT(this.mBusinessNativeHandle);
        long algorithmControl = TERecordBusinessJNI.getAlgorithmControl(this.mBusinessNativeHandle);
        if (algorithmControl != 0) {
            c1762680vrT.a = algorithmControl;
            saveControl("com.ss.android.vesdk.IVERecAlgorithmControl", c1762680vrT);
        }
        C1762270vqo c1762270vqo = new C1762270vqo(this.mBusinessNativeHandle);
        long playControl = TERecordBusinessJNI.getPlayControl(this.mBusinessNativeHandle);
        if (playControl != 0) {
            c1762270vqo.a = playControl;
            saveControl("com.ss.android.vesdk.IVERecPlayControl", c1762270vqo);
        }
        C1762690vrU c1762690vrU = new C1762690vrU(this.mBusinessNativeHandle);
        long duetControl = TERecordBusinessJNI.getDuetControl(this.mBusinessNativeHandle);
        if (duetControl != 0) {
            c1762690vrU.a = duetControl;
            saveControl("com.ss.android.vesdk.IVERecDuetControl", c1762690vrU);
        }
        C1760470vnu c1760470vnu = new C1760470vnu(this.mBusinessNativeHandle);
        long modelControl = TERecordBusinessJNI.getModelControl(this.mBusinessNativeHandle);
        if (modelControl != 0) {
            c1760470vnu.a = modelControl;
            saveControl("com.ss.android.vesdk.IVERecModelControl", c1760470vnu);
        }
        C1762860vrl c1762860vrl = new C1762860vrl(this.mBusinessNativeHandle);
        long motionPhotoControl = TERecordBusinessJNI.getMotionPhotoControl(this.mBusinessNativeHandle);
        if (motionPhotoControl != 0) {
            c1762860vrl.a = motionPhotoControl;
            saveControl("com.ss.android.vesdk.IVERecordMotionPhotoControl", c1762860vrl);
        }
        C1760430vnq c1760430vnq = new C1760430vnq(this.mBusinessNativeHandle);
        long recordControl = TERecordBusinessJNI.getRecordControl(this.mBusinessNativeHandle);
        if (recordControl != 0) {
            c1760430vnq.a = recordControl;
            saveControl("com.ss.android.vesdk.IVERecEncodeControl", c1760430vnq);
        }
        C1762880vrn c1762880vrn = new C1762880vrn(this.mBusinessNativeHandle);
        long micControl = TERecordBusinessJNI.getMicControl(this.mBusinessNativeHandle);
        if (micControl != 0) {
            c1762880vrn.a = micControl;
            saveControl("com.ss.android.vesdk.IVERecMicControl", c1762880vrn);
        }
        C1762080vqV c1762080vqV = new C1762080vqV(this.mBusinessNativeHandle);
        long effectControl = TERecordBusinessJNI.getEffectControl(this.mBusinessNativeHandle);
        if (effectControl != 0) {
            c1762080vqV.a = effectControl;
            saveControl("com.ss.android.vesdk.IVERecEffectControl", c1762080vqV);
        }
        C1762870vrm c1762870vrm = new C1762870vrm(this.mBusinessNativeHandle);
        long scanControl = TERecordBusinessJNI.getScanControl(this.mBusinessNativeHandle);
        if (scanControl != 0) {
            c1762870vrm.a = scanControl;
            saveControl("com.ss.android.vesdk.IVERecScanControl", c1762870vrm);
        }
        C1762090vqW c1762090vqW = new C1762090vqW(this.mBusinessNativeHandle);
        long previewControl = TERecordBusinessJNI.getPreviewControl(this.mBusinessNativeHandle);
        if (previewControl != 0) {
            c1762090vqW.a = previewControl;
            saveControl("com.ss.android.vesdk.IVERecPreviewControl", c1762090vqW);
        }
    }

    public void setNativeHandle(long j) {
        this.mBusinessNativeHandle = j;
    }

    private void saveControl(String str, AbstractC1762710vrW abstractC1762710vrW) {
        synchronized (this.mControlInstanceMap) {
            this.mControlInstanceMap.put(str, abstractC1762710vrW);
        }
    }

    @Override // com.ss.android.vesdk.VERecorderCommonCallBack
    public void onError(int i, int i2, double d, String str) {
        HashMap map;
        synchronized (this.mControlInstanceMap) {
            map = new HashMap(this.mControlInstanceMap);
        }
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    @Override // com.ss.android.vesdk.VERecorderCommonCallBack
    public void onInfo(int i, int i2, double d, String str, Object obj) {
        HashMap map;
        synchronized (this.mControlInstanceMap) {
            map = new HashMap(this.mControlInstanceMap);
        }
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((AbstractC1762710vrW) it.next()).onInfo(i, i2, d, str, obj);
        }
    }
}
