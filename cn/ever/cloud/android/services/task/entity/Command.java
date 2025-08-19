package cn.ever.cloud.android.services.task.entity;

import cn.ever.cloud.android.services.task.TaskProvider;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public abstract class Command {

    public static final class ScheduleCommand extends Command {
    }

    public static final class ContextUpdateCommand extends Command {
        public final Context newContext;

        public final Context getNewContext() {
            return this.newContext;
        }

        public ContextUpdateCommand(Context newContext) {
            Intrinsics.checkNotNullParameter(newContext, "newContext");
            this.newContext = newContext;
        }
    }

    public static final class RegisterProviderCommand extends Command {
        public final TaskProvider provider;

        public final TaskProvider getProvider() {
            return this.provider;
        }

        public RegisterProviderCommand(TaskProvider provider) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            this.provider = provider;
        }
    }

    public static final class TaskItemCancelledCommand extends Command {
        public final List<EventBag> itemEventBags;

        private Object[] getObjects() {
            return new Object[]{this.itemEventBags};
        }

        public final TaskItemCancelledCommand copy(List<? extends EventBag> itemEventBags) {
            Intrinsics.checkNotNullParameter(itemEventBags, "itemEventBags");
            return new TaskItemCancelledCommand(itemEventBags);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof TaskItemCancelledCommand) {
                return CheckNpe.checkEqual(((TaskItemCancelledCommand) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("Command$TaskItemCancelledCommand:%s", getObjects());
        }

        public final List<EventBag> getItemEventBags() {
            return this.itemEventBags;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public TaskItemCancelledCommand(List<? extends EventBag> itemEventBags) {
            Intrinsics.checkNotNullParameter(itemEventBags, "itemEventBags");
            this.itemEventBags = itemEventBags;
        }
    }

    public static final class TaskItemCompleteCommand extends Command {
        public final List<EventBag> itemEventBags;

        private Object[] getObjects() {
            return new Object[]{this.itemEventBags};
        }

        public final TaskItemCompleteCommand copy(List<? extends EventBag> itemEventBags) {
            Intrinsics.checkNotNullParameter(itemEventBags, "itemEventBags");
            return new TaskItemCompleteCommand(itemEventBags);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof TaskItemCompleteCommand) {
                return CheckNpe.checkEqual(((TaskItemCompleteCommand) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("Command$TaskItemCompleteCommand:%s", getObjects());
        }

        public final List<EventBag> getItemEventBags() {
            return this.itemEventBags;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public TaskItemCompleteCommand(List<? extends EventBag> itemEventBags) {
            Intrinsics.checkNotNullParameter(itemEventBags, "itemEventBags");
            this.itemEventBags = itemEventBags;
        }
    }

    public static final class TaskItemFailCommand extends Command {
        public final List<EventBag> itemEventBags;

        private Object[] getObjects() {
            return new Object[]{this.itemEventBags};
        }

        public final TaskItemFailCommand copy(List<? extends EventBag> itemEventBags) {
            Intrinsics.checkNotNullParameter(itemEventBags, "itemEventBags");
            return new TaskItemFailCommand(itemEventBags);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof TaskItemFailCommand) {
                return CheckNpe.checkEqual(((TaskItemFailCommand) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("Command$TaskItemFailCommand:%s", getObjects());
        }

        public final List<EventBag> getItemEventBags() {
            return this.itemEventBags;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public TaskItemFailCommand(List<? extends EventBag> itemEventBags) {
            Intrinsics.checkNotNullParameter(itemEventBags, "itemEventBags");
            this.itemEventBags = itemEventBags;
        }
    }

    public static final class TaskItemPauseCommand extends Command {
        public final List<Long> itemIds;
        public final PauseReason pauseReason;

        private Object[] getObjects() {
            return new Object[]{this.itemIds, this.pauseReason};
        }

        public final TaskItemPauseCommand copy(List<Long> itemIds, PauseReason pauseReason) {
            Intrinsics.checkNotNullParameter(itemIds, "itemIds");
            Intrinsics.checkNotNullParameter(pauseReason, "pauseReason");
            return new TaskItemPauseCommand(itemIds, pauseReason);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof TaskItemPauseCommand) {
                return CheckNpe.checkEqual(((TaskItemPauseCommand) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("Command$TaskItemPauseCommand:%s,%s", getObjects());
        }

        public final List<Long> getItemIds() {
            return this.itemIds;
        }

        public final PauseReason getPauseReason() {
            return this.pauseReason;
        }

        public TaskItemPauseCommand(List<Long> itemIds, PauseReason pauseReason) {
            Intrinsics.checkNotNullParameter(itemIds, "itemIds");
            Intrinsics.checkNotNullParameter(pauseReason, "pauseReason");
            this.itemIds = itemIds;
            this.pauseReason = pauseReason;
        }
    }

    public static final class TaskItemRemoveCommand extends Command {
        public final List<Long> itemIds;

        private Object[] getObjects() {
            return new Object[]{this.itemIds};
        }

        public final TaskItemRemoveCommand copy(List<Long> itemIds) {
            Intrinsics.checkNotNullParameter(itemIds, "itemIds");
            return new TaskItemRemoveCommand(itemIds);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof TaskItemRemoveCommand) {
                return CheckNpe.checkEqual(((TaskItemRemoveCommand) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("Command$TaskItemRemoveCommand:%s", getObjects());
        }

        public final List<Long> getItemIds() {
            return this.itemIds;
        }

        public TaskItemRemoveCommand(List<Long> itemIds) {
            Intrinsics.checkNotNullParameter(itemIds, "itemIds");
            this.itemIds = itemIds;
        }
    }

    public static final class TaskItemResumeCommand extends Command {
        public final List<Long> itemIds;
        public final PauseReason reason;

        private Object[] getObjects() {
            return new Object[]{this.itemIds, this.reason};
        }

        public final TaskItemResumeCommand copy(List<Long> itemIds, PauseReason reason) {
            Intrinsics.checkNotNullParameter(itemIds, "itemIds");
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new TaskItemResumeCommand(itemIds, reason);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof TaskItemResumeCommand) {
                return CheckNpe.checkEqual(((TaskItemResumeCommand) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("Command$TaskItemResumeCommand:%s,%s", getObjects());
        }

        public final List<Long> getItemIds() {
            return this.itemIds;
        }

        public final PauseReason getReason() {
            return this.reason;
        }

        public TaskItemResumeCommand(List<Long> itemIds, PauseReason reason) {
            Intrinsics.checkNotNullParameter(itemIds, "itemIds");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.itemIds = itemIds;
            this.reason = reason;
        }
    }

    public static final class TaskItemRetryCommand extends Command {
        public final List<Long> itemIds;

        private Object[] getObjects() {
            return new Object[]{this.itemIds};
        }

        public final TaskItemRetryCommand copy(List<Long> itemIds) {
            Intrinsics.checkNotNullParameter(itemIds, "itemIds");
            return new TaskItemRetryCommand(itemIds);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof TaskItemRetryCommand) {
                return CheckNpe.checkEqual(((TaskItemRetryCommand) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("Command$TaskItemRetryCommand:%s", getObjects());
        }

        public final List<Long> getItemIds() {
            return this.itemIds;
        }

        public TaskItemRetryCommand(List<Long> itemIds) {
            Intrinsics.checkNotNullParameter(itemIds, "itemIds");
            this.itemIds = itemIds;
        }
    }
}
