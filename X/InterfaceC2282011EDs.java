package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.1EDs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public interface InterfaceC2282011EDs extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "avatarUrl", required = true)
    String getAvatarUrl();

    @XBridgeParamField(isGetter = true, keyPath = "awemeId", required = true)
    String getAwemeId();

    @XBridgeParamField(isGetter = true, keyPath = "coverUrl", required = true)
    String getCoverUrl();

    @XBridgeParamField(isGetter = true, keyPath = "diggCount", required = true)
    String getDiggCount();

    @XBridgeParamField(isGetter = true, keyPath = "nickName", required = true)
    String getNickName();

    @XBridgeParamField(isGetter = true, keyPath = "playUrl", required = true)
    String getPlayUrl();

    @XBridgeParamField(isGetter = true, keyPath = "templateId", required = false)
    String getTemplateId();

    @XBridgeParamField(isGetter = false, keyPath = "avatarUrl", required = true)
    void setAvatarUrl(String str);

    @XBridgeParamField(isGetter = false, keyPath = "awemeId", required = true)
    void setAwemeId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "coverUrl", required = true)
    void setCoverUrl(String str);

    @XBridgeParamField(isGetter = false, keyPath = "diggCount", required = true)
    void setDiggCount(String str);

    @XBridgeParamField(isGetter = false, keyPath = "nickName", required = true)
    void setNickName(String str);

    @XBridgeParamField(isGetter = false, keyPath = "playUrl", required = true)
    void setPlayUrl(String str);

    @XBridgeParamField(isGetter = false, keyPath = "templateId", required = false)
    void setTemplateId(String str);
}
