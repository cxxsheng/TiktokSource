package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.reparo.core.common.event.Event;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1G7G, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G7G implements C1G84 {
    @Override // X.C1G84
    public final void LIZ(final Event event) {
        C1G81.LIZ().execute(new Runnable() { // from class: X.1G75
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:110:0x0234  */
            /* JADX WARN: Removed duplicated region for block: B:12:0x004d  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x00d4  */
            /* JADX WARN: Removed duplicated region for block: B:83:0x019b  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 598
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1G75.run():void");
            }
        });
        if ("patch_load".equals(event.LIZJ)) {
            String strValueOf = String.valueOf(event.LJFF().get("patch_id"));
            if (!C1266490ixA.LIZ) {
                try {
                    Npth.addTag("reparo_patch_id", strValueOf);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.reparo.ReparoNpth", "updatePatchId", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }
}
