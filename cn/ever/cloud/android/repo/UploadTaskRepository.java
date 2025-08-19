package cn.ever.cloud.android.repo;

import cn.ever.cloud.android.services.task.entity.PauseReason;
import cn.ever.cloud.android.services.upload.UploadTaskItem;
import cn.ever.cloud.utils.error.EpError;
import java.util.List;

/* loaded from: classes6.dex */
public interface UploadTaskRepository {
    List<Long> batchInsert(List<UploadTaskItem> list);

    List<UploadTaskItem> getItemsToSchedule();

    UploadTaskItem getTaskItem(long j);

    void markTaskItemCancelled(long j);

    void markTaskItemComplete(long j, long j2);

    void markTaskItemFailed(long j, EpError epError);

    void markTaskItemPaused(long j, PauseReason pauseReason);

    void markTaskItemUploading(long j);
}
