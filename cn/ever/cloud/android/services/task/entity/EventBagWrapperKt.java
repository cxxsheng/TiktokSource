package cn.ever.cloud.android.services.task.entity;

/* loaded from: classes6.dex */
public final class EventBagWrapperKt {
    public static final EventBagWrapper EventBagWrapper(int i, EventBag eventBag) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return new EventBagWrapper(null, false);
                }
                return new EventBagWrapper(null, true);
            }
            boolean z = false;
            if (eventBag != null) {
                z = true;
            }
            return new EventBagWrapper(eventBag, z);
        }
        return new EventBagWrapper(null, false);
    }
}
