package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.16LP, reason: invalid class name */
/* loaded from: classes38.dex */
public interface C16LP extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "chatName", required = false)
    String getChatName();

    @XBridgeParamField(isGetter = true, keyPath = "chatType", required = false)
    Number getChatType();

    @XBridgeParamField(isGetter = true, keyPath = "cid", required = false)
    String getCid();

    @XBridgeParamField(isGetter = true, keyPath = "customToast", required = false)
    String getCustomToast();

    @XBridgeParamField(isGetter = true, keyPath = "defaultContent", required = false)
    String getDefaultContent();

    @XBridgeParamField(isGetter = true, keyPath = "enableClearBtn", required = false)
    Boolean getEnableClearBtn();

    @XBridgeParamField(isGetter = true, keyPath = "enableVideoBtn", required = false)
    Boolean getEnableVideoBtn();

    @XBridgeParamField(isGetter = true, keyPath = "hideQuickEmojiReply", required = false)
    Boolean getHideQuickEmojiReply();

    @XBridgeParamField(isGetter = true, keyPath = "imExtra", required = false)
    Map<String, Object> getImExtra();

    @XBridgeParamField(isGetter = true, keyPath = "itemId", required = true)
    String getItemId();

    @XBridgeParamField(isGetter = true, keyPath = "platform", required = true)
    String getPlatform();

    @XBridgeParamField(isGetter = true, keyPath = "secUid", required = false)
    String getSecUid();

    @XBridgeParamField(isGetter = true, keyPath = "separateMsg", required = false)
    Boolean getSeparateMsg();

    @XBridgeParamField(isGetter = true, keyPath = "uid", required = false)
    String getUid();
}
