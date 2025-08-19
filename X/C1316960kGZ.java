package X;

import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.DisplayReminderManager;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.Platform;

/* renamed from: X.0kGZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316960kGZ {
    public RemindEvent LIZ;
    public final /* synthetic */ DisplayReminderManager LIZIZ;

    public final RemindEvent LIZ() {
        RemindEvent remindEventLIZLLL = this.LIZIZ.LIZLLL.LIZLLL();
        if (remindEventLIZLLL == null) {
            return null;
        }
        Platform.LIZ.getClass();
        if (System.currentTimeMillis() >= remindEventLIZLLL.LJIIJJI() || C1317420kHJ.LIZ(remindEventLIZLLL)) {
            this.LIZIZ.LIZLLL.LJIIL(null);
            this.LIZ = null;
        }
        return this.LIZ;
    }

    public C1316960kGZ(DisplayReminderManager displayReminderManager) {
        this.LIZIZ = displayReminderManager;
        this.LIZ = displayReminderManager.LIZLLL.LIZLLL();
    }
}
