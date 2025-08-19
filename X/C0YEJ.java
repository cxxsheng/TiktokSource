package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import java.util.Map;

/* renamed from: X.0YEJ, reason: invalid class name */
/* loaded from: classes15.dex */
public interface C0YEJ extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "card_rank", required = true)
    Number getCardRank();

    @XBridgeParamField(isGetter = true, keyPath = "extra_params", nestedClassType = C0YEL.class, required = true)
    C0YEL getExtraParams();

    @XBridgeParamField(isGetter = true, keyPath = "log_extra", required = true)
    Map<String, Object> getLogExtra();

    @XBridgeParamField(isGetter = true, keyPath = "mix_id", required = true)
    String getMixId();
}
