package X;

import com.ss.android.ugc.aweme.im.sdk.module.session.expire.NotReadMultiDayExpiredHandler;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.0yLe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class CallableC1858270yLe<V> implements Callable {
    public static final CallableC1858270yLe<V> a = new CallableC1858270yLe<>();

    @Override // java.util.concurrent.Callable
    public final Object call() {
        NotReadMultiDayExpiredHandler.LIZ.LIZ();
        return Unit.INSTANCE;
    }
}
