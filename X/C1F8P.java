package X;

import bytedance.jvm.time.Clock;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.Instant;

/* renamed from: X.1F8P, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F8P {
    public static Instant LIZ() {
        Instant.Companion.getClass();
        bytedance.jvm.time.Instant instant = Clock.systemUTC().instant();
        Intrinsics.checkNotNullExpressionValue(instant, "instant(...)");
        return new Instant(instant);
    }
}
