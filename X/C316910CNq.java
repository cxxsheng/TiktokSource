package X;

import com.bytedance.android.live.livepkaudience.seat.SeatAnimTaskState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CNq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C316910CNq implements C0COQ {
    public SeatAnimTaskState LIZ = SeatAnimTaskState.IDLE;
    public C316900CNp LIZIZ = new C316900CNp();

    @Override // X.C0COQ
    public final void LIZ(SeatAnimTaskState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = state;
    }
}
