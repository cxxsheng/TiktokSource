package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.global.config.settings.pojo.ResourceMaterial;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FQ3, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FQ3 extends C1FQS {
    public final ITask LIZLLL;
    public final InterfaceC1106390emw LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NonTimeLimitedTask-> ");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1FQS
    public final void LIZ() {
        TaskServiceImpl.LJJII().LJIL(this.LIZLLL);
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NonTimeLimitedTask-> onFinish, pause task: ");
        sb.append(this.LIZLLL);
        sb.append(": ");
        sb.append(this.LIZ);
        campaignLogger.d("MultiState", StringBuilderCache.release(sb));
    }

    @Override // X.C1FQS
    public final void LIZIZ() {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NonTimeLimitedTask-> onFinish, resume task: ");
        sb.append(this.LIZLLL);
        sb.append(": ");
        sb.append(this.LIZ);
        campaignLogger.d("MultiState", StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1FQ3(ResourceMaterial resourceMaterial, String activityId, ITask task, C1FQQ listener, InterfaceC1106390emw taskManager) {
        super(resourceMaterial, activityId, listener);
        Intrinsics.checkNotNullParameter(resourceMaterial, "resourceMaterial");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(taskManager, "taskManager");
        this.LIZLLL = task;
        this.LJ = taskManager;
    }
}
