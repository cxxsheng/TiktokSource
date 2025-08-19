package X;

import android.app.Activity;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.TeenAntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.AddictionBlockStrategy;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0kGm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class RunnableC1317090kGm implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AddictionBlockStrategy a;

    public RunnableC1317090kGm(AddictionBlockStrategy addictionBlockStrategy) {
        this.a = addictionBlockStrategy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        AddictionBlockStrategy addictionBlockStrategyLIZ;
        Activity topActivity = ActivityStack.getTopActivity();
        if ((topActivity instanceof InterfaceC1315280kDr) && ((InterfaceC1315280kDr) topActivity).M2()) {
            ALog.i("teen_anti_addiction", "account switch, already block.");
            return;
        }
        C1317080kGl c1317080kGl = TeenAntiAddictionNoticeComponent.h;
        if (c1317080kGl == null || (addictionBlockStrategyLIZ = c1317080kGl.LIZ()) == null) {
            return;
        }
        AddictionBlockStrategy addictionBlockStrategy = this.a;
        if (!addictionBlockStrategyLIZ.getBlockStatus() || TeenAntiAddictionNoticeComponent.a.LIZJ() >= addictionBlockStrategyLIZ.getBlockEndTime() || addictionBlockStrategyLIZ.getRemainBlockDuration() <= 0) {
            return;
        }
        ALog.i("teen_anti_addiction", "account switch, time to block -->");
        TeenAntiAddictionNoticeComponent.LJ(topActivity, addictionBlockStrategy);
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "TeenAntiAddictionNoticeComponent$loopForBlock$1_run");
        transmitHandler.postDelayed(new RunnableC1317090kGm(addictionBlockStrategy), 1000L);
    }
}
