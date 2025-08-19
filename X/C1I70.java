package X;

import com.bytedance.bdp.app.miniapp.se.subscribe.constant.SubscribeMessageConstant$ReminderType;

/* renamed from: X.1I70, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I70 {
    public static String LIZ(Long l) {
        SubscribeMessageConstant$ReminderType subscribeMessageConstant$ReminderType = SubscribeMessageConstant$ReminderType.MESSAGE_NOTICE;
        long type = subscribeMessageConstant$ReminderType.getType();
        if (l != null && l.longValue() == type) {
            return subscribeMessageConstant$ReminderType.getDesc();
        }
        SubscribeMessageConstant$ReminderType subscribeMessageConstant$ReminderType2 = SubscribeMessageConstant$ReminderType.PUSH;
        long type2 = subscribeMessageConstant$ReminderType2.getType();
        if (l != null && l.longValue() == type2) {
            return subscribeMessageConstant$ReminderType2.getDesc();
        }
        SubscribeMessageConstant$ReminderType subscribeMessageConstant$ReminderType3 = SubscribeMessageConstant$ReminderType.FEED;
        long type3 = subscribeMessageConstant$ReminderType3.getType();
        if (l != null && l.longValue() == type3) {
            return subscribeMessageConstant$ReminderType3.getDesc();
        }
        return SubscribeMessageConstant$ReminderType.UNKNOWN.getDesc();
    }
}
