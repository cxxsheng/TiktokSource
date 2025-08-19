package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.safemode.SmartProtected.utils.gson.JsonObjectExtensionKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.perflock.PerfLockBooster;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.dpf.experiment.PerflockSessionAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j6D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1272100j6D extends AbstractC1268260j01 {
    public Context c;

    @Override // X.InterfaceC1268310j06
    public final String name() {
        return "PerflockBoostSession";
    }

    @Override // X.AbstractC1268270j02
    public final JsonObject LIZJ() {
        JsonObject jsonObject = PerflockSessionAB.LIZ;
        return (JsonObject) PerflockSessionAB.LIZIZ.getValue();
    }

    @Override // X.AbstractC1268270j02
    public final AbstractC1268410j0G LIZLLL(JsonObject value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return LJII(value, key);
    }

    public final AbstractC1268410j0G LJII(final JsonObject value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        C1272020j65 c1272020j65 = new C1272020j65();
        c1272020j65.LIZIZ(new Runnable() { // from class: X.0j6E
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (value.has("time_out")) {
                    try {
                        C1268490j0O c1268490j0O = C1268490j0O.LIZ;
                        int iLJ = JsonObjectExtensionKt.LJ(value, "time_out", 0);
                        c1268490j0O.getClass();
                        C1268490j0O.LIZ(iLJ);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dp.ses.PerflockBoostSession$commonParseAction$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                if (value.has("time_ctl")) {
                    try {
                        PerfLockBooster.setsGlobalBoostControlLevel(value.get("time_ctl").getAsFloat());
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.dp.ses.PerflockBoostSession$commonParseAction$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                if (value.has("awareEvent")) {
                    try {
                        Context context = this.c;
                        if (context == null) {
                            return;
                        }
                        PerfLockBooster.awareEvent(context, JsonObjectExtensionKt.LJ(value, "awareEvent", 0), 0);
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.dp.ses.PerflockBoostSession$commonParseAction$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        });
        return c1272020j65;
    }

    @Override // X.AbstractC1268260j01
    public final AbstractC1268410j0G LJFF(String signal, List<Float> range, JsonObject value) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(value, "value");
        return LJII(value, signal);
    }

    @Override // X.AbstractC1268260j01
    public final AbstractC1268410j0G LJI(String signal, JsonObject value, String flatKey) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        Intrinsics.checkNotNullParameter(flatKey, "flatKey");
        Intrinsics.checkNotNullParameter(value, "value");
        return LJII(value, signal);
    }
}
