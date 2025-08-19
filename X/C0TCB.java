package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.autoretry.AutoRetryController;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PrePublishHelper;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PrePublishTaskError;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TCB, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TCB<T> implements SingleOnSubscribe {
    public final /* synthetic */ PublishData LIZ;

    public C0TCB(PublishData publishData) {
        this.LIZ = publishData;
    }

    @Override // io.reactivex.SingleOnSubscribe
    public final void subscribe(SingleEmitter<Unit> it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C0TF3 c0tf3 = PrePublishHelper.LIZ;
        C0TF3 c0tf32 = PrePublishHelper.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createPreCheckSingle: publishData=");
        sb.append(this.LIZ.hashCode());
        c0tf32.LIZJ(StringBuilderCache.release(sb));
        if (PublishScheduler.getPublishTaskListSize() == 0 && !AutoRetryController.LIZLLL()) {
            C0GEE.LIZIZ(it, Unit.INSTANCE);
        } else {
            C0GEE.LIZ(it, PrePublishTaskError.PreCheckError.INSTANCE);
        }
    }
}
