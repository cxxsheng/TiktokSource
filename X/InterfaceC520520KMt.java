package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0KMt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC520520KMt extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "imageID", required = false)
    String getImageID();

    @XBridgeParamField(isGetter = true, keyPath = "imageIndex", required = false)
    Number getImageIndex();

    @XBridgeParamField(isGetter = true, keyPath = "logParams", required = true)
    Map<String, Object> getLogParams();

    @XBridgeParamField(isGetter = true, keyPath = "needMusic", required = true)
    boolean getNeedMusic();

    @XBridgeParamField(isGetter = true, keyPath = "useOpenCreation", required = false)
    Boolean getUseOpenCreation();

    @XBridgeParamField(isGetter = true, keyPath = "isUseImageEdit", required = false)
    Boolean isUseImageEdit();
}
