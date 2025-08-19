package X;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0F0a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C387210F0a implements C0EV9<IntRange> {
    public final int a;
    public final int b;
    public final ParcelableSnapshotMutableState c;
    public int d;

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.ranges.IntRange] */
    @Override // X.C0EV9
    public final IntRange getValue() {
        return this.c.getValue();
    }

    public final void LJI(int i) {
        if (i != this.d) {
            this.d = i;
            int i2 = this.a;
            int i3 = this.b;
            int i4 = (i / i2) * i2;
            this.c.setValue(RangesKt___RangesKt.until(Math.max(i4 - i3, 0), i4 + i2 + i3));
        }
    }

    public C387210F0a(int i, int i2, int i3) {
        this.a = i2;
        this.b = i3;
        int i4 = (i / i2) * i2;
        IntRange intRangeUntil = RangesKt___RangesKt.until(Math.max(i4 - i3, 0), i4 + i2 + i3);
        C388910F6o.LJIILIIL();
        this.c = C388910F6o.LJ(intRangeUntil, C385960Exz.LIZ);
        this.d = i;
    }
}
