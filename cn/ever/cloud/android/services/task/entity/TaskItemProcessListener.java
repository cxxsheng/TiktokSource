package cn.ever.cloud.android.services.task.entity;

import cn.ever.cloud.utils.error.EpError;

/* loaded from: classes6.dex */
public interface TaskItemProcessListener {
    void onCancelled(EventBag eventBag);

    void onCompleted(EventBag eventBag);

    void onError(EventBag eventBag, EpError epError);

    void onProgress(EventBag eventBag, ItemProgress itemProgress);
}
