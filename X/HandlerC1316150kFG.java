package X;

import android.os.Message;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ContinuousTimeCalculator;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.framework.Trigger;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.DisplayReminderManager;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.core.UsageStatistic;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kFG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class HandlerC1316150kFG extends TransmitHandler {
    static {
        new Object() { // from class: X.0kFH
        };
    }

    public HandlerC1316150kFG() {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    }

    public final void LJI() {
        QmiHandler.removeMessages2(this, 1);
        if (!QmiHandler.hasMessages2(this, 2)) {
            sendEmptyMessageDelayed(2, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        }
        C1316590kFy c1316590kFy = AntiAddictionNoticeComponent.h.LIZLLL;
        if (c1316590kFy != null && C1316590kFy.LIZ(c1316590kFy) != null) {
            UsageStatistic usageStatistic = AntiAddictionNoticeComponent.h;
            if (usageStatistic.LIZLLL != null) {
                if (!usageStatistic.LIZJ.isRunning()) {
                    usageStatistic.LIZJ.start();
                }
                usageStatistic.LJI();
                return;
            }
            return;
        }
        AntiAddictionNoticeComponent.h.LIZJ();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        try {
            StackCarrier.replay(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
            int i = msg.what;
            if (i != 1) {
                if (i == 2) {
                    AntiAddictionNoticeComponent.h.LJI();
                    sendEmptyMessageDelayed(2, ContinuousTimeCalculator.getCheckGap());
                    Task.callInBackground(new Callable() { // from class: X.0kGy
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            DisplayReminderManager displayReminderManager = AntiAddictionNoticeComponent.i;
                            displayReminderManager.getClass();
                            C1317910kI6.LIZ();
                            ((C1317560kHX) displayReminderManager.LJIJ.getValue()).LIZ();
                            AntiAddictionNoticeComponent.i.LJII(Trigger.STATISTIC_UPDATE);
                            return Unit.INSTANCE;
                        }
                    });
                }
            } else {
                QmiHandler.removeMessages2(this, 2);
                UsageStatistic usageStatistic = AntiAddictionNoticeComponent.h;
                if (usageStatistic.LIZLLL != null) {
                    usageStatistic.LJI();
                    usageStatistic.LIZLLL = null;
                    usageStatistic.LIZJ.reset();
                }
            }
        } finally {
            StackCarrier.restore();
        }
    }
}
