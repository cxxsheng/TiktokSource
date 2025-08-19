package Y;

import X.C0GU1;
import X.C0TQ4;
import X.C1333020kgT;
import X.C1G59;
import X.C2252381Cz3;
import X.C2268221DjV;
import X.C421890GZk;
import X.C756860Tfl;
import X.InterfaceC433050Grk;
import Y.AContinuationS298S0200000_9;
import android.app.Activity;
import bolts.Continuation;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener;
import com.ss.android.ugc.effectmanager.effect.listener.IModFavoriteList;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.ugc.aweme.creative.ReportModel;
import io.reactivex.ObservableEmitter;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class AContinuationS298S0200000_9 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            case 6:
                return then$6(this, task);
            default:
                return null;
        }
    }

    public static final Object then$1(AContinuationS298S0200000_9 aContinuationS298S0200000_9, Task task) {
        ((Function1) aContinuationS298S0200000_9.l0).invoke((MediaModel) aContinuationS298S0200000_9.l1);
        return Unit.INSTANCE;
    }

    public static final Object then$5(AContinuationS298S0200000_9 aContinuationS298S0200000_9, Task task) {
        ((IFetchPanelInfoListener) aContinuationS298S0200000_9.l0).onSuccess((PanelInfoModel) aContinuationS298S0200000_9.l1);
        return Unit.INSTANCE;
    }

    public static final Object then$0(AContinuationS298S0200000_9 aContinuationS298S0200000_9, Task task) {
        if (((AtomicBoolean) aContinuationS298S0200000_9.l0).compareAndSet(false, true)) {
            ((TaskCompletionSource) aContinuationS298S0200000_9.l1).LIZJ(task);
            return null;
        }
        task.getError();
        return null;
    }

    public static final Object then$2(AContinuationS298S0200000_9 aContinuationS298S0200000_9, Task task) {
        EditReportModel editReportModel;
        AwemeDraft awemeDraft = (AwemeDraft) task.getResult();
        if (awemeDraft == null) {
            awemeDraft = (AwemeDraft) aContinuationS298S0200000_9.l0;
        }
        if (awemeDraft != null) {
            Activity activity = (Activity) aContinuationS298S0200000_9.l1;
            ReportModel report = awemeDraft.LJJIJ().getReport();
            if ((report instanceof EditReportModel) && (editReportModel = (EditReportModel) report) != null) {
                editReportModel.setPublishNoLanding(false);
            }
            C2268221DjV.LIZ().LJJLL();
            C0TQ4.LIZ.LIZIZ(activity, awemeDraft, new DraftLoadFrom(5, true), null, null);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$3(AContinuationS298S0200000_9 aContinuationS298S0200000_9, Task task) {
        List<InfiniPackData> packData = ((CreationData) aContinuationS298S0200000_9.l0).getEditorData().getPackData();
        ObservableEmitter observableEmitter = (ObservableEmitter) aContinuationS298S0200000_9.l1;
        for (InfiniPackData infiniPackData : packData) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("slides_upload_task_tag go next mode:");
            sb.append(infiniPackData.getMode());
            sb.append(" , uuid:");
            sb.append(infiniPackData.getUuid());
            UploadFrameMonitorHelper.LIZJ(StringBuilderCache.release(sb), false);
            observableEmitter.onNext(infiniPackData);
        }
        UploadFrameMonitorHelper.LIZJ("slides_upload_task_tag post complete 1", false);
        ((ObservableEmitter) aContinuationS298S0200000_9.l1).onComplete();
        return Unit.INSTANCE;
    }

    public static final Object then$4(final AContinuationS298S0200000_9 aContinuationS298S0200000_9, Task task) {
        if (!task.isFaulted() && !task.isCancelled()) {
            ((C0GU1) task.getResult()).LJIIIZ(new IModFavoriteList() { // from class: X.0GsE
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IModFavoriteList
                public final void onFail(ExceptionResult exceptionResult) {
                    AContinuationS298S0200000_9 aContinuationS298S0200000_92 = this.LIZ;
                    K k = ((C1333020kgT) aContinuationS298S0200000_92.l1).mView;
                    if (k != 0) {
                        NewFaceStickerBean newFaceStickerBean = (NewFaceStickerBean) aContinuationS298S0200000_92.l0;
                        newFaceStickerBean.isFavorite = !newFaceStickerBean.isFavorite;
                        ((InterfaceC433050Grk) k).onCollectStickerFailed(newFaceStickerBean, exceptionResult);
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(List<String> list) {
                    AContinuationS298S0200000_9 aContinuationS298S0200000_92 = this.LIZ;
                    K k = ((C1333020kgT) aContinuationS298S0200000_92.l1).mView;
                    if (k != 0) {
                        ((InterfaceC433050Grk) k).onCollectStickerSuccess((NewFaceStickerBean) aContinuationS298S0200000_92.l0);
                    }
                }
            }, "default", Collections.singletonList(((NewFaceStickerBean) aContinuationS298S0200000_9.l0).id), ((NewFaceStickerBean) aContinuationS298S0200000_9.l0).isFavorite);
            return null;
        }
        K k = ((C1333020kgT) aContinuationS298S0200000_9.l1).mView;
        if (k == 0) {
            return null;
        }
        NewFaceStickerBean newFaceStickerBean = (NewFaceStickerBean) aContinuationS298S0200000_9.l0;
        newFaceStickerBean.isFavorite = !newFaceStickerBean.isFavorite;
        ((InterfaceC433050Grk) k).onCollectStickerFailed(newFaceStickerBean, new ExceptionResult(-1));
        return null;
    }

    public static final Object then$6(AContinuationS298S0200000_9 aContinuationS298S0200000_9, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isFaulted()) {
            Exception error = task.getError();
            if (error != null && error.getMessage() != null) {
                return Unit.INSTANCE;
            }
            return null;
        }
        if (((Boolean) task.getResult()).booleanValue()) {
            C2252381Cz3.LIZIZ.LIZJ().LJI((Activity) aContinuationS298S0200000_9.l0, (C421890GZk) aContinuationS298S0200000_9.l1);
            return Unit.INSTANCE;
        }
        C1G59.LJIILJJIL(C756860Tfl.LIZIZ, "SocialTextRuntimeService", "checkFileAndOpenTextCamera: saveTransparentFileWithRetry fail");
        return Unit.INSTANCE;
    }

    public AContinuationS298S0200000_9(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
