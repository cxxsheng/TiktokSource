package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.model.DeepLink;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.ExcitingDownloadAdEventModel;
import java.net.URLEncoder;
import org.json.JSONObject;

/* renamed from: X.19Hp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21556219Hp {
    public static InterfaceC21556019Hn LIZ;

    public static boolean LIZLLL() {
        ConnectivityManager connectivityManager;
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        Application application = BdpBaseApp.getApplication();
        if (application == null || (connectivityManager = (ConnectivityManager) application.getSystemService("connectivity")) == null || (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager)) == null || !networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isConnected()) {
            return false;
        }
        return true;
    }

    public static Activity LIZJ(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return LIZJ(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static JSONObject LIZ(BaseAd baseAd) {
        Object extraEventObject;
        ExcitingDownloadAdEventModel downloadEvent = baseAd.getDownloadEvent();
        JSONObject json = null;
        if (downloadEvent != null) {
            extraEventObject = downloadEvent.getExtraEventObject();
        } else {
            extraEventObject = null;
        }
        if (extraEventObject instanceof JSONObject) {
            json = (JSONObject) extraEventObject;
        } else if (extraEventObject instanceof CharSequence) {
            json = new SandboxJsonObject(extraEventObject.toString()).toJson();
        }
        String openUrl = baseAd.getOpenUrl();
        long id = baseAd.getId();
        String logExtra = baseAd.getLogExtra();
        if (id > 0 && !TextUtils.isEmpty(openUrl)) {
            try {
                if (openUrl.contains("__back_url__")) {
                    String appId = HostAppInfoUtil.getHostInfo().getAppId();
                    Uri.Builder builder = new Uri.Builder();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("snssdk");
                    sb.append(appId);
                    builder.scheme(StringBuilderCache.release(sb));
                    builder.authority("openurlfeed");
                    builder.path("back_flow");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(id);
                    sb2.append("");
                    builder.appendQueryParameter("adId", StringBuilderCache.release(sb2));
                    builder.appendQueryParameter("log_extra", logExtra);
                    openUrl = openUrl.replace("__back_url__", URLEncoder.encode(builder.toString(), "UTF-8"));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.ad.uti.tta", "repopurbacur", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        AdDownloadModel.Builder builder2 = new AdDownloadModel.Builder();
        builder2.setAdId(baseAd.getId());
        builder2.setIsAd(true);
        builder2.setLogExtra(baseAd.getLogExtra());
        builder2.setDownloadUrl(baseAd.getDownloadUrl());
        builder2.setPackageName(baseAd.getPackageName());
        builder2.setAppName(baseAd.getAppName());
        builder2.setIsShowToast(false);
        builder2.setDeepLink(new DeepLink(openUrl, baseAd.getWebUrl(), baseAd.getWebTitle()));
        builder2.setClickTrackUrl(baseAd.getClickTrackUrl());
        builder2.setExtra(json);
        return builder2.build().toJson();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1CDW LIZIZ(int r7, java.lang.String r8) {
        /*
            r0 = 4
            java.lang.Object[] r3 = new java.lang.Object[r0]
            java.lang.String r0 = "errCode"
            r6 = 0
            r3[r6] = r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            r2 = 1
            r3[r2] = r0
            java.lang.String r0 = "errMsg"
            r1 = 2
            r3[r1] = r0
            r0 = 3
            r3[r0] = r8
            java.lang.String r0 = "TTAdUtils"
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r0, r3)
            java.lang.String r4 = "U"
            r5 = 85
            r3 = 1003(0x3eb, float:1.406E-42)
            if (r7 == r2) goto L26
            if (r7 != r1) goto L42
        L26:
            boolean r0 = LIZLLL()
            if (r0 != 0) goto L42
            X.1CDW r2 = new X.1CDW
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "network is unavailable @"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r3, r5, r4, r0)
            return r2
        L42:
            r0 = 20000(0x4e20, float:2.8026E-41)
            java.lang.String r1 = "F"
            if (r7 == r0) goto L92
            r0 = 20001(0x4e21, float:2.8027E-41)
            if (r7 == r0) goto L8c
            r0 = 30001(0x7531, float:4.204E-41)
            if (r7 == r0) goto L92
            switch(r7) {
                case 1: goto L87;
                case 2: goto L87;
                case 3: goto L83;
                case 4: goto L80;
                case 5: goto L95;
                case 6: goto L7d;
                case 7: goto L80;
                case 8: goto L7a;
                case 9: goto L77;
                case 10: goto L74;
                default: goto L53;
            }
        L53:
            switch(r7) {
                case 50001: goto L92;
                case 50002: goto L6f;
                default: goto L56;
            }
        L56:
            java.lang.String r4 = ""
            r0 = 0
        L59:
            X.1CDW r3 = new X.1CDW
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r1 = "request ad failed @"
            r2.append(r1)
            r2.append(r7)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r3.<init>(r6, r0, r4, r1)
            return r3
        L6f:
            r6 = 1004(0x3ec, float:1.407E-42)
            r0 = 18
            goto L59
        L74:
            r0 = 16
            goto L97
        L77:
            r0 = 15
            goto L97
        L7a:
            r0 = 14
            goto L97
        L7d:
            r0 = 13
            goto L97
        L80:
            r0 = 11
            goto L85
        L83:
            r0 = 10
        L85:
            r4 = r1
            goto L89
        L87:
            r0 = 85
        L89:
            r6 = 1000(0x3e8, float:1.401E-42)
            goto L59
        L8c:
            r6 = 1001(0x3e9, float:1.403E-42)
            r0 = 17
            r4 = r1
            goto L59
        L92:
            r0 = 91
            goto L97
        L95:
            r0 = 12
        L97:
            r4 = r1
            r6 = 1003(0x3eb, float:1.406E-42)
            goto L59
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21556219Hp.LIZIZ(int, java.lang.String):X.1CDW");
    }
}
