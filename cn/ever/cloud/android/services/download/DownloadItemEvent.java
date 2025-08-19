package cn.ever.cloud.android.services.download;

import cn.ever.cloud.android.services.task.entity.TaskItemEvent;
import cn.ever.cloud.utils.error.EpError;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DownloadItemEvent extends TaskItemEvent {
    public final String completePath;
    public final EpError error;

    public final String getCompletePath() {
        return this.completePath;
    }

    public final EpError getError() {
        return this.error;
    }

    @Override // cn.ever.cloud.android.services.task.entity.TaskItemEvent
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadItemEvent(");
        sb.append(super.toString());
        sb.append(", error=");
        sb.append(this.error);
        sb.append(", completePath=");
        sb.append(this.completePath);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadItemEvent(DownloadEventBag eventBag) {
        super(eventBag);
        Intrinsics.checkNotNullParameter(eventBag, "eventBag");
        this.error = eventBag.getError();
        this.completePath = eventBag.getCompletePath();
    }
}
