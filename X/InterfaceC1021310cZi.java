package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0cZi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1021310cZi extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "awemeList", required = false)
    List<Object> getAwemeList();

    @XBridgeParamField(isGetter = true, keyPath = "hasMore", required = false)
    Boolean getHasMore();

    @XBridgeParamField(isGetter = true, keyPath = "imprId", required = false)
    String getImprId();

    @XBridgeParamField(isGetter = true, keyPath = "insertBefore", required = false)
    Boolean getInsertBefore();

    @XBridgeParamField(isGetter = true, keyPath = "page", required = false)
    Number getPage();

    @XBridgeParamField(isGetter = true, keyPath = "reactId", required = false)
    String getReactId();
}
