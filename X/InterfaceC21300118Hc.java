package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.18Hc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21300118Hc extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "avatar", required = false)
    String getAvatar();

    @XBridgeParamField(isGetter = true, keyPath = "groupAlias", required = false)
    String getGroupAlias();

    @XBridgeParamField(isGetter = true, keyPath = "nickname", required = false)
    String getNickname();

    @XBridgeParamField(isGetter = false, keyPath = "avatar", required = false)
    void setAvatar(String str);

    @XBridgeParamField(isGetter = false, keyPath = "groupAlias", required = false)
    void setGroupAlias(String str);

    @XBridgeParamField(isGetter = false, keyPath = "nickname", required = false)
    void setNickname(String str);
}
