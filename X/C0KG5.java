package X;

import com.bytedance.scene.Scene;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0KG5, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KG5 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "coin_guess_words", nestedClassType = C0KG8.class, required = true)
    List<C0KG8> getCoinGuessWords();

    @XBridgeParamField(isGetter = true, keyPath = Scene.SCENE_SERVICE, required = true)
    Number getScene();
}
