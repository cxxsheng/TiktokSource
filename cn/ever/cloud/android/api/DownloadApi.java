package cn.ever.cloud.android.api;

import cn.ever.cloud.android.entity.Task;
import cn.ever.cloud.android.entity.TaskItem;
import cn.ever.cloud.android.entity.TaskReq;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes6.dex */
public interface DownloadApi {

    public static final class DefaultImpls {
    }

    Object cancel(String str, Continuation<? super Unit> continuation);

    Object download(TaskReq taskReq, Continuation<? super Pair<String, ? extends List<String>>> continuation);

    Flow<TaskItem> getItemState(String str, String str2);

    Flow<Task> getTaskState(String str);

    Object pauseAll(Integer num, Continuation<? super Unit> continuation);

    Object resumeAll(Integer num, Continuation<? super Unit> continuation);
}
