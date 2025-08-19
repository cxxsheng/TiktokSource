package X;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.deeplink.IZlinkDepend;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.19tK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21723919tK {
    public final AtomicBoolean LIZ = new AtomicBoolean(true);

    public static Uri.Builder LIZIZ(Context context) {
        WindowManager windowManager;
        Display defaultDisplay;
        Uri.Builder builderBuildUpon = Uri.parse("https://zlink.toutiao.com/api/get_deeplink_data").buildUpon();
        IZlinkDepend iZlinkDependLIZ = C21721219st.LIZ();
        if (iZlinkDependLIZ != null) {
            builderBuildUpon.appendQueryParameter("aid", iZlinkDependLIZ.getAppId());
            String deviceId = iZlinkDependLIZ.getDeviceId();
            if (TextUtils.isEmpty(deviceId)) {
                deviceId = "";
            }
            builderBuildUpon.appendQueryParameter("did", deviceId);
        }
        builderBuildUpon.appendQueryParameter("os", "android");
        builderBuildUpon.appendQueryParameter("db", Build.BRAND);
        builderBuildUpon.appendQueryParameter("dm", Build.MODEL);
        if (context != null && (windowManager = (WindowManager) context.getSystemService("window")) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            int i = displayMetrics.widthPixels;
            int i2 = displayMetrics.heightPixels;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(i);
            builderBuildUpon.appendQueryParameter("sw", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            sb2.append(i2);
            builderBuildUpon.appendQueryParameter("sh", StringBuilderCache.release(sb2));
        }
        return builderBuildUpon;
    }

    public final void LIZ(final Context context, final String str) {
        if (!this.LIZ.compareAndSet(true, false)) {
            return;
        }
        List<WeakReference<InterfaceC21721119ss>> list = C21720919sq.LIZ;
        if (!C20341814bt.LIZIZ(context).optBoolean("deeplink_enable_device_print", true)) {
            return;
        }
        if (!C21722419t5.LIZ(context) && !C21722419t5.LIZ) {
            return;
        }
        C462750HyY.LIZ(new Runnable() { // from class: X.19tA
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:12:0x004d  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x0060  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x0081 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r13 = this;
                    java.lang.String r7 = ""
                    java.lang.String r4 = "scheme"
                    X.19tK r2 = r13.c
                    android.content.Context r0 = r2
                    java.lang.String r1 = r3
                    r2.getClass()
                    java.lang.String r10 = "1"
                    java.lang.String r9 = "c.b.ug.sd.dee.FingerPrintUtil"
                    long r2 = java.lang.System.currentTimeMillis()
                    r6 = 1
                    r8 = 0
                    r5 = 0
                    android.net.Uri$Builder r0 = X.C21723919tK.LIZIZ(r0)     // Catch: java.lang.Throwable -> L39
                    r0.appendQueryParameter(r4, r1)     // Catch: java.lang.Throwable -> L39
                    java.lang.String r11 = r0.toString()     // Catch: java.lang.Throwable -> L39
                    com.bytedance.ug.sdk.deeplink.utils.NetworkUtils r1 = X.C455700HnB.LIZ     // Catch: java.lang.Throwable -> L39
                    java.util.HashMap r0 = new java.util.HashMap     // Catch: java.lang.Throwable -> L39
                    r0.<init>()     // Catch: java.lang.Throwable -> L39
                    r1.getClass()     // Catch: java.lang.Throwable -> L39
                    java.lang.String r12 = com.bytedance.ug.sdk.deeplink.utils.NetworkUtils.LIZIZ(r11, r0)     // Catch: java.lang.Throwable -> L39
                    if (r12 != 0) goto L47
                    java.lang.String r0 = "request error, response is null"
                    X.C21721319su.LJ(r8, r2, r0)     // Catch: java.lang.Throwable -> L3c
                    goto L52
                L39:
                    r11 = move-exception
                    r12 = r5
                    goto L3d
                L3c:
                    r11 = move-exception
                L3d:
                    java.lang.String r1 = "requestDeepLinkData"
                    java.lang.String r0 = "java/lang/Throwable"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r11, r9, r1, r0, r10)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r11)
                L47:
                    boolean r0 = android.text.TextUtils.isEmpty(r12)
                    if (r0 == 0) goto L81
                    java.lang.String r0 = "response empty"
                    X.C21721319su.LJ(r8, r2, r0)
                L52:
                    r4 = r7
                L53:
                    X.19tK r1 = r13.c
                    java.lang.String r0 = r3
                    r1.getClass()
                    boolean r0 = android.text.TextUtils.isEmpty(r0)
                    if (r0 == 0) goto L7d
                    java.lang.Class<X.19tC> r0 = X.InterfaceC21723119tC.class
                    X.0ifo r0 = X.C21722819t9.LIZIZ(r0)
                    X.19tC r0 = (X.InterfaceC21723119tC) r0
                    if (r0 == 0) goto L7d
                    X.19u4 r0 = r0.LJFF()
                    if (r0 == 0) goto L7d
                    boolean r0 = r0.LIZIZ(r4)
                    if (r0 == 0) goto L7d
                    com.bytedance.ug.sdk.deeplink.UriType r0 = com.bytedance.ug.sdk.deeplink.UriType.DEVICE_PRINT
                    X.C21722719t8.LIZIZ = r0
                    X.C21721319su.LIZJ(r0, r4)
                L7d:
                    X.C21722019t1.LIZ(r5, r4, r7, r6)
                    return
                L81:
                    org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> Lac
                    r1.<init>(r12)     // Catch: org.json.JSONException -> Lac
                    java.lang.String r0 = "code"
                    int r0 = r1.optInt(r0)
                    if (r0 != 0) goto La2
                    java.lang.String r0 = "data"
                    org.json.JSONObject r0 = r1.optJSONObject(r0)
                    if (r0 != 0) goto L9d
                    r4 = r7
                L97:
                    java.lang.String r0 = "success"
                    X.C21721319su.LJ(r6, r2, r0)
                    goto L53
                L9d:
                    java.lang.String r4 = r0.optString(r4)
                    goto L97
                La2:
                    java.lang.String r0 = "message"
                    java.lang.String r0 = r1.optString(r0)
                    X.C21721319su.LJ(r8, r2, r0)
                    goto L52
                Lac:
                    r4 = move-exception
                    java.lang.String r1 = "org/json/JSONException"
                    java.lang.String r0 = "pares1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r9, r0, r1, r10)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
                    java.lang.String r0 = "response not json"
                    X.C21721319su.LJ(r8, r2, r0)
                    goto L52
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC21722919tA.run():void");
            }
        });
    }
}
