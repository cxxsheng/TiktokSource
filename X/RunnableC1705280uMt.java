package X;

import Y.ACallableS400S0100000_13;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0uMt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class RunnableC1705280uMt implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1705290uMu a;

    public RunnableC1705280uMt(C1705290uMu c1705290uMu) {
        this.a = c1705290uMu;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Integer numValueOf;
        StringBuilder sb = new StringBuilder("yyyyyyyyyyy mobRunnable ");
        ArrayList<Message> arrayList = this.a.LIZLLL;
        List list = null;
        if (arrayList != null) {
            numValueOf = Integer.valueOf(arrayList.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(' ');
        sb.append(this.a);
        IMLog.LIZ(sb.toString());
        if (!this.a.LIZLLL.isEmpty()) {
            try {
                Object objClone = this.a.LIZLLL.clone();
                if (objClone instanceof List) {
                    list = (List) objClone;
                }
                this.a.LIZLLL.clear();
                ImTask.callInBackground("IMChatManager_mobRunnable", new ACallableS400S0100000_13(list, 8));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.ut.NewMessageState$mobRunnable$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                IMLog.LIZJ("Mob Message Item error" + th);
            }
        }
        this.a.LIZ();
    }
}
