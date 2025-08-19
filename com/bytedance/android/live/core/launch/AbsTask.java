package com.bytedance.android.live.core.launch;

import O.O;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes37.dex */
public abstract class AbsTask {
    public AbsTask mNextTask;
    public volatile int mStatus;

    public Callable asyncCallable() {
        return null;
    }

    public abstract void run();

    public final AbsTask next() {
        return this.mNextTask;
    }

    public synchronized boolean isFinished() {
        boolean z;
        if (this.mStatus != 2) {
            z = false;
        } else {
            z = true;
        }
        return z;
    }

    public synchronized boolean isIDLE() {
        boolean z;
        if (this.mStatus != 0) {
            z = false;
        } else {
            z = true;
        }
        return z;
    }

    public synchronized boolean isRunning() {
        boolean z;
        z = true;
        if (this.mStatus != 1) {
            z = false;
        }
        return z;
    }

    public List<Integer> preTasks() {
        return Arrays.asList(0);
    }

    public final List<Integer> getPreTasks() {
        ArrayList arrayList = new ArrayList();
        if (preTasks() != null) {
            arrayList.add(0);
            for (Integer num : preTasks()) {
                if (!arrayList.contains(num)) {
                    arrayList.add(num);
                }
            }
        }
        return arrayList;
    }

    public void start() {
        if (this.mStatus != 2 && this.mStatus != 1) {
            updateStatus(1);
            try {
                run();
                updateStatus(2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.lau.AbsTask", "st", "java/lang/Exception", ProfileManager.VERSION);
                updateStatus(3);
                throw e;
            }
        }
    }

    public String getTaskBusinessInfo() throws Exception {
        try {
            Task task = (Task) getClass().getAnnotation(Task.class);
            if (task != null) {
                return task.businessInfo();
            }
            for (Annotation annotation : getClass().getAnnotations()) {
                if (annotation instanceof Task) {
                    return ((Task) annotation).businessInfo();
                }
            }
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.lau.AbsTask", "getTaskBusinessInfo", "java/lang/Exception", ProfileManager.VERSION);
            new StringBuilder();
            ALogger.e("ttlive_sdk_launch_error", O.C(getClass().getCanonicalName(), " task getTaskBusinessInfo exception"));
            ALogger.stacktrace(6, "ttlive_sdk_launch_error", e.getStackTrace());
            throw e;
        }
    }

    public int getTaskId() throws Exception {
        try {
            Task task = (Task) getClass().getAnnotation(Task.class);
            if (task != null) {
                return task.value();
            }
            for (Annotation annotation : getClass().getAnnotations()) {
                if (annotation instanceof Task) {
                    return ((Task) annotation).value();
                }
            }
            return -1;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.lau.AbsTask", "gtaid", "java/lang/Exception", ProfileManager.VERSION);
            new StringBuilder();
            ALogger.e("ttlive_sdk_launch_error", O.C(getClass().getCanonicalName(), " task getTaskID exception"));
            ALogger.stacktrace(6, "ttlive_sdk_launch_error", e.getStackTrace());
            throw e;
        }
    }

    public void append(AbsTask absTask) {
        this.mNextTask = absTask;
    }

    public void updateStatus(int i) {
        this.mStatus = i;
    }
}
