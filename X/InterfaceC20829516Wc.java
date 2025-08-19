package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.16Wc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20829516Wc extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "bizCode", required = false)
    String getBizCode();

    @XBridgeParamField(isGetter = true, keyPath = "jato", nestedClassType = InterfaceC20829716We.class, required = false)
    InterfaceC20829716We getJato();

    @XBridgeParamField(isGetter = true, keyPath = "preCacheList", nestedClassType = InterfaceC20829816Wf.class, required = false)
    List<InterfaceC20829816Wf> getPreCacheList();

    @XBridgeParamField(isGetter = true, keyPath = "preDownload", primitiveClassType = String.class, required = false)
    List<String> getPreDownload();

    @XBridgeParamField(isGetter = true, keyPath = "preload", primitiveClassType = String.class, required = false)
    List<String> getPreload();
}
