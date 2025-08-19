package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import java.util.List;

/* renamed from: X.0hJD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1203280hJD extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "genreList", nestedClassType = InterfaceC1203260hJB.class, required = true)
    List<InterfaceC1203260hJB> getGenreList();

    @XBridgeParamField(isGetter = true, keyPath = "panelTitle", required = true)
    String getPanelTitle();
}
