package X;

import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.port.in.edit.DataDiff$Stage;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewFrameConfig;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.creative.PublishModel;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0Tgf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C757420Tgf {
    public final Context LIZ;
    public final InterfaceC756950Tfu LIZIZ;
    public final CreationData LIZJ;
    public final Executor LIZLLL;
    public final C0SG4 LJ;
    public final boolean LJFF;
    public final Function1<Boolean, Unit> LJI;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [T, java.util.concurrent.CountDownLatch] */
    public final void LIZ() {
        boolean z;
        if (!this.LJ.LIZIZ(((InterfaceC741680SwN) CollectionsKt___CollectionsKt.first((List) this.LIZIZ.LJJIJLIJ())).getData(), DataDiff$Stage.INIT, new AbstractC756710TfW() { // from class: X.0Tfa
            {
                SetsKt__SetsKt.hashSetOf(102, 3, 5, 201, 202, 7, 203, 11);
            }
        }) && !InfiniPackDataReviewerExtKt.LJIILJJIL(((InterfaceC741680SwN) CollectionsKt___CollectionsKt.first((List) this.LIZIZ.LJJIJLIJ())).getData())) {
            z = false;
        } else {
            z = true;
        }
        InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) ((InterfaceC741680SwN) CollectionsKt___CollectionsKt.first((List) this.LIZIZ.LJJIJLIJ())).getData().getOriginDataList());
        if (!z) {
            CreationData creationData = this.LIZJ;
            Intrinsics.checkNotNullParameter(creationData, "<this>");
            if (!CreationReviewerExtKt.LLLFF(creationData) || !CreationReviewerExtKt.y(creationData)) {
                int i = C431610GpQ.LIZ[infiniClipOriginalData.getType().ordinal()];
                if (i != 1) {
                    if (i != 2 && i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    String coverImagePath = this.LIZJ.getPublishModel().getCoverImagePath();
                    if (StringExtKt.isNotNullOrEmpty(coverImagePath) && FileUtils.LIZ(coverImagePath) && AvOutsideServiceImpl.LIZ().abTestService().abAIGCSupportNoticePublishWithoutDraft()) {
                        this.LJI.invoke(Boolean.TRUE);
                        return;
                    }
                } else {
                    if (!FileUtils.LIZ(this.LIZJ.getPublishModel().getCoverImagePath())) {
                        PublishModel publishModel = this.LIZJ.getPublishModel();
                        String draftDirFilePath = infiniClipOriginalData.getDraftDirFilePath();
                        if (!FileUtils.LIZ(draftDirFilePath) || draftDirFilePath == null) {
                            draftDirFilePath = infiniClipOriginalData.getDraftDirFilePath();
                        }
                        publishModel.setCoverImagePath(draftDirFilePath);
                    }
                    this.LJI.invoke(Boolean.TRUE);
                    return;
                }
            }
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (this.LJFF) {
            objectRef.element = new CountDownLatch(1);
        }
        ((InterfaceC741680SwN) CollectionsKt___CollectionsKt.first((List) this.LIZIZ.LJJIJLIJ())).getEditor().LJIIJ().LLIIII(this.LIZ, C766840Tvr.LIZ(10001, 0.4f, 0, null, PreviewFrameConfig.TaskFrom.EXPORT_COVER_TASK, false, 40)).subscribeOn(Schedulers.from(this.LIZLLL)).observeOn(Schedulers.from(this.LIZLLL)).subscribe(new Observer<C503050JhM>() { // from class: X.0Tgj
            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onComplete() {
                CountDownLatch countDownLatch = objectRef.element;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.LJI.invoke(Boolean.FALSE);
            }

            @Override // io.reactivex.Observer
            public final void onNext(C503050JhM c503050JhM) {
                SlideImageTemplateModel slideImageTemplateModel;
                C503050JhM frame = c503050JhM;
                Intrinsics.checkNotNullParameter(frame, "frame");
                StringBuilder sb = StringBuilderCache.get();
                InterfaceC753170TZo interfaceC753170TZoLJJIIJ = C2268221DjV.LIZ().LJJIIJ();
                String creationId = this.a.LIZJ.getEditContextModel().getCreationId();
                if (creationId == null) {
                    creationId = C500380Jd3.LIZ();
                }
                sb.append(interfaceC753170TZoLJJIIJ.LJIIL(creationId));
                sb.append(UUID.randomUUID());
                sb.append(".jpg");
                String strRelease = StringBuilderCache.release(sb);
                File file = new File(strRelease);
                C2293861Ejl.LJIIJ(60, Bitmap.CompressFormat.JPEG, frame.LIZ, file);
                ((InterfaceC741680SwN) CollectionsKt___CollectionsKt.first((List) this.a.LIZIZ.LJJIJLIJ())).getData().setCoverUrl(file.getAbsolutePath());
                if (!FileUtils.LIZ(this.a.LIZJ.getPublishModel().getCoverImagePath())) {
                    this.a.LIZJ.getPublishModel().setCoverImagePath(strRelease);
                }
                if (InfiniPackDataReviewerExtKt.LJIJJ(((InterfaceC741680SwN) CollectionsKt___CollectionsKt.first((List) this.a.LIZIZ.LJJIJLIJ())).getData())) {
                    InfiniEditEffectData editPageEffectData = ((InterfaceC741680SwN) CollectionsKt___CollectionsKt.first((List) this.a.LIZIZ.LJJIJLIJ())).getData().getEditPageEffectData();
                    if (editPageEffectData != null && (slideImageTemplateModel = editPageEffectData.getSlideImageTemplateModel()) != null) {
                        slideImageTemplateModel.setPreviewPath(strRelease);
                    }
                    C757550Tgs.LIZ();
                }
                ((InterfaceC741680SwN) CollectionsKt___CollectionsKt.first((List) this.a.LIZIZ.LJJIJLIJ())).getData().getEditedData().setEditTwiceWhenBackToEditPageFromPublishPage(false);
                this.a.LJI.invoke(Boolean.TRUE);
            }
        });
        CountDownLatch countDownLatch = (CountDownLatch) objectRef.element;
        if (countDownLatch != null) {
            countDownLatch.await();
        }
    }

    public C757420Tgf(Context context, InterfaceC756950Tfu project, CreationData creationData, Executor executor, C0SG4 dataDiffService, Function1 done) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(project, "project");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(dataDiffService, "dataDiffService");
        Intrinsics.checkNotNullParameter(done, "done");
        this.LIZ = context;
        this.LIZIZ = project;
        this.LIZJ = creationData;
        this.LIZLLL = executor;
        this.LJ = dataDiffService;
        this.LJFF = false;
        this.LJI = done;
    }
}
