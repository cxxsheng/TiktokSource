package cn.ever.cloud.android.persistence.impl;

import cn.ever.cloud.android.persistence.SdkDatabase;
import cn.ever.cloud.android.persistence.dao.UploadTaskDao;
import cn.ever.cloud.android.persistence.table.DbUploadTaskItem;
import cn.ever.cloud.android.repo.UploadTaskRepository;
import cn.ever.cloud.android.services.task.entity.PauseReason;
import cn.ever.cloud.android.services.task.entity.TaskState;
import cn.ever.cloud.android.services.upload.UploadMedia;
import cn.ever.cloud.android.services.upload.UploadTaskItem;
import cn.ever.cloud.utils.LogHelper;
import cn.ever.cloud.utils.error.EpError;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class UploadTaskRepositoryImpl implements UploadTaskRepository {
    public final SdkDatabase db;

    @Override // cn.ever.cloud.android.repo.UploadTaskRepository
    public List<UploadTaskItem> getItemsToSchedule() {
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new TaskState[]{TaskState.Waiting, TaskState.Running, TaskState.Pause, TaskState.Failed, TaskState.Succeeded});
        UploadTaskDao uploadTaskDao = this.db.uploadTaskDao();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((TaskState) it.next()).getIntVal()));
        }
        return toEntity(uploadTaskDao.queryTasksByState(arrayList));
    }

    public UploadTaskRepositoryImpl(SdkDatabase db) {
        Intrinsics.checkNotNullParameter(db, "db");
        this.db = db;
    }

    @Override // cn.ever.cloud.android.repo.UploadTaskRepository
    public UploadTaskItem getTaskItem(long j) {
        DbUploadTaskItem dbUploadTaskItemQueryTaskItem = this.db.uploadTaskDao().queryTaskItem(j);
        if (dbUploadTaskItemQueryTaskItem != null) {
            return to(dbUploadTaskItemQueryTaskItem);
        }
        return null;
    }

    @Override // cn.ever.cloud.android.repo.UploadTaskRepository
    public void markTaskItemCancelled(long j) {
        this.db.uploadTaskDao().updateStateAndRelativeExtras(j, TaskState.Deleted.getIntVal(), null, null, null);
    }

    @Override // cn.ever.cloud.android.repo.UploadTaskRepository
    public void markTaskItemUploading(long j) {
        this.db.uploadTaskDao().updateStateAndRelativeExtras(j, TaskState.Running.getIntVal(), null, null, null);
    }

    private final List<DbUploadTaskItem> toDb(List<UploadTaskItem> list) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(to((UploadTaskItem) it.next()));
        }
        return arrayList;
    }

    private final List<UploadTaskItem> toEntity(List<DbUploadTaskItem> list) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(to((DbUploadTaskItem) it.next()));
        }
        return arrayList;
    }

    @Override // cn.ever.cloud.android.repo.UploadTaskRepository
    public List<Long> batchInsert(List<UploadTaskItem> taskItems) {
        Intrinsics.checkNotNullParameter(taskItems, "taskItems");
        List listChunked = CollectionsKt___CollectionsKt.chunked(taskItems, 900);
        ArrayList arrayList = new ArrayList();
        Iterator it = listChunked.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, this.db.uploadTaskDao().batchInsert(toDb((List) it.next())));
        }
        return arrayList;
    }

    private final DbUploadTaskItem to(UploadTaskItem uploadTaskItem) {
        Integer numValueOf;
        String humanMessage;
        long id = uploadTaskItem.getId();
        String assetId = uploadTaskItem.getMedia().getAssetId();
        String path = uploadTaskItem.getMedia().getPath();
        String uri = uploadTaskItem.getMedia().getUri();
        long tagId = uploadTaskItem.getMedia().getTagId();
        long linkId = uploadTaskItem.getMedia().getLinkId();
        String itemKey = uploadTaskItem.getMedia().getItemKey();
        long groupId = uploadTaskItem.getGroupId();
        String groupKey = uploadTaskItem.getGroupKey();
        int intVal = uploadTaskItem.getStatus().getIntVal();
        Long cloudId = uploadTaskItem.getCloudId();
        EpError error = uploadTaskItem.getError();
        Integer numValueOf2 = null;
        if (error != null) {
            numValueOf = Integer.valueOf(error.getCode());
        } else {
            numValueOf = null;
        }
        EpError error2 = uploadTaskItem.getError();
        if (error2 != null) {
            humanMessage = error2.getHumanMessage();
        } else {
            humanMessage = null;
        }
        PauseReason pauseReason = uploadTaskItem.getPauseReason();
        if (pauseReason != null) {
            numValueOf2 = Integer.valueOf(pauseReason.getIntVal());
        }
        return new DbUploadTaskItem(id, assetId, path, uri, tagId, linkId, itemKey, groupId, groupKey, intVal, cloudId, numValueOf, humanMessage, numValueOf2, uploadTaskItem.getMedia().getPredefineAlbumEdit(), uploadTaskItem.getMedia().getDeleteOnEnd());
    }

    private final UploadTaskItem to(DbUploadTaskItem dbUploadTaskItem) {
        EpError epError;
        PauseReason pauseReasonFrom = null;
        if (dbUploadTaskItem.getErrorCode() != null && dbUploadTaskItem.getErrorMessage() != null) {
            epError = new EpError(dbUploadTaskItem.getErrorCode().intValue(), dbUploadTaskItem.getErrorMessage(), dbUploadTaskItem.getErrorMessage());
        } else {
            epError = null;
        }
        long id = dbUploadTaskItem.getId();
        UploadMedia uploadMedia = new UploadMedia(dbUploadTaskItem.getAssetId(), dbUploadTaskItem.getPath(), dbUploadTaskItem.getUri(), dbUploadTaskItem.getTagId(), dbUploadTaskItem.getLinkId(), dbUploadTaskItem.getItemKey(), dbUploadTaskItem.getPredefineAlbumEdit(), dbUploadTaskItem.getDeleteOnEnd());
        long groupId = dbUploadTaskItem.getGroupId();
        String groupKey = dbUploadTaskItem.getGroupKey();
        TaskState taskStateFrom = TaskState.Companion.from(dbUploadTaskItem.getState());
        if (taskStateFrom == null) {
            taskStateFrom = TaskState.Waiting;
        }
        Long cloudId = dbUploadTaskItem.getCloudId();
        Integer pauseReason = dbUploadTaskItem.getPauseReason();
        if (pauseReason != null) {
            pauseReasonFrom = PauseReason.Companion.from(pauseReason.intValue());
        }
        return new UploadTaskItem(id, uploadMedia, groupId, groupKey, taskStateFrom, cloudId, epError, pauseReasonFrom);
    }

    @Override // cn.ever.cloud.android.repo.UploadTaskRepository
    public void markTaskItemComplete(long j, long j2) {
        this.db.uploadTaskDao().updateStateAndRelativeExtras(j, TaskState.Succeeded.getIntVal(), null, null, null);
    }

    @Override // cn.ever.cloud.android.repo.UploadTaskRepository
    public void markTaskItemPaused(long j, PauseReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.db.uploadTaskDao().updateStateAndRelativeExtras(j, TaskState.Pause.getIntVal(), null, null, Integer.valueOf(reason.getIntVal()));
    }

    @Override // cn.ever.cloud.android.repo.UploadTaskRepository
    public void markTaskItemFailed(long j, EpError epError) {
        Integer numValueOf;
        String humanMessage;
        if (epError == null) {
            LogHelper logHelper = LogHelper.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error is null when mark task=");
            sb.append(j);
            sb.append(" as failed");
            logHelper.e("UploadTaskRepositoryImpl", StringBuilderCache.release(sb));
        }
        UploadTaskDao uploadTaskDao = this.db.uploadTaskDao();
        int intVal = TaskState.Failed.getIntVal();
        if (epError != null) {
            numValueOf = Integer.valueOf(epError.getCode());
            humanMessage = epError.getHumanMessage();
        } else {
            numValueOf = null;
            humanMessage = null;
        }
        uploadTaskDao.updateStateAndRelativeExtras(j, intVal, numValueOf, humanMessage, null);
    }
}
