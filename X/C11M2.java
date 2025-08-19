package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.config.DownloadNetworkFactory;
import com.ss.android.download.api.config.IHttpCallback;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.11M2, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11M2 {
    public final Context LIZ;
    public C11OZ LIZIZ;

    public final void LIZIZ() {
        int iOptInt = GameCenterBase.LJIIIIZZ().LJI().optInt("sync_game_order_record_probe");
        if (iOptInt <= 0) {
            return;
        }
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(this.LIZ, "sp_game_order_download", 0);
        String string = sharedPreferences.getString("key_order_probe", "");
        if (string == null) {
            string = "";
        }
        String strValueOf = String.valueOf(iOptInt);
        if (iOptInt == 1) {
            String string2 = sharedPreferences.getString("key_order_uid", "");
            String curUserId = AccountProxyService.userService().getCurUserId();
            if (!TextUtils.isEmpty(curUserId) && !String.valueOf(curUserId.hashCode()).equals(string2)) {
                if (!TextUtils.isEmpty(string2)) {
                    LIZJ(string, strValueOf, "change_account");
                    return;
                } else {
                    LIZJ(string, strValueOf, "clear_data");
                    return;
                }
            }
        }
        for (String str : string.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
            if (TextUtils.equals(strValueOf, str)) {
                return;
            }
        }
        LIZJ(string, strValueOf, LiveAudienceAvatarConfig.DEFAULT);
    }

    public C11M2(Context context) {
        this.LIZ = context.getApplicationContext();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.11M3] */
    public final void LIZJ(final String str, final String str2, String str3) {
        final String string = "https://www.juliangyinqing.com/ttgame/game_reserve/get_order_download_record";
        if (!TextUtils.isEmpty(str2)) {
            try {
                Uri.Builder builderBuildUpon = Uri.parse("https://www.juliangyinqing.com/ttgame/game_reserve/get_order_download_record").buildUpon();
                builderBuildUpon.appendQueryParameter("probe", str2);
                builderBuildUpon.appendQueryParameter("fix_type", str3);
                string = builderBuildUpon.build().toString();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.gam58", "obtordrecur", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        final ?? r2 = new IHttpCallback() { // from class: X.11M3
            @Override // com.ss.android.download.api.config.IHttpCallback
            public final void onError(Throwable th2) {
            }

            @Override // com.ss.android.download.api.config.IHttpCallback
            public final void onResponse(String str4) {
                try {
                    this.LIZJ.LIZ(str, str2, new JSONObject(str4));
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.GameOrderManager$1", "ores1", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                }
            }
        };
        DownloadComponentManager.getInstance().submitCPUTask(new Runnable() { // from class: X.11M1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    DownloadNetworkFactory downloadNetworkFactory = GlobalInfo.getDownloadNetworkFactory();
                    if (downloadNetworkFactory != null) {
                        downloadNetworkFactory.execute("GET", string, null, r2);
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.GameOrderManager$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                }
            }
        });
    }

    public final void LIZ(String str, String str2, JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject.optInt("code") != 0) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("order_download_records")) != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                try {
                    if (this.LIZIZ == null) {
                        this.LIZIZ = new C11OZ(this.LIZ);
                    }
                    this.LIZIZ.LJFF(this.LIZ, JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.gam58", "hordrecres1", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(str2);
            str2 = StringBuilderCache.release(sb);
        }
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(this.LIZ, "sp_game_order_download", 0).edit();
        editorEdit.putString("key_order_probe", str2);
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (!TextUtils.isEmpty(curUserId)) {
            editorEdit.putString("key_order_uid", String.valueOf(curUserId.hashCode()));
        }
        editorEdit.apply();
    }
}
