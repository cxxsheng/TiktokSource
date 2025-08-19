package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.utils.GeckoExecutors;
import com.bytedance.iesgurd.core.EventSubType;
import com.bytedance.iesgurd.meta.ChannelMeta;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileFilter;
import java.io.FilenameFilter;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0qb7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1560340qb7 {
    public static Keva LIZ;
    public static Keva LIZIZ;
    public static final Map<String, ConcurrentHashMap<String, ChannelMeta>> LIZJ = new ConcurrentHashMap();

    static {
        GeckoLogger.LIZ("ChannelMetaManager init");
        GeckoLogger.LIZ("ChannelMetaManager readCache");
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("gecko_channel_meta_new", 1);
        Intrinsics.checkExpressionValueIsNotNull(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "Keva.getRepo(\"gecko_chan…tants.MODE_MULTI_PROCESS)");
        LIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        Map<String, ?> all = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getAll();
        Intrinsics.checkExpressionValueIsNotNull(all, "repo.all");
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (entry.getKey().length() < 34) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ChannelMetaManager key length error: ");
                sb.append(entry.getKey());
                GeckoLogger.LJFF(StringBuilderCache.release(sb));
                C1559850qaK.LIZIZ(EventSubType.META_PARSE_KEY_ERROR, null, null, entry.getKey());
            } else {
                String key = entry.getKey();
                Intrinsics.checkExpressionValueIsNotNull(key, "it.key");
                String str = key;
                if (str != null) {
                    String strSubstring = str.substring(0, 32);
                    Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    String key2 = entry.getKey();
                    Intrinsics.checkExpressionValueIsNotNull(key2, "it.key");
                    String str2 = key2;
                    if (str2 != null) {
                        String strSubstring2 = str2.substring(33);
                        Intrinsics.checkExpressionValueIsNotNull(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                        String str3 = (String) entry.getValue();
                        if (str3 == null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("ChannelMetaManager value error: ");
                            sb2.append(entry.getValue());
                            GeckoLogger.LJFF(StringBuilderCache.release(sb2));
                            C1559850qaK.LIZIZ(EventSubType.META_PARSE_VALUE_ERROR, strSubstring, strSubstring2, String.valueOf(entry.getValue()));
                        } else {
                            ChannelMeta.Companion.getClass();
                            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                            if (!listSplit$default.isEmpty() && listSplit$default.size() % 2 == 0) {
                                try {
                                    ChannelMeta channelMeta = new ChannelMeta();
                                    int size = listSplit$default.size() / 2;
                                    for (int i = 0; i < size; i++) {
                                        int i2 = i * 2;
                                        String str4 = (String) listSplit$default.get(i2 + 1);
                                        if (!Intrinsics.areEqual(str4, "null")) {
                                            String str5 = (String) listSplit$default.get(i2);
                                            int iHashCode = str5.hashCode();
                                            if (iHashCode != -295931082) {
                                                if (iHashCode != 3355) {
                                                    if (iHashCode == 1503566841 && str5.equals("forbidden")) {
                                                        channelMeta.setForbidden(true);
                                                    }
                                                } else if (str5.equals("id")) {
                                                    channelMeta.setId(Long.valueOf(Long.parseLong(str4)));
                                                }
                                            } else if (str5.equals("updateTime")) {
                                                channelMeta.setUpdateTime(Long.valueOf(Long.parseLong(str4)));
                                            }
                                        }
                                    }
                                    LJII(strSubstring, strSubstring2, channelMeta);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.iesgurd.met3.ChannelMeta$Companion", "fstr", "java/lang/Throwable", ProfileManager.VERSION);
                                    GeckoLogger.LJII("ChannelMeta fromString error", th);
                                }
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("ChannelMetaManager buffer error: ");
                            sb3.append(str3);
                            GeckoLogger.LJFF(StringBuilderCache.release(sb3));
                            C1559850qaK.LIZIZ(EventSubType.META_PARSE_ERROR, strSubstring, strSubstring2, str3);
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
            }
        }
        GeckoLogger.LIZ("ChannelMetaManager readCache finish");
        ((Executor) GeckoExecutors.LJFF.getValue()).execute(new Runnable() { // from class: X.0qau
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Keva keva = C1560340qb7.LIZ;
                GeckoLogger.LIZ("ChannelMetaManager migrateRes");
                Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("gecko_channel_meta_migrate", 1);
                Intrinsics.checkExpressionValueIsNotNull(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2, "Keva.getRepo(\"gecko_chan…tants.MODE_MULTI_PROCESS)");
                C1560340qb7.LIZIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2;
                GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
                Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
                Map<String, String> accessKeyDirs = geckoGlobalManagerInst.getAccessKeyDirs();
                C1560200qat.LIZIZ.set(true);
                Iterator<T> it = accessKeyDirs.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it.next();
                    Keva keva2 = C1560340qb7.LIZ;
                    Object key3 = entry2.getKey();
                    Intrinsics.checkExpressionValueIsNotNull(key3, "it.key");
                    Object value = entry2.getValue();
                    Intrinsics.checkExpressionValueIsNotNull(value, "it.value");
                    C1560340qb7.LIZLLL((String) key3, (String) value);
                }
            }
        });
    }

    public static Long LIZIZ(File file) throws NumberFormatException {
        boolean z;
        File[] fileArrListFiles = file.listFiles(new FileFilter() { // from class: X.0qbn
            @Override // java.io.FileFilter
            public final boolean accept(File pathname) {
                Intrinsics.checkExpressionValueIsNotNull(pathname, "pathname");
                return pathname.isDirectory();
            }
        });
        Long l = null;
        if (fileArrListFiles != null) {
            if (fileArrListFiles.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                long j = 0;
                for (File file2 : fileArrListFiles) {
                    Intrinsics.checkExpressionValueIsNotNull(file2, "file");
                    String name = file2.getName();
                    long jLastModified = new File(file2, "res").lastModified();
                    try {
                        Long lValueOf = Long.valueOf(name);
                        if (l == null || jLastModified > j) {
                            l = lValueOf;
                            j = jLastModified;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.iesgurd.met3.ChannelMetaManager", "glatcha2ve", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }
        return l;
    }

    public static void LJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChannelMetaManager removeAccessKey ");
        sb.append(str);
        GeckoLogger.LIZ(StringBuilderCache.release(sb));
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ((ConcurrentHashMap) LIZJ).get(str);
        if (concurrentHashMap != null) {
            Set<String> setKeySet = concurrentHashMap.keySet();
            Intrinsics.checkExpressionValueIsNotNull(setKeySet, "metas.keys");
            for (String str2 : setKeySet) {
                Keva keva = LIZ;
                if (keva == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("repo");
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append('@');
                sb2.append(str2);
                keva.erase(StringBuilderCache.release(sb2));
            }
            ((ConcurrentHashMap) LIZJ).remove(str);
        }
    }

    public static ChannelMeta LIZJ(String str, String str2) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ((ConcurrentHashMap) LIZJ).get(str);
        if (concurrentHashMap != null) {
            return (ChannelMeta) concurrentHashMap.get(str2);
        }
        return null;
    }

    public static void LJFF(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChannelMetaManager removeChannel ");
        sb.append(str);
        sb.append('@');
        sb.append(str2);
        GeckoLogger.LIZ(StringBuilderCache.release(sb));
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ((ConcurrentHashMap) LIZJ).get(str);
        if (concurrentHashMap != null) {
            concurrentHashMap.remove(str2);
        }
        Keva keva = LIZ;
        if (keva == null) {
            Intrinsics.throwUninitializedPropertyAccessException("repo");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append('@');
        sb2.append(str2);
        keva.erase(StringBuilderCache.release(sb2));
    }

    public static void LIZLLL(String str, String str2) {
        Integer numValueOf;
        Long lLIZIZ;
        Keva keva = LIZIZ;
        if (keva == null) {
            Intrinsics.throwUninitializedPropertyAccessException("repoMigrate");
        }
        if (keva.getBoolean(str, false)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChannelMetaManager migrate: ");
        sb.append(str);
        sb.append(" start");
        GeckoLogger.LIZ(StringBuilderCache.release(sb));
        File file = new File(str2, str);
        String[] list = file.list(new FilenameFilter() { // from class: X.0qbg
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String name) {
                Intrinsics.checkExpressionValueIsNotNull(name, "name");
                return !StringsKt__StringsJVMKt.endsWith$default(name, "--pending-delete", false, 2, null);
            }
        });
        if (list != null) {
            for (String it : list) {
                File file2 = new File(file, it);
                if (file2.isDirectory() && (lLIZIZ = LIZIZ(file2)) != null) {
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    ChannelMeta channelMetaLIZJ = LIZJ(str, it);
                    if (channelMetaLIZJ == null) {
                        channelMetaLIZJ = new ChannelMeta();
                    }
                    channelMetaLIZJ.setId(lLIZIZ);
                    channelMetaLIZJ.setUpdateTime(Long.valueOf(file2.lastModified()));
                    LJII(str, it, channelMetaLIZJ);
                    LJI(str, it, channelMetaLIZJ);
                }
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ChannelMetaManager migrate: ");
        sb2.append(str);
        sb2.append(" finish, duration: ");
        sb2.append(jCurrentTimeMillis2);
        sb2.append(", size:");
        if (list != null) {
            numValueOf = Integer.valueOf(list.length);
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        GeckoLogger.LIZ(StringBuilderCache.release(sb2));
        Keva keva2 = LIZIZ;
        if (keva2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("repoMigrate");
        }
        keva2.storeBoolean(str, true);
    }

    public static void LJI(String str, String str2, ChannelMeta channelMeta) {
        Keva keva = LIZ;
        if (keva == null) {
            Intrinsics.throwUninitializedPropertyAccessException("repo");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('@');
        sb.append(str2);
        keva.storeString(StringBuilderCache.release(sb), channelMeta.toString());
    }

    public static void LJII(String str, String str2, ChannelMeta channelMeta) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZJ;
        if (concurrentHashMap.get(str) == null) {
            synchronized (concurrentHashMap) {
                if (concurrentHashMap.get(str) == null) {
                    concurrentHashMap.put(str, new ConcurrentHashMap());
                }
            }
        }
        Object obj = concurrentHashMap.get(str);
        if (obj == null) {
            Intrinsics.throwNpe();
        }
        ((Map) obj).put(str2, channelMeta);
    }

    public static Long LIZ(String str, String str2, ChannelMeta channelMeta, String str3) throws NumberFormatException {
        if (channelMeta.getId() == null) {
            return null;
        }
        GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
        String str4 = geckoGlobalManagerInst.getAccessKeyDirs().get(str);
        if (str4 != null) {
            File file = new File(new File(str4, str), str2);
            if (!file.exists()) {
                new C1560430qbG(EventSubType.META_CHANNEL_FILE_NOT_EXIST, str, str2, String.valueOf(channelMeta.getId()), str3, 32).LIZIZ();
                LJFF(str, str2);
                return null;
            }
            if (!new File(file, String.valueOf(channelMeta.getId())).exists()) {
                Long lLIZIZ = LIZIZ(file);
                EventSubType eventSubType = EventSubType.META_VERSION_FILE_NOT_EXIST;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(channelMeta.getId());
                sb.append('-');
                sb.append(lLIZIZ);
                new C1560430qbG(eventSubType, str, str2, StringBuilderCache.release(sb), str3, 32).LIZIZ();
                if (lLIZIZ != null) {
                    channelMeta.setId(lLIZIZ);
                    LJI(str, str2, channelMeta);
                    return lLIZIZ;
                }
                LJFF(str, str2);
                return lLIZIZ;
            }
            return channelMeta.getId();
        }
        return channelMeta.getId();
    }
}
