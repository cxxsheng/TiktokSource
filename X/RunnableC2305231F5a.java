package X;

import android.app.Application;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.redirect.data.RedirectSettingsData;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1F5a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class RunnableC2305231F5a implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RedirectSettingsData a;

    public RunnableC2305231F5a(RedirectSettingsData redirectSettingsData) {
        this.a = redirectSettingsData;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        Application application = BulletEnv.Companion.getInstance().getApplication();
        if (application != null && (sharedPreferences = KevaSpAopHook.getSharedPreferences(application, "annie_redirect", 0)) != null && (editorEdit = sharedPreferences.edit()) != null) {
            C523590KYo c523590KYo = RedirectSettingsData.Companion;
            RedirectSettingsData settingsData = this.a;
            c523590KYo.getClass();
            Intrinsics.checkNotNullParameter(settingsData, "settingsData");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("redirectRules", settingsData.getRedirectRules());
            jSONObject.put("commonConfig", settingsData.getCommonConfig());
            jSONObject.put("geckoCDNVersion", settingsData.getGeckoCDNVersion());
            jSONObject.put("settingsDataInitTime", settingsData.getSettingsDataInitTime());
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "store.toString()");
            SharedPreferences.Editor editorPutString = editorEdit.putString("redirect_rules", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            if (editorPutString != null) {
                editorPutString.apply();
            }
        }
    }
}
