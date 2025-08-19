package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeResultModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import java.util.List;

@XBridgeResultModel
/* renamed from: X.0KNJ, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KNJ extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "imageList", nestedClassType = C0KNK.class, required = true)
    List<C0KNK> getImageList();

    @XBridgeParamField(isGetter = true, keyPath = "materials", nestedClassType = C0KN7.class, required = false)
    List<C0KN7> getMaterials();

    @XBridgeParamField(isGetter = true, keyPath = "music", required = true)
    String getMusic();

    @XBridgeParamField(isGetter = true, keyPath = "musicId", required = true)
    String getMusicId();

    @XBridgeParamField(isGetter = true, keyPath = "size", required = true)
    Number getSize();

    @XBridgeParamField(isGetter = false, keyPath = "imageList", nestedClassType = C0KNK.class, required = true)
    void setImageList(List<? extends C0KNK> list);

    @XBridgeParamField(isGetter = false, keyPath = "materials", nestedClassType = C0KN7.class, required = false)
    void setMaterials(List<? extends C0KN7> list);

    @XBridgeParamField(isGetter = false, keyPath = "music", required = true)
    void setMusic(String str);

    @XBridgeParamField(isGetter = false, keyPath = "musicId", required = true)
    void setMusicId(String str);

    @XBridgeParamField(isGetter = false, keyPath = "size", required = true)
    void setSize(Number number);
}
