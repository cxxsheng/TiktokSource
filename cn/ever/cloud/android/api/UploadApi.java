package cn.ever.cloud.android.api;

import cn.ever.cloud.android.entity.Task;
import cn.ever.cloud.android.entity.TaskItem;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes6.dex */
public interface UploadApi {
    Object cancel(String str, Continuation<? super Unit> continuation);

    Flow<TaskItem> getItemState();

    Flow<TaskItem> getItemState(String str, String str2);

    Flow<Task> getTaskState(String str);

    Object pause(String str, Continuation<? super Unit> continuation);

    Object pauseAll(Integer num, Continuation<? super Unit> continuation);

    Object resume(String str, Continuation<? super Unit> continuation);

    Object resumeAll(Integer num, Continuation<? super Unit> continuation);

    Object retry(String str, List<String> list, Continuation<? super Unit> continuation);

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object retry$default(UploadApi uploadApi, String str, List list, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    list = null;
                }
                return uploadApi.retry(str, list, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: retry");
        }
    }
}
