package cn.ever.cloud.android.services.download;

import cn.ever.cloud.android.services.task.entity.EventBag;
import cn.ever.cloud.android.services.task.entity.ItemProgress;
import cn.ever.cloud.android.services.task.entity.ProviderKey;
import cn.ever.cloud.android.services.task.entity.TaskItem;
import cn.ever.cloud.android.services.task.entity.TaskState;
import cn.ever.cloud.utils.error.EpError;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DownloadEventBag extends EventBag {
    public static final Companion Companion = new Companion();
    public final String completePath;

    public final String getCompletePath() {
        return this.completePath;
    }

    @Override // cn.ever.cloud.android.services.task.entity.EventBag
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadEventBag(");
        sb.append(super.toString());
        sb.append(", complete=");
        sb.append(this.completePath);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Companion {
        public final DownloadEventBag cancel(TaskItem taskItem) {
            Intrinsics.checkNotNullParameter(taskItem, "taskItem");
            return new DownloadEventBag(taskItem.getId(), taskItem.getItemKey(), taskItem.getGroupId(), taskItem.getGroupKey(), taskItem.getKind(), taskItem.getProviderKey(), TaskState.Deleted, null, null);
        }

        public final DownloadEventBag complete(TaskItem taskItem, String completePath) {
            Intrinsics.checkNotNullParameter(taskItem, "taskItem");
            Intrinsics.checkNotNullParameter(completePath, "completePath");
            return new DownloadEventBag(taskItem.getId(), taskItem.getItemKey(), taskItem.getGroupId(), taskItem.getGroupKey(), taskItem.getKind(), taskItem.getProviderKey(), TaskState.Succeeded, null, completePath);
        }

        public final DownloadEventBag error(TaskItem taskItem, EpError error) {
            Intrinsics.checkNotNullParameter(taskItem, "taskItem");
            Intrinsics.checkNotNullParameter(error, "error");
            return new DownloadEventBag(taskItem.getId(), taskItem.getItemKey(), taskItem.getGroupId(), taskItem.getGroupKey(), taskItem.getKind(), taskItem.getProviderKey(), TaskState.Failed, error, null);
        }

        public final DownloadEventBag progress(TaskItem taskItem, ItemProgress itemProgress) {
            Intrinsics.checkNotNullParameter(taskItem, "taskItem");
            Intrinsics.checkNotNullParameter(itemProgress, "itemProgress");
            DownloadEventBag downloadEventBag = new DownloadEventBag(taskItem.getId(), taskItem.getItemKey(), taskItem.getGroupId(), taskItem.getGroupKey(), taskItem.getKind(), taskItem.getProviderKey(), TaskState.Running, null, null);
            downloadEventBag.setItemProgress(itemProgress);
            return downloadEventBag;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadEventBag(long j, String itemKey, Long l, String str, int i, ProviderKey providerKey, TaskState state, EpError epError, String str2) {
        super(j, itemKey, l, str, i, providerKey, state, epError);
        Intrinsics.checkNotNullParameter(itemKey, "itemKey");
        Intrinsics.checkNotNullParameter(providerKey, "providerKey");
        Intrinsics.checkNotNullParameter(state, "state");
        this.completePath = str2;
    }
}
