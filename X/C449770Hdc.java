package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.settings.LocalSettings;
import com.bytedance.push.settings.PushOnlineSettings;
import com.ss.android.message.util.ToolUtils;
import java.util.List;
import org.json.JSONArray;

/* renamed from: X.0Hdc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C449770Hdc implements InterfaceC449580HdJ {
    public final Context LIZ;
    public final C448310HbG LIZIZ;
    public SharedPreferences LIZJ;
    public JSONArray LIZLLL;
    public List<String> LJ;
    public List<Integer> LJFF;
    public boolean LJI;
    public String LJII;
    public final String LJIIIIZZ;
    public final LocalSettings LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public C449780Hdd LJIIL;
    public Boolean LJIILIIL;

    public final long LIZLLL() {
        long j;
        if (ToolUtils.LJJIFFI(this.LIZ)) {
            j = this.LIZIZ.LJI;
        } else if (ToolUtils.LJJIIZ(this.LIZ)) {
            j = this.LIZIZ.LJIIJ;
        } else {
            return -1L;
        }
        return j * 1000;
    }

    public final long LJ() {
        if (ToolUtils.LJJIFFI(this.LIZ)) {
            return this.LIZIZ.LJ;
        }
        if (ToolUtils.LJJIIZ(this.LIZ)) {
            return this.LIZIZ.LJIIIIZZ;
        }
        return -1L;
    }

    public final void LIZ() {
        C0HZA.LIZIZ("PushStatisticsTag-->StatisticsSharedPreferencesServiceImpl", "[clearDeviceDurationLevelData]");
        C449780Hdd c449780HddLIZIZ = LIZIZ(this.LIZ);
        c449780HddLIZIZ.LIZLLL = 0L;
        c449780HddLIZIZ.LIZIZ = 0L;
        c449780HddLIZIZ.LIZ = 0L;
        if (ToolUtils.LJJIFFI(this.LIZ)) {
            this.LJIIIZ.LLIIL(c449780HddLIZIZ);
        } else {
            if (!ToolUtils.LJJIIZ(this.LIZ)) {
                return;
            }
            this.LJIIIZ.LLILLL(c449780HddLIZIZ);
        }
    }

    public final boolean LJFF() {
        if (ToolUtils.LJJIIZ(this.LIZ) && !PushServiceManager.get().getIAllianceService().isStartByAlliance(this.LIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cur is smp process but not start by depths,not statistic process data：");
            sb.append(Log.getStackTraceString(new Throwable()));
            C0HZA.LIZIZ("PushStatisticsTag-->StatisticsSharedPreferencesServiceImpl", StringBuilderCache.release(sb));
            return false;
        }
        return this.LIZIZ.LIZ;
    }

    public final synchronized C449780Hdd LIZIZ(Context context) {
        C449780Hdd c449780Hdd = this.LJIIL;
        if (c449780Hdd != null) {
            return c449780Hdd;
        }
        if (ToolUtils.LJJIFFI(context)) {
            this.LJIIL = this.LJIIIZ.LLLLLZL();
        } else if (ToolUtils.LJJIIZ(context)) {
            this.LJIIL = this.LJIIIZ.LJJLIIIJLJLI();
        }
        if (this.LJIIL == null) {
            this.LJIIL = new C449780Hdd();
        }
        C449780Hdd c449780Hdd2 = this.LJIIL;
        c449780Hdd2.LIZJ = c449780Hdd2.LIZIZ;
        c449780Hdd2.LJ = c449780Hdd2.LIZLLL;
        return c449780Hdd2;
    }

    public final long LIZJ(boolean z) {
        long j;
        if (z) {
            long jLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[getLoopIntervalInMill]isBackground is true,minDozeDurationDetectInterval:");
            sb.append(jLJ);
            C0HZA.LIZIZ("PushStatisticsTag-->StatisticsSharedPreferencesServiceImpl", StringBuilderCache.release(sb));
            if (jLJ > 0 && LJI(this.LIZ)) {
                return jLJ;
            }
            j = this.LIZIZ.LIZJ;
        } else {
            j = this.LIZIZ.LIZIZ;
        }
        return j * 1000;
    }

    public C449770Hdc(Context context) {
        this.LIZ = context;
        PushOnlineSettings pushOnlineSettings = (PushOnlineSettings) C0HTK.LIZ(context, PushOnlineSettings.class);
        C448310HbG c448310HbGLJIJI = pushOnlineSettings.LJIJI();
        this.LIZIZ = c448310HbGLJIJI;
        String strLJJJLZIJ = pushOnlineSettings.LJJJLZIJ();
        this.LJIIIIZZ = strLJJJLZIJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[StatisticsSharedPreferencesServiceImpl]mAbTag:");
        sb.append(strLJJJLZIJ);
        sb.append(" mStatisticsSettingsModel:");
        sb.append(C0HW1.LIZIZ(c448310HbGLJIJI));
        C0HZA.LIZIZ("PushStatisticsTag-->StatisticsSharedPreferencesServiceImpl", StringBuilderCache.release(sb));
        this.LJIIIZ = (LocalSettings) C0HTK.LIZ(context, LocalSettings.class);
    }

    public final void LJII(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[saveCurProcessMinDozeData]hasSaveCurProcessMinDozeData:");
        sb.append(this.LJIIJJI);
        C0HZA.LIZIZ("PushStatisticsTag-->StatisticsSharedPreferencesServiceImpl", StringBuilderCache.release(sb));
        if (this.LJIIJJI) {
            return;
        }
        C449780Hdd c449780HddLIZIZ = LIZIZ(this.LIZ);
        c449780HddLIZIZ.LIZ = System.currentTimeMillis();
        c449780HddLIZIZ.LIZIZ = j;
        if (ToolUtils.LJJIFFI(this.LIZ)) {
            this.LJIIIZ.LLIIL(c449780HddLIZIZ);
            this.LJIIJJI = true;
        } else if (ToolUtils.LJJIIZ(this.LIZ)) {
            this.LJIIIZ.LLILLL(c449780HddLIZIZ);
            this.LJIIJJI = true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[saveCurProcessMinDozeData]hasSaveCurProcessMinDozeData:");
        sb2.append(this.LJIIJJI);
        sb2.append(" hasSuccessDetectProcessKillDuration：");
        sb2.append(this.LJIIJ);
        C0HZA.LIZIZ("PushStatisticsTag-->StatisticsSharedPreferencesServiceImpl", StringBuilderCache.release(sb2));
        if (this.LJIIJ) {
            this.LJIILIIL = Boolean.FALSE;
        }
    }

    public final boolean LJI(Context context) {
        long j;
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[needRefreshDeviceDurationData]needRefreshDeviceDuration:");
        sb.append(this.LJIILIIL);
        C0HZA.LIZIZ("PushStatisticsTag-->StatisticsSharedPreferencesServiceImpl", StringBuilderCache.release(sb));
        Boolean bool = this.LJIILIIL;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (ToolUtils.LJJIFFI(context)) {
            j = this.LIZIZ.LJFF;
        } else if (ToolUtils.LJJIIZ(context)) {
            j = this.LIZIZ.LJIIIZ;
        } else {
            j = -1;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[needRefreshDeviceDurationData]dozeDurationDetectValidity:");
        sb2.append(j);
        C0HZA.LIZIZ("PushStatisticsTag-->StatisticsSharedPreferencesServiceImpl", StringBuilderCache.release(sb2));
        if (j > 0) {
            long j2 = LIZIZ(context).LIZ;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j3 = jCurrentTimeMillis - j2;
            long j4 = j * 1000;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[needRefreshDeviceDurationData]lastDetectMinDozeDurationTimestamp:");
            sb3.append(j2);
            sb3.append(" currentTimeMillis:");
            sb3.append(jCurrentTimeMillis);
            sb3.append(" dozeDurationInterval:");
            sb3.append(j3);
            sb3.append(" dozeDurationDetectValidityInMill:");
            sb3.append(j4);
            C0HZA.LIZIZ("PushStatisticsTag-->StatisticsSharedPreferencesServiceImpl", StringBuilderCache.release(sb3));
            if (j3 >= j4) {
                z = true;
            } else {
                z = false;
            }
            this.LJIILIIL = Boolean.valueOf(z);
        } else {
            this.LJIILIIL = Boolean.FALSE;
        }
        return this.LJIILIIL.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0186  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(X.InterfaceC449870Hdm r10) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C449770Hdc.LJIIIIZZ(X.0Hdm):void");
    }
}
