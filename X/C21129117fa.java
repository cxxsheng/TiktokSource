package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.platform.aio.channel.RpcException;
import com.bytedance.revenue.platform.api.core.MapKt;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17fa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21129117fa {
    public static final <R> C21124017el<R> LIZ(Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        Observable observableError = Observable.error(exception);
        Intrinsics.checkNotNullExpressionValue(observableError, "error(throwable)");
        return new C21124017el<>((Observable<Object>) observableError, (Object) null, exception);
    }

    public static final Map<String, String> LJ(Throwable th) {
        String strStackTraceToString;
        Pair[] pairArr = new Pair[1];
        if (th != null && (strStackTraceToString = ExceptionsKt__ExceptionsKt.stackTraceToString(th)) != null) {
            pairArr[0] = TuplesKt.to("stackTrace", strStackTraceToString);
            return MapKt.kmpMapOf(pairArr);
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public static final RpcException LIZLLL(String interfaceId) {
        Intrinsics.checkNotNullParameter(interfaceId, "interfaceId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("service ");
        sb.append(interfaceId);
        sb.append(" not found");
        return new RpcException("no_such_service", StringBuilderCache.release(sb), MapsKt__MapsKt.emptyMap(), null);
    }

    public static final RpcException LIZIZ(String message, Throwable th) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new RpcException("biz_error", message, LJ(th), null);
    }

    public static final RpcException LIZJ(String message, Throwable th) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new RpcException("internal_error", message, LJ(th), null);
    }
}
