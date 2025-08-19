package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0bvl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C996540bvl {
    public final InterfaceC996560bvn LIZ;
    public volatile boolean LIZIZ;
    public final List<Runnable> LIZJ;

    public final void LIZ() {
        if (this.LIZIZ) {
            this.LIZIZ = false;
            synchronized (this.LIZJ) {
                Iterator it = ((ArrayList) this.LIZJ).iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                ((ArrayList) this.LIZJ).clear();
            }
        }
    }

    public C996540bvl(InterfaceC996560bvn delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LIZ = delegate;
        this.LIZIZ = true;
        this.LIZJ = new ArrayList();
    }

    public final void LIZIZ(String eventName, Map<String, ? extends Object> msg) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(msg, "msg");
        final JSONObject jSONObject = new JSONObject(C409310FuY.LIZ(new C409310FuY(1, null, new LinkedHashMap())));
        try {
            jSONObject.put("action_type", eventName);
            Result.m1866constructorimpl(jSONObject.put("action_params", new JSONObject(msg)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.ly.ev.eve15", "sene", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (this.LIZIZ) {
            synchronized (this.LIZJ) {
                ((ArrayList) this.LIZJ).add(new Runnable() { // from class: X.0bvm
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ String b = "lifemall_lynx_action_callback";

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZ.sendEvent(this.b, jSONObject);
                    }
                });
            }
            return;
        }
        this.LIZ.sendEvent("lifemall_lynx_action_callback", jSONObject);
    }
}
