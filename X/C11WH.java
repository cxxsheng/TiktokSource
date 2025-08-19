package X;

import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.activity.TTDelegateActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11WH, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11WH {
    public static C11WH LIZLLL;
    public final CopyOnWriteArrayList<C11WI> LIZ;
    public String LIZIZ;
    public final C11LH LIZJ = new C11LH();

    public static C11WH LIZ() {
        if (LIZLLL == null) {
            LIZLLL = new C11WH();
        }
        return LIZLLL;
    }

    public C11WH() {
        CopyOnWriteArrayList<C11WI> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        try {
            String string = KevaSpAopHook.getSharedPreferences(C11XO.LIZ(), "sp_game_promote_ad_install_back_dialog", 0).getString("key_uninstalled_list", "");
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    C11WI c11wiLIZ = C11WJ.LIZ(jSONObject.optJSONObject(itKeys.next()));
                    if (c11wiLIZ != null) {
                        copyOnWriteArrayList.add(c11wiLIZ);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.di.AdDownloadDialogSpHelper", "loadInfoFromSp", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.LIZ = copyOnWriteArrayList;
    }

    public static void LIZJ(C11XA c11xa) {
        C19567811aL c19567811aL = C19565611Zz.LIZ;
        C11PA c11pa = (C11PA) C19565611Zz.LIZIZ(C11PA.class);
        if (c11pa != null && c11pa.getTTDownloaderAdSettings().optInt("enable_open_app_dialog", 0) == 1 && !c11xa.LJJJJZ && c11xa.LIZJ.LJIIIZ) {
            c11xa.LJJJJZ = true;
            Intent intentLIZ = TTDelegateActivity.LIZ(null);
            intentLIZ.setFlags(335544320);
            intentLIZ.putExtra("type", 4);
            intentLIZ.putExtra("model_id", c11xa.LIZ.LIZ);
            if (C11XO.LIZ() != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(C11XO.LIZ(), intentLIZ);
            }
        }
    }

    public final void LIZIZ(long j, long j2, long j3, String str, String str2, String str3, String str4) throws JSONException {
        for (int i = 0; i < this.LIZ.size(); i++) {
            C11WI c11wi = this.LIZ.get(i);
            if (c11wi != null && c11wi.LIZIZ == j2) {
                CopyOnWriteArrayList<C11WI> copyOnWriteArrayList = this.LIZ;
                C11WK c11wk = new C11WK();
                c11wk.LIZ = j;
                c11wk.LIZIZ = j2;
                c11wk.LIZJ = j3;
                c11wk.LIZLLL = str;
                c11wk.LJ = str2;
                c11wk.LJFF = str3;
                c11wk.LJI = str4;
                copyOnWriteArrayList.set(i, new C11WI(c11wk));
                C11LH c11lh = this.LIZJ;
                CopyOnWriteArrayList<C11WI> copyOnWriteArrayList2 = this.LIZ;
                c11lh.getClass();
                C11LH.LIZ(copyOnWriteArrayList2);
                return;
            }
        }
        CopyOnWriteArrayList<C11WI> copyOnWriteArrayList3 = this.LIZ;
        C11WK c11wk2 = new C11WK();
        c11wk2.LIZ = j;
        c11wk2.LIZIZ = j2;
        c11wk2.LIZJ = j3;
        c11wk2.LIZLLL = str;
        c11wk2.LJ = str2;
        c11wk2.LJFF = str3;
        c11wk2.LJI = str4;
        copyOnWriteArrayList3.add(new C11WI(c11wk2));
        C11LH c11lh2 = this.LIZJ;
        CopyOnWriteArrayList<C11WI> copyOnWriteArrayList4 = this.LIZ;
        c11lh2.getClass();
        C11LH.LIZ(copyOnWriteArrayList4);
    }
}
