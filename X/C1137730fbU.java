package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.specact.util.ISpecActUtil;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fbU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1137730fbU {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public ActivityStack.OnAppBackGroundListener LIZLLL;
    public Runnable LJ;

    public static long LIZ() {
        long jLongValue;
        Long lValueOf;
        ISpecActUtil iSpecActUtilLIZIZ = SpecActUtilImpl.LIZIZ();
        if (iSpecActUtilLIZIZ != null && (lValueOf = Long.valueOf(iSpecActUtilLIZIZ.getServerTime())) != null) {
            jLongValue = lValueOf.longValue();
        } else {
            jLongValue = 0;
        }
        return jLongValue * 1000;
    }

    public final void LIZIZ(final Runnable runnable, final long j) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (this.LJ != null) {
            ALog.i("PostDelayedBackgroundHelper", "this.runnable != null");
            return;
        }
        this.LJ = runnable;
        ActivityStack.OnAppBackGroundListener onAppBackGroundListener = new ActivityStack.OnAppBackGroundListener() { // from class: X.0fbV
            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
                C1137730fbU c1137730fbU = this.a;
                long j2 = j;
                c1137730fbU.getClass();
                long jLIZ = C1137730fbU.LIZ();
                C1137730fbU c1137730fbU2 = this.a;
                c1137730fbU.LIZJ = j2 - (jLIZ - c1137730fbU2.LIZ);
                c1137730fbU2.LIZIZ = C1137730fbU.LIZ();
                ThreadUtils.LIZ(runnable);
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
                this.a.getClass();
                long jLIZ = C1137730fbU.LIZ();
                C1137730fbU c1137730fbU = this.a;
                long j2 = jLIZ - c1137730fbU.LIZIZ;
                if (j2 >= c1137730fbU.LIZJ) {
                    runnable.run();
                    this.a.LJ = null;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("(TimeUtils.getServerTime() - leaveTime ) ");
                    sb.append(j2);
                    sb.append("  > leftTime ");
                    sb.append(this.a.LIZJ);
                    sb.append(", runnable.run() ");
                    ALog.d("PostDelayedBackgroundHelper", StringBuilderCache.release(sb));
                    ActivityStack.removeAppBackGroundListener(this.a.LIZLLL);
                    this.a.LIZLLL = null;
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ThreadUtils.postDelayed ");
                sb2.append(this.a.LIZJ - j2);
                ALog.d("PostDelayedBackgroundHelper", StringBuilderCache.release(sb2));
                ThreadUtils.LIZJ(this.a.LIZJ - j2, runnable);
            }
        };
        this.LIZLLL = onAppBackGroundListener;
        ActivityStack.addAppBackGroundListener(onAppBackGroundListener);
        this.LIZJ = j;
        this.LIZIZ = LIZ();
        this.LIZ = LIZ();
        ThreadUtils.LIZJ(j, runnable);
    }
}
