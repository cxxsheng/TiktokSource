package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0hYI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1212630hYI extends XBaseModel {
    @XBridgeParamField(isGetter = true, keyPath = "alasrc", required = false)
    String getAlasrc();

    @XBridgeParamField(isGetter = true, keyPath = "album_id", required = true)
    String getAlbumId();

    @XBridgeParamField(isGetter = true, keyPath = "album_list_show_title", required = true)
    Number getAlbumListShowTitle();

    @XBridgeParamField(isGetter = true, keyPath = "current_count", required = true)
    Number getCurrentCount();

    @XBridgeParamField(isGetter = true, keyPath = "latest_seqs_count", required = true)
    Number getLatestSeqsCount();

    @XBridgeParamField(isGetter = true, keyPath = "mp_id", required = false)
    Number getMpId();

    @XBridgeParamField(isGetter = true, keyPath = "schema_type", required = false)
    Number getSchemaType();

    @XBridgeParamField(isGetter = true, keyPath = "seqs_count", required = true)
    Number getSeqsCount();

    @XBridgeParamField(isGetter = true, keyPath = "show_period", required = false)
    Boolean getShowPeriod();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_TITLE, required = true)
    String getTitle();
}
