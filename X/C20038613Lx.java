package X;

import com.ss.android.ugc.aweme.commercialize.pythia.FeedAdPythiaPerfLevel;
import com.ss.android.ugc.aweme.commercialize.pythia.FeedAdPythiaTimeoutStrategy;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Lx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20038613Lx {
    public final String LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final FeedAdPythiaPerfLevel LIZLLL;
    public final boolean LJ;
    public final long LJFF;
    public final long LJI;
    public final FeedAdPythiaTimeoutStrategy LJII;
    public final AtomicInteger LJIIIIZZ;
    public final Function0<Unit> LJIIIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), this.LIZLLL, Boolean.valueOf(this.LJ), Long.valueOf(this.LJFF), Long.valueOf(this.LJI), this.LJII, this.LJIIIIZZ, this.LJIIIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20038613Lx) {
            return CheckNpe.checkEqual(((C20038613Lx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedAdPythiaTask:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C20038613Lx(float f, float f2, FeedAdPythiaPerfLevel level, boolean z, long j, long j2, FeedAdPythiaTimeoutStrategy timeoutStrategy, AtomicInteger status, Function0 action) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(timeoutStrategy, "timeoutStrategy");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = "source_homepage_hot_ad";
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = level;
        this.LJ = z;
        this.LJFF = j;
        this.LJI = j2;
        this.LJII = timeoutStrategy;
        this.LJIIIIZZ = status;
        this.LJIIIZ = action;
    }
}
