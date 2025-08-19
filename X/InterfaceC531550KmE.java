package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0KmE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC531550KmE extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "error", nestedClassType = InterfaceC531590KmI.class, required = false)
    InterfaceC531590KmI getError();

    @XBridgeParamField(isGetter = true, keyPath = "recommendWords", primitiveClassType = String.class, required = false)
    List<String> getRecommendWords();

    @XBridgeParamField(isGetter = true, keyPath = "searchTips", required = false)
    String getSearchTips();

    @XBridgeParamField(isGetter = false, keyPath = "error", nestedClassType = InterfaceC531590KmI.class, required = false)
    void setError(InterfaceC531590KmI interfaceC531590KmI);

    @XBridgeParamField(isGetter = false, keyPath = "recommendWords", primitiveClassType = String.class, required = false)
    void setRecommendWords(List<String> list);

    @XBridgeParamField(isGetter = false, keyPath = "searchTips", required = false)
    void setSearchTips(String str);
}
