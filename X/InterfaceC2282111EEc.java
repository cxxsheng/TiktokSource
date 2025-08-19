package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.1EEc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public interface InterfaceC2282111EEc extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "brifeAwemeList", primitiveClassType = String.class, required = true)
    List<String> getBrifeAwemeList();

    @XBridgeParamField(isGetter = true, keyPath = "hasMore", required = true)
    Boolean getHasMore();

    @XBridgeParamField(isGetter = true, keyPath = "seriesId", required = true)
    String getSeriesId();

    @XBridgeParamField(isGetter = true, keyPath = "tagId", required = true)
    Number getTagId();

    @XBridgeParamField(isGetter = false, keyPath = "brifeAwemeList", primitiveClassType = String.class, required = true)
    void setBrifeAwemeList(List<String> list);

    @XBridgeParamField(isGetter = false, keyPath = "hasMore", required = true)
    void setHasMore(Boolean bool);

    @XBridgeParamField(isGetter = false, keyPath = "seriesId", required = true)
    void setSeriesId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "tagId", required = true)
    void setTagId(Number number);
}
