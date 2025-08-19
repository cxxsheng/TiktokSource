package cn.ever.cloud.android.services.download;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DownloadTaskRepoImpl implements DownloadTaskRepository {
    public CopyOnWriteArrayList<DownloadTaskItem> memoryTable = new CopyOnWriteArrayList<>();

    @Override // cn.ever.cloud.android.services.download.DownloadTaskRepository
    public List<DownloadTaskItem> getAndRemoveItemsToSchedule() {
        CopyOnWriteArrayList<DownloadTaskItem> copyOnWriteArrayList = this.memoryTable;
        this.memoryTable = new CopyOnWriteArrayList<>();
        return copyOnWriteArrayList;
    }

    @Override // cn.ever.cloud.android.services.download.DownloadTaskRepository
    public List<Long> batchInsert(List<DownloadTaskItem> taskItems) {
        Intrinsics.checkNotNullParameter(taskItems, "taskItems");
        this.memoryTable.addAll(taskItems);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(taskItems, 10));
        Iterator<T> it = taskItems.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((DownloadTaskItem) it.next()).getId()));
        }
        return arrayList;
    }
}
