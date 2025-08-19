package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0p8Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1504190p8Y extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "des", required = false)
    String getDes();

    @XBridgeParamField(isGetter = true, keyPath = "enable", required = true)
    boolean getEnable();

    @XBridgeParamField(isGetter = true, keyPath = "guideDes", required = false)
    String getGuideDes();

    @XBridgeParamField(isGetter = true, keyPath = "guideSchema", required = false)
    String getGuideSchema();

    @XBridgeParamField(isGetter = true, keyPath = "negativeBtn", required = false)
    String getNegativeBtn();

    @XBridgeParamField(isGetter = true, keyPath = "positiveBtn", required = false)
    String getPositiveBtn();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_TITLE, required = false)
    String getTitle();
}
