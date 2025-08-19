package X;

import com.bytedance.ies.ugc.aweme.evil.NativeCard;
import com.bytedance.ies.ugc.aweme.evil.engine.EvilEngine;
import com.bytedance.ies.ugc.aweme.script.core.log.LogMonitor;
import com.bytedance.ies.ugc.aweme.script.core.method.DefaultScriptMethodContext;
import com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule;
import com.bytedance.ies.ugc.aweme.script.core.method.NativeScriptMethodContext;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ybf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1868200ybf {
    public static C1868190ybe LIZ(EvilEngine engine, NativeCard nativeCard, C1868610ycK c1868610ycK, LogMonitor logMonitor) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        DefaultScriptMethodContext defaultScriptMethodContext = new DefaultScriptMethodContext();
        Iterator<T> it = engine.LIZLLL.iterator();
        while (it.hasNext()) {
            defaultScriptMethodContext.registerModule((IScriptMethodModule) ((Class) it.next()).newInstance());
        }
        Set<IScriptMethodModule> setLIZLLL = engine.LIZLLL(logMonitor);
        if (setLIZLLL != null) {
            Iterator<T> it2 = setLIZLLL.iterator();
            while (it2.hasNext()) {
                defaultScriptMethodContext.registerModule((IScriptMethodModule) it2.next());
            }
        }
        C1868210ybg c1868210ybg = new C1868210ybg(engine.LJIIIIZZ, engine.LIZJ, nativeCard, c1868610ycK, logMonitor);
        c1868210ybg.LIZ = engine;
        defaultScriptMethodContext.injectHostInfo(c1868210ybg);
        return new C1868190ybe(c1868210ybg, defaultScriptMethodContext, new NativeScriptMethodContext());
    }
}
