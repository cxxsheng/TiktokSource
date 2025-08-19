package X;

import com.ixigua.downloader.pojo.Task;

/* renamed from: X.12f3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public abstract class AbstractC19851812f3 implements Comparable<AbstractC19851812f3> {
    public abstract Task LIZIZ();

    @Override // java.lang.Comparable
    public final int compareTo(AbstractC19851812f3 abstractC19851812f3) {
        Task taskLIZIZ = LIZIZ();
        Task taskLIZIZ2 = abstractC19851812f3.LIZIZ();
        if (taskLIZIZ != null && taskLIZIZ2 != null) {
            return taskLIZIZ2.priority - taskLIZIZ.priority;
        }
        return 0;
    }
}
