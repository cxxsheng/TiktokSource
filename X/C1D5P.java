package X;

import com.bytedance.ies.beat.api.BeatTimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D5P, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D5P extends C1D5Q {
    public final int LIZIZ;
    public final long LIZJ;
    public final BeatTimeUnit LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1D5P(int i, BeatTimeUnit timeUnit) {
        super("CountInTime");
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        this.LIZIZ = i;
        this.LIZJ = 1L;
        this.LIZLLL = timeUnit;
    }
}
