package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.scene.Scene;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0fFz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1124400fFz extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "emojiList", nestedClassType = InterfaceC1124440fG3.class, required = true)
    List<InterfaceC1124440fG3> getEmojiList();

    @XBridgeParamField(isGetter = true, keyPath = "logmap", required = true)
    Map<String, Object> getLogmap();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = Scene.SCENE_SERVICE, required = true)
    @XBridgeStringEnum(option = {"plantTree", "petElf"})
    String getScene();
}
