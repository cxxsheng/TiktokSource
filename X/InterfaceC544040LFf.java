package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0LFf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC544040LFf extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "dailyContentType", required = false)
    Number getDailyContentType();

    @XBridgeParamField(isGetter = true, keyPath = "dailyScale", required = false)
    Number getDailyScale();

    @XBridgeParamField(isGetter = true, keyPath = "shareDailyBGBaseColor", required = false)
    String getShareDailyBGBaseColor();

    @XBridgeParamField(isGetter = true, keyPath = "shareDailyBGComplementaryColor", required = false)
    String getShareDailyBGComplementaryColor();

    @XBridgeParamField(isGetter = true, keyPath = "shareDailyBGUrl", required = false)
    String getShareDailyBGUrl();

    @XBridgeParamField(isGetter = true, keyPath = "shareDailyH5Path", required = false)
    String getShareDailyH5Path();
}
