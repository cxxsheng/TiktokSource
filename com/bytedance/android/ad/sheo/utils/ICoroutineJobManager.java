package com.bytedance.android.ad.sheo.utils;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* loaded from: classes6.dex */
public interface ICoroutineJobManager {
    void addJob(Job job);

    void cancelAllJob();

    List<Job> getJobList();

    public static final class DefaultImpls {
        public static void cancelAllJob(ICoroutineJobManager iCoroutineJobManager) {
            if (iCoroutineJobManager.getJobList().isEmpty()) {
                return;
            }
            Iterator<T> it = iCoroutineJobManager.getJobList().iterator();
            while (it.hasNext()) {
                Job.DefaultImpls.cancel$default((Job) it.next(), (CancellationException) null, 1, (Object) null);
            }
            iCoroutineJobManager.getJobList().clear();
        }

        public static void addJob(ICoroutineJobManager iCoroutineJobManager, Job job) {
            Intrinsics.checkNotNullParameter(job, "job");
            iCoroutineJobManager.getJobList().add(job);
        }
    }
}
