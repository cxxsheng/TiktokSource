package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0KMY, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KMY extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "imageList", nestedClassType = C0KMZ.class, required = false)
    List<C0KMZ> getImageList();

    @XBridgeParamField(isGetter = true, keyPath = "materials", nestedClassType = C0KMX.class, required = false)
    List<C0KMX> getMaterials();

    @XBridgeParamField(isGetter = true, keyPath = "music", required = false)
    String getMusic();

    @XBridgeParamField(isGetter = true, keyPath = "needSave", required = true)
    Boolean getNeedSave();

    @XBridgeParamField(isGetter = false, keyPath = "imageList", nestedClassType = C0KMZ.class, required = false)
    void setImageList(List<? extends C0KMZ> list);

    @XBridgeParamField(isGetter = false, keyPath = "materials", nestedClassType = C0KMX.class, required = false)
    void setMaterials(List<? extends C0KMX> list);

    @XBridgeParamField(isGetter = false, keyPath = "music", required = false)
    void setMusic(String str);

    @XBridgeParamField(isGetter = false, keyPath = "needSave", required = true)
    void setNeedSave(Boolean bool);
}
