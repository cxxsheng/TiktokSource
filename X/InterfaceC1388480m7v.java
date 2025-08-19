package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0m7v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public interface InterfaceC1388480m7v extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "callID", required = true)
    String getCallID();

    @XBridgeParamField(isGetter = true, keyPath = "infoStickerList", nestedClassType = InterfaceC1388470m7u.class, required = true)
    List<InterfaceC1388470m7u> getInfoStickerList();

    @XBridgeParamField(isGetter = true, keyPath = "needAppendAvatar", required = true)
    boolean getNeedAppendAvatar();

    @XBridgeParamField(isGetter = true, keyPath = "templateID", required = true)
    String getTemplateID();

    @XBridgeParamField(isGetter = true, keyPath = "textReplaceMap", required = true)
    Map<String, Object> getTextReplaceMap();

    @XBridgeParamField(isGetter = true, keyPath = "videoList", primitiveClassType = String.class, required = true)
    List<String> getVideoList();
}
