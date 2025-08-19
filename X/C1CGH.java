package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.aweme.storage.FileCacheManagerServiceImpl;
import com.aweme.storage.clean.DownloaderCleanCommonModule;
import com.aweme.storage.clean.InternalCacheCleanModule;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.aweme.smart_client_api.storage.CleanType;
import com.bytedance.geckox.policy.meta.MetaDataItemNew;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheService;
import com.ss.android.ugc.aweme.feed.service.IFeedCacheService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.hamlet.api.IHamletService;
import com.ss.android.ugc.aweme.hamlet.impl.HamletServiceImpl;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.setting.services.DiskCacheService;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.1CGH, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CGH {
    public static volatile C1CGH LIZIZ;
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public boolean LIZ;

    public static C1CGH LIZ() {
        if (LIZIZ == null) {
            synchronized (C1CGH.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C1CGH();
                }
            }
        }
        return LIZIZ;
    }

    public final void LIZIZ() {
        C01NT c01nt;
        final String str;
        final String str2;
        final String str3;
        final String str4;
        IFeedCacheService iFeedCacheServiceLIZIZ;
        if (this.LIZ) {
            return;
        }
        this.LIZ = true;
        if (!Keva.getRepo("ab_repo_cold_boot").getBoolean("keva_performance_opt_great_reversal", false)) {
            final Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            C1CGB c1cgb = new C1CGB(applicationContext) { // from class: X.1CGE
                @Override // X.C1CGB
                public final File LJ() {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.LIZ);
                }

                @Override // X.C1CGB, X.InterfaceC2221041Bpb
                public final boolean LIZJ() {
                    double dLJI = C1CGB.LJI(LIZ());
                    boolean zLIZJ = super.LIZJ();
                    if (zLIZJ) {
                        LJFF(dLJI);
                    }
                    return zLIZJ;
                }
            };
            C1CGB c1cgb2 = new C1CGB(applicationContext) { // from class: X.1CGD
                @Override // X.C1CGB
                public final File LJ() {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.LIZ);
                }

                @Override // X.C1CGB, X.InterfaceC2221041Bpb
                public final boolean LIZJ() {
                    double dLJI = C1CGB.LJI(LIZ());
                    boolean zLIZJ = super.LIZJ();
                    if (zLIZJ) {
                        LJFF(dLJI);
                    }
                    return zLIZJ;
                }
            };
            InternalCacheCleanModule internalCacheCleanModule = new InternalCacheCleanModule(applicationContext);
            InternalCacheCleanModule internalCacheCleanModule2 = new InternalCacheCleanModule(applicationContext) { // from class: X.1CGG
                @Override // com.aweme.storage.clean.InternalCacheCleanModule, X.C1CGB
                public final File LJ() {
                    Context context = this.LIZ;
                    if (context == null) {
                        return null;
                    }
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
                }
            };
            C1289480jYF.LJ(c1cgb);
            C1289480jYF.LJ(c1cgb2);
            C1289480jYF.LJ(internalCacheCleanModule);
            C1289480jYF.LJ(internalCacheCleanModule2);
            if (!DiskCacheService.LJII().LJFF()) {
                final String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getAbsolutePath();
                C1CGB c1cgb3 = new C1CGB(applicationContext, absolutePath) { // from class: X.1CGM
                    public final String LJFF;

                    @Override // X.C1CGB
                    public final File LJ() {
                        return new File(this.LJFF);
                    }

                    @Override // X.C1CGB, X.InterfaceC2221041Bpb
                    public final boolean LIZJ() {
                        IMProxy.get().getMiscService().clearResource(true, 0L);
                        return true;
                    }

                    {
                        this.LJFF = absolutePath;
                    }
                };
                StringBuilder sb = StringBuilderCache.get();
                sb.append("create general module:");
                sb.append(c1cgb3);
                StringBuilderCache.release(sb);
                C1289480jYF.LJ(c1cgb3);
                DownloaderCleanCommonModule downloaderCleanCommonModule = new DownloaderCleanCommonModule(applicationContext, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(applicationContext, null).getAbsolutePath());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("create general module:");
                sb2.append(downloaderCleanCommonModule);
                StringBuilderCache.release(sb2);
                C1289480jYF.LJ(downloaderCleanCommonModule);
                C1289480jYF.LJ(new C1CGB(applicationContext) { // from class: X.12dE
                    @Override // X.C1CGB, X.InterfaceC2221041Bpb
                    public final boolean LIZJ() {
                        ServiceManager serviceManager = ServiceManager.get();
                        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                        ILiveService iLiveService = (ILiveService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ILiveService.class));
                        if (iLiveService != null) {
                            iLiveService.clearSensitiveLRUAsset();
                            return true;
                        }
                        return true;
                    }

                    @Override // X.C1CGB
                    public final File LJ() {
                        String absolutePath2;
                        File parentFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext()).getParentFile();
                        if (parentFile != null && (absolutePath2 = parentFile.getAbsolutePath()) != null) {
                            return new File(absolutePath2);
                        }
                        return null;
                    }

                    @Override // X.C1CGB, X.InterfaceC2221041Bpb
                    public final long LIZ() {
                        Long sensitiveClearAssetSize;
                        ServiceManager serviceManager = ServiceManager.get();
                        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                        ILiveService iLiveService = (ILiveService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ILiveService.class));
                        if (iLiveService != null && (sensitiveClearAssetSize = iLiveService.getSensitiveClearAssetSize()) != null) {
                            return sensitiveClearAssetSize.longValue();
                        }
                        return 0L;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(applicationContext, "live_gift", "app_asset", "RESOURCE");
                        Intrinsics.checkNotNullParameter(applicationContext, "context");
                    }
                });
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedCacheService.class, false);
                if (serviceFromMap != null) {
                    iFeedCacheServiceLIZIZ = (IFeedCacheService) serviceFromMap;
                } else {
                    iFeedCacheServiceLIZIZ = FeedCacheService.LIZIZ();
                }
                C1289480jYF.LJ(iFeedCacheServiceLIZIZ.LIZ());
                C1CGO c1cgo = new C1CGO(applicationContext, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getAbsolutePath(), "CACHE");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("create general module:");
                sb3.append(c1cgo);
                StringBuilderCache.release(sb3);
                C1289480jYF.LJ(c1cgo);
                final String absolutePath2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getAbsolutePath();
                C1CGB c1cgb4 = new C1CGB(applicationContext, absolutePath2) { // from class: X.1CGK
                    public final String LJFF;

                    @Override // X.C1CGB
                    public final File LJ() {
                        return new File(this.LJFF);
                    }

                    @Override // X.C1CGB, X.InterfaceC2221041Bpb
                    public final long LIZ() {
                        return OldPluginService.createIPluginServicebyMonsterPlugin(false).getPluginStorageCacheCleanableSize();
                    }

                    @Override // X.C1CGB, X.InterfaceC2221041Bpb
                    public final boolean LIZJ() {
                        OldPluginService.createIPluginServicebyMonsterPlugin(false).cleanPluginStorageCache();
                        return true;
                    }

                    {
                        this.LJFF = absolutePath2;
                    }
                };
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("create general module:");
                sb4.append(c1cgb4);
                StringBuilderCache.release(sb4);
                C1289480jYF.LJ(c1cgb4);
                final String absolutePath3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getAbsolutePath();
                C1CGB c1cgb5 = new C1CGB(applicationContext, absolutePath3) { // from class: X.1CGJ
                    public final String LJFF;

                    @Override // X.C1CGB
                    public final File LJ() {
                        return new File(this.LJFF);
                    }

                    @Override // X.C1CGB, X.InterfaceC2221041Bpb
                    public final long LIZ() {
                        Map<String, ConcurrentHashMap<String, MetaDataItemNew>> map = C1560330qb6.LIZ;
                        return C1560330qb6.LIZIZ(FileCacheManagerServiceImpl.LJIIJ().LIZLLL(), 5, false, false);
                    }

                    @Override // X.C1CGB, X.InterfaceC2221041Bpb
                    public final boolean LIZJ() {
                        Map<String, ConcurrentHashMap<String, MetaDataItemNew>> map = C1560330qb6.LIZ;
                        C1560330qb6.LIZIZ(FileCacheManagerServiceImpl.LJIIJ().LIZLLL(), 5, true, false);
                        return true;
                    }

                    {
                        this.LJFF = absolutePath3;
                    }
                };
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("create general module:");
                sb5.append(c1cgb5);
                StringBuilderCache.release(sb5);
                C1289480jYF.LJ(c1cgb5);
                C1289480jYF.LJ(new C20149813m1(CleanType.NORMAL_CLEAN));
                final String absolutePath4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(applicationContext).getAbsolutePath();
                C1289480jYF.LJ(new C1CGB(applicationContext, absolutePath4) { // from class: X.12cd
                    public final String LJFF;

                    @Override // X.C1CGB
                    public final File LJ() {
                        return new File(this.LJFF);
                    }

                    @Override // X.C1CGB, X.InterfaceC2221041Bpb
                    public final long LIZ() {
                        IHamletService iHamletServiceLIZLLL = HamletServiceImpl.LIZLLL();
                        if (iHamletServiceLIZLLL != null) {
                            return iHamletServiceLIZLLL.getCacheSize();
                        }
                        return 0L;
                    }

                    @Override // X.C1CGB, X.InterfaceC2221041Bpb
                    public final boolean LIZJ() {
                        IHamletService iHamletServiceLIZLLL = HamletServiceImpl.LIZLLL();
                        if (iHamletServiceLIZLLL != null) {
                            iHamletServiceLIZLLL.LIZIZ();
                            return true;
                        }
                        return true;
                    }

                    {
                        this.LJFF = absolutePath4;
                    }
                });
            }
            if (ABManager.getInstance().getIntValue(true, "general_cache_clean", 31744, 1) == 1 && (c01nt = (C01NT) ABManager.getInstance().getValueSafely(true, "general_clean_setting", 31744, C01NT.class, null)) != null && c01nt.LIZIZ() && c01nt.LIZ() != null) {
                String[] strArrLIZ = c01nt.LIZ();
                ArrayList arrayList = new ArrayList();
                if (strArrLIZ != null && strArrLIZ.length != 0) {
                    for (String str5 : strArrLIZ) {
                        if (str5 != null) {
                            String[] strArrSplit = str5.split("#");
                            if (strArrSplit.length == 4) {
                                C1CGI c1cgi = new C1CGI();
                                String str6 = strArrSplit[0];
                                if (str6 != null) {
                                    c1cgi.LIZ = str6;
                                    String str7 = strArrSplit[1];
                                    if (str7 != null) {
                                        c1cgi.LIZIZ = str7;
                                        String str8 = strArrSplit[2];
                                        if (str8 != null) {
                                            c1cgi.LIZJ = str8;
                                            String str9 = strArrSplit[3];
                                            if (str9 != null) {
                                                c1cgi.LIZLLL = str9;
                                                arrayList.add(c1cgi);
                                                StringBuilder sb6 = StringBuilderCache.get();
                                                sb6.append("add general config:");
                                                sb6.append(c1cgi);
                                                StringBuilderCache.release(sb6);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C1CGI c1cgi2 = (C1CGI) it.next();
                    if (applicationContext != null && c1cgi2 != null && (str = c1cgi2.LIZ) != null && (str2 = c1cgi2.LIZLLL) != null && (str3 = c1cgi2.LIZIZ) != null && (str4 = c1cgi2.LIZJ) != null) {
                        C1CGB c1cgb6 = new C1CGB(applicationContext, str, str3, str4, str2) { // from class: X.1CGF
                            public final String LJFF;

                            @Override // X.C1CGB, X.InterfaceC2221041Bpb
                            public final boolean LIZJ() {
                                double dLJI = C1CGB.LJI(LIZ());
                                boolean zLIZJ = super.LIZJ();
                                if (zLIZJ) {
                                    LJFF(dLJI);
                                }
                                return zLIZJ;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:30:0x005f A[PHI: r3
                              0x005f: PHI (r3v1 java.lang.String) = (r3v0 java.lang.String), (r3v3 java.lang.String), (r3v3 java.lang.String) binds: [B:6:0x000f, B:8:0x0016, B:10:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
                            @Override // X.C1CGB
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final java.io.File LJ() {
                                /*
                                    r5 = this;
                                    java.lang.String r1 = r5.LJFF
                                    r2 = 0
                                    if (r1 != 0) goto L6
                                    return r2
                                L6:
                                    java.lang.String r0 = "/"
                                    int r4 = r1.indexOf(r0)
                                    java.lang.String r3 = r5.LJFF
                                    r1 = -1
                                    if (r4 == r1) goto L5f
                                    r0 = 0
                                    java.lang.String r3 = r3.substring(r0, r4)
                                    if (r4 == r1) goto L5f
                                    java.lang.String r0 = r5.LJFF
                                    int r0 = r0.length()
                                    if (r4 > r0) goto L5f
                                    java.lang.String r1 = r5.LJFF
                                    int r0 = r4 + 1
                                    java.lang.String r1 = r1.substring(r0)
                                L28:
                                    java.lang.String r0 = "internal"
                                    boolean r0 = r3.startsWith(r0)
                                    if (r0 == 0) goto L48
                                    android.content.Context r0 = r5.LIZ
                                    if (r0 == 0) goto L61
                                    java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(r0)
                                    if (r0 == 0) goto L61
                                    java.io.File r2 = r0.getParentFile()
                                L3e:
                                    if (r2 == 0) goto L61
                                    if (r1 == 0) goto L61
                                    java.io.File r0 = new java.io.File
                                    r0.<init>(r2, r1)
                                    return r0
                                L48:
                                    java.lang.String r0 = "external"
                                    boolean r0 = r3.startsWith(r0)
                                    if (r0 == 0) goto L61
                                    android.content.Context r0 = r5.LIZ
                                    if (r0 == 0) goto L61
                                    java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(r0)
                                    if (r0 == 0) goto L61
                                    java.io.File r2 = r0.getParentFile()
                                    goto L3e
                                L5f:
                                    r1 = r2
                                    goto L28
                                L61:
                                    return r2
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C1CGF.LJ():java.io.File");
                            }

                            {
                                this.LJFF = str3;
                            }
                        };
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("create general module:");
                        sb7.append(c1cgb6);
                        StringBuilderCache.release(sb7);
                        C1289480jYF.LJ(c1cgb6);
                    }
                }
            }
        }
    }
}
