package X;

import Y.ACallableS427S0100000_40;
import bolts.Task;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12li, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19893112li {
    public String LIZ;
    public String LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public Integer LJ;
    public boolean LJFF;
    public float LJI;

    public C19893112li() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19893112li)) {
            return false;
        }
        C19893112li c19893112li = (C19893112li) obj;
        return Intrinsics.areEqual(this.LIZ, c19893112li.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19893112li.LIZIZ) && this.LIZJ == c19893112li.LIZJ && this.LIZLLL == c19893112li.LIZLLL && Intrinsics.areEqual(this.LJ, c19893112li.LJ) && this.LJFF == c19893112li.LJFF && Float.compare(this.LJI, c19893112li.LJI) == 0;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        long j = this.LIZJ;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZLLL;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        Integer num = this.LJ;
        return ((((i2 + (num != null ? num.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.LJI);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioTracker(musicId=");
        sb.append(this.LIZ);
        sb.append(", page=");
        sb.append(this.LIZIZ);
        sb.append(", playStartTimestamp=");
        sb.append(this.LIZJ);
        sb.append(", playDuration=");
        sb.append(this.LIZLLL);
        sb.append(", mediaDuration=");
        sb.append(this.LJ);
        sb.append(", paused=");
        sb.append(this.LJFF);
        sb.append(", pct=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ() {
        Object objCreateFailure;
        try {
            objCreateFailure = Task.call(new ACallableS427S0100000_40(this, 43), MobClickHelper.getExecutorService());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.et.mu.mus52", "raufin1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl, "AudioPlayEvent report fail.");
        }
    }

    public final void LIZIZ() {
        Object objCreateFailure;
        try {
            objCreateFailure = Task.call(new ACallableS427S0100000_40(this, 44), MobClickHelper.getExecutorService());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.et.mu.mus52", "raust", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl, "AudioPlayEvent report fail.");
        }
    }

    public C19893112li(int i) {
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = 0L;
        this.LIZLLL = 0L;
        this.LJ = 0;
        this.LJFF = false;
        this.LJI = 0.0f;
    }
}
