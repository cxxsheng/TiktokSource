package X;

import Y.AActionS573S0100000_7;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.async.IDisposableScope;
import io.reactivex.Completable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dnc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C354050Dnc implements InterfaceC354430DoE {
    public final IDisposableScope LIZ;

    public C354050Dnc(IDisposableScope disposableScope) {
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        this.LIZ = disposableScope;
    }

    @Override // X.InterfaceC354430DoE
    public void delay(long j, Function0<Unit> callback) throws Throwable {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (j < 0) {
            callback.invoke();
            return;
        }
        Disposable disposableSubscribe = Completable.timer(j, TimeUnit.MILLISECONDS, AndroidSchedulers.mainThread()).subscribe(new AActionS573S0100000_7(callback, 11));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, this.LIZ);
    }
}
