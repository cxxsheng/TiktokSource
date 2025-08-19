package X;

import Y.AConsumerS95S0100000_7;
import io.reactivex.Observable;
import io.reactivex.subjects.ReplaySubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D2X, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D2X {
    public static C0D2W LIZ(Observable cacheMaker) {
        Intrinsics.checkNotNullParameter(cacheMaker, "cacheMaker");
        C0D2W c0d2w = new C0D2W(System.currentTimeMillis(), cacheMaker);
        if (cacheMaker instanceof ReplaySubject) {
            cacheMaker.subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(c0d2w, (C0D2W<?>) 351), 65), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(198), 65));
        }
        return c0d2w;
    }
}
