package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.0uCL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1698740uCL extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "awemeId", required = true)
    String getAwemeId();

    @XBridgeParamField(isGetter = true, keyPath = "needAwemeModel", required = true)
    boolean getNeedAwemeModel();

    @XBridgeParamField(isGetter = true, keyPath = "needLogParams", required = true)
    boolean getNeedLogParams();

    @XBridgeParamField(isGetter = true, keyPath = "seriesId", required = true)
    String getSeriesId();

    @XBridgeParamField(isGetter = true, keyPath = "tagId", required = false)
    String getTagId();

    @XBridgeParamField(isGetter = true, keyPath = "type", required = true)
    String getType();
}
