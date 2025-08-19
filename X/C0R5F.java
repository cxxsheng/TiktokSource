package X;

import com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0R5F, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R5F implements Function1<Long, Unit> {
    public long a = -100;
    public int b;
    public final /* synthetic */ RecordControlCoreComponent<T> c;

    public C0R5F(RecordControlCoreComponent recordControlCoreComponent) {
        this.c = recordControlCoreComponent;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Long l) {
        final long jLongValue = l.longValue();
        if (jLongValue != this.a && jLongValue != 0) {
            int i = this.b + 1;
            this.b = i;
            if (i >= C2314321Fbf.LIZIZ.LJIIIIZZ()) {
                this.b = 0;
                this.a = jLongValue;
                final RecordControlCoreComponent<T> recordControlCoreComponent = this.c;
                recordControlCoreComponent.f.post(new Runnable() { // from class: X.0R5E
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        recordControlCoreComponent.c1(jLongValue);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }
}
