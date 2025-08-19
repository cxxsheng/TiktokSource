package cn.ever.cloud.android.services.upload;

import cn.ever.cloud.android.services.task.entity.TaskItemEvent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class UploadItemEvent extends TaskItemEvent {
    public final UploadEventBag eventBag;

    public final UploadEventBag getEventBag() {
        return this.eventBag;
    }

    @Override // cn.ever.cloud.android.services.task.entity.TaskItemEvent
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadItemEvent(");
        sb.append(super.toString());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadItemEvent(UploadEventBag eventBag) {
        super(eventBag);
        Intrinsics.checkNotNullParameter(eventBag, "eventBag");
        this.eventBag = eventBag;
    }
}
