package X;

import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Task;
import com.ss.android.ugc.nimbleworker.Worker;

/* renamed from: X.0i5W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1233230i5W implements Task<Boolean> {
    public final /* synthetic */ String a;
    public final /* synthetic */ Runnable b;

    @Override // com.ss.android.ugc.nimbleworker.Task
    public final Condition getCondition() {
        return null;
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return Task.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public final ResourceType getResourceType() {
        return ResourceType.DIRECT;
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public final ScheduleType getScheduleType() {
        return ScheduleType.IMMEDIATELY;
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public final String key() {
        return this.a;
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public final Worker<Boolean> getWorker() {
        return new Worker<Boolean>() { // from class: X.0i5X
            @Override // com.ss.android.ugc.nimbleworker.Worker
            public final Worker.Result<Boolean> doWork() {
                this.a.b.run();
                return null;
            }
        };
    }

    public C1233230i5W(String str, Runnable runnable) {
        this.a = str;
        this.b = runnable;
    }
}
