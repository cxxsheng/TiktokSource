package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;

@XBridgeResultModel
/* renamed from: X.0KGO, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KGO extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "chapterAutoApply", required = true)
    Number getChapterAutoApply();

    @XBridgeParamField(isGetter = false, keyPath = "chapterAutoApply", required = true)
    void setChapterAutoApply(Number number);
}
