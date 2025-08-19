package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0cBZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1006340cBZ extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "entranceCovered", required = false)
    Boolean getEntranceCovered();

    @XBridgeParamField(isGetter = true, keyPath = "feedScrollDy", required = false)
    Number getFeedScrollDy();

    @XBridgeParamField(isGetter = true, keyPath = "feedScrolling", required = false)
    Boolean getFeedScrolling();

    @XBridgeParamField(isGetter = true, keyPath = "height", required = true)
    Number getHeight();

    @XBridgeParamField(isGetter = true, keyPath = "left", required = true)
    Number getLeft();

    @XBridgeParamField(isGetter = true, keyPath = "top", required = true)
    Number getTop();

    @XBridgeParamField(isGetter = true, keyPath = "width", required = true)
    Number getWidth();

    @XBridgeParamField(isGetter = false, keyPath = "entranceCovered", required = false)
    void setEntranceCovered(Boolean bool);

    @XBridgeParamField(isGetter = false, keyPath = "feedScrollDy", required = false)
    void setFeedScrollDy(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "feedScrolling", required = false)
    void setFeedScrolling(Boolean bool);

    @XBridgeParamField(isGetter = false, keyPath = "height", required = true)
    void setHeight(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "left", required = true)
    void setLeft(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "top", required = true)
    void setTop(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "width", required = true)
    void setWidth(Number number);
}
