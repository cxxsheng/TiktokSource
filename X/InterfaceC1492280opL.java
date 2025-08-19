package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0opL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1492280opL extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "ai_biz_extra", required = false)
    Map<String, Object> getAiBizExtra();

    @XBridgeParamField(isGetter = true, keyPath = "cid", required = false)
    String getCid();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_CONTENT, required = true)
    Map<String, Object> getContent();

    @XBridgeParamField(isGetter = true, keyPath = "log_extra", required = false)
    Map<String, Object> getLogExtra();

    @XBridgeParamField(isGetter = true, keyPath = "need_snack_bar", required = false)
    Boolean getNeedSnackBar();

    @XBridgeParamField(isGetter = true, keyPath = AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, required = false)
    String getPath();

    @XBridgeParamField(isGetter = true, keyPath = "relative_path", required = false)
    String getRelativePath();

    @XBridgeParamField(isGetter = true, keyPath = "secUid", required = false)
    String getSecUid();

    @XBridgeParamField(isGetter = true, keyPath = "snack_bar_bottom_offset", required = false)
    Number getSnackBarBottomOffset();

    @XBridgeParamField(isGetter = true, keyPath = "type", required = true)
    Number getType();

    @XBridgeParamField(isGetter = true, keyPath = "uid", required = false)
    String getUid();
}
