package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0HGl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C442440HGl {
    public static volatile C442440HGl LJI;
    public boolean LIZ;
    public boolean LIZIZ;
    public String LIZJ;
    public Integer LIZLLL;
    public final C443590HKw LJ = new C443590HKw("bdpush_is_first_process.lock");
    public final C443590HKw LJFF = new C443590HKw("bdpush_local_settings_sp.lock");

    public static C442440HGl LIZIZ() {
        if (LJI == null) {
            synchronized (C442440HGl.class) {
                if (LJI == null) {
                    LJI = new C442440HGl();
                }
            }
        }
        return LJI;
    }

    public final boolean LIZJ(Context context) {
        try {
            C0H7Y.LIZ(context);
            if (this.LIZ) {
                return this.LIZIZ;
            }
            this.LIZ = true;
            this.LIZIZ = this.LJ.LIZ(context);
            C0H7Y.LIZ(context);
            if (this.LIZIZ) {
                LJFF(context);
            }
            return this.LIZIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.set1.h.SettingsFileLockHelper", "onProcessStart", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            this.LIZIZ = false;
            return false;
        }
    }

    public final boolean LIZLLL(Context context) {
        if (!this.LJFF.LIZ(context)) {
            return true;
        }
        boolean z = KevaSpAopHook.getSharedPreferences(context, "local_settings_sp", 0).getBoolean("allow", true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("read allow start other process success , allow is:");
        sb.append(z);
        sb.append(" on ");
        sb.append(C0H7Y.LIZ(context));
        StringBuilderCache.release(sb);
        this.LJFF.LIZJ();
        return z;
    }

    public final String LIZ(Context context) {
        if (!TextUtils.isEmpty(this.LIZJ)) {
            return this.LIZJ;
        }
        if (!this.LJFF.LIZ(context)) {
            return "";
        }
        this.LIZJ = KevaSpAopHook.getSharedPreferences(context, "local_settings_sp", 0).getString("first_process", "");
        this.LJFF.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("read first process success , first process is:");
        sb.append(this.LIZJ);
        sb.append(" on ");
        sb.append(C0H7Y.LIZ(context));
        StringBuilderCache.release(sb);
        return this.LIZJ;
    }

    public final void LJFF(Context context) {
        if (this.LJFF.LIZ(context)) {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "local_settings_sp", 0).edit();
            String strLIZ = C0H7Y.LIZ(context);
            editorEdit.putString("first_process", strLIZ);
            editorEdit.putInt("first_process_pid", Process.myPid());
            editorEdit.apply();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("write  ");
            sb.append(strLIZ);
            sb.append("  as first process success on ");
            sb.append(C0H7Y.LIZ(context));
            StringBuilderCache.release(sb);
            this.LJFF.LIZJ();
        }
    }

    public final void LJ(Context context, boolean z, boolean z2) {
        if (this.LJFF.LIZ(context)) {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "local_settings_sp", 0).edit();
            editorEdit.putBoolean("allow", z);
            editorEdit.putInt("smp_pid", Process.myPid());
            editorEdit.putBoolean("disable_report_terminate_event", z2);
            editorEdit.apply();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("write allow start other process success , allow is:");
            sb.append(z);
            sb.append(" on ");
            sb.append(C0H7Y.LIZ(context));
            StringBuilderCache.release(sb);
            this.LJFF.LIZJ();
        }
    }
}
