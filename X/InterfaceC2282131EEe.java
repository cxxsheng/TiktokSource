package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.1EEe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public interface InterfaceC2282131EEe extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "awemeId", required = false)
    String getAwemeId();

    @XBridgeParamField(isGetter = true, keyPath = "count", required = true)
    Number getCount();

    @XBridgeParamField(isGetter = true, keyPath = "seriesId", required = true)
    String getSeriesId();

    @XBridgeParamField(isGetter = true, keyPath = "tagId", required = true)
    Number getTagId();
}
