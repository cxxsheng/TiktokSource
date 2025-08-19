package X;

import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.scheduler.PublishTask;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PrePublishHelper;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PrePublishTaskError;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TC8, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TC8<T> implements SingleOnSubscribe {
    public final /* synthetic */ Function1<PublishTask, Boolean> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C0TC8(Function1<? super PublishTask, Boolean> function1) {
        this.LIZ = function1;
    }

    @Override // io.reactivex.SingleOnSubscribe
    public final void subscribe(SingleEmitter<Unit> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C0TF3 c0tf3 = PrePublishHelper.LIZ;
        PrePublishHelper.LIZ.LIZJ("createOtherPrePublishTaskCheckSingle");
        PublishTask prestartPublishTask = PublishScheduler.getPrestartPublishTask();
        if (prestartPublishTask != null && !this.LIZ.invoke(prestartPublishTask).booleanValue()) {
            C0GEE.LIZ(emitter, PrePublishTaskError.OtherPrePublishTaskCheckError.INSTANCE);
        } else {
            C0GEE.LIZIZ(emitter, Unit.INSTANCE);
        }
    }
}
