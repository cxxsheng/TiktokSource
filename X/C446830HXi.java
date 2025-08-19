package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import org.json.JSONObject;

/* renamed from: X.0HXi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446830HXi {
    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized boolean LIZ() {
        /*
            java.lang.Class<X.0HXi> r3 = X.C446830HXi.class
            monitor-enter(r3)
            X.0HLH r0 = X.C0HLE.LJJII()     // Catch: java.lang.Throwable -> L3a
            X.0HLE r0 = (X.C0HLE) r0     // Catch: java.lang.Throwable -> L3a
            boolean r0 = r0.LJJI()     // Catch: java.lang.Throwable -> L3a
            if (r0 != 0) goto L37
            X.0HWX r0 = X.C443700HLh.LIZ     // Catch: java.lang.Throwable -> L3a
            X.0HWZ r2 = r0.LJIIL()     // Catch: java.lang.Throwable -> L3a
            X.0HYq r2 = (X.C447170HYq) r2     // Catch: java.lang.Throwable -> L3a
            r2.getClass()     // Catch: java.lang.Throwable -> L3a
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L3a
            java.lang.String r0 = "[disableReportTerminateEvent]mDisableTerminateEvent:"
            r1.append(r0)     // Catch: java.lang.Throwable -> L3a
            boolean r0 = r2.g     // Catch: java.lang.Throwable -> L3a
            r1.append(r0)     // Catch: java.lang.Throwable -> L3a
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L3a
            java.lang.String r0 = "UnDozeServiceImpl"
            X.C0HTH.LIZLLL(r0, r1)     // Catch: java.lang.Throwable -> L3a
            boolean r0 = r2.g     // Catch: java.lang.Throwable -> L3a
            if (r0 != 0) goto L37
            r0 = 0
            goto L38
        L37:
            r0 = 1
        L38:
            monitor-exit(r3)
            return r0
        L3a:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C446830HXi.LIZ():boolean");
    }

    public static void LIZIZ(final Context context, final long j, final C0HYY c0hyy) {
        C443700HLh.LIZ.LIZJ().getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onWakedUpForPreLoad]startTime：");
        sb.append(j);
        C0HTH.LIZ("AwarenessService", StringBuilderCache.release(sb));
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HXG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0HWX c0hwx = C443700HLh.LIZ;
                C446870HXm c446870HXmLLFFF = ((C0HWM) c0hwx.LJIIJJI()).LIZLLL(context).LLFFF();
                C0HYA c0hya = new C0HYA();
                try {
                    if (c446870HXmLLFFF.a) {
                        if (!TextUtils.isEmpty(c446870HXmLLFFF.d)) {
                            C446690HWu c446690HWu = new C446690HWu();
                            c446690HWu.LIZIZ(new JSONObject(c446870HXmLLFFF.d));
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("start_timestamp", j);
                            jSONObject.put("end_timestamp", j + 5000);
                            ((C0HX2) ((ArrayList) c446690HWu.LJIIJJI).get(0)).LJFF = jSONObject;
                            C0HLJ c0hljLJIILIIL = c0hwx.LJIILIIL();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(((C446590HWk) c0hwx.LIZLLL()).LIZLLL());
                            sb2.append("_pre_load");
                            ((C446540HWf) c0hljLJIILIIL).LJ(4, c446690HWu, StringBuilderCache.release(sb2), true);
                            c0hya.LIZ = true;
                            c0hya.LIZIZ = "success";
                            C0HTH.LJ("AwarenessService", "[onWakedUpForPreLoad]success");
                        }
                    } else {
                        C0HTH.LJ("AwarenessService", "[onWakedUpForPreLoad]wakeup failed because futureDepthsSettings.enableFutureDepths is false");
                        c0hya.LIZ = false;
                        c0hya.LIZIZ = "settings is false,cur device not support";
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.all.ser.im.AwarenessService$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    C0HTH.LIZJ("AwarenessService", "[onWakedUpForPreLoad]wakeup failed because exception ", th);
                    c0hya.LIZ = false;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("exception:");
                    sb3.append(th.getLocalizedMessage());
                    c0hya.LIZIZ = StringBuilderCache.release(sb3);
                }
                C0HYY c0hyy2 = c0hyy;
                if (c0hyy2 != null) {
                    c0hyy2.LIZ(c0hya);
                }
            }
        });
    }
}
