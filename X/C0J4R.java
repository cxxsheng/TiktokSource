package X;

import android.content.SharedPreferences;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import java.io.File;
import java.io.IOException;

/* renamed from: X.0J4R, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J4R {
    public static SharedPreferencesC490270J4k LIZIZ;
    public SharedPreferences.Editor LIZ;

    public final void LIZ() {
        SharedPreferences.Editor editorLIZIZ = LIZIZ();
        if (editorLIZIZ == null) {
            return;
        }
        editorLIZIZ.apply();
        this.LIZ = null;
    }

    public final void finalize() throws Throwable {
        super.finalize();
        if (this.LIZ != null) {
            LIZ();
        }
    }

    public final SharedPreferences.Editor LIZIZ() {
        SharedPreferencesC490270J4k sharedPreferencesC490270J4k = LIZIZ;
        if (sharedPreferencesC490270J4k == null) {
            return null;
        }
        SharedPreferences.Editor editor = this.LIZ;
        if (editor != null) {
            return editor;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesC490270J4k.edit();
        this.LIZ = editorEdit;
        return editorEdit;
    }

    public final void LIZJ(String str) {
        SharedPreferences.Editor editorLIZIZ = LIZIZ();
        if (editorLIZIZ == null) {
            return;
        }
        if (str == null) {
            str = "";
        }
        editorLIZIZ.putString("mg_guide_data", str);
    }

    public final void LIZLLL(Boolean bool) {
        SharedPreferences.Editor editorLIZIZ = LIZIZ();
        if (editorLIZIZ == null) {
            return;
        }
        editorLIZIZ.putBoolean("mg_in_with_bubble_before", bool.booleanValue());
    }

    public final void LJ(Long l) {
        SharedPreferences.Editor editorLIZIZ = LIZIZ();
        if (editorLIZIZ == null) {
            return;
        }
        editorLIZIZ.putLong("mg_last_time_enter_gc", l.longValue());
    }

    public final void LJFF(String str) {
        SharedPreferences.Editor editorLIZIZ = LIZIZ();
        if (editorLIZIZ == null) {
            return;
        }
        if (str == null) {
            str = "";
        }
        editorLIZIZ.putString("mg_guide_id", str);
    }

    public C0J4R(BdpAppContext bdpAppContext) throws Throwable {
        SharedPreferencesC490270J4k sharedPreferencesC490270J4k;
        SharedPreferencesC490270J4k sharedPreferencesC490270J4k2 = LIZIZ;
        if (sharedPreferencesC490270J4k2 == null) {
            File fileLIZ = SharedPreferencesC490270J4k.LIZ(bdpAppContext.getApplicationContext(), bdpAppContext.getAppInfo().getAppId(), "mg_cfg_games");
            if (fileLIZ != null) {
                try {
                    sharedPreferencesC490270J4k = new SharedPreferencesC490270J4k(fileLIZ);
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.mor.v2.io.mul9", "neins7", "java/io/IOException", ProfileManager.VERSION);
                    AppBrandLogger.e("MP.SP.File", e);
                }
            } else {
                sharedPreferencesC490270J4k = null;
            }
            LIZIZ = sharedPreferencesC490270J4k;
            return;
        }
        try {
            sharedPreferencesC490270J4k2.LIZIZ();
        } catch (IOException e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.gam.mor.v2.io.mgg1", "<i", "java/io/IOException", ProfileManager.VERSION);
            AppBrandLogger.w("_MG_Cache", "sync multi-process data failed");
        }
    }
}
