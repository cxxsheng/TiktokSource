package cn.ever.cloud.android.services.task.entity;

import cn.ever.cloud.android.services.task.entity.SchedulePreference;

/* loaded from: classes6.dex */
public enum TaskState implements SchedulePreference {
    Waiting { // from class: cn.ever.cloud.android.services.task.entity.TaskState.Waiting
        @Override // cn.ever.cloud.android.services.task.entity.TaskState, cn.ever.cloud.android.services.task.entity.SchedulePreference
        public boolean ableToSchedule() {
            return true;
        }
    },
    Running { // from class: cn.ever.cloud.android.services.task.entity.TaskState.Running
        @Override // cn.ever.cloud.android.services.task.entity.TaskState, cn.ever.cloud.android.services.task.entity.SchedulePreference
        public boolean ableToSchedule() {
            return true;
        }
    },
    Deleted(2),
    Failed { // from class: cn.ever.cloud.android.services.task.entity.TaskState.Failed
        @Override // cn.ever.cloud.android.services.task.entity.TaskState, cn.ever.cloud.android.services.task.entity.SchedulePreference
        public boolean ableToRetry() {
            return true;
        }
    },
    Succeeded(4),
    Pause { // from class: cn.ever.cloud.android.services.task.entity.TaskState.Pause
        @Override // cn.ever.cloud.android.services.task.entity.TaskState, cn.ever.cloud.android.services.task.entity.SchedulePreference
        public boolean ableToResume() {
            return true;
        }

        @Override // cn.ever.cloud.android.services.task.entity.TaskState, cn.ever.cloud.android.services.task.entity.SchedulePreference
        public boolean ableToRetry() {
            return true;
        }
    };

    public static final Companion Companion = new Companion();
    public final int intVal;

    public final int getIntVal() {
        return this.intVal;
    }

    @Override // cn.ever.cloud.android.services.task.entity.SchedulePreference
    public boolean ableToResume() {
        return SchedulePreference.DefaultImpls.ableToResume(this);
    }

    @Override // cn.ever.cloud.android.services.task.entity.SchedulePreference
    public boolean ableToRetry() {
        return SchedulePreference.DefaultImpls.ableToRetry(this);
    }

    @Override // cn.ever.cloud.android.services.task.entity.SchedulePreference
    public boolean ableToSchedule() {
        return SchedulePreference.DefaultImpls.ableToSchedule(this);
    }

    public static final class Companion {
        public final TaskState from(int i) {
            TaskState taskState = TaskState.Waiting;
            if (i != taskState.getIntVal()) {
                TaskState taskState2 = TaskState.Running;
                if (i != taskState2.getIntVal()) {
                    TaskState taskState3 = TaskState.Deleted;
                    if (i != taskState3.getIntVal()) {
                        TaskState taskState4 = TaskState.Failed;
                        if (i != taskState4.getIntVal()) {
                            TaskState taskState5 = TaskState.Succeeded;
                            if (i != taskState5.getIntVal()) {
                                TaskState taskState6 = TaskState.Pause;
                                if (i != taskState6.getIntVal()) {
                                    return null;
                                }
                                return taskState6;
                            }
                            return taskState5;
                        }
                        return taskState4;
                    }
                    return taskState3;
                }
                return taskState2;
            }
            return taskState;
        }
    }

    TaskState(int i) {
        this.intVal = i;
    }
}
