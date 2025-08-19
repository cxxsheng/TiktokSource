package X;

import android.content.Context;
import android.os.Handler;
import com.bytedance.android.ad.sdk.api.thread.IAdThreadExecutorDepend;
import com.bytedance.android.ad.sdk.spi.BaseSdkServiceManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.coremedia.iso.boxes.FreeSpaceBox;
import com.ss.android.ad.splash.network.MiniSplashAdRequest;
import com.ss.android.ad.splash.task.MiniSplashAdTask$load$success$1;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import com.tt.miniapphost.ad.splash.SplashAdManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18Z1, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18Z1 implements InterfaceC496350JRu {
    public final Context LIZ;
    public final C18Z5 LIZIZ;
    public C18Z0 LIZJ;

    @Override // X.InterfaceC496350JRu
    public final void release(int i) throws JSONException {
        C18Z0 c18z0 = this.LIZJ;
        if (c18z0 != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!c18z0.g) {
                Handler handler = c18z0.getHandler();
                if (handler != null) {
                    QmiHandler.removeMessages2(handler, -1);
                }
                if (i == 1) {
                    C18YD c18yd = c18z0.a;
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("duration", jCurrentTimeMillis - c18z0.f);
                    C18XP.LIZ(c18yd, FreeSpaceBox.TYPE, jSONObject, jSONObject2);
                }
                C18YD c18yd2 = c18z0.a;
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("duration", jCurrentTimeMillis - c18z0.f);
                C18XP.LIZ(c18yd2, "show_break", jSONObject3, jSONObject4);
                C21344218Yb c21344218Yb = c18z0.c;
                if (c21344218Yb != null) {
                    c21344218Yb.destroy();
                }
            }
        }
    }

    public C18Z1(Context context, C18Z8 mDepend) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mDepend, "mDepend");
        this.LIZ = context;
        this.LIZIZ = mDepend;
    }

    public final void LIZ(SplashAdManager.AnonymousClass1 splashAdLoadCallback, SplashAdManager.AnonymousClass2 splashAdViewLifecycle) {
        Intrinsics.checkNotNullParameter(splashAdLoadCallback, "splashAdLoadCallback");
        Intrinsics.checkNotNullParameter(splashAdViewLifecycle, "splashAdViewLifecycle");
        final MiniSplashAdRequest miniSplashAdRequest = new MiniSplashAdRequest();
        final InterfaceC1095160eUp interfaceC1095160eUpLIZ = this.LIZIZ.LIZ();
        final MiniSplashAdTask$load$success$1 miniSplashAdTask$load$success$1 = new MiniSplashAdTask$load$success$1(splashAdLoadCallback, this, splashAdViewLifecycle);
        if (interfaceC1095160eUpLIZ != null) {
            final String strLIZIZ = interfaceC1095160eUpLIZ.LIZIZ();
            if (strLIZIZ.length() != 0) {
                final Ref.IntRef intRef = new Ref.IntRef();
                Runnable runnable = new Runnable() { // from class: X.18XE
                    /* JADX WARN: Removed duplicated region for block: B:30:0x00b7  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            r11 = this;
                            com.ss.android.ad.splash.network.MiniSplashAdRequest r9 = r1
                            kotlin.jvm.functions.Function2 r6 = r2
                            kotlin.jvm.internal.Ref$IntRef r7 = r3
                            java.lang.String r8 = r4
                            X.0eUp r3 = r5
                            java.lang.String r5 = "MiniSplashAdRequest#request"
                            java.lang.String r0 = "this$0"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                            java.lang.String r0 = "$callBack"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                            java.lang.String r0 = "$statusCode"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                            java.lang.String r0 = "$baseUrl"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                            java.util.List r10 = kotlin.collections.CollectionsKt.emptyList()
                            X.0qtY r2 = X.C1571770qtY.a     // Catch: java.lang.Throwable -> L9d
                            java.lang.Class<com.bytedance.android.ad.sdk.api.IAdNetworkDepend> r1 = com.bytedance.android.ad.sdk.api.IAdNetworkDepend.class
                            r0 = 2
                            r4 = 0
                            java.lang.Object r1 = com.bytedance.android.ad.sdk.spi.BaseSdkServiceManager.getService$default(r2, r1, r4, r0, r4)     // Catch: java.lang.Throwable -> L9d
                            com.bytedance.android.ad.sdk.api.IAdNetworkDepend r1 = (com.bytedance.android.ad.sdk.api.IAdNetworkDepend) r1     // Catch: java.lang.Throwable -> L9d
                            if (r1 == 0) goto L4f
                            java.lang.Class<com.bytedance.android.ad.sdk.api.IAdCommonApi> r0 = com.bytedance.android.ad.sdk.api.IAdCommonApi.class
                            java.lang.Object r2 = r1.LIZIZ(r0, r8)     // Catch: java.lang.Throwable -> L9d
                            com.bytedance.android.ad.sdk.api.IAdCommonApi r2 = (com.bytedance.android.ad.sdk.api.IAdCommonApi) r2     // Catch: java.lang.Throwable -> L9d
                        L3a:
                            java.util.HashMap r1 = r3.LIZ()     // Catch: java.lang.Throwable -> L9d
                            r3 = 0
                            if (r1 == 0) goto L51
                            boolean r0 = r1.isEmpty()     // Catch: java.lang.Throwable -> L9d
                            if (r0 != 0) goto L51
                            r9.getClass()     // Catch: java.lang.Throwable -> L9d
                            java.lang.String r8 = com.ss.android.ad.splash.network.MiniSplashAdRequest.LIZ(r8, r1)     // Catch: java.lang.Throwable -> L9d
                            goto L51
                        L4f:
                            r2 = r4
                            goto L3a
                        L51:
                            if (r2 == 0) goto L95
                            r0 = 1
                            com.bytedance.retrofit2.Call r0 = r2.doGet(r8, r4, r4, r0)     // Catch: java.lang.Throwable -> L9d
                            if (r0 == 0) goto L95
                            com.bytedance.retrofit2.SsResponse r2 = r0.execute()     // Catch: java.lang.Throwable -> L9d
                            if (r2 == 0) goto Lc9
                            int r0 = r2.code()     // Catch: java.lang.Throwable -> L9d
                            r7.element = r0     // Catch: java.lang.Throwable -> L9d
                            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L9d
                            java.lang.Object r0 = r2.body()     // Catch: java.lang.Throwable -> L9d
                            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L9d
                            r1.<init>(r0)     // Catch: java.lang.Throwable -> L9d
                            java.lang.String r0 = "data"
                            org.json.JSONObject r1 = r1.optJSONObject(r0)     // Catch: java.lang.Throwable -> L9d
                            if (r1 == 0) goto L7f
                            java.lang.String r0 = "splash"
                            org.json.JSONArray r4 = r1.optJSONArray(r0)     // Catch: java.lang.Throwable -> L9d
                        L7f:
                            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L9d
                            java.util.List r2 = X.C21342318Xi.LIZ(r4, r0, r3, r3)     // Catch: java.lang.Throwable -> L9d
                            java.lang.String r0 = "abParseJsonToSplashAdLis…  false\n                )"
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)     // Catch: java.lang.Throwable -> L9d
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L92
                            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L92
                            goto Lb1
                        L92:
                            r4 = move-exception
                            r10 = r2
                            goto L9e
                        L95:
                            com.ss.android.ad.splash.utils.SplashAdLogger r1 = com.ss.android.ad.splash.utils.SplashAdLogger.REQUEST     // Catch: java.lang.Throwable -> L9d
                            java.lang.String r0 = "call is empty"
                            r1.e(r5, r0)     // Catch: java.lang.Throwable -> L9d
                            return
                        L9d:
                            r4 = move-exception
                        L9e:
                            java.lang.String r3 = "c.s.a.ad.spl.n.MiniSplashAdRequest"
                            java.lang.String r2 = "request$lambda$2"
                            java.lang.String r1 = "java/lang/Throwable"
                            java.lang.String r0 = "1"
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
                            kotlin.Result.m1866constructorimpl(r0)
                            r2 = r10
                        Lb1:
                            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
                            if (r0 == 0) goto Lc0
                            com.ss.android.ad.splash.utils.SplashAdLogger r1 = com.ss.android.ad.splash.utils.SplashAdLogger.REQUEST
                            java.lang.String r0 = r0.getMessage()
                            r1.e(r5, r0)
                        Lc0:
                            int r0 = r7.element
                            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                            r6.invoke(r0, r2)
                        Lc9:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C18XE.run():void");
                    }
                };
                IAdThreadExecutorDepend iAdThreadExecutorDepend = (IAdThreadExecutorDepend) BaseSdkServiceManager.getService$default(C1571770qtY.a, IAdThreadExecutorDepend.class, null, 2, null);
                if (iAdThreadExecutorDepend != null) {
                    iAdThreadExecutorDepend.getNormalThreadExecutor().execute(runnable);
                    return;
                }
                SplashAdLogger.REQUEST.e("MiniSplashAdRequest#request", "threadExecutor is null");
            }
        }
        splashAdLoadCallback.onLoadFail(1);
    }
}
