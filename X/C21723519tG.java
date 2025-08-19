package X;

import android.app.Application;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.deeplink.CallBackForAppLink;
import com.bytedance.ug.sdk.deeplink.IZlinkDepend;
import com.bytedance.ug.sdk.deeplink.ZlinkDependAbility;
import com.bytedance.ug.sdk.deeplink.interfaces.INetwork;
import com.bytedance.ug.sdk.deeplink.utils.NetworkUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: X.19tG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21723519tG implements InterfaceC21723319tE {
    @Override // X.InterfaceC21723319tE
    public final boolean LIZ(Uri uri) {
        return LJ(uri);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LJ(Uri uri) {
        if (uri == null) {
            return false;
        }
        String scheme = uri.getScheme();
        if (TextUtils.isEmpty(scheme)) {
            return false;
        }
        String host = uri.getHost();
        if ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
            Application applicationLIZ = C21722719t8.LIZ();
            List<WeakReference<InterfaceC21721119ss>> list = C21720919sq.LIZ;
            ArrayList arrayList = new ArrayList();
            String strOptString = C20341814bt.LIZIZ(applicationLIZ).optString("deeplink_domains", "");
            if (!TextUtils.isEmpty(strOptString)) {
                try {
                    JSONArray jSONArray = new JSONArray(strOptString);
                    if (jSONArray.length() > 0) {
                        arrayList = new ArrayList();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            arrayList.add(jSONArray.optString(i));
                        }
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.set1.ZlinkSettingsCacheHelper", "parseList", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            boolean zLIZ = C1255740ifp.LIZ(arrayList);
            List<String> hostList = arrayList;
            if (zLIZ) {
                ZlinkDependAbility zlinkDependAbility = C21721219st.LIZ;
                hostList = arrayList;
                if (zlinkDependAbility != null) {
                    CallBackForAppLink callBackForAppLink = zlinkDependAbility.getCallBackForAppLink();
                    hostList = arrayList;
                    if (callBackForAppLink != null) {
                        hostList = callBackForAppLink.getHostList();
                    }
                }
            }
            if (!C1255740ifp.LIZ(hostList)) {
                for (String str : hostList) {
                    if (host != null && host.equalsIgnoreCase(str)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007d  */
    @Override // X.InterfaceC21723319tE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.net.Uri r9, X.C21728119u0 r10) {
        /*
            r8 = this;
            if (r9 != 0) goto L3
            return
        L3:
            java.lang.String r0 = "scheme"
            java.lang.String r4 = r9.getQueryParameter(r0)
            java.util.concurrent.CopyOnWriteArrayList<android.net.Uri> r0 = X.C21729619uF.LIZ
            if (r0 != 0) goto L14
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>()
            X.C21729619uF.LIZ = r0
        L14:
            java.util.concurrent.CopyOnWriteArrayList<android.net.Uri> r0 = X.C21729619uF.LIZ
            r0.add(r9)
            java.lang.String r0 = r9.getHost()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L24
            return
        L24:
            com.bytedance.ug.sdk.deeplink.ZlinkDependAbility r0 = X.C21721219st.LIZ
            r5 = 0
            if (r0 == 0) goto L9f
            com.bytedance.ug.sdk.deeplink.CallBackForAppLink r3 = r0.getCallBackForAppLink()
            if (r3 == 0) goto L9f
            com.bytedance.ug.sdk.deeplink.ZlinkApi r0 = com.bytedance.ug.sdk.deeplink.ZlinkApi.INSTANCE
            boolean r0 = r0.isInited()
            if (r0 == 0) goto L4e
            r0 = 1
            X.C21722719t8.LIZIZ(r9, r0)
        L3b:
            boolean r0 = r9.isOpaque()
            if (r0 != 0) goto L7d
            java.lang.String r0 = "zlink_token"
            java.lang.String r0 = r9.getQueryParameter(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L7d
            goto L5b
        L4e:
            X.19to r1 = new X.19to
            r1.<init>(r9)
            java.util.Set<X.19uG> r0 = X.C21722019t1.LIZLLL
            java.util.concurrent.CopyOnWriteArraySet r0 = (java.util.concurrent.CopyOnWriteArraySet) r0
            r0.add(r1)
            goto L3b
        L5b:
            android.net.Uri r0 = X.C154Z.LIZIZ(r9)     // Catch: java.lang.Exception -> L62
            if (r0 == 0) goto L7d
            goto L9a
        L62:
            r7 = move-exception
            java.lang.String r6 = "c.b.ug.sd.dee.res42.AppLinkResolver"
            java.lang.String r2 = "con15"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r6, r2, r1, r0)
            java.lang.String r1 = "get applink new uri error : "
            java.lang.String r0 = r7.getMessage()
            java.lang.String r1 = O.O.C(r1, r0)
            java.lang.String r0 = "AppLinkResolver"
            X.C462740HyX.LIZIZ(r0, r1)
        L7d:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L9b
            boolean r0 = X.C154Z.LIZ(r4)
            if (r0 == 0) goto L99
            r1 = 2
            java.lang.String r0 = ""
            X.C21721319su.LJI(r1, r0, r5)
            X.C21722019t1.LIZIZ(r3, r4)
            r0 = 0
            X.C21724519tQ.LIZLLL(r0, r4, r10)
            X.C21724519tQ.LIZIZ(r0, r4, r10)
        L99:
            return
        L9a:
            r9 = r0
        L9b:
            LIZJ(r9, r3, r10)
            return
        L9f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21723519tG.LIZIZ(android.net.Uri, X.19u0):void");
    }

    public static void LIZJ(Uri uri, CallBackForAppLink callBackForAppLink, C21728119u0 c21728119u0) {
        String appId;
        if (uri != null) {
            IZlinkDepend iZlinkDependLIZ = C21721219st.LIZ();
            if (iZlinkDependLIZ != null) {
                long updateVersionCode = iZlinkDependLIZ.getUpdateVersionCode();
                appId = iZlinkDependLIZ.getAppId();
                if (updateVersionCode != 0) {
                    uri = uri.buildUpon().appendQueryParameter("zlink_update_version_code", String.valueOf(updateVersionCode)).build();
                }
            } else {
                appId = "";
            }
            if (!appId.isEmpty()) {
                uri = uri.buildUpon().appendQueryParameter("zlink_app_id", appId).build();
            }
            String string = uri.toString();
            String scheme = uri.getScheme();
            if ("http".equalsIgnoreCase(scheme)) {
                scheme = "https";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(scheme);
            sb.append("://");
            sb.append(uri.getHost());
            String strRelease = StringBuilderCache.release(sb);
            String encodedQuery = uri.getEncodedQuery();
            String path = uri.getPath();
            if (encodedQuery != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(uri.getPath());
                sb2.append("?");
                sb2.append(uri.getEncodedQuery());
                path = StringBuilderCache.release(sb2);
            }
            Application applicationLIZ = C21722719t8.LIZ();
            List<WeakReference<InterfaceC21721119ss>> list = C21720919sq.LIZ;
            int iOptInt = C20341814bt.LIZIZ(applicationLIZ).optInt("deeplink_timeout", 60000);
            try {
                if (C455620Hn3.LIZ(INetwork.class) == null) {
                    C462740HyX.LIZIZ("AppLinkResolver", "the INetwork is null so the request couldn't be sent !");
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                NetworkUtils networkUtils = C455700HnB.LIZ;
                C21724719tS c21724719tS = new C21724719tS(jCurrentTimeMillis, string, iOptInt, strRelease, c21728119u0, callBackForAppLink);
                networkUtils.getClass();
                INetwork iNetwork = (INetwork) C455620Hn3.LIZ(INetwork.class);
                if (iNetwork != null) {
                    try {
                        iNetwork.fetchScheme(strRelease, path, iOptInt, c21724719tS);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.dee.ut.net4", "fetchScheme", "java/lang/Throwable", ProfileManager.VERSION);
                        C462740HyX.LIZIZ("NetworkUtils", th.getMessage());
                    }
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ug.sd.dee.res42.AppLinkResolver", "doRequestForSchema", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("the network request occurs exception and the exception is : ");
                sb3.append(th2.getMessage());
                C462740HyX.LIZIZ("AppLinkResolver", StringBuilderCache.release(sb3));
            }
        }
    }

    public static int LIZLLL(int i, String str, String str2, String str3) {
        if (i >= 200 && i < 400) {
            if (i == 302) {
                if (TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && str2.startsWith(str3)) {
                    return 3;
                }
                return 1;
            }
            return i;
        }
        return 0;
    }
}
