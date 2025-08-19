package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;

@XBridgeParamModel
/* renamed from: X.15ss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20701915ss extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "containerName", required = false)
    String getContainerName();

    @XBridgeParamField(isGetter = true, keyPath = "headerImageLocalPath", required = false)
    String getHeaderImageLocalPath();

    @XBridgeParamField(isGetter = true, keyPath = "image", required = false)
    String getImage();

    @XBridgeParamField(isGetter = true, keyPath = "listCellCount", required = false)
    Number getListCellCount();

    @XBridgeParamField(isGetter = true, keyPath = "listName", required = false)
    String getListName();

    @XBridgeParamField(isGetter = true, keyPath = "roundedOffset", required = false)
    Number getRoundedOffset();

    @XBridgeParamField(isGetter = true, keyPath = "shareLinkDesc", required = false)
    String getShareLinkDesc();

    @XBridgeParamField(isGetter = true, keyPath = "shareTitle", required = false)
    String getShareTitle();

    @XBridgeParamField(isGetter = true, keyPath = "shareUrl", required = false)
    String getShareUrl();
}
