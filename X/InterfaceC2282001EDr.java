package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.1EDr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public interface InterfaceC2282001EDr extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "author", required = true)
    String getAuthor();

    @XBridgeParamField(isGetter = true, keyPath = "authorId", required = true)
    String getAuthorId();

    @XBridgeParamField(isGetter = true, keyPath = "coverUrl", required = true)
    String getCoverUrl();

    @XBridgeParamField(isGetter = true, keyPath = "playUrl", required = true)
    String getPlayUrl();

    @XBridgeParamField(isGetter = true, keyPath = "promoteTagInfo", nestedClassType = InterfaceC2282061EDx.class, required = false)
    InterfaceC2282061EDx getPromoteTagInfo();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_TITLE, required = true)
    String getTitle();

    @XBridgeParamField(isGetter = true, keyPath = "useCount", required = true)
    Number getUseCount();

    @XBridgeParamField(isGetter = true, keyPath = "isCollected", required = true)
    Boolean isCollected();

    @XBridgeParamField(isGetter = false, keyPath = "author", required = true)
    void setAuthor(String str);

    @XBridgeParamField(isGetter = false, keyPath = "authorId", required = true)
    void setAuthorId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "isCollected", required = true)
    void setCollected(Boolean bool);

    @XBridgeParamField(isGetter = false, keyPath = "coverUrl", required = true)
    void setCoverUrl(String str);

    @XBridgeParamField(isGetter = false, keyPath = "playUrl", required = true)
    void setPlayUrl(String str);

    @XBridgeParamField(isGetter = false, keyPath = "promoteTagInfo", nestedClassType = InterfaceC2282061EDx.class, required = false)
    void setPromoteTagInfo(InterfaceC2282061EDx interfaceC2282061EDx);

    @XBridgeParamField(isGetter = false, keyPath = MiPushMessage.KEY_TITLE, required = true)
    void setTitle(String str);

    @XBridgeParamField(isGetter = false, keyPath = "useCount", required = true)
    void setUseCount(Number number);
}
