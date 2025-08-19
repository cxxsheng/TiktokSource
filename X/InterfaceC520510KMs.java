package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0KMs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC520510KMs extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "imageList", nestedClassType = InterfaceC520420KMj.class, required = false)
    List<InterfaceC520420KMj> getImageList();

    @XBridgeParamField(isGetter = true, keyPath = "materials", nestedClassType = C0KN0.class, required = false)
    List<C0KN0> getMaterials();

    @XBridgeParamField(isGetter = true, keyPath = "music", required = false)
    String getMusic();

    @XBridgeParamField(isGetter = true, keyPath = "needSave", required = true)
    Boolean getNeedSave();

    @XBridgeParamField(isGetter = false, keyPath = "imageList", nestedClassType = InterfaceC520420KMj.class, required = false)
    void setImageList(List<? extends InterfaceC520420KMj> list);

    @XBridgeParamField(isGetter = false, keyPath = "materials", nestedClassType = C0KN0.class, required = false)
    void setMaterials(List<? extends C0KN0> list);

    @XBridgeParamField(isGetter = false, keyPath = "music", required = false)
    void setMusic(String str);

    @XBridgeParamField(isGetter = false, keyPath = "needSave", required = true)
    void setNeedSave(Boolean bool);
}
