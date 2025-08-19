package X;

import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.memoryx.StringBuilderCache;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.0xDV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1814780xDV implements InterfaceC1814810xDY {
    public boolean LIZ;

    @Override // X.InterfaceC1814810xDY
    public final void LIZ(C1814790xDW[] c1814790xDWArr) {
        C1814790xDW c1814790xDW;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onExpressionDetectResultCallback, array size = ");
        Integer numValueOf = null;
        if (c1814790xDWArr != null) {
            numValueOf = Integer.valueOf(c1814790xDWArr.length);
        }
        sb.append(numValueOf);
        sb.append(", hasRecognizeGender=");
        sb.append(this.LIZ);
        xrRtcLogger.LJI("XrtcExpressionDetectListener", StringBuilderCache.release(sb));
        int i = 0;
        if (c1814790xDWArr != null && c1814790xDWArr.length > 0 && c1814790xDWArr != null && (c1814790xDW = c1814790xDWArr[0]) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onExpressionDetectResultCallback, firstItem.boyProb = ");
            sb2.append(c1814790xDW.LIZ);
            sb2.append(' ');
            xrRtcLogger.LJI("XrtcExpressionDetectListener", StringBuilderCache.release(sb2));
            if (!this.LIZ) {
                this.LIZ = true;
                if (c1814790xDW.LIZ <= 0.8f) {
                    i = 1;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("notifyDetectGender, gender=");
                sb3.append(i);
                xrRtcLogger.LJI("XrtcExpressionDetectListener", StringBuilderCache.release(sb3));
                EventBus.getDefault().post(new C2035707rU(i));
                XRLiveCoreController.a.getClass();
                IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
                if (iXRLiveCore != null) {
                    iXRLiveCore.disableGenderDetect();
                }
            }
        }
    }
}
