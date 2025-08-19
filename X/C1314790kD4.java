package X;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.teen.protection.TeenTimeManager;
import com.ss.android.ugc.aweme.teen.protection.ui.TeenTimeLockActivity;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kD4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1314790kD4 extends C1141020fgn {
    public CountDownTimer a;
    public int b;

    /* JADX WARN: Removed duplicated region for block: B:14:0x006b A[PHI: r9
      0x006b: PHI (r9v4 long) = (r9v1 long), (r9v6 long) binds: [B:18:0x00ab, B:13:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r13 = this;
            com.ss.android.ugc.aweme.util.CountDownTimer r0 = r13.a
            if (r0 == 0) goto L7
            r0.cancel()
        L7:
            r0 = 0
            r13.a = r0
            java.util.TimeZone r0 = com.ss.android.ugc.aweme.teen.protection.TeenTimeManager.LJIIJJI()
            java.util.Calendar r11 = java.util.Calendar.getInstance(r0)
            long r1 = com.ss.android.ugc.aweme.teen.protection.TeenTimeManager.LIZJ()
            r10 = 11
            int r4 = r11.get(r10)
            boolean r12 = com.ss.android.ugc.aweme.teen.protection.TeenTimeManager.LJIIL()
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getNextReleaseTime currentHour="
            r3.append(r0)
            r3.append(r4)
            java.lang.String r0 = ", hasReleaseCurfewToday="
            r3.append(r0)
            r3.append(r12)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            java.lang.String r5 = "TeenTimeLock"
            com.ss.android.agilelogger.ALog.i(r5, r0)
            r0 = 7
            r9 = 1
            r8 = 22
            r7 = 0
            if (r0 > r4) goto Lae
            if (r4 >= r8) goto Lae
            r0 = 1
        L47:
            r6 = 14
            r4 = 13
            r3 = 12
            if (r0 != 0) goto L94
            if (r12 != 0) goto L94
            r13.b = r9
            r11.setTimeInMillis(r1)
            r0 = 6
            r11.set(r10, r0)
            r11.set(r3, r7)
            r11.set(r4, r7)
            r11.set(r6, r7)
            long r9 = r11.getTimeInMillis()
            int r0 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r0 < 0) goto L6f
        L6b:
            r3 = 86400000(0x5265c00, double:4.2687272E-316)
            long r9 = r9 + r3
        L6f:
            long r9 = r9 - r1
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "reset timer start, left "
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = " ms to next reset time"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.i(r5, r0)
            com.ss.android.ugc.aweme.util.CountDownTimer r8 = new com.ss.android.ugc.aweme.util.CountDownTimer
            r11 = r9
            r8.<init>(r9, r11, r13)
            r13.a = r8
            r8.start()
            return
        L94:
            r13.b = r7
            r11.setTimeInMillis(r1)
            r11.set(r10, r8)
            r11.set(r3, r7)
            r11.set(r4, r7)
            r11.set(r6, r7)
            long r9 = r11.getTimeInMillis()
            int r0 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r0 < 0) goto L6f
            goto L6b
        Lae:
            r0 = 0
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1314790kD4.LIZ():void");
    }

    @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
    public final void onFinish() {
        TeenTimeLockActivity teenTimeLockActivity;
        Activity activity;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reset time lock and close lock page curfewType=");
        sb.append(this.b);
        ALog.i("TeenTimeLock", StringBuilderCache.release(sb));
        String str = "curfew";
        int i = 0;
        if (this.b == 0) {
            if (TeenTimeManager.LJIIIIZZ() != null) {
                C1314860kDB.LIZIZ("time_lock", "curfew");
            }
            TeenTimeManager.LIZ(2000L);
            C1256010igG.LIZ(Long.MAX_VALUE);
            TeenTimeManager.LJIILL(0L, false, false, 5, 6);
            TeenTimeManager.LIZIZ(0);
        } else {
            Activity[] activityStack = ActivityStack.getActivityStack();
            Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
            int length = activityStack.length;
            while (true) {
                teenTimeLockActivity = null;
                if (i < length) {
                    activity = activityStack[i];
                    if (activity instanceof TeenTimeLockActivity) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    activity = null;
                    break;
                }
            }
            if (activity instanceof TeenTimeLockActivity) {
                teenTimeLockActivity = (TeenTimeLockActivity) activity;
            }
            C1256010igG.LIZ(Long.MAX_VALUE);
            TeenTimeManager.LJIILL(0L, false, false, 9, 6);
            if (teenTimeLockActivity != null && !teenTimeLockActivity.isFinishing()) {
                if (teenTimeLockActivity.Y3()) {
                    str = "time_lock";
                }
                C1314860kDB.LIZIZ(str, "reset");
                teenTimeLockActivity.finish();
            }
        }
        LIZ();
    }
}
