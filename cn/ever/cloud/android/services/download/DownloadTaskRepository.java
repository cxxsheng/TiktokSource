package cn.ever.cloud.android.services.download;

import java.util.List;

/* loaded from: classes6.dex */
public interface DownloadTaskRepository {
    List<Long> batchInsert(List<DownloadTaskItem> list);

    List<DownloadTaskItem> getAndRemoveItemsToSchedule();
}
