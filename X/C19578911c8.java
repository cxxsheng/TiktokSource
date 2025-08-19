package X;

import android.util.SparseArray;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.ugc.appdownload.impl.settings.ABDownloadTaskManagerBugfix;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.11c8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19578911c8 {
    public static volatile C19578911c8 LIZJ;
    public final SparseArray<AbsDownloadTask> LIZ = new SparseArray<>();
    public final Map<Integer, AbsDownloadTask> LIZIZ = new ConcurrentHashMap();

    public static C19578911c8 LIZIZ() {
        if (LIZJ == null) {
            synchronized (C19578911c8.class) {
                if (LIZJ == null) {
                    LIZJ = new C19578911c8();
                }
            }
        }
        return LIZJ;
    }

    public final void LIZ(int i, AbsDownloadTask absDownloadTask) {
        if (((Boolean) ABDownloadTaskManagerBugfix.LIZ.getValue()).booleanValue()) {
            if (absDownloadTask != null) {
                ((ConcurrentHashMap) this.LIZIZ).put(Integer.valueOf(i), absDownloadTask);
                return;
            }
            return;
        }
        if (absDownloadTask != null) {
            this.LIZ.put(i, absDownloadTask);
        }
    }
}
