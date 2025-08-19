package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0KMb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC520340KMb extends XBaseParamModel {
    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "defaultTab", required = false)
    @XBridgeStringEnum(option = {"images", "shoot"})
    String getDefaultTab();

    @XBridgeParamField(isGetter = true, keyPath = "hideEditPage", required = false)
    Boolean getHideEditPage();

    @XBridgeParamField(isGetter = true, keyPath = "logParams", required = true)
    Map<String, Object> getLogParams();

    @XBridgeParamField(isGetter = true, keyPath = "maxImageCount", required = true)
    Number getMaxImageCount();

    @XBridgeParamField(isGetter = true, keyPath = "needMusic", required = true)
    boolean getNeedMusic();

    @XBridgeParamField(isGetter = true, keyPath = "showQuickAlbum", required = false)
    Boolean getShowQuickAlbum();

    @XBridgeParamField(isGetter = true, keyPath = "showQuickShoot", required = false)
    Boolean getShowQuickShoot();

    @XBridgeParamField(isGetter = true, keyPath = "supportVideo", required = false)
    Boolean getSupportVideo();

    @XBridgeParamField(isGetter = true, keyPath = "useOpenCreation", required = false)
    Boolean getUseOpenCreation();

    @XBridgeParamField(isGetter = true, keyPath = "videoConfig", nestedClassType = InterfaceC520350KMc.class, required = false)
    InterfaceC520350KMc getVideoConfig();

    @XBridgeParamField(isGetter = true, keyPath = "isUseCamera", required = false)
    Boolean isUseCamera();

    @XBridgeParamField(isGetter = true, keyPath = "isUseImageEdit", required = false)
    Boolean isUseImageEdit();
}
