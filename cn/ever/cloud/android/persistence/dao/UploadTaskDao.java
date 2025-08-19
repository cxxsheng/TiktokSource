package cn.ever.cloud.android.persistence.dao;

import cn.ever.cloud.android.persistence.table.DbUploadTaskItem;
import java.util.List;

/* loaded from: classes6.dex */
public interface UploadTaskDao {
    List<Long> batchInsert(List<DbUploadTaskItem> list);

    DbUploadTaskItem queryTaskItem(long j);

    List<DbUploadTaskItem> queryTasksByState(List<Integer> list);

    void updateStateAndRelativeExtras(long j, int i, Integer num, String str, Integer num2);
}
