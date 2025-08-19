package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

@XBridgeParamModel
/* renamed from: X.18Mo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21314318Mo extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_CONTENT, required = true)
    String getContent();

    @XBridgeParamField(isGetter = true, keyPath = "linkGrade", required = false)
    Number getLinkGrade();

    @XBridgeParamField(isGetter = true, keyPath = "linkSchema", required = false)
    String getLinkSchema();

    @XBridgeParamField(isGetter = true, keyPath = "linkText", required = false)
    String getLinkText();

    @XBridgeParamField(isGetter = true, keyPath = "type", required = true)
    Number getType();
}
