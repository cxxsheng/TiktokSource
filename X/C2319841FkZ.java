package X;

import Y.ACallableS229S0000000_50;
import Y.AObjectS140S0000000_50;
import android.app.Application;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Looper;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.bytehook.ByteHook;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginInternalExperiment;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginSoLoadExperiment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.core.PluginClassLoader;
import com.bytedance.mira.helper.NativeLibHelper;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.mira.plugin.Plugin;
import com.bytedance.mira.plugin.PluginLoader;
import com.bytedance.mira.plugin.core.func.soloader.SoLoader;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.shadowhook.ShadowHook;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.plugin.autodownload.v2.control.FetchPluginsConfigTask;
import com.ss.android.ugc.aweme.plugin.autodownload.v2.control.PluginPreInstall;
import com.ss.android.ugc.aweme.plugin.autodownload.v2.control.UpdatePluginTask;
import com.ss.android.ugc.aweme.plugin.common.util.PluginLogger;
import com.ss.android.ugc.aweme.plugin.mira.AwemeMorpheusAdapter;
import com.ss.android.ugc.aweme.plugin.mira.HandleHostOverridePluginListener;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FkZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2319841FkZ {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;
    public static final CountDownLatch LIZJ = new CountDownLatch(1);

    public static boolean LJ() {
        if (LIZ && LIZIZ) {
            return true;
        }
        return false;
    }

    public static SoLoader.Config LIZIZ() {
        SoLoader.ConfigBuilder configBuilder = new SoLoader.ConfigBuilder();
        configBuilder.setDebug(false);
        configBuilder.setEnableOptNativeToJavaPluginCheck(C385001Uv.LJ("ab_repo_cold_boot").LIZ("plugin_so_loader_anr_controller", "com/ss/android/ugc/aweme/plugin/experiment/SoloaderANROpt", "ExpMira", true));
        configBuilder.setEnableOptDeepCheck(C385001Uv.LJ("ab_repo_cold_boot").LIZ("plugin_so_loader_anr_controller_2", "com/ss/android/ugc/aweme/plugin/experiment/SoloaderANROpt2", "ExpMira", false));
        configBuilder.setHostPackageName(AppContextManager.INSTANCE.getApplicationContext().getPackageName());
        configBuilder.setClassloaderGet(new SoLoader.IPluginGetClassloader() { // from class: X.0Hst
            @Override // com.bytedance.mira.plugin.core.func.soloader.SoLoader.IPluginGetClassloader
            public final ClassLoader getClassLoader(String str) {
                if (AppContextManager.INSTANCE.getApplicationContext().getPackageName().equals(str)) {
                    return AppContextManager.class.getClassLoader();
                }
                PluginClassLoader pluginClassLoader = PluginLoader.sCachedPluginClassLoader.get(str);
                if (!(pluginClassLoader instanceof PluginClassLoader)) {
                    return pluginClassLoader;
                }
                return pluginClassLoader.getInnerClassloader();
            }
        });
        configBuilder.setAction(new SoLoader.IPluginAction() { // from class: X.1FkJ
            @Override // com.bytedance.mira.plugin.core.func.soloader.SoLoader.IPluginAction
            public final boolean checkPluginReady(String[] strArr) {
                if (strArr != null && strArr.length != 0) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = null;
                    ArrayList arrayList3 = null;
                    for (String str : strArr) {
                        if (str != null && !C2319651FkG.LJ(str) && !C2319651FkG.LJFF(str)) {
                            if (C2319651FkG.LIZLLL(str)) {
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                }
                                arrayList3.add(str);
                            } else {
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                }
                                arrayList2.add(str);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("pkg: ");
                                sb.append(str);
                                sb.append(", isNotPlugin: ");
                                sb.append(C2319651FkG.LJ(str));
                                sb.append(", isMiraInited: ");
                                sb.append(C2319841FkZ.LJ());
                                sb.append(", isPluginAnrOpt: ");
                                sb.append(C01RL.LIZ());
                                sb.append(", isPluginInstallControl: ");
                                sb.append(ABManager.getInstance().getBooleanValue(true, "plugin_is_install_framework_init_controller", 31744, true));
                                arrayList.add(StringBuilderCache.release(sb));
                            }
                        }
                    }
                    if (arrayList2 != null) {
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = arrayList.iterator();
                        if (it.hasNext()) {
                            while (true) {
                                sb2.append((CharSequence) it.next());
                                if (!it.hasNext()) {
                                    break;
                                }
                                sb2.append((CharSequence) "\n");
                            }
                        }
                        String string = sb2.toString();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("目标so需要插件");
                        sb3.append(arrayList2);
                        sb3.append("，而这些插件尚未安装，因此无法加载so! \n");
                        sb3.append(string);
                        throw new UnsatisfiedLinkError(StringBuilderCache.release(sb3));
                    }
                    if (arrayList3 != null) {
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            String str2 = (String) it2.next();
                            if (ServiceManagerExt.isToolsPluginAndInitStarted(str2)) {
                                for (String str3 : C2319651FkG.LJI(str2)) {
                                    if (C457880Hqh.LIZ(str3) && !Mira.LIZIZ(str3)) {
                                        Mira.loadPlugin(str3);
                                    }
                                }
                            } else {
                                Mira.loadPlugin(str2);
                            }
                        }
                    }
                }
                return true;
            }
        });
        HashMap<String, String> map = C446201hh.LIZ;
        configBuilder.setPkgToSoListMap(C446201hh.LIZJ);
        configBuilder.setSoLinkedMap(C446201hh.LIZLLL);
        configBuilder.setSoToNeedLoadPkgMap(C446201hh.LIZIZ);
        configBuilder.setStateListener(new SoLoader.IStateListener() { // from class: X.1FkM
            /* JADX WARN: Removed duplicated region for block: B:18:0x00b0  */
            @Override // com.bytedance.mira.plugin.core.func.soloader.SoLoader.IStateListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onStateChanged(java.lang.String r8, java.lang.String r9, int r10, java.lang.Throwable r11) throws org.json.JSONException {
                /*
                    r7 = this;
                    org.json.JSONObject r4 = new org.json.JSONObject     // Catch: org.json.JSONException -> Lc6
                    r4.<init>()     // Catch: org.json.JSONException -> Lc6
                    java.lang.String r0 = "so_name"
                    r4.putOpt(r0, r8)     // Catch: org.json.JSONException -> Lc6
                    java.lang.String r0 = "name"
                    r4.putOpt(r0, r9)     // Catch: org.json.JSONException -> Lc6
                    java.lang.String r1 = "status"
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r10)     // Catch: org.json.JSONException -> Lc6
                    r4.putOpt(r1, r0)     // Catch: org.json.JSONException -> Lc6
                    r3 = 0
                    r6 = -1
                    if (r9 == 0) goto L1d
                    goto L1f
                L1d:
                    r2 = -1
                    goto L78
                L1f:
                    X.1Fk4 r0 = X.C2319531Fk4.LIZIZ     // Catch: org.json.JSONException -> Lc6
                    if (r0 == 0) goto Lb0
                    X.1Fk4 r0 = X.C2319531Fk4.LIZ()     // Catch: org.json.JSONException -> Lc6
                    r0.getClass()     // Catch: org.json.JSONException -> Lc6
                    java.util.Map<java.lang.String, X.1Fk3> r0 = X.C2319531Fk4.LIZLLL     // Catch: org.json.JSONException -> Lc6
                    java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0     // Catch: org.json.JSONException -> Lc6
                    java.lang.Object r0 = r0.get(r9)     // Catch: org.json.JSONException -> Lc6
                    X.1Fk3 r0 = (X.C2319521Fk3) r0     // Catch: org.json.JSONException -> Lc6
                    if (r0 == 0) goto Lb0
                    int r6 = r0.LIZ     // Catch: org.json.JSONException -> Lc6
                    int r2 = r0.LIZJ     // Catch: org.json.JSONException -> Lc6
                    int r3 = r0.LJI     // Catch: org.json.JSONException -> Lc6
                L3c:
                    X.0Hqu r0 = X.C458010Hqu.LIZIZ()     // Catch: org.json.JSONException -> Lc6
                    java.util.List r0 = r0.LJI()     // Catch: org.json.JSONException -> Lc6
                    java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: org.json.JSONException -> Lc6
                    java.util.Iterator r1 = r0.iterator()     // Catch: org.json.JSONException -> Lc6
                L4a:
                    boolean r0 = r1.hasNext()     // Catch: org.json.JSONException -> Lc6
                    if (r0 == 0) goto L78
                    java.lang.Object r5 = r1.next()     // Catch: org.json.JSONException -> Lc6
                    com.bytedance.mira.plugin.Plugin r5 = (com.bytedance.mira.plugin.Plugin) r5     // Catch: org.json.JSONException -> Lc6
                    java.lang.String r0 = r5.a     // Catch: org.json.JSONException -> Lc6
                    boolean r0 = android.text.TextUtils.equals(r0, r9)     // Catch: org.json.JSONException -> Lc6
                    if (r0 == 0) goto L4a
                    java.lang.String r1 = "already_load"
                    boolean r0 = r5.LJIILJJIL()     // Catch: org.json.JSONException -> Lc6
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: org.json.JSONException -> Lc6
                    r4.putOpt(r1, r0)     // Catch: org.json.JSONException -> Lc6
                    java.lang.String r1 = "already_install"
                    boolean r0 = r5.LJIILL()     // Catch: org.json.JSONException -> Lc6
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: org.json.JSONException -> Lc6
                    r4.putOpt(r1, r0)     // Catch: org.json.JSONException -> Lc6
                L78:
                    java.lang.String r1 = "version_code"
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r6)     // Catch: org.json.JSONException -> Lc6
                    r4.putOpt(r1, r0)     // Catch: org.json.JSONException -> Lc6
                    java.lang.String r1 = "initial_status"
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r3)     // Catch: org.json.JSONException -> Lc6
                    r4.putOpt(r1, r0)     // Catch: org.json.JSONException -> Lc6
                    java.lang.String r1 = "previous_version_code"
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r2)     // Catch: org.json.JSONException -> Lc6
                    r4.putOpt(r1, r0)     // Catch: org.json.JSONException -> Lc6
                    long r5 = java.lang.System.currentTimeMillis()     // Catch: org.json.JSONException -> Lc6
                    X.0imc r0 = X.C997103oM.LIZ     // Catch: org.json.JSONException -> Lc6
                    long r0 = r0.LJIIIIZZ     // Catch: org.json.JSONException -> Lc6
                    long r2 = r5 - r0
                    java.lang.String r1 = "launch_duration"
                    java.lang.Long r0 = java.lang.Long.valueOf(r2)     // Catch: org.json.JSONException -> Lc6
                    r4.putOpt(r1, r0)     // Catch: org.json.JSONException -> Lc6
                    java.lang.String r1 = "timestamp"
                    java.lang.Long r0 = java.lang.Long.valueOf(r5)     // Catch: org.json.JSONException -> Lc6
                    r4.putOpt(r1, r0)     // Catch: org.json.JSONException -> Lc6
                    goto Lb2
                Lb0:
                    r2 = -1
                    goto L3c
                Lb2:
                    r0 = 62000(0xf230, float:8.688E-41)
                    if (r10 <= r0) goto Lc0
                    java.lang.String r1 = "error_msg"
                    java.lang.String r0 = X.C460280HuZ.LIZ(r11)     // Catch: org.json.JSONException -> Lc6
                    r4.putOpt(r1, r0)     // Catch: org.json.JSONException -> Lc6
                Lc0:
                    java.lang.String r0 = "mira_so_state_change"
                    X.C2319721FkN.LJII(r0, r9, r4)     // Catch: org.json.JSONException -> Lc6
                    return
                Lc6:
                    r4 = move-exception
                    java.lang.String r3 = "org/json/JSONException"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.s.a.u.aw.plu.uti.PluginLogger"
                    java.lang.String r0 = "reportPluginSoStateChange"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2319711FkM.onStateChanged(java.lang.String, java.lang.String, int, java.lang.Throwable):void");
            }
        });
        configBuilder.setLogImpl(new SoLoader.ILog() { // from class: X.1Fkh
            @Override // com.bytedance.mira.plugin.core.func.soloader.SoLoader.ILog
            public final void d(String str, String str2) {
                PluginLogger.LIZLLL(str, str2);
            }

            @Override // com.bytedance.mira.plugin.core.func.soloader.SoLoader.ILog
            public final void e(String str, String str2) {
                PluginLogger.e(str, str2);
            }
        });
        if (IPluginSoLoadExperiment.CC.getInstance().LIZIZ()) {
            configBuilder.setExtraAction(new SoLoader.IPluginExtraAction() { // from class: X.1Fkm
                @Override // com.bytedance.mira.plugin.core.func.soloader.SoLoader.IPluginExtraAction
                public final boolean extraWithProcessAndThreadLock(String str, String str2) {
                    return NativeLibHelper.unpackLibrary(str, str2);
                }
            });
        }
        return configBuilder.build();
    }

    public static void LJFF() {
        boolean z;
        if (LIZIZ) {
            return;
        }
        synchronized (C2319841FkZ.class) {
            if (LIZIZ) {
                return;
            }
            boolean zIsMainProcess = ToolUtils.isMainProcess(Mira.LIZ);
            if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start to start mira: isMainProcess=");
            sb.append(zIsMainProcess);
            sb.append(", isMainThread=");
            sb.append(z);
            PluginLogger.LIZLLL("mira/start", StringBuilderCache.release(sb));
            AwemePaasTargetUtilsKt.call(new AObjectS140S0000000_50(49));
            C2319871Fkc.LIZ(new AwemeMorpheusAdapter());
            Task.call(new ACallableS229S0000000_50(6), Task.UI_THREAD_EXECUTOR);
            LIZIZ = true;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("finish to start mira: isMainProcess=");
            sb2.append(zIsMainProcess);
            sb2.append(", isMainThread=");
            sb2.append(z);
            PluginLogger.LIZLLL("mira/start", StringBuilderCache.release(sb2));
            Lego lego = Lego.INSTANCE;
            Lego.Transaction transaction = lego.transaction();
            transaction.add((LegoTask) new FetchPluginsConfigTask());
            transaction.commit();
            C1289440jYB.LIZ(1, null, "commit");
            Lego.Transaction transaction2 = lego.transaction();
            transaction2.add((LegoTask) new UpdatePluginTask());
            transaction2.commit();
            if (IPluginInternalExperiment.CC.getInstance().LIZIZ()) {
                Lego.Transaction transaction3 = lego.transaction();
                transaction3.add((LegoTask) new PluginPreInstall());
                transaction3.commit();
                PluginLogger.LIZLLL("aweme_plugin", "commit internal plugin preinstall task");
            }
            LIZJ.countDown();
        }
    }

    public static void LIZLLL(final SoLoader.Config config, final long j) {
        if (!SoLoader.init(config)) {
            ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.1Fkg
                @Override // java.lang.Runnable
                public final void run() {
                    C2319841FkZ.LIZLLL(config, j);
                }
            }, j, TimeUnit.MILLISECONDS);
            PluginLogger.e("mira/init", "init SoLoader Failed");
        } else {
            PluginLogger.LIZLLL("mira/init", "init SoLoader Succeed");
        }
    }

    public static void LIZJ(Application application, boolean z, C1276930jE0 c1276930jE0) {
        boolean z2;
        if (!LIZ) {
            synchronized (C2319841FkZ.class) {
                if (!LIZ) {
                    boolean zIsMainProcess = ToolUtils.isMainProcess(application);
                    int i = 0;
                    if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("start to init mira: isMainProcess=");
                    sb.append(zIsMainProcess);
                    sb.append(", isMainThread=");
                    sb.append(z2);
                    PluginLogger.LIZLLL("mira/init", StringBuilderCache.release(sb));
                    Collection hashSet = c1276930jE0.LIZIZ;
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    new HashSet(hashSet);
                    int[] iArr = {923710178, 923710183, 923710265, 923710054, 923710261, 923710267, 923710266, 923710220, 923710179, 923710055};
                    for (int i2 = 0; i2 < 10; i2++) {
                        C458990HsU.LIZJ().LJIIJJI(iArr[i2], 23719900, 23719900, "com.ss.android.ugc.aweme.flower_plugin");
                    }
                    int[] iArr2 = {923710084, 923710088, 923710130, 923710028, 923710127, 923710132, 923710131, 923710109, 923710085, 923710029};
                    int i3 = 0;
                    do {
                        C458990HsU.LIZJ().LJIIJJI(iArr2[i3], 23719900, 23719900, "com.ss.android.ugc.aweme.v8");
                        i3++;
                    } while (i3 < 10);
                    int[] iArr3 = {923710080, 923710084, 923710126, 923710024, 923710123, 923710128, 923710127, 923710105, 923710081, 923710025};
                    do {
                        C458990HsU.LIZJ().LJIIJJI(iArr3[i], 23719900, 23719900, "com.ss.android.ugc.aweme.vmsdk_plugin");
                        i++;
                    } while (i < 10);
                    C458990HsU.LIZJ().LJIIJJI(921119001, 21100101, 21100101, "m.l.lynx.svs.impl");
                    C458990HsU.LIZJ().LJIIJJI(921219001, 21200101, 21200101, "m.l.lynx.svs.impl");
                    C458990HsU.LIZJ().LJIIJJI(226001000, 22600100, 22600100, "m.l.lynx.svs.impl");
                    IPluginInternalExperiment.CC.getInstance().LIZJ();
                    PluginLogger.LIZLLL("mira/init", "start to init mira: isMainProcess=" + zIsMainProcess + ", isMainThread=" + z2);
                    C2319741FkP c2319741FkPLIZ = C2319741FkP.LIZ();
                    C2319721FkN c2319721FkN = new C2319721FkN();
                    c2319741FkPLIZ.getClass();
                    C2319741FkP.LIZJ = c2319721FkN;
                    C457700HqP c457700HqPLIZ = C457700HqP.LIZ();
                    HandleHostOverridePluginListener handleHostOverridePluginListener = HandleHostOverridePluginListener.LIZ;
                    if (c457700HqPLIZ.LJIIIIZZ.isEmpty()) {
                        c457700HqPLIZ.LJIIIIZZ = new CopyOnWriteArrayList();
                    }
                    c457700HqPLIZ.LJIIIIZZ.add(handleHostOverridePluginListener);
                    C457700HqP c457700HqPLIZ2 = C457700HqP.LIZ();
                    C0IEC c0iec = new InterfaceC459070Hsc() { // from class: X.0IEC
                        public static final Set<String> LIZIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"com.bytedance.android.shopping.lite", "com.ss.android.ugc.aweme.rewarded_ad_plugin", "m.l.plugin.veffect_engine", "m.l.live.plugin", "com.ss.android.ugc.aweme.search_lite_plugin", "m.l.plugin.tools_plugin"});
                        public static Integer LIZJ;

                        @Override // X.InterfaceC459070Hsc
                        public final void LIZ(Plugin plugin) {
                        }

                        public static void LIZJ(Plugin plugin, File file, PackageInfo packageInfo) {
                            Integer numValueOf = LIZJ;
                            if (numValueOf == null) {
                                long updateVersionCode = AppContextManager.INSTANCE.getUpdateVersionCode();
                                if (updateVersionCode < 20000000) {
                                    return;
                                }
                                String strSubstring = String.valueOf(updateVersionCode).substring(0, 4);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                numValueOf = Integer.valueOf(Integer.parseInt(strSubstring));
                                LIZJ = numValueOf;
                            }
                            String strSubstring2 = String.valueOf(packageInfo.versionCode).substring(0, 4);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                            if (Integer.parseInt(strSubstring2) > numValueOf.intValue()) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("PluginMaxVersionController onPluginInstallStart ");
                                sb2.append(plugin.a);
                                sb2.append(" remove big than maxVersionCode plugin");
                                MiraLogger.LIZJ("mira/init", StringBuilderCache.release(sb2));
                                C21714919rs.LIZ(file);
                            }
                        }

                        @Override // X.InterfaceC459070Hsc
                        public final void LIZIZ(Plugin plugin, File file, PackageInfo packageInfo) {
                            String str;
                            if (plugin != null && file != null && (str = plugin.a) != null && ABManager.getInstance().getBooleanValue(true, "plugin_max_version_controller", 31744, false) && packageInfo.versionCode <= 900000000 && LIZIZ.contains(str)) {
                                try {
                                    LIZJ(plugin, file, packageInfo);
                                    Result.m1866constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.plu.mir.plu23", "opluins2st", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                }
                            }
                        }
                    };
                    if (c457700HqPLIZ2.LJIIIIZZ.isEmpty()) {
                        c457700HqPLIZ2.LJIIIIZZ = new CopyOnWriteArrayList();
                    }
                    c457700HqPLIZ2.LJIIIIZZ.add(c0iec);
                    C2319231Fja c2319231Fja = new C2319231Fja();
                    C457700HqP c457700HqPLIZ3 = C457700HqP.LIZ();
                    if (c457700HqPLIZ3.LJIIIZ.isEmpty()) {
                        c457700HqPLIZ3.LJIIIZ = new CopyOnWriteArrayList();
                    }
                    c457700HqPLIZ3.LJIIIZ.add(c2319231Fja);
                    ((CopyOnWriteArrayList) C459140Hsj.LIZIZ().LIZ).add(c2319231Fja);
                    C457700HqP c457700HqPLIZ4 = C457700HqP.LIZ();
                    if (c457700HqPLIZ4.LJII.isEmpty()) {
                        c457700HqPLIZ4.LJII = new CopyOnWriteArrayList();
                    }
                    c457700HqPLIZ4.LJII.add(c2319231Fja);
                    PluginLogger.LIZLLL("mira/init", "start to init SoLoader");
                    if (Build.VERSION.SDK_INT < 26) {
                        PluginLogger.LIZLLL("mira/init", "start to init native Hook");
                        ByteHook.init();
                        C1278600jGh c1278600jGh = new C1278600jGh();
                        c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
                        c1278600jGh.LIZIZ = true;
                        ShadowHook.init(c1278600jGh.LIZ());
                        PluginLogger.LIZLLL("mira/init", "init native Hook finished");
                    }
                    LIZLLL(LIZIZ(), 500L);
                    Set hashSet2 = c1276930jE0.LIZIZ;
                    if (hashSet2 == null) {
                        hashSet2 = new HashSet();
                    }
                    Mira.LIZ(application, LIZ(z, hashSet2, c1276930jE0.LIZJ, c1276930jE0.LIZLLL, c1276930jE0.LJ, c1276930jE0.LJFF, c1276930jE0.LJI));
                    LIZ = true;
                    PluginLogger.LIZLLL("mira/init", "finish to init mira: isMainProcess=" + zIsMainProcess + ", isMainThread=" + z2);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0201  */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v103, types: [T, java.lang.Boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C458800HsB LIZ(boolean r8, java.util.Set<java.lang.String> r9, java.util.Set<java.lang.String> r10, boolean r11, final X.InterfaceC2319991Fko r12, boolean r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2319841FkZ.LIZ(boolean, java.util.Set, java.util.Set, boolean, X.1Fko, boolean, boolean):X.0HsB");
    }
}
