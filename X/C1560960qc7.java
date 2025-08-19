package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.api.gecko.AdGeckoUtils;
import com.bytedance.android.ad.sdk.impl.gecko.AdGeckoManager;
import com.bytedance.android.ad.sdk.impl.gecko.UpdateType;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoClientManager;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qc7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1560960qc7 implements InterfaceC1561080qcJ {
    public final C1560990qcA LIZ;
    public GeckoClient LIZIZ;

    @Override // X.InterfaceC1561080qcJ
    public final GeckoClient LIZLLL() {
        return LJFF();
    }

    public static IAppContextDepend LJI() {
        return (IAppContextDepend) BDASdkServiceManager.Companion.getService(IAppContextDepend.class, null);
    }

    @Override // X.InterfaceC1561080qcJ
    public final void LIZJ() {
        LJII(this.LIZ.LIZ, UpdateType.RUNTIME);
    }

    public final GeckoClient LJFF() {
        IAppContextDepend iAppContextDependLJI;
        String appId;
        Context applicationContext;
        Context applicationContext2;
        String deviceId;
        String versionName;
        Integer numValueOf;
        Integer numValueOf2;
        GeckoClient geckoClientFromRegister = this.LIZIZ;
        if (geckoClientFromRegister == null) {
            geckoClientFromRegister = GeckoClientManager.INSTANCE.getGeckoClientFromRegister(AdGeckoUtils.LIZ());
            if (geckoClientFromRegister == null) {
                geckoClientFromRegister = null;
                try {
                    if (LJI() != null && (iAppContextDependLJI = LJI()) != null && (appId = iAppContextDependLJI.getAppId()) != null) {
                        long j = Long.parseLong(appId);
                        IAppContextDepend iAppContextDependLJI2 = LJI();
                        if (iAppContextDependLJI2 != null && (applicationContext = iAppContextDependLJI2.getApplicationContext()) != null) {
                            IAppContextDepend iAppContextDependLJI3 = LJI();
                            if (iAppContextDependLJI3 != null) {
                                applicationContext2 = iAppContextDependLJI3.getApplicationContext();
                            } else {
                                applicationContext2 = null;
                            }
                            GeckoConfig.Builder builder = new GeckoConfig.Builder(applicationContext2);
                            int iIntValue = 0;
                            builder.accessKey(AdGeckoUtils.LIZ());
                            builder.allLocalAccessKeys(AdGeckoUtils.LIZ());
                            builder.appId(j);
                            IAppContextDepend iAppContextDependLJI4 = LJI();
                            if (iAppContextDependLJI4 != null) {
                                deviceId = iAppContextDependLJI4.getDeviceId();
                            } else {
                                deviceId = null;
                            }
                            builder.deviceId(deviceId);
                            IAppContextDepend iAppContextDependLJI5 = LJI();
                            if (iAppContextDependLJI5 != null) {
                                versionName = iAppContextDependLJI5.getVersionName();
                            } else {
                                versionName = null;
                            }
                            builder.appVersion(versionName);
                            String absolutePath = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext), AdGeckoUtils.LIZ).getAbsolutePath();
                            Intrinsics.checkNotNullExpressionValue(absolutePath, "File(context.filesDir, ROOT_PATH).absolutePath");
                            builder.resRootDir(new File(absolutePath));
                            builder.host("gecko.zijieapi.com");
                            builder.region("CN");
                            builder.setEnableSync(true);
                            C19585511dC c19585511dC = C19585511dC.LIZ;
                            C1248940iUr c1248940iUr = c19585511dC.get();
                            if (c1248940iUr != null && (numValueOf = Integer.valueOf(c1248940iUr.LIZLLL())) != null && numValueOf.intValue() > 0) {
                                C1560100qaj c1560100qaj = new C1560100qaj();
                                c1560100qaj.LIZIZ = AbstractC1560010qaa.LJ;
                                C1248940iUr c1248940iUr2 = c19585511dC.get();
                                if (c1248940iUr2 != null && (numValueOf2 = Integer.valueOf(c1248940iUr2.LIZLLL())) != null) {
                                    iIntValue = numValueOf2.intValue();
                                }
                                c1560100qaj.LIZ = iIntValue;
                                builder.cacheConfig(new C1560090qai(c1560100qaj));
                            }
                            geckoClientFromRegister = GeckoClient.create(builder.build());
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ad.sd.im.ge.AdGeckoAgent", "ingeccli", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            this.LIZIZ = geckoClientFromRegister;
        }
        return geckoClientFromRegister;
    }

    @Override // X.InterfaceC1561080qcJ
    public final void LJ(List<String> channels) {
        Intrinsics.checkNotNullParameter(channels, "channels");
        LJII(channels, UpdateType.RUNTIME);
    }

    @Override // X.InterfaceC1561080qcJ
    public final boolean LIZ(String channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        GeckoClient geckoClientLJFF = LJFF();
        boolean zCheckExist = false;
        if (geckoClientLJFF != null) {
            try {
                zCheckExist = ResLoadUtils.checkExist(geckoClientLJFF.getConfig().getResRootDir(), geckoClientLJFF.getConfig().getAccessKey(), channel);
                return zCheckExist;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ad.sd.im.ge.AdGeckoAgent", "checkChannelExist", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return zCheckExist;
    }

    public C1560960qc7(String scene, C1560990qcA config) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        AdGeckoManager.LIZ();
        if (config.LIZIZ) {
            LJII(config.LIZ, UpdateType.LAUNCH);
        }
    }

    @Override // X.InterfaceC1561080qcJ
    public final boolean LIZIZ(String channel, String bundle) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        GeckoClient geckoClientLJFF = LJFF();
        boolean zLIZ = false;
        if (geckoClientLJFF != null) {
            try {
                C1540650q5M c1540650q5M = new C1540650q5M(geckoClientLJFF.getConfig().getContext(), geckoClientLJFF.getConfig().getResRootDir(), geckoClientLJFF.getConfig().getAccessKey());
                StringBuilder sb = StringBuilderCache.get();
                sb.append(channel);
                sb.append('/');
                sb.append(bundle);
                zLIZ = c1540650q5M.LIZ.LIZ(StringBuilderCache.release(sb));
                return zLIZ;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ad.sd.im.ge.AdGeckoAgent", "checkExist", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("get exist error, channel = ");
                sb2.append(channel);
                sb2.append(", bundle = ");
                sb2.append(bundle);
                sb2.append('.');
                StringBuilderCache.release(sb2);
            }
        }
        return zLIZ;
    }

    public final void LJII(List<String> list, UpdateType updateType) {
        int i;
        String strLIZ = AdGeckoUtils.LIZ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new CheckRequestBodyModel.TargetChannel((String) it.next()));
        }
        Map<String, List<CheckRequestBodyModel.TargetChannel>> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(strLIZ, arrayList));
        int i2 = C1560980qc9.LIZ[updateType.ordinal()];
        if (i2 != 1) {
            i = 2;
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            i = 3;
        }
        OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
        optionCheckUpdateParams.setChannelUpdatePriority(i);
        GeckoClient geckoClientLJFF = LJFF();
        if (geckoClientLJFF != null) {
            geckoClientLJFF.checkUpdateMulti((String) null, mapMapOf, optionCheckUpdateParams);
        }
    }

    @Override // X.InterfaceC1561080qcJ
    public final InputStream getInputStream(String channel, String bundle) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        GeckoClient geckoClientLJFF = LJFF();
        InputStream inputStreamLIZ = null;
        if (geckoClientLJFF != null) {
            try {
                C1540650q5M c1540650q5M = new C1540650q5M(geckoClientLJFF.getConfig().getContext(), geckoClientLJFF.getConfig().getResRootDir(), geckoClientLJFF.getConfig().getAccessKey());
                StringBuilder sb = StringBuilderCache.get();
                sb.append(channel);
                sb.append('/');
                sb.append(bundle);
                inputStreamLIZ = c1540650q5M.LIZ(StringBuilderCache.release(sb));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ad.sd.im.ge.AdGeckoAgent", "ginpstr1", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getInputStream error, channel = ");
                sb2.append(channel);
                sb2.append(", bundle = ");
                sb2.append(bundle);
                sb2.append('.');
                StringBuilderCache.release(sb2);
            }
        }
        if (inputStreamLIZ == null && this.LIZ.LIZJ) {
            LJ(CollectionsKt__CollectionsJVMKt.listOf(channel));
        }
        return inputStreamLIZ;
    }
}
