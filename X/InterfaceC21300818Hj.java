package X;

import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeParamField;
import com.bytedance.sdk.xbridge.cn.registry.core.annotation.XBridgeResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

@XBridgeResultModel
/* renamed from: X.18Hj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21300818Hj extends XBaseResultModel {
    @XBridgeParamField(isGetter = true, keyPath = "alarmOffset", required = false)
    Number getAlarmOffset();

    @XBridgeParamField(isGetter = true, keyPath = "allDay", required = false)
    Boolean getAllDay();

    @XBridgeParamField(isGetter = true, keyPath = "endDate", required = true)
    Number getEndDate();

    @XBridgeParamField(isGetter = true, keyPath = "location", required = false)
    String getLocation();

    @XBridgeParamField(isGetter = true, keyPath = "notes", required = false)
    String getNotes();

    @XBridgeParamField(isGetter = true, keyPath = "startDate", required = true)
    Number getStartDate();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_TITLE, required = false)
    String getTitle();

    @XBridgeParamField(isGetter = true, keyPath = "url", required = false)
    String getUrl();

    @XBridgeParamField(isGetter = false, keyPath = "alarmOffset", required = false)
    void setAlarmOffset(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "allDay", required = false)
    void setAllDay(Boolean bool);

    @XBridgeParamField(isGetter = false, keyPath = "endDate", required = true)
    void setEndDate(Number number);

    @XBridgeParamField(isGetter = false, keyPath = "location", required = false)
    void setLocation(String str);

    @XBridgeParamField(isGetter = false, keyPath = "notes", required = false)
    void setNotes(String str);

    @XBridgeParamField(isGetter = false, keyPath = "startDate", required = true)
    void setStartDate(Number number);

    @XBridgeParamField(isGetter = false, keyPath = MiPushMessage.KEY_TITLE, required = false)
    void setTitle(String str);

    @XBridgeParamField(isGetter = false, keyPath = "url", required = false)
    void setUrl(String str);
}
