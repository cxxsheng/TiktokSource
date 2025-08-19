package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import java.util.List;

/* renamed from: X.0xpf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1838440xpf extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "bindEffects", required = true)
    List<Object> getBindEffects();

    @XBridgeParamField(isGetter = true, keyPath = "collection", required = true)
    List<Object> getCollection();

    @XBridgeParamField(isGetter = true, keyPath = "cursor", required = true)
    Number getCursor();

    @XBridgeParamField(isGetter = true, keyPath = "effects", required = true)
    List<Object> getEffects();

    @XBridgeParamField(isGetter = true, keyPath = "hasMore", required = true)
    Boolean getHasMore();

    @XBridgeParamField(isGetter = true, keyPath = "searchID", required = true)
    String getSearchID();

    @XBridgeParamField(isGetter = true, keyPath = "searchTips", required = true)
    String getSearchTips();

    @XBridgeParamField(isGetter = true, keyPath = "isUseHot", required = true)
    Boolean isUseHot();

    @XBridgeParamField(isGetter = false, keyPath = "bindEffects", required = true)
    void setBindEffects(List<? extends Object> list);

    @XBridgeParamField(isGetter = false, keyPath = "collection", required = true)
    void setCollection(List<? extends Object> list);

    @XBridgeParamField(isGetter = false, keyPath = "cursor", required = true)
    void setCursor(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "effects", required = true)
    void setEffects(List<? extends Object> list);

    @XBridgeParamField(isGetter = false, keyPath = "hasMore", required = true)
    void setHasMore(Boolean bool);

    @XBridgeParamField(isGetter = false, keyPath = "searchID", required = true)
    void setSearchID(String str);

    @XBridgeParamField(isGetter = false, keyPath = "searchTips", required = true)
    void setSearchTips(String str);

    @XBridgeParamField(isGetter = false, keyPath = "isUseHot", required = true)
    void setUseHot(Boolean bool);
}
