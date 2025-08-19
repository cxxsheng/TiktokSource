package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.wave.core.WaveInternalException;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R98, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R98 implements C1I41 {
    public String LIZ;
    public String LIZIZ;

    @Override // X.C1I41
    public final void LIZ(WaveInternalException e) {
        Intrinsics.checkNotNullParameter(e, "e");
        C0RXM c0rxm = C0RXM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("jumpId:");
        sb.append(this.LIZ);
        sb.append(", creationId:");
        sb.append(this.LIZIZ);
        sb.append(", ");
        sb.append(e.getMsg());
        C1G59.LJI(c0rxm, StringBuilderCache.release(sb));
        String msg = e.getMsg();
        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
        EnsureManager.ensureNotReachHere(e, msg);
    }

    @Override // X.C1I41
    public final void log(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0RXM c0rxm = C0RXM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("jumpId:");
        sb.append(this.LIZ);
        sb.append(", creationId:");
        sb.append(this.LIZIZ);
        sb.append(", ");
        sb.append(msg);
        C1G59.LJIILIIL(c0rxm, StringBuilderCache.release(sb));
    }

    public C0R98(String jumpId, String creationId, WeakReference activityRef) {
        Intrinsics.checkNotNullParameter(activityRef, "activityRef");
        Intrinsics.checkNotNullParameter(jumpId, "jumpId");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.LIZ = jumpId;
        this.LIZIZ = creationId;
    }
}
