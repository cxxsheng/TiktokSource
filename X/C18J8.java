package X;

import com.bytedance.ies.xbridge.annotation.XBridgeParamField;
import com.bytedance.ies.xbridge.annotation.XBridgeParamModel;
import com.bytedance.ies.xbridge.annotation.XBridgeStringEnum;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

@XBridgeParamModel
/* renamed from: X.18J8, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C18J8 extends XBaseParamModel {
    @XBridgeParamField(isGetter = true, keyPath = "alarmOffset", required = false)
    Number getAlarmOffset();

    @XBridgeParamField(isGetter = true, keyPath = "allDay", required = false)
    Boolean getAllDay();

    @XBridgeParamField(isGetter = true, keyPath = "calendarName", required = false)
    String getCalendarName();

    @XBridgeParamField(isGetter = true, keyPath = "endDate", required = true)
    Number getEndDate();

    @XBridgeParamField(isGetter = true, keyPath = "identifier", required = true)
    String getIdentifier();

    @XBridgeParamField(isGetter = true, keyPath = "location", required = false)
    String getLocation();

    @XBridgeParamField(isGetter = true, keyPath = "notes", required = false)
    String getNotes();

    @XBridgeParamField(isGetter = true, keyPath = "repeatCount", required = true)
    Number getRepeatCount();

    @XBridgeParamField(isEnum = true, isGetter = true, keyPath = "repeatFrequency", required = true)
    @XBridgeStringEnum(option = {"DAILY", "MONTHLY", "WEEKLY", "YEARLY", "daily", "monthly", "weekly", "yearly"})
    String getRepeatFrequency();

    @XBridgeParamField(isGetter = true, keyPath = "repeatInterval", required = true)
    Number getRepeatInterval();

    @XBridgeParamField(isGetter = true, keyPath = "startDate", required = true)
    Number getStartDate();

    @XBridgeParamField(isGetter = true, keyPath = MiPushMessage.KEY_TITLE, required = false)
    String getTitle();

    @XBridgeParamField(isGetter = true, keyPath = "url", required = false)
    String getUrl();
}
