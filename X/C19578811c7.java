package X;

import android.util.SparseArray;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;

/* renamed from: X.11c7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19578811c7 {
    public static volatile C19578811c7 LIZIZ;
    public final SparseArray<AbsDownloadTask> LIZ = new SparseArray<>();

    public static C19578811c7 LIZ() {
        if (LIZIZ == null) {
            synchronized (C19578811c7.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C19578811c7();
                }
            }
        }
        return LIZIZ;
    }
}
