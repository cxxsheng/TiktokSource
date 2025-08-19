package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.BuiltInBehavior;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* renamed from: X.0pvq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1534750pvq {
    public static volatile C1534750pvq LIZLLL;
    public final Map<String, Behavior> LIZ = new HashMap(LynxEnv.inst().getBehaviorMap());
    public final C1534730pvo LIZIZ = new C1534730pvo();
    public Future<Boolean> LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor().submit(new CallableC1534740pvp("relaxui"));

    public static C1534750pvq LIZ() {
        if (LIZLLL == null) {
            synchronized (C1534750pvq.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C1534750pvq();
                }
            }
        }
        return LIZLLL;
    }

    public final void LIZIZ() {
        String name;
        try {
            if (!this.LIZJ.get().booleanValue()) {
                this.LIZIZ.getClass();
                Future<Boolean> futureSubmit = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor().submit(new CallableC1534740pvp("relaxui"));
                this.LIZJ = futureSubmit;
                if (!futureSubmit.get().booleanValue()) {
                    return;
                }
            }
            for (Behavior behavior : new BuiltInBehavior().create()) {
                if (behavior != null && (name = behavior.getName()) != null) {
                    if (((HashMap) this.LIZ).containsKey(name)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Duplicated Behavior For Name ");
                        sb.append(name);
                        sb.append(" was added, oldBehavior will be override");
                        LLog.e("RelaxUIEnv", StringBuilderCache.release(sb));
                    }
                    ((HashMap) this.LIZ).put(name, behavior);
                }
            }
        } catch (InterruptedException | ExecutionException unused) {
        }
    }
}
