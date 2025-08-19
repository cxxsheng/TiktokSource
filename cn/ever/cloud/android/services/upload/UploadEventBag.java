package cn.ever.cloud.android.services.upload;

import cn.ever.cloud.android.services.task.entity.EventBag;
import cn.ever.cloud.android.services.task.entity.ItemProgress;
import cn.ever.cloud.android.services.task.entity.ProviderKey;
import cn.ever.cloud.android.services.task.entity.TaskItem;
import cn.ever.cloud.android.services.task.entity.TaskState;
import cn.ever.cloud.utils.error.EpError;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class UploadEventBag extends EventBag {
    public static final Companion Companion = new Companion();

    @Override // cn.ever.cloud.android.services.task.entity.EventBag
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadEventBag(");
        sb.append(super.toString());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Companion {
        public final UploadEventBag cancel(TaskItem taskItem) {
            Intrinsics.checkNotNullParameter(taskItem, "taskItem");
            return new UploadEventBag(taskItem.getId(), taskItem.getItemKey(), taskItem.getGroupId(), taskItem.getGroupKey(), taskItem.getKind(), taskItem.getProviderKey(), TaskState.Deleted, null);
        }

        public final UploadEventBag complete(TaskItem taskItem) {
            Intrinsics.checkNotNullParameter(taskItem, "taskItem");
            return new UploadEventBag(taskItem.getId(), taskItem.getItemKey(), taskItem.getGroupId(), taskItem.getGroupKey(), taskItem.getKind(), taskItem.getProviderKey(), TaskState.Succeeded, null);
        }

        public final UploadEventBag error(TaskItem taskItem, EpError error) {
            Intrinsics.checkNotNullParameter(taskItem, "taskItem");
            Intrinsics.checkNotNullParameter(error, "error");
            return new UploadEventBag(taskItem.getId(), taskItem.getItemKey(), taskItem.getGroupId(), taskItem.getGroupKey(), taskItem.getKind(), taskItem.getProviderKey(), TaskState.Failed, error);
        }

        public final UploadEventBag progress(TaskItem taskItem, ItemProgress itemProgress) {
            Intrinsics.checkNotNullParameter(taskItem, "taskItem");
            Intrinsics.checkNotNullParameter(itemProgress, "itemProgress");
            UploadEventBag uploadEventBag = new UploadEventBag(taskItem.getId(), taskItem.getItemKey(), taskItem.getGroupId(), taskItem.getGroupKey(), taskItem.getKind(), taskItem.getProviderKey(), TaskState.Running, null);
            uploadEventBag.setItemProgress(itemProgress);
            return uploadEventBag;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadEventBag(long j, String itemKey, Long l, String str, int i, ProviderKey providerKey, TaskState state, EpError epError) {
        super(j, itemKey, l, str, i, providerKey, state, epError);
        Intrinsics.checkNotNullParameter(itemKey, "itemKey");
        Intrinsics.checkNotNullParameter(providerKey, "providerKey");
        Intrinsics.checkNotNullParameter(state, "state");
    }
}
