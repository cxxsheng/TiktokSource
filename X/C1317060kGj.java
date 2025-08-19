package X;

import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;

/* renamed from: X.0kGj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317060kGj {
    public static final String LIZ(RemindEvent remindEvent) {
        if (remindEvent == null) {
            return "";
        }
        if (remindEvent.LJIIJ() == 4) {
            return "test_only";
        }
        if (remindEvent.LJIIIZ() == 3) {
            return "stop";
        }
        if (remindEvent.LJIIJ() == 1) {
            return "auto";
        }
        if (remindEvent.LJIIIZ() == 4) {
            return "rest";
        }
        if (remindEvent.LJIIIZ() != 5 && remindEvent.LJIIIZ() != 16) {
            return "";
        }
        return "sleep";
    }
}
