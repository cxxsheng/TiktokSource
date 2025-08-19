package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02GW, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02GW {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final String subTag, final String message) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        Intrinsics.checkNotNullParameter(message, "message");
        Single.fromCallable(new Callable() { // from class: X.01Xg
            @Override // java.util.concurrent.Callable
            public final Object call() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(subTag);
                sb.append(", ");
                sb.append(message);
                ALog.e("MallFollowLog", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }).subscribeOn(Schedulers.io()).subscribe();
    }

    public static void LIZIZ(final String subTag, final String message) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        Intrinsics.checkNotNullParameter(message, "message");
        Single.fromCallable(new Callable() { // from class: X.01Xh
            @Override // java.util.concurrent.Callable
            public final Object call() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(subTag);
                sb.append(", ");
                sb.append(message);
                ALog.i("MallFollowLog", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }).subscribeOn(Schedulers.io()).subscribe();
    }
}
