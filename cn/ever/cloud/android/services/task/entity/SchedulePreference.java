package cn.ever.cloud.android.services.task.entity;

/* loaded from: classes6.dex */
public interface SchedulePreference {

    public static final class DefaultImpls {
        public static boolean ableToResume(SchedulePreference schedulePreference) {
            return false;
        }

        public static boolean ableToRetry(SchedulePreference schedulePreference) {
            return false;
        }

        public static boolean ableToSchedule(SchedulePreference schedulePreference) {
            return false;
        }
    }

    boolean ableToResume();

    boolean ableToRetry();

    boolean ableToSchedule();
}
