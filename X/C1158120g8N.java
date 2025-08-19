package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.callback.IExecuteCallback;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager;
import com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel;
import com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor;
import kotlin.NotImplementedError;

/* renamed from: X.0g8N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1158120g8N extends BaseActionTaskExecutor {
    @Override // com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor
    public final String getTaskType() {
        return "luckydog_task_open";
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor
    public final boolean isUnique() {
        return false;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor
    public final boolean needPersistence() {
        return false;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor
    public final void stop() {
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor
    public final boolean stopOldWhenGlobalTaskIdConflict() {
        return super.stopOldWhenGlobalTaskIdConflict();
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor
    public final boolean stopOldWhenUniqueConflict() {
        return super.stopOldWhenUniqueConflict();
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor
    public final void pause() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor
    public final void resume(ActionTaskModel actionTaskModel, IExecuteCallback iExecuteCallback) {
        super.resume(actionTaskModel, iExecuteCallback);
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor
    public final void execute(ActionTaskModel actionTaskModel, IExecuteCallback iExecuteCallback) {
        super.execute(actionTaskModel, iExecuteCallback);
        if (iExecuteCallback != null) {
            IExecuteCallback.DefaultImpls.onOpenResult$default(iExecuteCallback, actionTaskModel, true, "", false, 8, null);
        }
        LuckyDogSDKApiManager.getInstance().LJIIIIZZ(LuckyDogApiConfigManager.INSTANCE.getAppContext(), actionTaskModel.getTargetPage(), null);
        if (iExecuteCallback != null) {
            iExecuteCallback.onComplete(actionTaskModel);
        }
    }
}
