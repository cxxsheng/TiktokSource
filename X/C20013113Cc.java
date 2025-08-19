package X;

import com.bytedance.vcloud.networkpredictor.ISpeedPredictorListener;
import com.bytedance.vcloud.networkpredictor.ISpeedPredictorMLConfig;

/* renamed from: X.13Cc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20013113Cc implements ISpeedPredictorMLConfig, ISpeedPredictorListener {
    public final C13CY LIZ;

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictorMLConfig
    public final boolean enable() {
        this.LIZ.getClass();
        return false;
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictorListener
    public final String getCountry() {
        this.LIZ.getClass();
        return "";
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictorListener
    public final String getFilesCachePath() {
        this.LIZ.getClass();
        return "";
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictorListener
    public final Object getIOExecutor() {
        this.LIZ.getClass();
        return null;
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictorMLConfig
    public final String getModelDirName() {
        this.LIZ.getClass();
        return "";
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictorMLConfig
    public final String getModelType() {
        this.LIZ.getClass();
        return "";
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictorListener
    public final String getNetworkType() {
        this.LIZ.getClass();
        return "";
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictorListener
    public final int getPhoneSignal() {
        this.LIZ.getClass();
        return 0;
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictorMLConfig
    public final String modelUrl() {
        this.LIZ.getClass();
        return "";
    }

    public C20013113Cc(C13CY c13cy) {
        this.LIZ = c13cy;
        if (c13cy == null) {
            this.LIZ = new C13CY() { // from class: X.13Cd
            };
        }
    }

    @Override // com.bytedance.vcloud.networkpredictor.ISpeedPredictorListener
    public final boolean getDownFileState(String str, String str2, String str3) {
        this.LIZ.getClass();
        return false;
    }
}
