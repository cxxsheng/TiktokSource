package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.deeplink.IZlinkDepend;
import com.bytedance.ug.sdk.deeplink.ZlinkDependAbility;
import com.bytedance.ug.sdk.deeplink.market.OpenMarketCallback;
import com.bytedance.ug.sdk.deeplink.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HyW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC462730HyW implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ JSONObject b;
    public final /* synthetic */ OpenMarketCallback c;
    public final /* synthetic */ Context d;

    public RunnableC462730HyW(Context context, OpenMarketCallback openMarketCallback, String str, JSONObject jSONObject) {
        this.a = str;
        this.b = jSONObject;
        this.c = openMarketCallback;
        this.d = context;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        String marketHost;
        String string;
        JSONObject jSONObjectOptJSONObject;
        String str = this.a;
        JSONObject jSONObject = this.b;
        JSONObject jSONObject2 = new JSONObject();
        IZlinkDepend iZlinkDependLIZ = C21721219st.LIZ();
        if (iZlinkDependLIZ != null) {
            C455730HnE.LIZIZ(jSONObject2, Constants.APP_ID, iZlinkDependLIZ.getAppId());
            C455730HnE.LIZIZ(jSONObject2, Constants.PACKAGE_NAME, str);
            C455730HnE.LIZIZ(jSONObject2, "source", "zlink");
            C455730HnE.LIZIZ(jSONObject2, "token", "udXyMnqjDwchoIjHWWHlYPcIIWSSYOZLhNSZkHFgoRg");
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "data.toString()");
        byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
        Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
        ZlinkDependAbility zlinkDependAbility = C21721219st.LIZ;
        final String strOptString = null;
        if (zlinkDependAbility == null || (marketHost = zlinkDependAbility.getMarketHost()) == null || StringsKt__StringsKt.isBlank(marketHost)) {
            marketHost = "https://praisewindow.ugsdk.cn/";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(marketHost);
        sb.append("zebra/praise/url");
        Uri.Builder builderBuildUpon = Uri.parse(StringBuilderCache.release(sb)).buildUpon();
        if (builderBuildUpon != null) {
            builderBuildUpon.appendQueryParameter("device_platform", "android");
            builderBuildUpon.appendQueryParameter("os_version", Build.VERSION.RELEASE);
            builderBuildUpon.appendQueryParameter("sdk_version", "1.2.4.1-bugfix");
            if (iZlinkDependLIZ != null) {
                builderBuildUpon.appendQueryParameter(Constants.APP_ID, iZlinkDependLIZ.getAppId());
                builderBuildUpon.appendQueryParameter("device_id", iZlinkDependLIZ.getDeviceId());
            }
            string = builderBuildUpon.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "builder.toString()");
        } else {
            string = "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        NetworkUtils networkUtils = C455700HnB.LIZ;
        HashMap map = new HashMap();
        networkUtils.getClass();
        String strLIZJ = NetworkUtils.LIZJ(string, map, bytes, 0L, jSONObject);
        jSONObject.put("total_duration", System.currentTimeMillis() - jCurrentTimeMillis);
        if (!TextUtils.isEmpty(strLIZJ)) {
            try {
                JSONObject jSONObject3 = new JSONObject(strLIZJ);
                int iOptInt = jSONObject3.optInt("code", -1);
                jSONObject.put("code", iOptInt);
                if (iOptInt == 0 && (jSONObjectOptJSONObject = jSONObject3.optJSONObject("data")) != null) {
                    strOptString = jSONObjectOptJSONObject.optString("deep_link");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.mar10.OpenMarketUtils", "requestXiaomiDeeplink", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject.put("message", e.getMessage());
                jSONObject.put("message", "resp is null");
            }
        }
        C462750HyY.LJFF(new Runnable() { // from class: X.0HyV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                if (!TextUtils.isEmpty(strOptString)) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse(strOptString));
                    intent.setFlags(268435456);
                    this.a.b.put("market_code", 1);
                    this.a.b.put("market", "com.xiaomi.market");
                    this.a.b.put("message", "success");
                    try {
                        RunnableC462730HyW runnableC462730HyW = this.a;
                        runnableC462730HyW.c.startActivity(runnableC462730HyW.d, intent);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ug.sd.mar10.OpenMarketUtils$checkIfNeedJumpXiaomiAppMarket$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        C462740HyX.LIZLLL(6, "OpenMarketUtils", "open xiaomi market error", e2);
                    }
                } else {
                    this.a.b.put("message", "xiaomi deeplink empty");
                    this.a.c.openMarketFail("get xiaomi deeplink error");
                }
                C21726219th.LIZ(this.a.b);
            }
        });
    }
}
