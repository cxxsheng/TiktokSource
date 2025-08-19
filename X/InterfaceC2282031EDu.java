package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.1EDu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public interface InterfaceC2282031EDu extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "chartId", required = true)
    String getChartId();

    @XBridgeParamField(isGetter = true, keyPath = "containsMusic", required = true)
    boolean getContainsMusic();

    @XBridgeParamField(isGetter = true, keyPath = "itemCount", required = true)
    Number getItemCount();

    @XBridgeParamField(isGetter = true, keyPath = "musicId", required = true)
    String getMusicId();

    @XBridgeParamField(isGetter = true, keyPath = "version", required = false)
    String getVersion();
}
