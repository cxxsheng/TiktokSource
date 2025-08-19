package X;

import kotlin.Result;
import kotlin.Unit;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.CancellableContinuation;

/* renamed from: X.0EdD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373080EdD {
    public final C392820FLp<C373110EdG> LIZ = new C392820FLp<>(new C373110EdG[16]);

    public final void LIZIZ() {
        IntRange intRange = new IntRange(0, this.LIZ.c - 1);
        int first = intRange.getFirst();
        int last = intRange.getLast();
        if (first <= last) {
            while (true) {
                CancellableContinuation<Unit> cancellableContinuation = this.LIZ.a[first].LIZIZ;
                Unit unit = Unit.INSTANCE;
                Result.m1866constructorimpl(unit);
                cancellableContinuation.resumeWith(unit);
                if (first == last) {
                    break;
                } else {
                    first++;
                }
            }
        }
        this.LIZ.LJFF();
    }

    public final void LIZ(Throwable th) {
        C392820FLp<C373110EdG> c392820FLp = this.LIZ;
        int i = c392820FLp.c;
        CancellableContinuation[] cancellableContinuationArr = new CancellableContinuation[i];
        for (int i2 = 0; i2 < i; i2++) {
            cancellableContinuationArr[i2] = c392820FLp.a[i2].LIZIZ;
        }
        for (int i3 = 0; i3 < i; i3++) {
            cancellableContinuationArr[i3].cancel(th);
        }
        if (this.LIZ.LJIIIZ()) {
            return;
        }
        "uncancelled requests present".toString();
        throw new IllegalStateException("uncancelled requests present");
    }
}
