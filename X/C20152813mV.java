package X;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.power.frame.PowerFeedManager;
import com.ss.android.ugc.aweme.power.sleep.SleepMode;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.13mV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20152813mV {
    public boolean LIZ;
    public long LIZIZ = -1;
    public long LIZJ = -1;
    public long LIZLLL = -1;
    public long LJ = -1;
    public boolean LJFF;
    public boolean LJI;
    public final /* synthetic */ SleepMode LJII;

    public final void LIZIZ() {
        if (this.LJI) {
            this.LJI = false;
            PowerFeedManager powerFeedManagerLIZJ = PowerFeedManager.LIZJ();
            SleepMode sleepMode = this.LJII;
            synchronized (powerFeedManagerLIZJ.p) {
                if (((ArrayList) powerFeedManagerLIZJ.p).contains(sleepMode)) {
                    ((ArrayList) powerFeedManagerLIZJ.p).remove(sleepMode);
                }
            }
            SleepMode sleepMode2 = this.LJII;
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) C1303060ju9.LIZIZ;
            if (copyOnWriteArrayList.contains(sleepMode2)) {
                copyOnWriteArrayList.remove(sleepMode2);
            }
            C1303060ju9.LIZ = false;
            this.LJII.s = PowerFeedManager.LIZJ().g;
            SleepMode sleepMode3 = this.LJII;
            sleepMode3.u = -1L;
            sleepMode3.f11778t = -1L;
            ALog.d("POWER_SleepMode", "clearForAction");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            Method dump skipped, instructions count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20152813mV.LIZ():void");
    }

    public C20152813mV(SleepMode sleepMode) {
        this.LJII = sleepMode;
    }

    public final void LIZJ(long j) {
        if (!this.LJI) {
            this.LJI = true;
            this.LJII.s = PowerFeedManager.LIZJ().g;
            SleepMode sleepMode = this.LJII;
            sleepMode.u = j;
            sleepMode.f11778t = j;
            PowerFeedManager.LIZJ().LJ(this.LJII);
            C1303060ju9.LIZ(this.LJII);
            C1303060ju9.LIZ = true;
            ALog.d("POWER_SleepMode", "initForAction");
        }
    }

    public final void LIZLLL(long j) {
        if (this.LIZIZ > 0) {
            ALog.d("POWER_SleepMode", "resumeAction");
            this.LIZIZ = -1L;
            long j2 = this.LIZJ;
            if (j2 > 0) {
                this.LJ = j - j2;
                Activity activityLIZLLL = C20152713mU.LJI().LIZLLL();
                if (activityLIZLLL == null) {
                    ALog.d("POWER_SleepMode", "resume brightness Action and activity null,need force resume");
                    this.LJII.z = true;
                } else {
                    this.LJII.f11777m.LIZIZ(-1.0f, activityLIZLLL);
                }
                this.LIZJ = -1L;
            }
            if (this.LIZLLL > 0) {
                this.LJ = 0L;
                Activity activityLIZLLL2 = C20152713mU.LJI().LIZLLL();
                if (activityLIZLLL2 == null) {
                    ALog.d("POWER_SleepMode", "resume screen off and activity null,need force resume");
                    this.LJII.z = true;
                } else {
                    this.LJII.f11777m.LIZJ(activityLIZLLL2, true);
                    String name = activityLIZLLL2.getClass().getName();
                    String str = this.LJII.a;
                    if (str != null && !str.equals(name)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("resume screen off and activity not same,need force resume, now:");
                        sb.append(name);
                        sb.append(",last:");
                        sb.append(this.LJII.a);
                        ALog.d("POWER_SleepMode", StringBuilderCache.release(sb));
                        this.LJII.z = true;
                    }
                }
                this.LIZLLL = -1L;
            }
            if (this.LJII.z) {
                C20152713mU.LJI().s = this.LJII;
            }
        }
        SleepMode sleepMode = this.LJII;
        if (sleepMode.p >= sleepMode.f) {
            this.LJFF = true;
        }
        if (this.LIZ && sleepMode.v && !this.LJFF) {
            long j3 = sleepMode.u;
            if (j3 <= 0) {
                j3 = sleepMode.d;
            }
            long j4 = j - j3;
            long j5 = sleepMode.f11778t;
            if (j5 <= 0) {
                j5 = sleepMode.d;
            }
            long j6 = j - j5;
            long j7 = sleepMode.g;
            long j8 = j7 - j4;
            if (j8 < 0) {
                j8 = j7 - j6;
                if (j8 <= 0) {
                    j8 = 60000;
                }
            }
            HandlerC20153013mX handlerC20153013mX = sleepMode.k;
            if (handlerC20153013mX != null) {
                if (QmiHandler.hasMessages2(handlerC20153013mX, 4)) {
                    QmiHandler.removeMessages2(this.LJII.k, 4);
                }
                sendEmptyMessageDelayed(4, j8);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("set action check, delay:");
                sb2.append(j8);
                ALog.d("POWER_SleepMode", StringBuilderCache.release(sb2));
                return;
            }
            return;
        }
        HandlerC20153013mX handlerC20153013mX2 = sleepMode.k;
        if (handlerC20153013mX2 != null && QmiHandler.hasMessages2(handlerC20153013mX2, 4)) {
            QmiHandler.removeMessages2(this.LJII.k, 4);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("not set check action, action cout:");
        sb3.append(this.LJII.p);
        sb3.append(",limit:");
        sb3.append(this.LJII.f);
        sb3.append(", inSleepModeTimeRange:");
        sb3.append(this.LIZ);
        sb3.append(", screenOn:");
        sb3.append(this.LJII.v);
        ALog.d("POWER_SleepMode", StringBuilderCache.release(sb3));
        if (!this.LJFF) {
            return;
        }
        LIZIZ();
    }
}
