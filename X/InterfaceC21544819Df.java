package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.19Df, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21544819Df extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "appID", required = true)
    String getAppID();

    @XBridgeParamField(isGetter = true, keyPath = "appName", required = true)
    String getAppName();

    @XBridgeParamField(isGetter = true, keyPath = "appTheme", required = true)
    String getAppTheme();

    @XBridgeParamField(isGetter = true, keyPath = "appVersion", required = true)
    String getAppVersion();

    @XBridgeParamField(isGetter = true, keyPath = "carrier", required = true)
    String getCarrier();

    @XBridgeParamField(isGetter = true, keyPath = "channel", required = true)
    String getChannel();

    @XBridgeParamField(isGetter = true, keyPath = "deviceID", required = true)
    String getDeviceID();

    @XBridgeParamField(isGetter = true, keyPath = "deviceModel", required = true)
    String getDeviceModel();

    @XBridgeParamField(isGetter = true, keyPath = "devicePlatform", required = true)
    String getDevicePlatform();

    @XBridgeParamField(isGetter = true, keyPath = "idfa", required = false)
    String getIdfa();

    @XBridgeParamField(isGetter = true, keyPath = "installID", required = true)
    String getInstallID();

    @XBridgeParamField(isGetter = true, keyPath = "language", required = true)
    String getLanguage();

    @XBridgeParamField(isGetter = true, keyPath = "netType", required = true)
    String getNetType();

    @XBridgeParamField(isGetter = true, keyPath = "networkType", required = true)
    String getNetworkType();

    @XBridgeParamField(isGetter = true, keyPath = "osVersion", required = true)
    String getOsVersion();

    @XBridgeParamField(isGetter = true, keyPath = "safeArea", nestedClassType = InterfaceC21542019Cd.class, required = false)
    InterfaceC21542019Cd getSafeArea();

    @XBridgeParamField(isGetter = true, keyPath = "screenHeight", required = true)
    Number getScreenHeight();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "screenOrientation", required = true)
    @XBridgeStringEnum(option = {"landscape", "portrait"})
    String getScreenOrientation();

    @XBridgeParamField(isGetter = true, keyPath = "screenWidth", required = true)
    Number getScreenWidth();

    @XBridgeParamField(isGetter = true, keyPath = "statusBarHeight", required = true)
    Number getStatusBarHeight();

    @XBridgeParamField(isGetter = true, keyPath = "updateVersionCode", required = true)
    String getUpdateVersionCode();

    @XBridgeParamField(isGetter = true, keyPath = "is32Bit", required = true)
    Boolean is32Bit();

    @XBridgeParamField(isGetter = true, keyPath = "isBaseMode", required = true)
    Boolean isBaseMode();

    @XBridgeParamField(isGetter = true, keyPath = "isTeenMode", required = true)
    Boolean isTeenMode();

    @XBridgeParamField(isGetter = false, keyPath = "is32Bit", required = true)
    void set32Bit(Boolean bool);

    @XBridgeParamField(isGetter = false, keyPath = "appID", required = true)
    void setAppID(String str);

    @XBridgeParamField(isGetter = false, keyPath = "appName", required = true)
    void setAppName(String str);

    @XBridgeParamField(isGetter = false, keyPath = "appTheme", required = true)
    void setAppTheme(String str);

    @XBridgeParamField(isGetter = false, keyPath = "appVersion", required = true)
    void setAppVersion(String str);

    @XBridgeParamField(isGetter = false, keyPath = "isBaseMode", required = true)
    void setBaseMode(Boolean bool);

    @XBridgeParamField(isGetter = false, keyPath = "carrier", required = true)
    void setCarrier(String str);

    @XBridgeParamField(isGetter = false, keyPath = "channel", required = true)
    void setChannel(String str);

    @XBridgeParamField(isGetter = false, keyPath = "deviceID", required = true)
    void setDeviceID(String str);

    @XBridgeParamField(isGetter = false, keyPath = "deviceModel", required = true)
    void setDeviceModel(String str);

    @XBridgeParamField(isGetter = false, keyPath = "devicePlatform", required = true)
    void setDevicePlatform(String str);

    @XBridgeParamField(isGetter = false, keyPath = "idfa", required = false)
    void setIdfa(String str);

    @XBridgeParamField(isGetter = false, keyPath = "installID", required = true)
    void setInstallID(String str);

    @XBridgeParamField(isGetter = false, keyPath = "language", required = true)
    void setLanguage(String str);

    @XBridgeParamField(isGetter = false, keyPath = "netType", required = true)
    void setNetType(String str);

    @XBridgeParamField(isGetter = false, keyPath = "networkType", required = true)
    void setNetworkType(String str);

    @XBridgeParamField(isGetter = false, keyPath = "osVersion", required = true)
    void setOsVersion(String str);

    @XBridgeParamField(isGetter = false, keyPath = "safeArea", nestedClassType = InterfaceC21542019Cd.class, required = false)
    void setSafeArea(InterfaceC21542019Cd interfaceC21542019Cd);

    @XBridgeParamField(isGetter = false, keyPath = "screenHeight", required = true)
    void setScreenHeight(Number number);

    @XBridgeParamField(isEnum = true, isGetter = false, keyPath = "screenOrientation", required = true)
    @XBridgeStringEnum(option = {"landscape", "portrait"})
    void setScreenOrientation(String str);

    @XBridgeParamField(isGetter = false, keyPath = "screenWidth", required = true)
    void setScreenWidth(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "statusBarHeight", required = true)
    void setStatusBarHeight(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "isTeenMode", required = true)
    void setTeenMode(Boolean bool);

    @XBridgeParamField(isGetter = false, keyPath = "updateVersionCode", required = true)
    void setUpdateVersionCode(String str);
}
