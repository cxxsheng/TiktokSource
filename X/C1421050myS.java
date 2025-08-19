package X;

import com.bytedance.android.live.core.log.ALogger;
import io.reactivex.functions.Consumer;

/* renamed from: X.0myS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1421050myS implements Consumer<Throwable> {
    public static final C1421050myS a = new C1421050myS();

    @Override // io.reactivex.functions.Consumer
    public final void accept(Throwable th) {
        Throwable th2 = th;
        if (th2 != null) {
            ALogger.stacktrace(6, "RxErrorConsumer", th2.getStackTrace());
        }
    }
}
