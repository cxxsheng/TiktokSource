package X;

import X.C1108550eqQ;
import X.C1880220yv3;
import X.C2268221DjV;
import X.C421990GZu;
import X.C756150Tec;
import X.C756160Ted;
import X.InterfaceC1880350yvG;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.importpipeline.DefaultSchedules;
import com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask;
import com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback;
import com.ss.android.ugc.aweme.album.importpipeline.tasks.image.ImagePreCopyTask$handleResult$1;
import com.ss.android.ugc.aweme.album.importpipeline.tasks.image.TarotDraftCopyException;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.port.in.common.VqScoreFrom;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftPathService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS45S0200100_37;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yuu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1880130yuu extends AbstractTarotTask<C1879630yu6> {
    public final String LIZJ;
    public final ReentrantLock LIZLLL;

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask
    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final void LJFF() {
        if (this.LIZLLL.isLocked()) {
            try {
                this.LIZLLL.unlock();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.imp2.tas.ima.ima90", "relloc2", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJIIIZ(C0UAS.LIZIZ, e);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1880130yuu(C1880150yuw dependencyTask) {
        super(dependencyTask);
        Intrinsics.checkNotNullParameter(dependencyTask, "dependencyTask");
        this.LIZJ = "ImagePreCopyTask";
        this.LIZLLL = new ReentrantLock();
    }

    public final Uri LJ(C1880220yv3 c1880220yv3, C1879630yu6 c1879630yu6) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        DraftPathService draftPathServiceLJ = C2268221DjV.LIZ().LJLL().LJ(c1880220yv3.LIZ);
        String str = c1880220yv3.LIZ;
        String str2 = c1879630yu6.LJI().LIZ;
        Intrinsics.checkNotNull(str2);
        DraftResourceType draftResourceType = DraftResourceType.INFINI_PREVIEW;
        String strLIZ = C1893310zGA.LIZ(str, str2, draftResourceType.getNameSpace());
        File file = new File(strLIZ);
        if (file.exists()) {
            C0UAS c0uas = C0UAS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("copyFile: ");
            sb.append(strLIZ);
            sb.append(", has cache jump this copy task ");
            C1G59.LIZJ(c0uas, StringBuilderCache.release(sb));
            Uri uriFromFile = Uri.fromFile(file);
            Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(...)");
            return uriFromFile;
        }
        C0UAS c0uas2 = C0UAS.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("copyFile: ");
        sb2.append(strLIZ);
        sb2.append(", no cache hit, start copy");
        C1G59.LIZJ(c0uas2, StringBuilderCache.release(sb2));
        String str3 = c1879630yu6.LJI().LIZ;
        Intrinsics.checkNotNull(str3);
        File fileLIZJ = draftPathServiceLJ.LIZJ(str3, strLIZ, draftResourceType);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("copyFile: ");
        sb3.append(strLIZ);
        sb3.append(", srcFilePath:");
        String str4 = c1879630yu6.LJI().LIZ;
        Intrinsics.checkNotNull(str4);
        sb3.append(str4);
        sb3.append(", newFileName:");
        sb3.append(strLIZ);
        sb3.append(" cost time: ");
        sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
        C1G59.LIZJ(c0uas2, StringBuilderCache.release(sb3));
        if (fileLIZJ != null) {
            CreativeMonitorExperiment.LJII("tarot_pre_copy_duration", new ALambdaS45S0200100_37(jCurrentTimeMillis, this, fileLIZJ, 3));
            Uri uriFromFile2 = Uri.fromFile(fileLIZJ);
            Intrinsics.checkNotNullExpressionValue(uriFromFile2, "fromFile(...)");
            return uriFromFile2;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("copyFile: ");
        sb4.append(strLIZ);
        sb4.append(", copy file failed");
        C1G59.LJI(c0uas2, StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("copyFile: ");
        sb5.append(strLIZ);
        sb5.append(", copy file failed");
        throw new TarotDraftCopyException(StringBuilderCache.release(sb5));
    }

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask
    public final void LIZJ(final TaskCallback<C1879630yu6> taskCallback, C1879630yu6 c1879630yu6, final int i, final C1880290yvA taskContext, final C1880220yv3 pipelineContext) {
        Integer num;
        final C1879630yu6 c1879630yu62 = c1879630yu6;
        Intrinsics.checkNotNullParameter(taskCallback, "taskCallback");
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        Intrinsics.checkNotNullParameter(pipelineContext, "pipelineContext");
        if (c1879630yu62 != null) {
            if (!c1879630yu62.LIZIZ.LJIIL || ((num = pipelineContext.LIZJ) != null && num.intValue() == 65)) {
                TransmitHandler transmitHandler = C1108550eqQ.LIZ;
                C1108550eqQ.LIZ(new ImagePreCopyTask$handleResult$1(taskCallback), 0.5f, 0.7f);
                taskCallback.onResult(i | 1, c1879630yu62);
                InterfaceC1880350yvG interfaceC1880350yvG = pipelineContext.LJFF;
                if (interfaceC1880350yvG != null) {
                    interfaceC1880350yvG.LIZIZ(pipelineContext, this.LIZJ);
                    return;
                }
                return;
            }
            DefaultSchedules.LIZJ().execute(new Runnable() { // from class: com.ss.android.ugc.aweme.album.importpipeline.tasks.image.ImagePreCopyTask$handleResult$2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZIZ().LIZJ(taskContext);
                    try {
                        this.a.LIZLLL.lock();
                        Uri uriLJ = this.a.LJ(pipelineContext, c1879630yu62);
                        c1879630yu62.LIZLLL().LIZJ = uriLJ;
                        this.a.LJFF();
                        taskCallback.onResult(i | 1, c1879630yu62);
                        C1880220yv3 c1880220yv3 = pipelineContext;
                        InterfaceC1880350yvG interfaceC1880350yvG2 = c1880220yv3.LJFF;
                        if (interfaceC1880350yvG2 != null) {
                            interfaceC1880350yvG2.LIZ(c1880220yv3, this.a.LIZJ);
                        }
                        C756160Ted c756160TedLIZJ = C756150Tec.LIZJ(pipelineContext.LIZIZ, uriLJ, false, null);
                        if (c756160TedLIZJ != null) {
                            c1879630yu62.LJI().LIZ(C421990GZu.LIZ(uriLJ), c756160TedLIZJ);
                        }
                        C2268221DjV.LIZ().LJLIIL().LIZJ(C421990GZu.LIZ(uriLJ), VqScoreFrom.ALBUM_IMPORT);
                        this.a.LIZIZ().LIZLLL(taskContext);
                        TransmitHandler transmitHandler2 = C1108550eqQ.LIZ;
                        this.a.getClass();
                        this.a.getClass();
                        C1108550eqQ.LIZ(new AnonymousClass2(taskCallback), 0.5f, 0.7f);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.imp2.tas.ima.ImagePreCopyTask$handleResult$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        this.a.LJFF();
                        this.a.LIZIZ().LIZIZ(taskContext, e);
                        if (e instanceof TarotDraftCopyException) {
                            taskCallback.onResult(i | 1, c1879630yu62);
                            C1880220yv3 c1880220yv32 = pipelineContext;
                            InterfaceC1880350yvG interfaceC1880350yvG3 = c1880220yv32.LJFF;
                            if (interfaceC1880350yvG3 != null) {
                                interfaceC1880350yvG3.LIZ(c1880220yv32, this.a.LIZJ);
                                return;
                            }
                            return;
                        }
                        taskCallback.onFailure(e);
                    }
                }

                /* renamed from: com.ss.android.ugc.aweme.album.importpipeline.tasks.image.ImagePreCopyTask$handleResult$2$2, reason: invalid class name */
                public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Float, Unit> {
                    public AnonymousClass2(Object obj) {
                        super(1, obj, TaskCallback.class, "onProgressUpdate", "onProgressUpdate(F)V", 0);
                    }

                    public final void invoke(float f) {
                        ((TaskCallback) this.receiver).onProgressUpdate(f);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Float f) {
                        invoke(f.floatValue());
                        return Unit.INSTANCE;
                    }
                }
            });
        }
    }
}
