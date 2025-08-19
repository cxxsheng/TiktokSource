package X;

import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.revenue.ktv.IRevKtvRoomInfo$Kind;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PW7, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PW7 {
    public final C0PW2 LIZ;

    public final Long LIZ() {
        return this.LIZ.LIZ();
    }

    public final KtvMusic LIZJ() {
        return this.LIZ.LIZIZ();
    }

    public final IRevKtvRoomInfo$Kind LIZIZ() {
        C0PW2 c0pw2 = this.LIZ;
        if (c0pw2 instanceof C0PW5) {
            return IRevKtvRoomInfo$Kind.Idle;
        }
        if (c0pw2 instanceof C650150PVi) {
            return IRevKtvRoomInfo$Kind.Singing;
        }
        if (c0pw2 instanceof C0PW1) {
            return IRevKtvRoomInfo$Kind.CountDown;
        }
        if (c0pw2 instanceof C650110PVe) {
            return IRevKtvRoomInfo$Kind.Paused;
        }
        throw new NoWhenBranchMatchedException();
    }

    public C0PW7(C0PW2 original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.LIZ = original;
    }
}
