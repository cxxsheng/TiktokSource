package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogger;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tn5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C761400Tn5 {
    public static final C762070ToA LIZ;
    public static final C762070ToA LIZIZ;
    public static final C761410Tn6 LIZJ;
    public static final C762070ToA LIZLLL;

    static {
        C735530SmS c735530SmS = new C735530SmS("", C735570SmW.LIZ);
        PreviewRenderInfo.Companion.getClass();
        LIZ = new C762070ToA(new Pair(c735530SmS, C762380Tof.LIZ()));
        LIZIZ = new C762070ToA(new Pair("", C762380Tof.LIZ()));
        C761410Tn6 c761410Tn6 = new C761410Tn6("", "", C761230Tmo.LIZ, "", 0, 0, false);
        LIZJ = c761410Tn6;
        LIZLLL = new C762070ToA(c761410Tn6);
    }

    public static PreviewRenderInfo LIZ(C762410Toi config, InterfaceC762500Tor strategy) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        long jCurrentTimeMillis = System.currentTimeMillis();
        PreviewRenderInfo previewRenderInfoLIZ = strategy.LIZ(config);
        ToolsLogger toolsLogger = ToolsLogger.LIZ;
        C732700Sht c732700Sht = C732700Sht.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniRenderInfoManager.calculateRenderInfo(");
        sb.append(strategy.getClass().getSimpleName());
        sb.append(") \n| from=");
        sb.append(config.LIZ);
        sb.append(" \n| cost=");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb.append(" \n| ");
        sb.append(config);
        sb.append(" -> ");
        sb.append(previewRenderInfoLIZ.toIntroString());
        toolsLogger.LIZ(c732700Sht, StringBuilderCache.release(sb));
        return previewRenderInfoLIZ;
    }
}
