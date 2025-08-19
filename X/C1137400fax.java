package X;

import com.bytedance.ug.sdk.luckybird.incentive.taskservice.scheduler.TaskDispatcher;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.IBaseTask;
import io.reactivex.subjects.BehaviorSubject;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fax, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1137400fax {
    public static final /* synthetic */ int LIZ = 0;

    public static BehaviorSubject LIZ(String taskType) {
        Intrinsics.checkNotNullParameter(taskType, "taskType");
        ConcurrentHashMap<String, CopyOnWriteArraySet<IBaseTask>> concurrentHashMap = TaskDispatcher.LIZ;
        ConcurrentHashMap<String, BehaviorSubject<IBaseTask>> concurrentHashMap2 = TaskDispatcher.LJ;
        BehaviorSubject<IBaseTask> behaviorSubjectCreate = concurrentHashMap2.get(taskType);
        if (behaviorSubjectCreate == null) {
            behaviorSubjectCreate = BehaviorSubject.create();
            Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        }
        concurrentHashMap2.put(taskType, behaviorSubjectCreate);
        return behaviorSubjectCreate;
    }
}
