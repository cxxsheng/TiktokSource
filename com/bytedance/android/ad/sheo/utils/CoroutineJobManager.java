package com.bytedance.android.ad.sheo.utils;

import com.bytedance.android.ad.sheo.utils.ICoroutineJobManager;
import java.util.ArrayList;
import java.util.List;
import kotlinx.coroutines.Job;

/* loaded from: classes6.dex */
public abstract class CoroutineJobManager implements ICoroutineJobManager {
    public final List<Job> jobList = new ArrayList();

    @Override // com.bytedance.android.ad.sheo.utils.ICoroutineJobManager
    public void cancelAllJob() {
        ICoroutineJobManager.DefaultImpls.cancelAllJob(this);
    }

    @Override // com.bytedance.android.ad.sheo.utils.ICoroutineJobManager
    public List<Job> getJobList() {
        return this.jobList;
    }

    @Override // com.bytedance.android.ad.sheo.utils.ICoroutineJobManager
    public void addJob(Job job) {
        ICoroutineJobManager.DefaultImpls.addJob(this, job);
    }
}
