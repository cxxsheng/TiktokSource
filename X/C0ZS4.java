package X;

import com.bytedance.android.livesdk.feedback.condition.trigger.base.TriggerId;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0ZS4, reason: invalid class name */
/* loaded from: classes16.dex */
public interface C0ZS4<T> {
    void LIZ(Function2<? super TriggerId, ? super T, Unit> function2);

    TriggerId getId();

    void reset();

    void startObserve();
}
