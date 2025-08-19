package X;

import com.ss.android.ugc.aweme.video.experiment.PlayerJatoExpKt;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.02EQ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02EQ<V> implements Callable {
    public final /* synthetic */ Function0<Unit> a;

    public C02EQ(Function0<Unit> function0) {
        this.a = function0;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        PlayerJatoExpKt.LIZIZ(this.a);
        return Unit.INSTANCE;
    }
}
