package X;

import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01y7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C548001y7<T> implements Consumer {
    public static final C548001y7<T> a = new C548001y7<>();

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNull(throwable);
        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        EnsureManager.ensureNotReachHere(throwable, "av tools");
    }
}
