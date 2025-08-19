package X;

import com.facebook.imagepipeline.producers.JobScheduler;

/* renamed from: X.0z7U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1887930z7U {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[JobScheduler.JobState.values().length];
        LIZ = iArr;
        try {
            iArr[JobScheduler.JobState.IDLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[JobScheduler.JobState.QUEUED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZ[JobScheduler.JobState.RUNNING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            LIZ[JobScheduler.JobState.RUNNING_AND_PENDING.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
