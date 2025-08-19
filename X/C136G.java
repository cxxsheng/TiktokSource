package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.ab.OnePlaytimePredictConfig;
import com.ss.ugc.clientai.core.api.SmartService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.136G, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C136G {
    public final String LIZ;
    public final SmartService LIZIZ;
    public final OnePlaytimePredictConfig LIZJ;
    public int LIZLLL;
    public long LJ;
    public int LJFF;
    public int LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(scene='");
        sb.append(this.LIZ);
        sb.append("', isRunning=");
        sb.append(false);
        sb.append(", runCount:");
        sb.append(this.LJI);
        sb.append(", skipFeedCount=");
        sb.append(this.LJFF);
        sb.append(", skipTimes=");
        sb.append(this.LIZLLL);
        sb.append(", lastRunTime=");
        sb.append(this.LJ);
        sb.append(", config:");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C136G(String scene, SmartService smartService, OnePlaytimePredictConfig config) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(smartService, "smartService");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = scene;
        this.LIZIZ = smartService;
        this.LIZJ = config;
    }
}
