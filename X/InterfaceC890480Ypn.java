package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.Map;

@XBridgeParamModel
/* renamed from: X.0Ypn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public interface InterfaceC890480Ypn extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "aweme_id", required = true)
    String getAwemeId();

    @XBridgeParamField(isGetter = true, keyPath = "aweme_index", required = true)
    Number getAwemeIndex();

    @XBridgeParamField(isGetter = true, keyPath = "log_extra", required = true)
    Map<String, Object> getLogExtra();

    @XBridgeParamField(isGetter = true, keyPath = "sessionid", required = true)
    String getSessionid();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "type", required = false)
    @XBridgeStringEnum(option = {LiveAudienceAvatarConfig.DEFAULT, "social"})
    String getType();
}
