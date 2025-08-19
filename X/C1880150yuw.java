package X;

import X.C0UAS;
import X.C1108550eqQ;
import X.C1879630yu6;
import X.C1879660yu9;
import X.C1880150yuw;
import X.C1880220yv3;
import X.C1G59;
import X.C429440Glv;
import X.C691240QxD;
import X.C756150Tec;
import X.C756160Ted;
import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.importpipeline.DefaultSchedules;
import com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask;
import com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback;
import com.ss.android.ugc.aweme.album.importpipeline.tasks.image.LivePhotoDecodeTask$handleResult$1;
import com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoRepo;
import com.ss.android.ugc.aweme.property.FixTemplateLivePhotoSelect;
import com.ss.android.ugc.aweme.shortvideo.model.LivePhotoModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yuw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1880150yuw extends AbstractTarotTask<C1879630yu6> {
    public final String LIZJ;
    public final ReentrantLock LIZLLL;

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask
    public final String LIZLLL() {
        return this.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1880150yuw(InterfaceC1880260yv7<C1879630yu6> dependencyTask) {
        super(dependencyTask);
        Intrinsics.checkNotNullParameter(dependencyTask, "dependencyTask");
        this.LIZJ = "LivePhotoDecodeTask";
        this.LIZLLL = new ReentrantLock();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Triple LJ(X.C1880220yv3 r9, X.C1879630yu6 r10) {
        /*
            java.lang.System.currentTimeMillis()
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0Gi3 r1 = r0.LJLL()
            r5 = r9
            java.lang.String r0 = r5.LIZ
            r1.LJ(r0)
            java.lang.String r3 = r5.LIZ
            r6 = r10
            X.0yu5 r0 = r6.LJI()
            X.0Ted r0 = r0.LIZIZ
            java.lang.String r2 = r0.LJIILLIIL
            com.ss.android.ugc.aweme.draft.repository.DraftResourceType r4 = com.ss.android.ugc.aweme.draft.repository.DraftResourceType.INFINI_PREVIEW
            java.lang.String r1 = r4.getNameSpace()
            java.lang.String r0 = "live.jpg"
            java.lang.String r8 = X.C1893310zGA.LIZIZ(r3, r2, r1, r0)
            java.lang.String r3 = r5.LIZ
            X.0yu5 r0 = r6.LJI()
            X.0Ted r0 = r0.LIZIZ
            java.lang.String r2 = r0.LJIILLIIL
            java.lang.String r1 = r4.getNameSpace()
            java.lang.String r0 = "live.mp4"
            java.lang.String r9 = X.C1893310zGA.LIZIZ(r3, r2, r1, r0)
            X.0yu5 r0 = r6.LJI()
            X.0Rbo r0 = r0.LJII
            r7 = 0
            if (r0 == 0) goto L5f
            long r0 = r0.LIZJ
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
        L4b:
            boolean r0 = com.ss.android.ugc.aweme.album.utils.AlbumUtilsKt.LIZJ(r8)
            if (r0 == 0) goto L61
            boolean r0 = com.ss.android.ugc.aweme.album.utils.AlbumUtilsKt.LIZJ(r9)
            if (r0 == 0) goto L61
            if (r1 == 0) goto L61
            kotlin.Triple r0 = new kotlin.Triple
            r0.<init>(r8, r9, r1)
            return r0
        L5f:
            r1 = r7
            goto L4b
        L61:
            X.0JX0 r3 = com.ss.android.ugc.aweme.album.utils.AlbumUtilsKt.LIZ()
            if (r3 == 0) goto La4
            X.0Ted r1 = r6.LIZIZ
            boolean r0 = r1.LJIJ
            r2 = 0
            if (r0 == 0) goto Lda
            X.0yu5 r0 = r6.LJI()
            java.lang.String r0 = r0.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.com.ss.android.ugc.aweme.mediachoose.helper.LivePhotoExportModel r7 = r3.decodeLivePhoto(r0, r9, r8, r2)
        L7b:
            if (r7 != 0) goto La4
        L7d:
            X.0Ted r0 = r6.LIZIZ
            boolean r0 = r0.LJIJI
            if (r0 != 0) goto La4
            X.0yu5 r0 = r6.LJI()
            java.lang.String r0 = r0.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r3.isMotionPhoto(r0)
            if (r0 == 0) goto L97
            X.0Ted r1 = r6.LIZIZ
            r0 = 1
            r1.LJIJI = r0
        L97:
            X.0yu5 r0 = r6.LJI()
            java.lang.String r0 = r0.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.com.ss.android.ugc.aweme.mediachoose.helper.LivePhotoExportModel r7 = r3.decodeMotionPhoto(r0, r9, r8, r2)
        La4:
            kotlin.jvm.internal.ALambdaS27S2300000_37 r4 = new kotlin.jvm.internal.ALambdaS27S2300000_37
            r10 = 2
            r4.<init>(r5, r6, r7, r8, r9, r10)
            X.C754690TcG.LIZIZ(r4)
            kotlin.Triple r2 = new kotlin.Triple
            if (r7 == 0) goto Ld7
            com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r0 = r7.getImageModel()
            if (r0 == 0) goto Lbe
            java.lang.String r0 = r0.getFileLocalUriPath()
            if (r0 == 0) goto Lbe
            r8 = r0
        Lbe:
            com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r0 = r7.getVideoModel()
            if (r0 == 0) goto Lcb
            java.lang.String r0 = r0.getFileLocalUriPath()
            if (r0 == 0) goto Lcb
            r9 = r0
        Lcb:
            long r0 = r7.getCoverPresentTimestampUS()
        Lcf:
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.<init>(r8, r9, r0)
            return r2
        Ld7:
            r0 = 0
            goto Lcf
        Lda:
            boolean r0 = r1.LJIJI
            if (r0 == 0) goto L7d
            X.0yu5 r0 = r6.LJI()
            java.lang.String r0 = r0.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.com.ss.android.ugc.aweme.mediachoose.helper.LivePhotoExportModel r7 = r3.decodeMotionPhoto(r0, r9, r8, r2)
            goto L7b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1880150yuw.LJ(X.0yv3, X.0yu6):kotlin.Triple");
    }

    @Override // com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask
    public final void LIZJ(final TaskCallback<C1879630yu6> taskCallback, C1879630yu6 c1879630yu6, final int i, final C1880290yvA taskContext, final C1880220yv3 pipelineContext) {
        final C1879630yu6 c1879630yu62 = c1879630yu6;
        Intrinsics.checkNotNullParameter(taskCallback, "taskCallback");
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        Intrinsics.checkNotNullParameter(pipelineContext, "pipelineContext");
        if (c1879630yu62 != null) {
            C756160Ted c756160Ted = c1879630yu62.LIZIZ;
            if (!c756160Ted.LJIJ && !c756160Ted.LJIJI) {
                TransmitHandler transmitHandler = C1108550eqQ.LIZ;
                C1108550eqQ.LIZ(new LivePhotoDecodeTask$handleResult$1(taskCallback), 0.3f, 0.5f);
                taskCallback.onResult(i | 1, c1879630yu62);
                InterfaceC1880350yvG interfaceC1880350yvG = pipelineContext.LJFF;
                if (interfaceC1880350yvG != null) {
                    interfaceC1880350yvG.LIZIZ(pipelineContext, this.LIZJ);
                    return;
                }
                return;
            }
            DefaultSchedules.LIZJ().execute(new Runnable() { // from class: com.ss.android.ugc.aweme.album.importpipeline.tasks.image.LivePhotoDecodeTask$handleResult$2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZIZ().LIZJ(taskContext);
                    try {
                        this.a.LIZLLL.lock();
                        C1880150yuw c1880150yuw = this.a;
                        C1879630yu6 c1879630yu63 = c1879630yu62;
                        C1880220yv3 c1880220yv3 = pipelineContext;
                        c1880150yuw.getClass();
                        Triple tripleLJ = C1880150yuw.LJ(c1880220yv3, c1879630yu63);
                        Context context = pipelineContext.LIZIZ;
                        Uri uri = Uri.parse((String) tripleLJ.getFirst());
                        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                        String str = pipelineContext.LIZ;
                        Boolean bool = Boolean.FALSE;
                        C756160Ted c756160TedLIZLLL = C756150Tec.LIZLLL(context, uri, false, str, bool);
                        Context context2 = pipelineContext.LIZIZ;
                        Uri uri2 = Uri.parse((String) tripleLJ.getSecond());
                        Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                        C756160Ted c756160TedLIZLLL2 = C756150Tec.LIZLLL(context2, uri2, true, pipelineContext.LIZ, bool);
                        String str2 = this.a.LIZJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("imageInfo:");
                        sb.append(c756160TedLIZLLL);
                        sb.append(" videoInfo:");
                        sb.append(c756160TedLIZLLL2);
                        C1879660yu9.LIZJ(str2, StringBuilderCache.release(sb));
                        if (c756160TedLIZLLL != null && c756160TedLIZLLL2 != null && c756160TedLIZLLL2.LJFF > 500) {
                            c1879630yu62.LJI().LIZIZ((String) tripleLJ.getFirst(), c756160TedLIZLLL, (String) tripleLJ.getSecond(), c756160TedLIZLLL2, ((Number) tripleLJ.getThird()).longValue());
                        }
                        this.a.LIZLLL.unlock();
                        if (FixTemplateLivePhotoSelect.LIZ()) {
                            taskCallback.onResult(3, c1879630yu62);
                        } else {
                            taskCallback.onResult(i | 1, c1879630yu62);
                        }
                        this.a.LIZIZ().LIZLLL(taskContext);
                        TransmitHandler transmitHandler2 = C1108550eqQ.LIZ;
                        this.a.getClass();
                        this.a.getClass();
                        C1108550eqQ.LIZ(new AnonymousClass1(taskCallback), 0.3f, 0.5f);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.imp2.tas.ima.LivePhotoDecodeTask$handleResult$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        try {
                            this.a.LIZLLL.unlock();
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.al.imp2.tas.ima.LivePhotoDecodeTask$handleResult$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            C1G59.LJIIIZ(C0UAS.LIZIZ, e2);
                        }
                        this.a.LIZIZ().LIZIZ(taskContext, e);
                        if (FixTemplateLivePhotoSelect.LIZ()) {
                            taskCallback.onResult(3, c1879630yu62);
                        } else {
                            taskCallback.onResult(1 | i, c1879630yu62);
                        }
                        TransmitHandler transmitHandler3 = C1108550eqQ.LIZ;
                        this.a.getClass();
                        this.a.getClass();
                        C1108550eqQ.LIZ(new AnonymousClass2(taskCallback), 0.3f, 0.5f);
                    }
                }

                /* renamed from: com.ss.android.ugc.aweme.album.importpipeline.tasks.image.LivePhotoDecodeTask$handleResult$2$1, reason: invalid class name */
                public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Float, Unit> {
                    public AnonymousClass1(Object obj) {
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

                /* renamed from: com.ss.android.ugc.aweme.album.importpipeline.tasks.image.LivePhotoDecodeTask$handleResult$2$2, reason: invalid class name */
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
            DefaultSchedules.LIZJ().execute(new Runnable() { // from class: com.ss.android.ugc.aweme.album.importpipeline.tasks.image.LivePhotoDecodeTask$handleResult$3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Lazy lazy = AlbumLivePhotoRepo.LIZ;
                    LivePhotoModel livePhotoModel = new LivePhotoModel(false, AlbumLivePhotoRepo.LIZJ, "", 0, 0, "", 0, 0, false, 0);
                    C691240QxD.LIZ();
                    C429440Glv.LIZ(livePhotoModel, AFLambdaS371S0000000_16.get$arr$(52), AFLambdaS314S0000000_16.get$arr$(89));
                }
            });
        }
    }
}
