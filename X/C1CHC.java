package X;

import android.app.job.JobParameters;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.Intent;
import androidx.core.app.JobIntentService;

/* renamed from: X.1CHC, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CHC extends JobServiceEngine {
    public final JobIntentService LIZ;
    public final Object LIZIZ;
    public JobParameters LIZJ;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1CHD] */
    public final C1CHD LIZ() {
        synchronized (this.LIZIZ) {
            JobParameters jobParameters = this.LIZJ;
            if (jobParameters == null) {
                return null;
            }
            final JobWorkItem jobWorkItemDequeueWork = jobParameters.dequeueWork();
            if (jobWorkItemDequeueWork == null) {
                return null;
            }
            jobWorkItemDequeueWork.getIntent().setExtrasClassLoader(this.LIZ.getClassLoader());
            return new C1CHF(jobWorkItemDequeueWork) { // from class: X.1CHD
                public final JobWorkItem LIZ;

                @Override // X.C1CHF
                public final Intent getIntent() {
                    return this.LIZ.getIntent();
                }

                @Override // X.C1CHF
                public final void complete() {
                    synchronized (this.LIZIZ.LIZIZ) {
                        JobParameters jobParameters2 = this.LIZIZ.LIZJ;
                        if (jobParameters2 != null) {
                            jobParameters2.completeWork(this.LIZ);
                        }
                    }
                }

                {
                    this.LIZ = jobWorkItemDequeueWork;
                }
            };
        }
    }

    public C1CHC(JobIntentService jobIntentService) {
        super(jobIntentService);
        this.LIZIZ = new Object();
        this.LIZ = jobIntentService;
    }

    @Override // android.app.job.JobServiceEngine
    public final boolean onStartJob(JobParameters jobParameters) {
        this.LIZJ = jobParameters;
        this.LIZ.LIZJ(false);
        return true;
    }

    @Override // android.app.job.JobServiceEngine
    public final boolean onStopJob(JobParameters jobParameters) {
        C1CHB c1chb = this.LIZ.c;
        if (c1chb != null) {
            c1chb.cancel(false);
        }
        synchronized (this.LIZIZ) {
            this.LIZJ = null;
        }
        return true;
    }
}
