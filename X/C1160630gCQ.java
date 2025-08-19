package X;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Date;
import java.util.Random;

/* renamed from: X.0gCQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1160630gCQ implements InterfaceC1160840gCl {
    public C1160530gCG LIZ;
    public volatile int LIZIZ;
    public int LIZJ;
    public PthreadTimer LIZLLL;
    public volatile boolean LJ;
    public volatile boolean LJFF;
    public volatile int LJI;
    public IntentFilter LJII;
    public Context LJIIIIZZ;
    public volatile boolean LJIIIZ;
    public volatile boolean LJIIJ;
    public volatile boolean LJIIJJI;
    public boolean LJIIL = true;
    public volatile int LJIILIIL;

    @Override // X.InterfaceC1160840gCl
    public final int LIZJ() {
        LIZIZ("getTodayFakeSteps", this.LJ);
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1160840gCl
    public final int LIZ() {
        LIZIZ("getTodaySteps", this.LJ);
        C1160440gC7.LIZ(this.LJI, this.LIZJ, this.LJ, this.LJIIJ);
        if (this.LJI > 100000) {
            C1160470gCA.LIZ("LuckyCatPedometerSystemPedometer", "max step");
            return 100000;
        }
        return this.LJI;
    }

    @Override // X.InterfaceC1160840gCl
    public final boolean isSupport() {
        C1160650gCS c1160650gCS = C1160820gCj.LIZ;
        C1160440gC7.LIZIZ(c1160650gCS.LJIIIZ, c1160650gCS.LIZJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is support:");
        sb.append(c1160650gCS.LIZJ);
        sb.append(",reason:");
        sb.append(c1160650gCS.LJIIIZ);
        C1160470gCA.LIZ("StepSensorManager", StringBuilderCache.release(sb));
        return c1160650gCS.LIZJ;
    }

    public final void LIZLLL(String str) {
        int i;
        int i2 = 0;
        if (this.LJIIJ) {
            int iIntValue = Integer.valueOf(C437140GyL.LIZ(C1160480gCB.LIZ.LIZ(), "HH")).intValue();
            Random random = new Random();
            int i3 = iIntValue + 1;
            while (true) {
                if (i3 >= 1) {
                    int[] iArr = C1160860gCn.LIZ;
                    int i4 = iArr[i3];
                    i3--;
                    i = iArr[i3];
                    int i5 = i4 - i;
                    if (i5 != 0) {
                        i2 = i5;
                        break;
                    }
                } else {
                    i = 0;
                    break;
                }
            }
            this.LIZIZ = random.nextInt(i2) + i;
            this.LIZ.LIZIZ("key_today_fake_step", this.LIZIZ);
        } else {
            this.LIZIZ = this.LIZ.LIZ.getInt("key_today_fake_step", 0);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(",fake step:");
        sb.append(this.LIZIZ);
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("fake step:");
        sb2.append(this.LIZIZ);
        LJIIIIZZ(str, StringBuilderCache.release(sb2));
    }

    public final void LJFF(String str) {
        if (this.LJIIJ) {
            this.LJI = this.LIZIZ;
            C1160530gCG.LIZ(this.LJIIIIZZ).LIZIZ("key_today_walk_step", this.LJI);
        } else {
            C1160530gCG c1160530gCGLIZ = C1160530gCG.LIZ(this.LJIIIIZZ);
            this.LJI = c1160530gCGLIZ.LIZ.getInt("key_today_walk_step", this.LIZIZ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("todayWalkStep:");
        sb.append(this.LJI);
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(",todayWalkStep:");
        sb2.append(this.LJI);
        LJIIIIZZ(str, StringBuilderCache.release(sb2));
    }

    public final boolean LJII(String str) {
        String string = this.LIZ.LIZ.getString("key_today_date", "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("date :");
        sb.append(string);
        StringBuilderCache.release(sb);
        String strLIZ = C437140GyL.LIZ(C1160480gCB.LIZ.LIZ(), "yyyy-MM-dd");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("current date :");
        sb2.append(strLIZ);
        StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("date :");
        sb3.append(string);
        sb3.append(", current date :");
        sb3.append(strLIZ);
        LJIIIIZZ(str, StringBuilderCache.release(sb3));
        if (!strLIZ.equalsIgnoreCase(string)) {
            SharedPreferences.Editor editorEdit = this.LIZ.LIZ.edit();
            editorEdit.putString("key_today_date", strLIZ);
            editorEdit.apply();
            return true;
        }
        return false;
    }

    public final void LJIIIIZZ(String str, String str2) {
        if (!"timer".equals(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(str2);
            C1160470gCA.LIZ("LuckyCatPedometerSystemPedometer", StringBuilderCache.release(sb));
            return;
        }
        if (!this.LJIIL) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb2.append(str2);
        C1160470gCA.LIZ("LuckyCatPedometerSystemPedometer", StringBuilderCache.release(sb2));
    }

    public final synchronized void LIZIZ(String str, boolean z) {
        this.LJIIJ = LJII(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isNewDate:");
        sb.append(this.LJIIJ);
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isSensorWorking:");
        sb2.append(z);
        StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("checkTodayStep, isNewDate:");
        sb3.append(this.LJIIJ);
        sb3.append(",isSensorWorking:");
        sb3.append(z);
        LJIIIIZZ(str, StringBuilderCache.release(sb3));
        if (z) {
            LIZLLL(str);
            LJ(C1160820gCj.LIZ.LJFF, str);
        } else {
            LIZLLL(str);
            LJFF(str);
        }
    }

    public final void LJI(int i, boolean z) {
        boolean z2;
        if (!z) {
            if (this.LIZJ > 0) {
                return;
            }
            String strLIZ = C437140GyL.LIZ(C1160480gCB.LIZ.LIZ(), "yyyy-MM-dd");
            String string = this.LIZ.LIZ.getString("key_today_init_start_step_date", "");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initStartStep date :");
            sb.append(strLIZ);
            StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initStartStep date :");
            sb2.append(strLIZ);
            C1160470gCA.LIZ("LuckyCatPedometerSystemPedometer", StringBuilderCache.release(sb2));
            if (!TextUtils.isEmpty(string) && !strLIZ.equalsIgnoreCase(string)) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.LJIIJJI = z2;
            if (this.LJIIJJI) {
                this.LIZJ = this.LIZ.LIZ.getInt("key_today_start_step", 0);
                return;
            }
        }
        this.LIZJ = i;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("todayStartStep:");
        sb3.append(this.LIZJ);
        StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("todayStartStep:");
        sb4.append(this.LIZJ);
        C1160470gCA.LIZ("LuckyCatPedometerSystemPedometer", StringBuilderCache.release(sb4));
        this.LIZ.LIZIZ("key_today_start_step", this.LIZJ);
        this.LJIIJJI = true;
        String strLIZ2 = C437140GyL.LIZ(C1160480gCB.LIZ.LIZ(), "yyyy-MM-dd");
        SharedPreferences.Editor editorEdit = this.LIZ.LIZ.edit();
        editorEdit.putString("key_today_init_start_step_date", strLIZ2);
        editorEdit.apply();
    }

    public final void LJ(int i, String str) {
        Date date;
        Date date2;
        if (this.LJIIJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("is new_date,total walk step:");
            sb.append(i);
            LJIIIIZZ(str, StringBuilderCache.release(sb));
            this.LJI = 0;
            LJI(i, true);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("is not new_date,total walk step:");
            sb2.append(i);
            LJIIIIZZ(str, StringBuilderCache.release(sb2));
            LJI(i, false);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("todayStartStep:");
            sb3.append(this.LIZJ);
            StringBuilderCache.release(sb3);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("todayStartStep:");
            sb4.append(this.LIZJ);
            sb4.append(",total walk step:");
            sb4.append(i);
            LJIIIIZZ(str, StringBuilderCache.release(sb4));
            if (!this.LJFF) {
                this.LJFF = true;
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long jElapsedRealtime = jCurrentTimeMillis - SystemClock.elapsedRealtime();
                    date = new Date(jCurrentTimeMillis);
                    date2 = new Date(jElapsedRealtime);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.stepcounter.im.man.SystemPedometer", "isRebootToday", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (date.getYear() == date2.getYear() && date.getMonth() == date2.getMonth()) {
                    if (date.getDate() == date2.getDate()) {
                        int i2 = this.LIZ.LIZ.getInt("key_today_walk_step", 0);
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("todayRecordWalkStep:");
                        sb5.append(i2);
                        StringBuilderCache.release(sb5);
                        int i3 = (i - this.LIZJ) + this.LIZIZ;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("todayWalkStep:");
                        sb6.append(i3);
                        StringBuilderCache.release(sb6);
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("mFakeStep:");
                        sb7.append(this.LIZIZ);
                        StringBuilderCache.release(sb7);
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("checkStepIfReboot:todayRecordWalkStep:");
                        sb8.append(i2);
                        sb8.append(",todayWalkStep:");
                        sb8.append(i3);
                        sb8.append(",mFakeStep:");
                        sb8.append(this.LIZIZ);
                        C1160470gCA.LIZ("LuckyCatPedometerSystemPedometer", StringBuilderCache.release(sb8));
                        if (i3 < i2) {
                            this.LIZJ = i - (i2 - this.LIZIZ);
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append("reboot today start step:");
                            sb9.append(this.LIZJ);
                            StringBuilderCache.release(sb9);
                            this.LIZ.LIZIZ("key_today_start_step", this.LIZJ);
                        }
                        StringBuilder sb10 = StringBuilderCache.get();
                        sb10.append("check reboot todayRecordWalkStep:");
                        sb10.append(i2);
                        sb10.append(",totalWalkStep:");
                        sb10.append(i);
                        sb10.append(",mFakeStep=");
                        sb10.append(this.LIZIZ);
                        sb10.append(",todayWalkStep=");
                        sb10.append(i3);
                        sb10.append(",mTodayStartStep=");
                        sb10.append(this.LIZJ);
                        C1160440gC7.LIZJ(StringBuilderCache.release(sb10));
                        StringBuilder sb11 = StringBuilderCache.get();
                        sb11.append("check reboot todayRecordWalkStep:");
                        sb11.append(i2);
                        sb11.append(",totalWalkStep:");
                        sb11.append(i);
                        sb11.append(",mFakeStep=");
                        sb11.append(this.LIZIZ);
                        sb11.append(",todayWalkStep=");
                        sb11.append(i3);
                        sb11.append(",mTodayStartStep=");
                        sb11.append(this.LIZJ);
                        C1160470gCA.LIZ("LuckyCatPedometerSystemPedometer", StringBuilderCache.release(sb11));
                    }
                }
            }
        }
        int i4 = (i - this.LIZJ) + this.LIZIZ;
        StringBuilder sb12 = StringBuilderCache.get();
        sb12.append("calculateTodayWalkStep:currentWalkStep");
        sb12.append(i4);
        StringBuilderCache.release(sb12);
        StringBuilder sb13 = StringBuilderCache.get();
        sb13.append("calculateTodayWalkStep:currentWalkStep");
        sb13.append(i4);
        LJIIIIZZ(str, StringBuilderCache.release(sb13));
        if (i4 > this.LJI) {
            this.LJI = i4;
        }
        StringBuilder sb14 = StringBuilderCache.get();
        sb14.append("calculateTodayWalkStep:mTodayWalkStep");
        sb14.append(this.LJI);
        StringBuilderCache.release(sb14);
        StringBuilder sb15 = StringBuilderCache.get();
        sb15.append("calculateTodayWalkStep:mTodayWalkStep");
        sb15.append(this.LJI);
        LJIIIIZZ(str, StringBuilderCache.release(sb15));
        this.LIZ.LIZIZ("key_today_walk_step", this.LJI);
        if (this.LJIIJ) {
            StringBuilder sb16 = StringBuilderCache.get();
            sb16.append("check is_new_date totalWalkStep:");
            sb16.append(i);
            sb16.append(",mFakeStep=");
            sb16.append(this.LIZIZ);
            sb16.append(",mTodayWalkStep=");
            sb16.append(this.LJI);
            sb16.append(",mTodayStartStep=");
            sb16.append(this.LIZJ);
            C1160440gC7.LIZJ(StringBuilderCache.release(sb16));
            StringBuilder sb17 = StringBuilderCache.get();
            sb17.append("check is_new_date totalWalkStep:");
            sb17.append(i);
            sb17.append(",mFakeStep=");
            sb17.append(this.LIZIZ);
            sb17.append(",mTodayWalkStep=");
            sb17.append(this.LJI);
            sb17.append(",mTodayStartStep=");
            sb17.append(this.LIZJ);
            LJIIIIZZ(str, StringBuilderCache.release(sb17));
        }
        StringBuilder sb18 = StringBuilderCache.get();
        sb18.append("todayWalkStep:");
        sb18.append(this.LJI);
        StringBuilderCache.release(sb18);
        StringBuilder sb19 = StringBuilderCache.get();
        sb19.append("todayWalkStep:");
        sb19.append(this.LJI);
        LJIIIIZZ(str, StringBuilderCache.release(sb19));
    }
}
