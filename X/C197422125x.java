package X;

import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.gamecp.cloudgame_impl.instance.CGInstanceManagerV2;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGCoreProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.monitor.CGQueueMonitor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.125x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197422125x {
    public final String LIZ;
    public final C959970aym LIZIZ;
    public final String LIZJ;
    public IXPlayApiForLive.IQueueToken LIZLLL;
    public boolean LJ;

    public final IXPlayApiForLive LIZIZ() {
        C19758012Bz c19758012Bz;
        CGCoreProvider cGCoreProvider;
        C197358123l c197358123lLIZJ = CGInstanceManagerV2.LIZJ(this.LIZ);
        if (c197358123lLIZJ == null || (c19758012Bz = c197358123lLIZJ.LIZ) == null || (cGCoreProvider = (CGCoreProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) == null) {
            return null;
        }
        return cGCoreProvider.c;
    }

    public final void LIZ() {
        C19758012Bz c19758012Bz;
        C197407125i c197407125i;
        IXPlayApiForLive iXPlayApiForLiveLIZIZ;
        IXPlayApiForLive.IQueueToken iQueueToken = this.LIZLLL;
        if (iQueueToken != null && (iXPlayApiForLiveLIZIZ = LIZIZ()) != null) {
            iXPlayApiForLiveLIZIZ.exitQueue(iQueueToken);
        }
        IXPlayApiForLive iXPlayApiForLiveLIZIZ2 = LIZIZ();
        if (iXPlayApiForLiveLIZIZ2 != null) {
            iXPlayApiForLiveLIZIZ2.stop(true);
        }
        C197358123l c197358123lLIZJ = CGInstanceManagerV2.LIZJ(this.LIZ);
        if (c197358123lLIZJ != null && (c19758012Bz = c197358123lLIZJ.LIZ) != null && (c197407125i = (C197407125i) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(C197407125i.class))) != null) {
            c197407125i.LJJJLL(CGQueueMonitor.QueueAction.CANCEL_QUEUE);
        }
        C197347123a.LIZLLL(this.LIZJ, "queue instance exit queue");
    }

    public C197422125x(String gameId, C959970aym model) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = gameId;
        this.LIZIZ = model;
        this.LIZJ = "QueueInstanceV2";
    }
}
