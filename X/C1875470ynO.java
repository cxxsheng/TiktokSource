package X;

import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ynO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1875470ynO {
    public static Scheduler LIZ() {
        Scheduler schedulerIo = Schedulers.io();
        Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
        return schedulerIo;
    }
}
