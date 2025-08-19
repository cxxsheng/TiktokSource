package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;

/* renamed from: X.0hHk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1202370hHk extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "enterGroupId", required = false)
    String getEnterGroupId();

    @XBridgeParamField(isGetter = true, keyPath = "imprId", required = false)
    String getImprId();

    @XBridgeParamField(isGetter = true, keyPath = "logPb", required = false)
    String getLogPb();

    @XBridgeParamField(isGetter = true, keyPath = "searchPosition", required = false)
    String getSearchPosition();

    @XBridgeParamField(isGetter = true, keyPath = "trendingName", required = false)
    String getTrendingName();

    @XBridgeParamField(isGetter = true, keyPath = "wordsNum", required = false)
    Number getWordsNum();

    @XBridgeParamField(isGetter = true, keyPath = "wordsSource", required = false)
    String getWordsSource();
}
