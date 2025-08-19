package X;

import com.ss.android.ugc.aweme.publish.SerialTaskExecutor;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.scheduler.PublishTask;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TTH, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TTH extends SerialTaskExecutor {
    public Function0<Unit> d;

    public C0TTH() {
        super(0);
    }

    @Override // com.ss.android.ugc.aweme.publish.SerialTaskExecutor
    public final synchronized void LIZIZ() {
        BaseShortVideoContext editModel;
        CreationData creationData;
        PublishTask prestartPublishTask;
        PublishModel publishModel;
        PublishModel publishModel2;
        if (this.c != null) {
            return;
        }
        Function0<Unit> function0 = this.d;
        this.d = null;
        if (function0 != null) {
            function0.invoke();
        }
        PublishTask prestartPublishTask2 = PublishScheduler.getPrestartPublishTask();
        if (prestartPublishTask2 != null && (publishModel2 = prestartPublishTask2.a) != null) {
            editModel = publishModel2.getEditModel();
        } else {
            editModel = null;
        }
        if (editModel instanceof CreationData) {
            creationData = (CreationData) editModel;
        } else {
            creationData = null;
        }
        if (creationData == null || !CreationReviewerExtKt.i(creationData) ? !(PublishScheduler.isPublishing(null, false) || PublishScheduler.nextPublishTaskExist() || ((prestartPublishTask = PublishScheduler.getPrestartPublishTask()) != null && (publishModel = prestartPublishTask.a) != null && !publishModel.isEditPrePublish())) : !(PublishScheduler.isPublishing(null, false) || PublishScheduler.nextPublishTaskExist())) {
            super.LIZIZ();
        }
    }

    public final synchronized boolean LIZJ(Function0<Unit> action) {
        boolean z;
        Intrinsics.checkNotNullParameter(action, "action");
        if (this.c != null) {
            this.d = action;
            z = true;
        } else {
            z = false;
        }
        return z;
    }
}
