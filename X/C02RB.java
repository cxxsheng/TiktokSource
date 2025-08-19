package X;

import android.os.SystemClock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.02RB, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02RB {
    public static Function0 LIZ(final Function0 fn) {
        Intrinsics.checkNotNullParameter(fn, "fn");
        final Ref.LongRef longRef = new Ref.LongRef();
        final long j = 300;
        return new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.utils.Throttle$throttle$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                long jUptimeMillis = SystemClock.uptimeMillis();
                Ref.LongRef longRef2 = longRef;
                if (jUptimeMillis - longRef2.element > j) {
                    longRef2.element = jUptimeMillis;
                    fn.invoke();
                }
                return Unit.INSTANCE;
            }
        };
    }
}
