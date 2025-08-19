package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.0LFb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC544000LFb extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "hashtagTitleMarkers", nestedClassType = InterfaceC544060LFh.class, required = false)
    List<InterfaceC544060LFh> getHashtagTitleMarkers();

    @XBridgeParamField(isGetter = true, keyPath = "mentionTitleMarkers", nestedClassType = InterfaceC544070LFi.class, required = false)
    List<InterfaceC544070LFi> getMentionTitleMarkers();

    @XBridgeParamField(isGetter = true, keyPath = "shortTitle", required = false)
    String getShortTitle();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_TITLE, required = false)
    String getTitle();
}
