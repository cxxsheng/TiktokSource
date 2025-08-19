package X;

import com.bytedance.bdp.app.miniapp.se.subscribe.constant.SubscribeMessageConstant$ReminderStatus;

/* renamed from: X.0wsk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1801910wsk {
    public static String LIZ(Long l) {
        SubscribeMessageConstant$ReminderStatus subscribeMessageConstant$ReminderStatus = SubscribeMessageConstant$ReminderStatus.OPEN;
        long status = subscribeMessageConstant$ReminderStatus.getStatus();
        if (l != null && l.longValue() == status) {
            return subscribeMessageConstant$ReminderStatus.getDesc();
        }
        SubscribeMessageConstant$ReminderStatus subscribeMessageConstant$ReminderStatus2 = SubscribeMessageConstant$ReminderStatus.CLOSE;
        long status2 = subscribeMessageConstant$ReminderStatus2.getStatus();
        if (l != null && l.longValue() == status2) {
            return subscribeMessageConstant$ReminderStatus2.getDesc();
        }
        return SubscribeMessageConstant$ReminderStatus.NOT_USED.getDesc();
    }
}
