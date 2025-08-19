package X;

import android.app.Application;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HpH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C457000HpH {
    public static C492890JEm LIZ(BdpAppContext context) {
        String appId;
        Intrinsics.checkNotNullParameter(context, "context");
        IAppInfo appInfo = context.getAppInfo();
        if (appInfo == null || (appId = appInfo.getAppId()) == null) {
            return null;
        }
        BdpAppKVUtil bdpAppKVUtil = BdpAppKVUtil.getInstance();
        Application applicationContext = context.getApplicationContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpForRightAge");
        sb.append(appId);
        SharedPreferences sharedPreferences = bdpAppKVUtil.getSharedPreferences(applicationContext, StringBuilderCache.release(sb));
        if (sharedPreferences.contains("time")) {
            if (System.currentTimeMillis() - sharedPreferences.getLong("time", 0L) > Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
                sharedPreferences.edit().clear().apply();
            } else {
                return new C492890JEm(sharedPreferences.getInt("right_age", 12), String.valueOf(sharedPreferences.getString("icon", "")), String.valueOf(sharedPreferences.getString("tips", "")));
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://minigame.zijieapi.com/mgplatform/api/apps/right_age?app_id=");
        sb2.append(appId);
        BdpNetResponse bdpNetResponse = BdpNetworkManager.Companion.with(context.getApplicationContext()).get(context, StringBuilderCache.release(sb2), BdpFromSource.merge);
        if (bdpNetResponse.isSuccessful()) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(bdpNetResponse.stringBody()).optJSONObject("data");
                if (jSONObjectOptJSONObject != null) {
                    int i = JSONObjectProtectorUtils.getInt(jSONObjectOptJSONObject, "right_age");
                    String string = JSONObjectProtectorUtils.getString(jSONObjectOptJSONObject, "icon");
                    String string2 = JSONObjectProtectorUtils.getString(jSONObjectOptJSONObject, "tips");
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putInt("right_age", i);
                    editorEdit.putString("icon", string);
                    editorEdit.putString("tips", string2);
                    editorEdit.putLong("time", System.currentTimeMillis());
                    editorEdit.apply();
                    return new C492890JEm(i, string, string2);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.rig4", "griageibnet1", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("AbsLaunchScheduler", e.getMessage());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }
}
