package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import java.util.Map;

/* renamed from: X.0ddY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1062130ddY extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "author", required = true)
    Map<String, Object> getAuthor();

    @XBridgeParamField(isGetter = true, keyPath = "awemeInfo", required = false)
    Map<String, Object> getAwemeInfo();

    @XBridgeParamField(isGetter = true, keyPath = "commentCountTotal", required = true)
    Number getCommentCountTotal();

    @XBridgeParamField(isGetter = true, keyPath = "itemID", required = true)
    String getItemID();
}
