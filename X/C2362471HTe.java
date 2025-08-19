package X;

import com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1HTe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2362471HTe implements ICastSourceUIDevice {
    public ILiveCastSourceUIDevice LIZ;

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final boolean isSupportSpeed() {
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final boolean supportSelfProtocol() {
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final JSONObject commonParams() {
        return this.LIZ.commonParams();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final String deviceName() {
        return this.LIZ.deviceName();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final String firstProtocol() {
        return ICastSourceUIDevice.DefaultImpls.firstProtocol(this);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final String getDLNAVendorName() {
        return this.LIZ.getDLNAVendorName();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final Object getRawDevice() {
        return this.LIZ.getRawDevice();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final String getSinkOSVersion() {
        return this.LIZ.getSinkOSVersion();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final String ip() {
        return this.LIZ.ip();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final boolean isBDLinkDevice() {
        return this.LIZ.isBDLinkDevice();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final boolean isBdleSupport4K() {
        return this.LIZ.isBdleSupport4K();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final boolean isBdleSupportAutoResolution() {
        return this.LIZ.isBdleSupportAutoResolution();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final boolean isCloudDevice() {
        return this.LIZ.isCloudDevice();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final boolean isHisenseDLNADevice() {
        return this.LIZ.isHisenseDLNADevice();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final boolean isIn4KBlackList() {
        return ICastSourceUIDevice.DefaultImpls.isIn4KBlackList(this);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final boolean isSupportBdleCustomizedService() {
        return this.LIZ.isSupportBdleCustomizedService();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final boolean isSupportLaunchXsgDLNADevice() {
        return this.LIZ.isSupportLaunchXsgDLNADevice();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final boolean isSupportStretch() {
        return this.LIZ.isSupportStretch();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final boolean isSystemDevice() {
        return ICastSourceUIDevice.DefaultImpls.isSystemDevice(this);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final boolean isValid() {
        return ICastSourceUIDevice.DefaultImpls.isValid(this);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final int port() {
        return this.LIZ.port();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final String protocols() {
        return this.LIZ.protocols();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final String showDeviceName() {
        return ICastSourceUIDevice.DefaultImpls.showDeviceName(this);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final boolean support4k() {
        return ICastSourceUIDevice.DefaultImpls.support4k(this);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final boolean supportDanmaku() {
        return this.LIZ.supportDanmaku();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final boolean supportListPlay() {
        return ICastSourceUIDevice.DefaultImpls.supportListPlay(this);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final boolean supportLive() {
        return this.LIZ.supportLive();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final JSONObject toJSONObject() {
        return ICastSourceUIDevice.DefaultImpls.toJSONObject(this);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final void updateLiveDeviceProtocols() {
        this.LIZ.updateLiveDeviceProtocols();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final void updateCommonParams(JSONObject jSONObject) throws JSONException {
        ICastSourceUIDevice.DefaultImpls.updateCommonParams(this, jSONObject);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final void updateBDLink4KConfig(boolean z) {
        this.LIZ.updateBDLink4KConfig(z);
    }

    public C2362471HTe(ILiveCastSourceUIDevice castSourceUIDevice) {
        Intrinsics.checkNotNullParameter(castSourceUIDevice, "castSourceUIDevice");
        this.LIZ = castSourceUIDevice;
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice
    public final int sinkOSVersionCompareTo(String other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.LIZ.sinkOSVersionCompareTo(other);
    }
}
