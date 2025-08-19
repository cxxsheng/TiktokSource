package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.importpipeline.DefaultSchedules;
import com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask;
import com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback;
import com.ss.android.ugc.aweme.album.importpipeline.tasks.aiedit.AIImageExpandTask$handleResult$1;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yuQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1879830yuQ extends AbstractTarotTask<C1879630yu6> {
    public final String LIZJ;

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask
    public final String LIZLLL() {
        return this.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1879830yuQ(InterfaceC1880260yv7<C1879630yu6> dependencyTask) {
        super(dependencyTask);
        Intrinsics.checkNotNullParameter(dependencyTask, "dependencyTask");
        this.LIZJ = "AIImageExpandTask";
    }

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask
    public final void LIZJ(final TaskCallback<C1879630yu6> taskCallback, C1879630yu6 c1879630yu6, int i, final C1880290yvA taskContext, final C1880220yv3 pipelineContext) {
        final C1879630yu6 c1879630yu62 = c1879630yu6;
        Intrinsics.checkNotNullParameter(taskCallback, "taskCallback");
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        Intrinsics.checkNotNullParameter(pipelineContext, "pipelineContext");
        if (c1879630yu62 != null) {
            TransmitHandler transmitHandler = C1108550eqQ.LIZ;
            C1108550eqQ.LIZ(new AIImageExpandTask$handleResult$1(taskCallback), 0.3f, 0.5f);
            taskCallback.onResult(i, c1879630yu62);
            DefaultSchedules.LIZJ().execute(new Runnable() { // from class: X.0yuB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        this.a.LIZIZ().LIZJ(taskContext);
                        C1879630yu6 c1879630yu63 = c1879630yu62;
                        c1879630yu63.LJII(FileMetaInfoQueryManager.LIZ(c1879630yu63.LIZIZ.LJIILLIIL, "UserComment"));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ai_image_expand", 1).storeString(c1879630yu62.LIZ.LIZ.toString(), c1879630yu62.LIZ());
                        C1880220yv3 c1880220yv3 = pipelineContext;
                        InterfaceC1880350yvG interfaceC1880350yvG = c1880220yv3.LJFF;
                        if (interfaceC1880350yvG != null) {
                            interfaceC1880350yvG.LIZ(c1880220yv3, this.a.LIZJ);
                        }
                        taskCallback.onResult(8, c1879630yu62);
                        this.a.LIZIZ().LIZLLL(taskContext);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.imp2.tas.aiedit.AIImageExpandTask$handleResult$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        taskCallback.onResult(8, c1879630yu62);
                        this.a.LIZIZ().LIZIZ(taskContext, th);
                    }
                }
            });
        }
    }
}
