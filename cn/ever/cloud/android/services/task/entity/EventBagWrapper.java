package cn.ever.cloud.android.services.task.entity;

import cn.ever.cloud.android.services.task.TaskProvider;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class EventBagWrapper {
    public static final Companion Companion = new Companion();
    public final EventBag eventBag;
    public final boolean notifyItemEvent;

    public static final class Companion {
    }

    public final EventBag getEventBag() {
        return this.eventBag;
    }

    public final boolean getNotifyItemEvent() {
        return this.notifyItemEvent;
    }

    public EventBagWrapper(EventBag eventBag, boolean z) {
        this.eventBag = eventBag;
        this.notifyItemEvent = z;
    }

    public final void sendTaskItemEvent(TaskProvider provider, TaskItem item) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(item, "item");
        if (this.notifyItemEvent) {
            if (this.eventBag != null) {
                provider.getTaskEventProcessor().sendTaskItemEvent(this.eventBag);
            } else {
                provider.getTaskEventProcessor().sendTaskItemEvent(item);
            }
        }
    }
}
