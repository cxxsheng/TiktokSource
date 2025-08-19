package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0KKp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC519960KKp extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "bizData", nestedClassType = InterfaceC519930KKm.class, required = true)
    InterfaceC519930KKm getBizData();

    @XBridgeParamField(isGetter = true, keyPath = "challengeID", required = false)
    String getChallengeID();

    @XBridgeParamField(isGetter = true, keyPath = "instances", nestedClassType = InterfaceC519940KKn.class, required = true)
    List<InterfaceC519940KKn> getInstances();

    @XBridgeParamField(isGetter = true, keyPath = "logParams", required = false)
    Map<String, Object> getLogParams();

    @XBridgeParamField(isGetter = true, keyPath = "music", nestedClassType = InterfaceC519990KKs.class, required = false)
    InterfaceC519990KKs getMusic();

    @XBridgeParamField(isGetter = true, keyPath = "poi", nestedClassType = InterfaceC520010KKu.class, required = false)
    InterfaceC520010KKu getPoi();

    @XBridgeParamField(isGetter = true, keyPath = "poiRatingInfo", nestedClassType = InterfaceC520000KKt.class, required = false)
    InterfaceC520000KKt getPoiRatingInfo();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_TITLE, required = false)
    String getTitle();
}
