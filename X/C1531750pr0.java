package X;

import O.O;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.container.preload.LuckyCatPreLoadResult;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0pr0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1531750pr0 extends BaseBulletService implements InterfaceC1157760g7n {
    public C1531780pr3 a;
    public ConcurrentHashMap<String, C960910b0I> b = new ConcurrentHashMap<>();
    public final Object c = new Object();
    public boolean d;
    public final int e;

    @Override // com.bytedance.ug.sdk.service.IUgService
    public final String name() {
        return "LuckyCatPreloadService";
    }

    @Override // X.InterfaceC1157750g7m
    public final void LJJJ() {
        boolean zBooleanValue;
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        luckyCatSettingsManger.getClass();
        Object objLJIIJ = luckyCatSettingsManger.LJIIJ("common", "enable_preload");
        if (objLJIIJ instanceof Boolean) {
            zBooleanValue = ((Boolean) objLJIIJ).booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.d = zBooleanValue;
        if (zBooleanValue) {
            RunnableC436420GxB.LIZ(new RunnableC1017020cSn(this));
        }
    }

    public static Map LJJLIIJ() {
        Object objCreateFailure;
        boolean z;
        Long l;
        C1156280g5P c1156280g5P = C1156280g5P.b;
        String defaultGeckoKey = c1156280g5P.getDefaultGeckoKey();
        if (StringsKt__StringsKt.isBlank(defaultGeckoKey)) {
            LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
            if (luckyCatConfigManager.isDebug()) {
                defaultGeckoKey = "790726a9aad935da182d7f2de6d4140e";
            } else {
                defaultGeckoKey = "5732db7721bbec6f51a3dde6714837a2";
            }
        }
        if (TextUtils.isEmpty(defaultGeckoKey)) {
            return new LinkedHashMap();
        }
        try {
            LuckyCatConfigManager luckyCatConfigManager2 = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager2, "LuckyCatConfigManager.getInstance()");
            Context appContext = luckyCatConfigManager2.getAppContext();
            Intrinsics.checkExpressionValueIsNotNull(appContext, "LuckyCatConfigManager.getInstance().appContext");
            objCreateFailure = c1156280g5P.getGeckoBaseDir(appContext);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.ly.se.pre1.LuckyCatPreloadService", "getPreloadConfig", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = "";
        }
        String str = (String) objCreateFailure;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return new LinkedHashMap();
        }
        File file = new File(str);
        List<Pair<String, Long>> allLocalChannels = ResLoadUtils.getAllLocalChannels(file, defaultGeckoKey);
        if (allLocalChannels != null && allLocalChannels.size() != 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Pair<String, Long> pair : allLocalChannels) {
                if (pair != null) {
                    String channel = (String) pair.first;
                    if (!TextUtils.isEmpty(channel) && (l = (Long) pair.second) != null) {
                        long jLongValue = l.longValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("channel : ");
                        sb.append(channel);
                        sb.append("last version : ");
                        sb.append(jLongValue);
                        StringBuilderCache.release(sb);
                        String channelPath = ResLoadUtils.getChannelPath(file, defaultGeckoKey, channel, jLongValue);
                        if (TextUtils.isEmpty(channelPath)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("channel path is null! channel ");
                            sb2.append(channel);
                            StringBuilderCache.release(sb2);
                        } else {
                            File file2 = new File(channelPath, "Preload.json");
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("preload config : ");
                            sb3.append(file2.getAbsolutePath());
                            sb3.append(" exists : ");
                            sb3.append(file2.exists());
                            StringBuilderCache.release(sb3);
                            if (file2.exists()) {
                                Intrinsics.checkExpressionValueIsNotNull(channel, "channel");
                                String absolutePath = file2.getAbsolutePath();
                                Intrinsics.checkExpressionValueIsNotNull(absolutePath, "prefetchConfigFile.absolutePath");
                                linkedHashMap.put(channel, absolutePath);
                            }
                        }
                    }
                }
            }
            return linkedHashMap;
        }
        return new LinkedHashMap();
    }

    public C1531750pr0(Application application) {
        boolean zBooleanValue;
        this.e = 20;
        application.registerComponentCallbacks(new ComponentCallbacks() { // from class: X.0pr5
            @Override // android.content.ComponentCallbacks
            public final void onConfigurationChanged(Configuration configuration) {
            }

            @Override // android.content.ComponentCallbacks
            public final void onLowMemory() {
                C1531780pr3 c1531780pr3 = this.a.a;
                if (c1531780pr3 != null) {
                    synchronized (c1531780pr3) {
                        C1531790pr4 c1531790pr4 = c1531780pr3.LIZ;
                        if (c1531790pr4 != null) {
                            c1531790pr4.evictAll();
                        }
                    }
                }
            }
        });
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        luckyCatSettingsManger.getClass();
        Object objLJIIJ = luckyCatSettingsManger.LJIIJ("common", "enable_preload");
        if (objLJIIJ instanceof Boolean) {
            zBooleanValue = ((Boolean) objLJIIJ).booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.d = zBooleanValue;
        Object objLJIIJ2 = luckyCatSettingsManger.LJIIJ("common", "max_memory_cache");
        int iIntValue = objLJIIJ2 instanceof Integer ? ((Integer) objLJIIJ2).intValue() : 0;
        this.e = iIntValue;
        if (iIntValue <= 0) {
            this.e = 20;
        }
        if (this.d) {
            RunnableC436420GxB.LIZ(new RunnableC1017020cSn(this));
        }
    }

    @Override // X.InterfaceC1157750g7m
    public final CloseableReference LIZJ(String str) {
        Integer numValueOf;
        InterfaceC1531840pr9 interfaceC1531840pr9;
        InterfaceC1531840pr9 interfaceC1531840pr92;
        CloseableReference<Bitmap> closeableReference;
        CloseableReference<Bitmap> closeableReference2;
        C1531790pr4 c1531790pr4;
        int size;
        synchronized (this.c) {
            CloseableReference<Bitmap> closeableReference3 = null;
            if (!this.d) {
                return null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cache size : ");
            C1531780pr3 c1531780pr3 = this.a;
            if (c1531780pr3 != null) {
                C1531790pr4 c1531790pr42 = c1531780pr3.LIZ;
                if (c1531790pr42 != null) {
                    size = c1531790pr42.size();
                } else {
                    size = 0;
                }
                numValueOf = Integer.valueOf(size);
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(" url : ");
            sb.append(str);
            StringBuilderCache.release(sb);
            C1531780pr3 c1531780pr32 = this.a;
            if (c1531780pr32 != null && (c1531790pr4 = c1531780pr32.LIZ) != null) {
                interfaceC1531840pr9 = c1531790pr4.get(str);
            } else {
                interfaceC1531840pr9 = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("value image : ");
            if (!(interfaceC1531840pr9 instanceof C1531810pr6)) {
                interfaceC1531840pr92 = null;
            } else {
                interfaceC1531840pr92 = interfaceC1531840pr9;
            }
            C1531810pr6 c1531810pr6 = (C1531810pr6) interfaceC1531840pr92;
            if (c1531810pr6 != null) {
                closeableReference = c1531810pr6.LIZ;
            } else {
                closeableReference = null;
            }
            sb2.append(closeableReference);
            StringBuilderCache.release(sb2);
            if ((interfaceC1531840pr9 instanceof C1531810pr6) && (closeableReference2 = ((C1531810pr6) interfaceC1531840pr9).LIZ) != null && closeableReference2.get() != null) {
                LJJLJ(str, true);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("get cache image success from PreloadService, url is ");
                sb3.append(str);
                StringBuilderCache.release(sb3);
                closeableReference3 = ((C1531810pr6) interfaceC1531840pr9).LIZ;
            } else {
                LJJLJ(str, false);
            }
            return closeableReference3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIL(final X.C962010b24 r9) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1531750pr0.LJJLIL(X.0b24):void");
    }

    public static String LJJLIIIJLLLLLLLZ(String str, List list) {
        boolean z;
        boolean z2;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (str2 == null || StringsKt__StringsKt.isBlank(str2)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    new StringBuilder();
                    Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(O.C(str2, "/(([^/]+)/([^?]*))")).matcher(str);
                    matcher.groupCount();
                    if (matcher.find() && matcher.groupCount() == 3) {
                        return matcher.group(2);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.ly.se.pre1.LuckyCatPreloadService", "gcha2", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003f, code lost:
    
        if (r1 == null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
    
        r3 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLJ(java.lang.String r14, boolean r15) throws org.json.JSONException {
        /*
            r13 = this;
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0b0I> r0 = r13.b
            java.util.Set r1 = r0.entrySet()
            java.lang.String r0 = "mPreloadConfigs.entries"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            java.util.Iterator r4 = r1.iterator()
        Lf:
            r3 = 0
        L10:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L43
            java.lang.Object r0 = r4.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getValue()
            X.0b0I r0 = (X.C960910b0I) r0
            java.util.List<X.0b24> r0 = r0.LIZ
            if (r0 == 0) goto Lf
            java.util.Iterator r2 = r0.iterator()
        L2a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lf
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.0b24 r0 = (X.C962010b24) r0
            java.lang.String r0 = r0.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r14)
            if (r0 == 0) goto L2a
            if (r1 == 0) goto Lf
            r3 = 1
            goto L10
        L43:
            com.bytedance.ies.bullet.service.base.impl.ServiceCenter$Companion r0 = com.bytedance.ies.bullet.service.base.impl.ServiceCenter.Companion
            com.bytedance.ies.bullet.service.base.api.IServiceCenter r2 = r0.instance()
            java.lang.String r1 = "luckycat"
            java.lang.Class<com.bytedance.ies.bullet.service.base.IMonitorReportService> r0 = com.bytedance.ies.bullet.service.base.IMonitorReportService.class
            com.bytedance.ies.bullet.service.base.api.IBulletService r2 = r2.get(r1, r0)
            com.bytedance.ies.bullet.service.base.IMonitorReportService r2 = (com.bytedance.ies.bullet.service.base.IMonitorReportService) r2
            if (r2 != 0) goto L56
            return
        L56:
            com.bytedance.ies.bullet.service.base.ReportInfo r4 = new com.bytedance.ies.bullet.service.base.ReportInfo
            java.lang.String r5 = "ug_sdk_luckycat_lynx_preload"
            r6 = 0
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            r7 = r6
            r8 = r6
            r9 = r6
            r11 = r6
            r12 = r6
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            r4.setUrl(r14)
            java.lang.String r0 = "lynx"
            r4.setPlatform(r0)
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r0 = "res_config"
            r1.put(r0, r3)
            java.lang.String r0 = "res_memory"
            r1.put(r0, r15)
            r4.setCategory(r1)
            r2.report(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1531750pr0.LJJLJ(java.lang.String, boolean):void");
    }

    @Override // X.InterfaceC1157750g7m
    public final void LJJIJIL(final String str, final C1157780g7p c1157780g7p, Function2<? super Boolean, ? super LuckyCatPreLoadResult, Unit> function2) {
        if (!this.d) {
            return;
        }
        if (this.a == null) {
            this.a = new C1531780pr3(this.e * 1048576);
        }
        if (TextUtils.isEmpty(str)) {
            if (function2 != null) {
                function2.invoke(Boolean.FALSE, LuckyCatPreLoadResult.ERR_NOT_SCHEMA_SERVICE);
                return;
            }
            return;
        }
        ConcurrentHashMap<String, C960910b0I> concurrentHashMap = this.b;
        if (concurrentHashMap != null && !concurrentHashMap.isEmpty()) {
            RunnableC436420GxB.LIZ(new Runnable() { // from class: X.0pr2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    List<String> arrayList;
                    List<C962010b24> list;
                    synchronized (this.a.c) {
                        C1531780pr3 c1531780pr3 = this.a.a;
                        if (c1531780pr3 != null) {
                            c1531780pr3.LIZ();
                        }
                        C1531750pr0 c1531750pr0 = this.a;
                        String queryParameter = str;
                        c1531750pr0.getClass();
                        if (TextUtils.isEmpty(queryParameter) || (!StringsKt__StringsJVMKt.startsWith$default(queryParameter, "http://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(queryParameter, "https://", false, 2, null))) {
                            Uri uri = Uri.parse(queryParameter);
                            queryParameter = uri.getQueryParameter("url");
                            if (TextUtils.isEmpty(queryParameter)) {
                                queryParameter = uri.getQueryParameter("surl");
                            }
                        }
                        if (queryParameter != null && !StringsKt__StringsKt.isBlank(queryParameter)) {
                            C1156270g5O defaultGeckoConfigInfo = C1156280g5P.b.getDefaultGeckoConfigInfo();
                            if (defaultGeckoConfigInfo == null || (arrayList = defaultGeckoConfigInfo.LJI()) == null) {
                                arrayList = new ArrayList<>();
                            }
                            this.a.getClass();
                            String strLJJLIIIJLLLLLLLZ = C1531750pr0.LJJLIIIJLLLLLLLZ(queryParameter, arrayList);
                            if (strLJJLIIIJLLLLLLLZ != null && !StringsKt__StringsKt.isBlank(strLJJLIIIJLLLLLLLZ)) {
                                if (!this.a.b.containsKey(strLJJLIIIJLLLLLLLZ)) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("not contains channel ");
                                    sb.append(strLJJLIIIJLLLLLLLZ);
                                    StringBuilderCache.release(sb);
                                    return;
                                }
                                this.a.getClass();
                                boolean zHasBeenInitialized = Fresco.hasBeenInitialized();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("is fresco init : ");
                                sb2.append(zHasBeenInitialized);
                                StringBuilderCache.release(sb2);
                                if (!zHasBeenInitialized) {
                                    return;
                                }
                                C960910b0I c960910b0I = this.a.b.get(strLJJLIIIJLLLLLLLZ);
                                if (c960910b0I != null && (list = c960910b0I.LIZ) != null) {
                                    for (C962010b24 c962010b24 : list) {
                                        int i = c962010b24.LIZIZ;
                                        getClass();
                                        if (i >= 1) {
                                            this.a.LJJLIL(c962010b24);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            });
        } else if (function2 != null) {
            function2.invoke(Boolean.FALSE, LuckyCatPreLoadResult.ERR_CONFIG_EMPTY);
        }
    }
}
