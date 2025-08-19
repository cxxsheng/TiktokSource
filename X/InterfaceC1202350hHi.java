package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

@XBridgeParamModel
/* renamed from: X.0hHi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1202350hHi extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "clientServerExtra", required = false)
    String getClientServerExtra();

    @XBridgeParamField(isGetter = true, keyPath = "disableFunctions", primitiveClassType = String.class, required = false)
    List<String> getDisableFunctions();

    @XBridgeParamField(isGetter = true, keyPath = "logExtra", nestedClassType = InterfaceC1202370hHk.class, required = false)
    InterfaceC1202370hHk getLogExtra();

    @XBridgeParamField(isGetter = true, keyPath = "mode", required = true)
    String getMode();

    @XBridgeParamField(isGetter = true, keyPath = "patternExtra", nestedClassType = InterfaceC1202380hHl.class, required = false)
    InterfaceC1202380hHl getPatternExtra();

    @XBridgeParamField(isGetter = true, keyPath = "placeholder", required = false)
    String getPlaceholder();

    @XBridgeParamField(isGetter = true, keyPath = "queries", nestedClassType = InterfaceC1202390hHm.class, required = false)
    List<InterfaceC1202390hHm> getQueries();

    @XBridgeParamField(isGetter = true, keyPath = "query", required = false)
    String getQuery();

    @XBridgeParamField(isGetter = true, keyPath = "source", required = false)
    String getSource();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_TITLE, required = false)
    String getTitle();
}
