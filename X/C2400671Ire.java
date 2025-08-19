package X;

import com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Ire, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2400671Ire implements ILiveCastSourceUIDevice {
    public ICastSourceUIDevice LIZ;

    @Override // com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice
    public final /* synthetic */ String firstProtocol() {
        return ILiveCastSourceUIDevice.CC.$default$firstProtocol(this);
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice
    public final JSONObject commonParams() {
        return this.LIZ.commonParams();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice
    public final String deviceName() {
        return this.LIZ.deviceName();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice
    public final String getDLNAVendorName() {
        return this.LIZ.getDLNAVendorName();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice
    public final Object getRawDevice() {
        return this.LIZ.getRawDevice();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice
    public final String getSinkOSVersion() {
        return this.LIZ.getSinkOSVersion();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice
    public final String ip() {
        return this.LIZ.ip();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice
    public final boolean isBDLinkDevice() {
        return this.LIZ.isBDLinkDevice();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice
    public final boolean isBdleSupport4K() {
        return this.LIZ.isBdleSupport4K();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice
    public final boolean isBdleSupportAutoResolution() {
        return this.LIZ.isBdleSupportAutoResolution();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice
    public final boolean isCloudDevice() {
        return this.LIZ.isCloudDevice();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice
    public final boolean isHisenseDLNADevice() {
        return this.LIZ.isHisenseDLNADevice();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice
    public final boolean isSupportBdleCustomizedService() {
        return this.LIZ.isSupportBdleCustomizedService();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice
    public final boolean isSupportLaunchXsgDLNADevice() {
        return this.LIZ.isSupportLaunchXsgDLNADevice();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice
    public final boolean isSupportStretch() {
        return this.LIZ.isSupportStretch();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice
    public final int port() {
        return this.LIZ.port();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice
    public final String protocols() {
        return this.LIZ.protocols();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice
    public final boolean supportDanmaku() {
        return this.LIZ.supportDanmaku();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice
    public final boolean supportLive() {
        return this.LIZ.supportLive();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice
    public final void updateLiveDeviceProtocols() {
        this.LIZ.updateLiveDeviceProtocols();
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice
    public final void updateBDLink4KConfig(boolean z) {
        this.LIZ.updateBDLink4KConfig(z);
    }

    public C2400671Ire(ICastSourceUIDevice castSourceUIDevice) {
        Intrinsics.checkNotNullParameter(castSourceUIDevice, "castSourceUIDevice");
        this.LIZ = castSourceUIDevice;
    }

    @Override // com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice
    public final int sinkOSVersionCompareTo(String other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.LIZ.sinkOSVersionCompareTo(other);
    }
}
