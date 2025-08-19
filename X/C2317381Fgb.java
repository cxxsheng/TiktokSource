package X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bef.effectsdk.BEFEffectNative;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.logic.model.common.NaviEffectNetworkerImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.property.EffectFileCacheOptiConfig;
import com.ss.android.ugc.aweme.setting.EpRemoveDeviceInfo;
import com.ss.android.ugc.aweme.setting.EpSkipModelListRequestBlock;
import com.ss.android.ugc.effectmanager.DownloadableModelConfig;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.EffectConfiguration;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.effectmanager.link.model.host.Host;
import com.ss.ugc.effectplatform.task.ModelConfigArbiter;
import com.ss.ugc.effectplatform.util.EffectRequestUtil;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fgb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2317381Fgb {
    public static EffectManager LJI;
    public static InterfaceC2186971Abk LJIIIIZZ;
    public static List<? extends Effect> LJIIIZ;
    public static boolean LIZ = true;
    public static String LIZIZ = "clonex";
    public static boolean LIZJ = true;
    public static boolean LIZLLL = true;
    public static String LJ = "0";
    public static final String LJFF = BEFEffectNative.getEffectSDKVersion();
    public static String LJII = "";

    public static EffectManager LIZJ(Context context) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (LJI == null) {
            ModelConfigArbiter.Companion.setSkipRequestAB(EpSkipModelListRequestBlock.isEnabled());
            EffectRequestUtil.INSTANCE.setRemoveDeviceInfo(EpRemoveDeviceInfo.isEnabled());
            EffectFileCacheOptiConfig.LIZ();
            EffectConfiguration.Builder builder = new EffectConfiguration.Builder();
            builder.accessKey("142710f02c3a11e8b42429f14557854a");
            if (LIZ) {
                str = "online";
            } else {
                str = "test";
            }
            builder.channel(str);
            builder.sdkVersion(LJFF);
            try {
                str2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getApplicationContext().getPackageManager(), context.getPackageName(), 0).versionName;
            } catch (PackageManager.NameNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.log1.mo.com.app49", "gappvena", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
                str2 = "";
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = "";
            }
            builder.appVersion(str2);
            builder.platform("android");
            builder.deviceType(Build.MODEL);
            builder.deviceId("0");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJII);
            sb.append("/effect/");
            builder.effectDir(new File(StringBuilderCache.release(sb)));
            builder.JsonConverter(new C1278850jH6());
            builder.effectNetWorker(new NaviEffectNetworkerImpl());
            builder.hosts(CollectionsKt__CollectionsKt.arrayListOf(new Host("https://effect.snssdk.com")));
            builder.context(context.getApplicationContext());
            builder.retryCount(3);
            builder.region("");
            builder.executor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(128));
            builder.effectFetcher(DownloadableModelSupport.getInstance().getEffectFetcher());
            EffectConfiguration effectConfigurationBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(effectConfigurationBuild, "build(...)");
            EffectManager effectManager = new EffectManager();
            LJI = effectManager;
            Intrinsics.checkNotNull(effectManager);
            effectManager.init(effectConfigurationBuild);
        }
        EffectManager effectManager2 = LJI;
        Intrinsics.checkNotNull(effectManager2);
        return effectManager2;
    }

    public static void LJ(Context context) {
        String absolutePath;
        DownloadableModelConfig.ModelFileEnv modelFileEnv;
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null) {
            absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath();
        } else {
            absolutePath = null;
        }
        sb.append(absolutePath);
        sb.append("/clonex");
        LJII = StringBuilderCache.release(sb);
        if (!DownloadableModelSupport.isInitialized()) {
            DownloadableModelConfig.Builder builder = new DownloadableModelConfig.Builder();
            builder.setContext(context);
            builder.setAccessKey("142710f02c3a11e8b42429f14557854a");
            builder.setAppId("1128");
            builder.setHosts(CollectionsKt__CollectionsKt.arrayListOf(new Host("https://effect.snssdk.com")));
            builder.setSdkVersion(LJFF);
            builder.setDeviceType(Build.MODEL);
            builder.setJsonConverter(new C1278850jH6());
            if (LIZ) {
                modelFileEnv = DownloadableModelConfig.ModelFileEnv.ONLINE;
            } else {
                modelFileEnv = DownloadableModelConfig.ModelFileEnv.TEST;
            }
            builder.setModelFileEnv(modelFileEnv);
            builder.setEffectNetWorker(new NaviEffectNetworkerImpl());
            builder.setAssetManager(context.getAssets());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(LJII);
            sb2.append("/effectmodel/");
            builder.setWorkspace(StringBuilderCache.release(sb2));
            builder.setExecutor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(128));
            DownloadableModelSupport.initialize(builder.build());
        }
        LIZJ(context);
    }

    public static void LIZ(final int i, final Effect effect, final Function3 function3) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        EffectManager effectManager = LJI;
        if (effectManager == null) {
            return;
        }
        Intrinsics.checkNotNull(effectManager);
        if (effectManager.isEffectReady(effect)) {
            EffectManager effectManager2 = LJI;
            Intrinsics.checkNotNull(effectManager2);
            if (effectManager2.isEffectDownloaded(effect)) {
                if (function3 != null) {
                    function3.invoke(Boolean.TRUE, Boolean.FALSE, effect);
                    return;
                }
                return;
            }
        }
        EffectManager effectManager3 = LJI;
        Intrinsics.checkNotNull(effectManager3);
        effectManager3.fetchEffect(effect, new IFetchEffectListener() { // from class: X.1Abl
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect2) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect response) {
                Intrinsics.checkNotNullParameter(response, "response");
                Function3<Boolean, Boolean, Effect, Unit> function32 = function3;
                if (function32 != null) {
                    Boolean bool = Boolean.FALSE;
                    function32.invoke(bool, bool, response);
                }
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect2, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                boolean z = C2317381Fgb.LIZ;
                InterfaceC2186971Abk interfaceC2186971Abk = C2317381Fgb.LJIIIIZZ;
                if (interfaceC2186971Abk != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("download-effect ");
                    sb.append(effect.getEffectId());
                    interfaceC2186971Abk.LIZ(e, StringBuilderCache.release(sb));
                }
                int i2 = i;
                if (i2 >= 2) {
                    Function3<Boolean, Boolean, Effect, Unit> function32 = function3;
                    if (function32 != null) {
                        function32.invoke(Boolean.FALSE, Boolean.TRUE, effect2);
                        return;
                    }
                    return;
                }
                C2317381Fgb.LIZ(i2 + 1, effect, function3);
            }
        });
    }

    public static Effect LIZLLL(EffectChannelResponse response, String categoryName, String str) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Iterator<EffectCategoryResponse> it = response.getCategoryResponseList().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            EffectCategoryResponse next = it.next();
            if (Intrinsics.areEqual(next.getKey(), categoryName)) {
                if (!next.getTotalEffects().isEmpty()) {
                    if (str != null) {
                        for (Effect effect : next.getTotalEffects()) {
                            if (Intrinsics.areEqual(effect.getName(), str)) {
                                return effect;
                            }
                        }
                        return null;
                    }
                    return next.getTotalEffects().get(0);
                }
            }
        }
        return null;
    }
}
