package X;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.util.ArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.legoImp.task.ReceiverLeakFixTask;
import java.util.Set;

/* renamed from: X.02dM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C674102dM extends C671802cz {
    public final /* synthetic */ ReceiverLeakFixTask a;

    public C674102dM(ReceiverLeakFixTask receiverLeakFixTask) {
        this.a = receiverLeakFixTask;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        final int iHashCode = activity.hashCode();
        ThreadUtils.LIZJ(30000L, new Runnable() { // from class: X.02dN
            @Override // java.lang.Runnable
            public final void run() {
                final C674102dM c674102dM = this.a;
                final int i = iHashCode;
                c674102dM.a.c.execute(new Runnable() { // from class: X.02dO
                    @Override // java.lang.Runnable
                    public final void run() {
                        Set setKeySet;
                        C674102dM c674102dM2 = c674102dM;
                        int i2 = i;
                        ReceiverLeakFixTask receiverLeakFixTask = c674102dM2.a;
                        if (receiverLeakFixTask.a != null && !receiverLeakFixTask.b) {
                            try {
                                synchronized (receiverLeakFixTask.a) {
                                    Set setKeySet2 = receiverLeakFixTask.a.keySet();
                                    if (setKeySet2 != null && !setKeySet2.isEmpty()) {
                                        for (Object obj : setKeySet2) {
                                            if ((obj instanceof Activity) && obj.hashCode() == i2) {
                                                Object obj2 = receiverLeakFixTask.a.get(obj);
                                                if ((obj2 instanceof ArrayMap) && (setKeySet = ((ArrayMap) obj2).keySet()) != null && !setKeySet.isEmpty()) {
                                                    for (Object obj3 : setKeySet) {
                                                        if (obj3 instanceof BroadcastReceiver) {
                                                            GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver((Activity) obj, (BroadcastReceiver) obj3);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.rec26", "cle1learec4bac", "java/lang/Throwable", ProfileManager.VERSION);
                                receiverLeakFixTask.b = true;
                            }
                        }
                    }
                });
            }
        });
    }
}
