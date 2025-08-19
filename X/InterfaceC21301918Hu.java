package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.18Hu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21301918Hu extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "confirmTitle", required = true)
    String getConfirmTitle();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_CONTENT, required = true)
    String getContent();

    @XBridgeParamField(isGetter = true, keyPath = "contentHighlights", nestedClassType = C18JB.class, required = true)
    List<C18JB> getContentHighlights();

    @XBridgeParamField(isGetter = true, keyPath = "headImageURL", required = true)
    String getHeadImageURL();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_TITLE, required = true)
    String getTitle();
}
