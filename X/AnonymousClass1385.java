package X;

import android.os.SystemClock;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.player.dasp.DaspSampleSignal;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.exp.model.DaspSignalConfig;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1385, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1385 {
    public static void LIZ() {
        PthreadTimer pthreadTimer = DaspSampleSignal.LJII;
        if (pthreadTimer != null) {
            pthreadTimer.cancel();
        }
        DaspSampleSignal.LJII = null;
        TransmitTimerTask transmitTimerTask = new TransmitTimerTask() { // from class: X.1384
            public CallbackRunnable _d_p;

            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay(this);
                    LIZ();
                } finally {
                    StackCarrier.restore(this);
                }
            }

            public static void LIZ() {
                JsonObject jsonObject;
                String str;
                Lazy<DaspSignalConfig> lazy = DaspSampleSignal.LJ;
                if (PlayerSettingCenter.INSTANCE.getDASP_SIGNAL_INPUT_CONFIG().getJsonOpt()) {
                    Iterator<String> it = DaspSampleSignal.LJI.getValue().keySet().iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        it.remove();
                        DaspSampleSignal.LJI.getValue().remove(next);
                    }
                    jsonObject = DaspSampleSignal.LJI.getValue();
                } else {
                    jsonObject = new JsonObject();
                }
                Iterator<DaspSampleSignal> it2 = DaspSampleSignal.LJFF.getValue().iterator();
                while (it2.hasNext()) {
                    DaspSampleSignal next2 = it2.next();
                    if (next2.LIZ.getObserveMode()) {
                        if (!Intrinsics.areEqual(next2.LIZJ, next2.LIZLLL) && (str = next2.LIZJ) != null) {
                            jsonObject.add(next2.LIZ(), C200017137s.LIZIZ(next2.LIZLLL(), str));
                        }
                    } else if (SystemClock.uptimeMillis() - next2.LIZIZ >= next2.LIZ.getUpdateInterval()) {
                        next2.LIZLLL = next2.LIZJ;
                        String strLJ = next2.LJ();
                        next2.LIZJ = strLJ;
                        if (!Intrinsics.areEqual(strLJ, next2.LIZLLL)) {
                            next2.LIZIZ = SystemClock.uptimeMillis();
                            String str2 = next2.LIZJ;
                            if (str2 != null) {
                                jsonObject.add(next2.LIZ(), C200017137s.LIZIZ(next2.LIZLLL(), str2));
                            }
                        }
                    }
                }
                if (jsonObject.size() != 0 && !jsonObject.isJsonNull()) {
                    C13J7.LIZ().LJIIIZ(jsonObject.toString());
                }
            }
        };
        PthreadTimer pthreadTimer2 = new PthreadTimer("DaspSampleSignal$Companion");
        DaspSampleSignal.LJII = pthreadTimer2;
        pthreadTimer2.schedule(transmitTimerTask, 0L, DaspSampleSignal.LJ.getValue().getProbeInterval());
    }
}
