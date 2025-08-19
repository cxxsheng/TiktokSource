package X;

import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.teen.commonfeed.abtest.TeenEnableAutoPlayExperiment;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.0k3V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1308860k3V {
    public static final MutableLiveData<Boolean> LIZ = new MutableLiveData<>(Boolean.FALSE);
    public static int LIZIZ;
    public static int LIZJ;
    public static boolean LIZLLL;
    public static int LJ;

    static {
        if (TeenEnableAutoPlayExperiment.LIZJ) {
            LIZ();
        } else {
            LIZIZ(false);
        }
    }

    public static void LIZ() {
        boolean z;
        if (C1295300jhd.LIZ()) {
            boolean zLIZ = ((C1308930k3c) TeenEnableAutoPlayExperiment.LIZIZ.getValue()).LIZ();
            Keva keva = C1308900k3Z.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("last_auto_play_state_pad");
            sb.append(C1308900k3Z.LIZ());
            z = keva.getBoolean(StringBuilderCache.release(sb), zLIZ);
        } else {
            z = false;
        }
        LIZIZ(z);
    }

    public static void LIZIZ(final boolean z) {
        LIZ.setValue(Boolean.valueOf(z));
        if (C1295300jhd.LIZ()) {
            Task.callInBackground(new Callable() { // from class: X.0k3W
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Keva keva = C1308900k3Z.LIZ;
                    boolean z2 = z;
                    Keva keva2 = C1308900k3Z.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("last_auto_play_state_pad");
                    sb.append(C1308900k3Z.LIZ());
                    keva2.storeBoolean(StringBuilderCache.release(sb), z2);
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
