package X;

import Y.ARunnableS346S0100000_10;
import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.bdinstall.oaid.Oaid;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.common.utility.persistent.SharedPrefsEditorCompat;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.text.SimpleDateFormat;
import java.util.Map;

/* renamed from: X.0HaH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C447700HaH {
    public static volatile C447700HaH LJIILLIIL;
    public String LIZ;
    public volatile boolean LJ;
    public volatile boolean LJFF;
    public boolean LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public SharedPreferences LJIIJJI;
    public int LJIILL;
    public boolean LIZIZ = true;
    public boolean LIZJ = true;
    public String LIZLLL = "";
    public final C454100Hkb LJIIJ = new C454100Hkb();
    public int LJIIL = 1;
    public int LJIILIIL = -1;
    public boolean LJIILJJIL = true;

    static {
        new SimpleDateFormat("yyyy-MM-dd");
    }

    public static C447700HaH LIZLLL() {
        if (LJIILLIIL == null) {
            synchronized (C447700HaH.class) {
                if (LJIILLIIL == null) {
                    LJIILLIIL = new C447700HaH();
                }
            }
        }
        return LJIILLIIL;
    }

    public C447700HaH() {
        this.LJIILL = !(this.LIZIZ ^ true) ? 0 : 1;
    }

    public final SharedPreferences LIZIZ() {
        if (!this.LJFF) {
            synchronized (this) {
                if (!this.LJFF) {
                    this.LJIIJJI = KevaSpAopHook.getSharedPreferences(ApplicationHolder.getApplication(), "app_setting", 0);
                    this.LJFF = true;
                }
            }
        }
        return this.LJIIJJI;
    }

    public final void LJ() {
        SharedPreferences.Editor editorEdit = LIZIZ().edit();
        editorEdit.putInt("keep_notify_count", this.LJIIIIZZ);
        editorEdit.putInt("max_notify_count", this.LJII);
        editorEdit.putInt("notify_fresh_period", this.LJIIIZ);
        editorEdit.putString("notify_message_ids", this.LJIIJ.LIZJ());
        SharedPrefsEditorCompat.apply(editorEdit);
    }

    public final synchronized void LIZJ(Context context) {
        if (LIZ(context)) {
            this.LIZIZ = true;
        } else {
            this.LIZIZ = false;
        }
    }

    public final synchronized boolean LIZ(Context context) {
        boolean z;
        int i;
        try {
            z = false;
            if (this.LJIILIIL == -1) {
                SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "push_setting", 0);
                if (this.LIZIZ) {
                    i = 1;
                } else {
                    i = 0;
                }
                this.LJIILIIL = sharedPreferences.getInt("allow_settings_notify_enable", i);
            }
            if (this.LJIILIIL > 0) {
                z = true;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.awe.man.awe13", "gallset1noena", "java/lang/Exception", ProfileManager.VERSION);
            return true;
        }
        return Boolean.valueOf(z).booleanValue();
    }

    public static void LJFF(Context context) {
        Map<String, String> mapTryGetSSIDs = DeviceidManager.INSTANCE.tryGetSSIDs();
        if (mapTryGetSSIDs != null && mapTryGetSSIDs.size() != 0) {
            String oaidId = Oaid.instance(context).getOaidId();
            if (oaidId == null) {
                oaidId = C0ICE.LIZJ(context).LIZ();
                CrashlyticsWrapper.log("AwemePushConfigManager", "retry get oaid");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("the final oaid is: ");
            sb.append(oaidId);
            CrashlyticsWrapper.log("AwemePushConfigManager", StringBuilderCache.release(sb));
            mapTryGetSSIDs.put("oaid", oaidId);
            ARunnableS346S0100000_10 aRunnableS346S0100000_10 = new ARunnableS346S0100000_10(mapTryGetSSIDs, 19);
            if (UIUtils.isInUIThread()) {
                ThreadPlus.submitRunnable(aRunnableS346S0100000_10);
            } else {
                aRunnableS346S0100000_10.run();
            }
        }
    }
}
