package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.i18n.I18nUpdateManager;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.Disposable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1HPa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2361391HPa {
    public static C2361391HPa LJII;
    public long LIZIZ;
    public I18nUpdateManager LIZLLL;
    public C2361411HPc LJFF;
    public String LIZ = "";
    public Map<String, String> LIZJ = new HashMap();
    public final C1HPY LJ = new C1HPY(this);
    public final C2361421HPd LJI = new C2361421HPd(this);

    public static C2361391HPa LIZIZ() {
        if (LJII == null) {
            LJII = new C2361391HPa();
        }
        return LJII;
    }

    public static void LIZJ() throws JSONException {
        C2361401HPb c2361401HPbLIZ = C2361401HPb.LIZ();
        if (c2361401HPbLIZ.LIZ.compareAndSet(false, true) && c2361401HPbLIZ.LJ > 0 && c2361401HPbLIZ.LJI > 0) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("validGet", c2361401HPbLIZ.LJ);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.i1.i18", "r", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            LiveTracingMonitor.EventModule eventModule = c2361401HPbLIZ.LJIIL;
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("get_k_null_count", c2361401HPbLIZ.LJFF);
                jSONObject3.put("get_k_valid_count", c2361401HPbLIZ.LJI);
                jSONObject3.put("get_k_valid", Arrays.toString(c2361401HPbLIZ.LIZIZ.toArray()));
                jSONObject3.put("get_v_null_count", c2361401HPbLIZ.LIZLLL);
                jSONObject3.put("get_v_valid_count", c2361401HPbLIZ.LJ);
                jSONObject3.put("get_v_valid", Arrays.toString(c2361401HPbLIZ.LIZJ.toArray()));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("try: ");
                sb.append(c2361401HPbLIZ.LJII);
                sb.append(" success");
                sb.append(c2361401HPbLIZ.LJIIIIZZ);
                jSONObject3.put("update_info", StringBuilderCache.release(sb));
                jSONObject3.put("exception_pair:", Arrays.toString(c2361401HPbLIZ.LJIIIZ.toArray()));
                jSONObject3.put("exception_out_of_bound", c2361401HPbLIZ.LJIIJJI);
                jSONObject3.put("exception_source", Arrays.toString(c2361401HPbLIZ.LJIIJ.toArray()));
            } catch (RuntimeException | JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.co.i1.i18", "bul", "org/json/JSONException", ProfileManager.VERSION);
            }
            LiveTracingMonitor.LJ("ttlive_i18n_usage", eventModule, jSONObject2, jSONObject, jSONObject3);
            c2361401HPbLIZ.LIZIZ.clear();
            c2361401HPbLIZ.LIZJ.clear();
            c2361401HPbLIZ.LJI = 0L;
            c2361401HPbLIZ.LJFF = 0L;
            c2361401HPbLIZ.LJ = 0L;
            c2361401HPbLIZ.LIZLLL = 0L;
            c2361401HPbLIZ.LJII = 0L;
            c2361401HPbLIZ.LJIIIIZZ = 0L;
            c2361401HPbLIZ.LJIIIZ.clear();
            c2361401HPbLIZ.LJIIJJI = 0;
            c2361401HPbLIZ.LJIIJ.clear();
            c2361401HPbLIZ.LIZ.set(false);
        }
    }

    public final String LIZ(String str) {
        if (C633490OmG.LIZ.getValue().booleanValue() || str == null) {
            return null;
        }
        if (!this.LIZJ.containsKey(str)) {
            I18nUpdateManager i18nUpdateManager = this.LIZLLL;
            if (i18nUpdateManager != null) {
                i18nUpdateManager.LIZ(this.LIZIZ);
            }
            C2361401HPb.LIZ().LIZJ(str, null);
            return null;
        }
        String str2 = this.LIZJ.get(str);
        C2361401HPb.LIZ().LIZJ(str, str2);
        return str2;
    }

    public final void LIZLLL(Locale locale) {
        if (C633490OmG.LIZ.getValue().booleanValue()) {
            return;
        }
        C2361401HPb.LIZ().LJII++;
        if (locale == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(locale.getLanguage());
        sb.append("_");
        sb.append(locale.getCountry().toLowerCase());
        String strRelease = StringBuilderCache.release(sb);
        if (TextUtils.equals(strRelease, this.LIZ)) {
            return;
        }
        I18nUpdateManager i18nUpdateManager = this.LIZLLL;
        if (i18nUpdateManager != null) {
            QmiHandler.removeCallbacksAndMessages2(i18nUpdateManager.LIZIZ, null);
            Disposable disposable = i18nUpdateManager.LJII;
            if (disposable != null && !disposable.isDisposed()) {
                i18nUpdateManager.LJII.dispose();
            }
            i18nUpdateManager.LIZJ = null;
        }
        C2361411HPc c2361411HPc = this.LJFF;
        if (c2361411HPc != null) {
            Disposable disposable2 = c2361411HPc.LJI;
            if (disposable2 != null && !disposable2.isDisposed()) {
                c2361411HPc.LJI.dispose();
            }
            Disposable disposable3 = c2361411HPc.LJII;
            if (disposable3 != null && !disposable3.isDisposed()) {
                c2361411HPc.LJII.dispose();
            }
            c2361411HPc.LIZIZ = null;
        }
        this.LIZJ.clear();
        this.LIZIZ = 0L;
        this.LJFF = new C2361411HPc(strRelease, this.LJI);
        this.LIZLLL = new I18nUpdateManager(strRelease, this.LJ);
        if (TextUtils.isEmpty(this.LIZ)) {
            this.LJFF.LIZ();
        } else {
            this.LIZLLL.LIZ(this.LIZIZ);
        }
        this.LIZ = strRelease;
        C2361401HPb.LIZ().LJIIIIZZ++;
    }
}
