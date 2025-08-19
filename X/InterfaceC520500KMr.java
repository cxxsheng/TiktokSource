package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0KMr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC520500KMr extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "imageList", nestedClassType = InterfaceC520380KMf.class, required = false)
    List<InterfaceC520380KMf> getImageList();

    @XBridgeParamField(isGetter = true, keyPath = "materials", nestedClassType = InterfaceC520440KMl.class, required = false)
    List<InterfaceC520440KMl> getMaterials();

    @XBridgeParamField(isGetter = true, keyPath = "music", required = false)
    String getMusic();

    @XBridgeParamField(isGetter = true, keyPath = "needSave", required = true)
    Boolean getNeedSave();

    @XBridgeParamField(isGetter = false, keyPath = "imageList", nestedClassType = InterfaceC520380KMf.class, required = false)
    void setImageList(List<? extends InterfaceC520380KMf> list);

    @XBridgeParamField(isGetter = false, keyPath = "materials", nestedClassType = InterfaceC520440KMl.class, required = false)
    void setMaterials(List<? extends InterfaceC520440KMl> list);

    @XBridgeParamField(isGetter = false, keyPath = "music", required = false)
    void setMusic(String str);

    @XBridgeParamField(isGetter = false, keyPath = "needSave", required = true)
    void setNeedSave(Boolean bool);
}
