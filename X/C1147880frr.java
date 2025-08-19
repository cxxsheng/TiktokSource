package X;

import X.C1147880frr;
import android.app.Application;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.MaxSizeList;
import com.bytedance.android.ug.gecko.GeckoClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.ForestConfig;
import com.bytedance.forest.model.GeckoConfig;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.utils.MainThreadExecutor;
import com.bytedance.forest.utils.ThreadUtils;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.language.RegionHelper;
import java.io.File;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0frr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1147880frr {
    public static final MaxSizeList<String> LIZ = new MaxSizeList<>(100);

    public static String LIZ(String channel, String bundle) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C1565560qjX.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/");
        sb.append("dylite/ug/localres/");
        sb.append(channel);
        sb.append('/');
        sb.append(bundle);
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZIZ(String channel, String bundle, GeckoClient geckoClient) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(geckoClient, "geckoClient");
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (!(applicationContext instanceof Application)) {
            applicationContext = null;
        }
        if (applicationContext == null) {
            return false;
        }
        int i = C1147810frk.LIZ[geckoClient.ordinal()];
        if (i != 1) {
            if (i == 2) {
                C1565560qjX.LIZ();
                str = "5732db7721bbec6f51a3dde6714837a2";
                str2 = "luckycat_gecko_root_dir";
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            C1565560qjX.LIZIZ();
            str = C1565560qjX.LIZ;
            str2 = "offlineX";
        }
        String channelPath = ResLoadUtils.getChannelPath(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext), str2), str, channel);
        if (channelPath == null || !new File(channelPath).exists()) {
            return false;
        }
        return new File(channelPath, bundle).exists();
    }

    public static void LIZJ(final String channel, final String bundle, final String cdnUrl, GeckoClient geckoClient, final Function2 callback, int i) {
        final boolean z;
        Forest forest;
        String str;
        String str2;
        boolean z2;
        AppContextManager appContextManager;
        long appId;
        String bussinessVersionName;
        String serverDeviceId;
        String currentRegionCode;
        Application application;
        Forest forest2;
        GeckoClient geckoClient2 = geckoClient;
        if ((i & 8) != 0) {
            geckoClient2 = GeckoClient.DY;
        }
        if ((i & 16) != 0) {
            z = true;
        } else {
            z = false;
        }
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(cdnUrl, "cdnUrl");
        Intrinsics.checkNotNullParameter(geckoClient2, "geckoClient");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("channel", channel);
        eventMapBuilderNewBuilder.appendParam("bundle", bundle);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("lite_gecko_res_load_start", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.gecko.event.ResLoadEvent", "com.bytedance.android.ug.gecko.event.ResLoadEvent", "reportLoadStart", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
        int[] iArr = C1147820frl.LIZ;
        int i2 = iArr[geckoClient2.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                forest = C1147870frq.LIZIZ;
                C1565560qjX.LIZ();
                str = "5732db7721bbec6f51a3dde6714837a2";
                str2 = "luckycat_gecko_root_dir";
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            forest = C1147870frq.LIZ;
            C1565560qjX.LIZIZ();
            str = C1565560qjX.LIZ;
            str2 = "offlineX";
        }
        if (forest == null) {
            try {
                appContextManager = AppContextManager.INSTANCE;
                appId = appContextManager.getAppId();
                bussinessVersionName = appContextManager.getBussinessVersionName();
                serverDeviceId = TeaAgent.getServerDeviceId();
                Intrinsics.checkNotNullExpressionValue(serverDeviceId, "getServerDeviceId(...)");
                currentRegionCode = RegionHelper.getCurrentRegionCode();
                Intrinsics.checkNotNullExpressionValue(currentRegionCode, "getCurrentRegionCode(...)");
                z2 = false;
            } catch (Throwable th) {
                th = th;
                z2 = false;
            }
            try {
                ForestConfig forestConfig = new ForestConfig("gecko.zijieapi.com", new GeckoConfig(appId, str, str2, bussinessVersionName, serverDeviceId, currentRegionCode, true), null, 4, null);
                Context applicationContext = appContextManager.getApplicationContext();
                if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
                    forest2 = new Forest(application, forestConfig);
                    int i3 = iArr[geckoClient2.ordinal()];
                    if (i3 != 1) {
                        if (i3 == 2) {
                            C1147870frq.LIZIZ = forest;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        C1147870frq.LIZ = forest;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                CatcherTrace.reportThrowable(th, "c.b.a.ug.ge.loa.res62", "gorinfor5cli", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Result.m1869exceptionOrNullimpl(objCreateFailure);
                C0XDN.LIZ(channel, bundle, "forest create Failed");
                callback.invoke(z2, -1);
            }
            C0XDN.LIZ(channel, bundle, "forest create Failed");
            callback.invoke(z2, -1);
        }
        z2 = false;
        forest2 = forest;
        if (forest2 != null) {
            MainThreadExecutor mainThreadExecutor = ThreadUtils.LIZ;
            final Forest forest3 = forest2;
            ThreadUtils.LIZIZ(new Function0<Unit>() { // from class: com.bytedance.android.ug.gecko.loader.ResLoader$loadAsync$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Forest forest4 = forest3;
                    String str3 = cdnUrl;
                    MaxSizeList<String> maxSizeList = C1147880frr.LIZ;
                    String str4 = channel;
                    String str5 = bundle;
                    RequestParams requestParams = new RequestParams(null, 1, null);
                    requestParams.setDisableBuiltin(true);
                    requestParams.setLoadRetryTimes(3);
                    requestParams.LJIILIIL = false;
                    requestParams.setChannel(str4);
                    requestParams.setBundle(str5);
                    final long j = jCurrentTimeMillis;
                    final String str6 = channel;
                    final String str7 = bundle;
                    final boolean z3 = z;
                    final Function2<String, Integer, Unit> function2 = callback;
                    forest4.fetchResourceAsync(str3, requestParams, new Function1<Response, Unit>() { // from class: com.bytedance.android.ug.gecko.loader.ResLoader$loadAsync$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        /* JADX WARN: Removed duplicated region for block: B:23:0x00d1  */
                        /* JADX WARN: Removed duplicated region for block: B:9:0x0059  */
                        @Override // kotlin.jvm.functions.Function1
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.bytedance.forest.model.Response r18) {
                            /*
                                r17 = this;
                                r4 = r18
                                com.bytedance.forest.model.Response r4 = (com.bytedance.forest.model.Response) r4
                                java.lang.String r0 = "it"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                                java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                                r3 = r17
                                long r0 = r2
                                r2.append(r0)
                                r1 = 45
                                r2.append(r1)
                                java.lang.String r0 = r4
                                r2.append(r0)
                                r2.append(r1)
                                java.lang.String r0 = r5
                                r2.append(r0)
                                java.lang.String r7 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                                boolean r0 = r6
                                if (r0 == 0) goto L59
                                com.bytedance.android.ug.MaxSizeList<java.lang.String> r0 = X.C1147880frr.LIZ     // Catch: java.lang.Exception -> L4d
                                boolean r0 = r0.contains(r7)     // Catch: java.lang.Exception -> L4d
                                if (r0 == 0) goto L59
                                java.lang.String r2 = "ResLoader"
                                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L4d
                                java.lang.String r0 = "cacheEventList.contains(cacheEventKey) "
                                r1.append(r0)     // Catch: java.lang.Exception -> L4d
                                r1.append(r7)     // Catch: java.lang.Exception -> L4d
                                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L4d
                                com.ss.android.agilelogger.ALog.i(r2, r0)     // Catch: java.lang.Exception -> L4d
                                goto Lcc
                            L4d:
                                r6 = move-exception
                                java.lang.String r5 = "c.b.a.ug.ge.loa.ResLoader$loadAsync$1$1"
                                java.lang.String r2 = "inv1"
                                java.lang.String r1 = "java/lang/Exception"
                                java.lang.String r0 = "1"
                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r5, r2, r1, r0)
                            L59:
                                com.bytedance.android.ug.MaxSizeList<java.lang.String> r0 = X.C1147880frr.LIZ
                                r0.add(r7)
                                boolean r0 = r4.isSucceed()
                                if (r0 == 0) goto Ld1
                                com.bytedance.forest.model.ResourceFrom r0 = r4.getFrom()
                                r5 = -1
                                if (r0 == 0) goto L7a
                                int[] r1 = X.C1148010fs4.LIZ
                                int r0 = r0.ordinal()
                                r2 = r1[r0]
                                r1 = 2
                                r0 = 1
                                if (r2 == r0) goto Lcf
                                if (r2 != r1) goto L7a
                                r5 = 1
                            L7a:
                                java.lang.String r0 = r4.getFilePath()
                                boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r0)
                                if (r0 == 0) goto Ld1
                                java.lang.String r9 = r4
                                java.lang.String r8 = r5
                                long r0 = java.lang.System.currentTimeMillis()
                                long r6 = r2
                                long r0 = r0 - r6
                                java.lang.String r7 = "channel"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r7)
                                java.lang.String r2 = "bundle"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r2)
                                java.lang.String r10 = "lite_gecko_res_load_success"
                                com.ss.android.ugc.aweme.app.event.EventMapBuilder r6 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
                                r6.appendParam(r7, r9)
                                r6.appendParam(r2, r8)
                                java.lang.String r2 = "from"
                                r6.appendParam(r2, r5)
                                java.lang.String r2 = "duration"
                                r6.appendParam(r2, r0)
                                java.util.Map r11 = r6.builder()
                                java.lang.String r12 = "com.bytedance.android.ug.gecko.event.ResLoadEvent"
                                java.lang.String r13 = "com.bytedance.android.ug.gecko.event.ResLoadEvent"
                                java.lang.String r14 = "reportLoadSuccess"
                                java.lang.String r15 = "(Ljava/lang/String;Ljava/lang/String;IJ)V"
                                java.lang.String r16 = "0"
                                com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r10, r11, r12, r13, r14, r15, r16)
                                com.bytedance.forest.utils.MainThreadExecutor r0 = com.bytedance.forest.utils.ThreadUtils.LIZ
                                X.0fs3 r1 = new X.0fs3
                                kotlin.jvm.functions.Function2<java.lang.String, java.lang.Integer, kotlin.Unit> r0 = r7
                                r1.<init>()
                                com.bytedance.forest.utils.ThreadUtils.LIZLLL(r1)
                            Lcc:
                                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                return r0
                            Lcf:
                                r5 = 2
                                goto L7a
                            Ld1:
                                java.lang.String r2 = r4
                                java.lang.String r1 = r5
                                com.bytedance.forest.model.ErrorInfo r0 = r4.getErrorInfo()
                                java.lang.String r0 = r0.toString()
                                X.C0XDN.LIZ(r2, r1, r0)
                                com.bytedance.forest.utils.MainThreadExecutor r0 = com.bytedance.forest.utils.ThreadUtils.LIZ
                                X.01U3 r1 = new X.01U3
                                kotlin.jvm.functions.Function2<java.lang.String, java.lang.Integer, kotlin.Unit> r0 = r7
                                r1.<init>()
                                com.bytedance.forest.utils.ThreadUtils.LIZLLL(r1)
                                goto Lcc
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.gecko.loader.ResLoader$loadAsync$1.AnonymousClass1.invoke(java.lang.Object):java.lang.Object");
                        }
                    });
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        C0XDN.LIZ(channel, bundle, "forest create Failed");
        callback.invoke(z2, -1);
    }
}
