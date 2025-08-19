package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.AppSettingsManager;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.policy.meta.MetaDataItem;
import com.bytedance.geckox.policy.meta.MetaDataItemNew;
import com.bytedance.geckox.utils.CloseableUtils;
import com.bytedance.iesgurd.core.EventSubType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qb6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1560330qb6 {
    public static final Map<String, ConcurrentHashMap<String, MetaDataItemNew>> LIZ = new ConcurrentHashMap();
    public static final Map<String, File> LIZIZ = new ConcurrentHashMap();
    public static final Map<String, Boolean> LIZJ = new ConcurrentHashMap();
    public static final C1570170qqy LIZLLL = new C1570170qqy("meta-timer-task");
    public static final Looper LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();

    public static void LJIIIZ() throws IOException {
        ObjectOutputStream objectOutputStream;
        for (Map.Entry entry : ((ConcurrentHashMap) LIZJ).entrySet()) {
            String str = (String) entry.getKey();
            if (((Boolean) entry.getValue()).booleanValue()) {
                Map<String, ConcurrentHashMap<String, MetaDataItemNew>> map = LIZ;
                if (((ConcurrentHashMap) map).get(str) != null) {
                    ((ConcurrentHashMap) LIZJ).put(str, Boolean.FALSE);
                    try {
                        if (!LIZ(str)) {
                            LIZLLL(str);
                        }
                        objectOutputStream = new ObjectOutputStream(new FileOutputStream((File) ((ConcurrentHashMap) LIZIZ).get(str)));
                        try {
                            objectOutputStream.writeObject(((ConcurrentHashMap) map).get(str));
                            StringBuilder sb = StringBuilderCache.get();
                            GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
                            Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
                            sb.append(geckoGlobalManagerInst.getAccessKeyDirs().get(str));
                            String str2 = File.separator;
                            sb.append(str2);
                            sb.append(str);
                            sb.append(str2);
                            sb.append("metaData.json");
                            C1560420qbF.LIZJ(new File(StringBuilderCache.release(sb)));
                        } catch (Throwable th) {
                            th = th;
                            try {
                                CatcherTrace.reportThrowable(th, "c.b.gec5.pol3.met3.MetaDataManager", "writeMetaDataImmediately", "java/lang/Throwable", ProfileManager.VERSION);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("MetaDataManager: writeToMetaData occurs exception: ");
                                sb2.append(th.getMessage());
                                GeckoLogger.LIZ(StringBuilderCache.release(sb2));
                            } finally {
                                CloseableUtils.close(objectOutputStream);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        objectOutputStream = null;
                    }
                } else {
                    continue;
                }
            }
        }
    }

    public static boolean LIZ(String str) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZIZ;
        if (concurrentHashMap.get(str) != null) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
        sb.append(geckoGlobalManagerInst.getAccessKeyDirs().get(str));
        String str2 = File.separator;
        sb.append(str2);
        sb.append(str);
        sb.append(str2);
        sb.append("metaDataNew.json");
        File file = new File(StringBuilderCache.release(sb));
        if (file.exists()) {
            concurrentHashMap.put(str, file);
            return true;
        }
        return false;
    }

    public static void LIZLLL(String str) throws IOException {
        StringBuilder sb = StringBuilderCache.get();
        GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
        sb.append(geckoGlobalManagerInst.getAccessKeyDirs().get(str));
        String str2 = File.separator;
        sb.append(str2);
        sb.append(str);
        sb.append(str2);
        sb.append("metaDataNew.json");
        File file = new File(StringBuilderCache.release(sb));
        File parentFile = file.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        file.createNewFile();
        ((ConcurrentHashMap) LIZIZ).put(str, file);
    }

    public static ConcurrentHashMap LJFF(String str) {
        C1560420qbF.LIZJ((File) ((ConcurrentHashMap) LIZIZ).get(str));
        StringBuilder sb = StringBuilderCache.get();
        GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
        sb.append(geckoGlobalManagerInst.getAccessKeyDirs().get(str));
        String str2 = File.separator;
        sb.append(str2);
        sb.append(str);
        sb.append(str2);
        sb.append("metaData.json");
        C1560420qbF.LIZJ(new File(StringBuilderCache.release(sb)));
        AppSettingsManager appSettingsManagerInst = AppSettingsManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(appSettingsManagerInst, "AppSettingsManager.inst()");
        Map<String, ArrayList<String>> cleanChannels = appSettingsManagerInst.getCleanChannels();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        ((ConcurrentHashMap) LIZ).put(str, concurrentHashMap);
        if (cleanChannels != null && cleanChannels.get(str) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ArrayList<String> arrayList = cleanChannels.get(str);
            if (arrayList == null) {
                Intrinsics.throwNpe();
            }
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                String channel = it.next();
                MetaDataItemNew metaDataItemNew = new MetaDataItemNew(jCurrentTimeMillis, true, 0L);
                Intrinsics.checkExpressionValueIsNotNull(channel, "channel");
                concurrentHashMap.put(channel, metaDataItemNew);
            }
            ((ConcurrentHashMap) LIZJ).put(str, Boolean.TRUE);
        }
        return concurrentHashMap;
    }

    public static ConcurrentHashMap LJ(String str) {
        Set<String> setKeySet;
        ObjectInputStream objectInputStream;
        ConcurrentHashMap concurrentHashMapLJFF;
        ConcurrentHashMap concurrentHashMapLJFF2;
        AppSettingsManager appSettingsManagerInst = AppSettingsManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(appSettingsManagerInst, "AppSettingsManager.inst()");
        Map<String, String> cleanGroupMap = appSettingsManagerInst.getCleanGroupMap();
        ObjectInputStream objectInputStream2 = null;
        Object obj = null;
        Object obj2 = null;
        if (cleanGroupMap != null && (setKeySet = cleanGroupMap.keySet()) != null && setKeySet.contains(str)) {
            GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
            Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
            String str2 = geckoGlobalManagerInst.getAccessKeyDirs().get(str);
            if (str2 != null) {
                Map<String, ConcurrentHashMap<String, MetaDataItemNew>> map = LIZ;
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
                if (concurrentHashMap.get(str) == null) {
                    if (Intrinsics.areEqual(Looper.myLooper(), LJ)) {
                        return null;
                    }
                    synchronized (map) {
                        try {
                            if (((ConcurrentHashMap) map).get(str) == null) {
                                try {
                                    if (LIZ(str)) {
                                        Object obj3 = ((ConcurrentHashMap) LIZIZ).get(str);
                                        if (obj3 == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        objectInputStream = new ObjectInputStream(new FileInputStream((File) obj3));
                                        try {
                                            Object object = objectInputStream.readObject();
                                            if (object instanceof ConcurrentHashMap) {
                                                obj = object;
                                            }
                                            concurrentHashMapLJFF = (ConcurrentHashMap) obj;
                                            if (concurrentHashMapLJFF == null) {
                                                concurrentHashMapLJFF = LJFF(str);
                                            } else {
                                                AppSettingsManager appSettingsManagerInst2 = AppSettingsManager.inst();
                                                Intrinsics.checkExpressionValueIsNotNull(appSettingsManagerInst2, "AppSettingsManager.inst()");
                                                Map<String, ArrayList<String>> cleanChannels = appSettingsManagerInst2.getCleanChannels();
                                                if (cleanChannels != null && cleanChannels.get(str) != null) {
                                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                                    ArrayList<String> arrayList = cleanChannels.get(str);
                                                    if (arrayList == null) {
                                                        Intrinsics.throwNpe();
                                                    }
                                                    Iterator<String> it = arrayList.iterator();
                                                    while (it.hasNext()) {
                                                        String channel = it.next();
                                                        if (concurrentHashMapLJFF.get(channel) == null) {
                                                            MetaDataItemNew metaDataItemNew = new MetaDataItemNew(jCurrentTimeMillis, true, 0L);
                                                            Intrinsics.checkExpressionValueIsNotNull(channel, "channel");
                                                            concurrentHashMapLJFF.put(channel, metaDataItemNew);
                                                            ((ConcurrentHashMap) LIZJ).put(str, Boolean.TRUE);
                                                        }
                                                    }
                                                }
                                            }
                                            ((ConcurrentHashMap) LIZ).put(str, concurrentHashMapLJFF);
                                            CloseableUtils.close(objectInputStream);
                                        } catch (Exception e) {
                                            e = e;
                                            objectInputStream2 = objectInputStream;
                                            CatcherTrace.reportThrowable(e, "c.b.gec5.pol3.met3.MetaDataManager", "getStoredMetaData", "java/lang/Exception", ProfileManager.VERSION);
                                            C1559850qaK.LIZ(EventSubType.BLOCK_IO_ERROR, e.getMessage(), "");
                                            ConcurrentHashMap concurrentHashMapLJFF3 = LJFF(str);
                                            CloseableUtils.close(objectInputStream2);
                                            concurrentHashMapLJFF = concurrentHashMapLJFF3;
                                            return concurrentHashMapLJFF;
                                        } catch (Throwable th) {
                                            th = th;
                                            CloseableUtils.close(objectInputStream);
                                            throw th;
                                        }
                                    } else {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append(str2);
                                        String str3 = File.separator;
                                        sb.append(str3);
                                        sb.append(str);
                                        sb.append(str3);
                                        sb.append("metaData.json");
                                        File file = new File(StringBuilderCache.release(sb));
                                        if (file.exists()) {
                                            C1559850qaK.LIZ(EventSubType.META_DATA_MOVE, str, "");
                                            objectInputStream = new ObjectInputStream(new FileInputStream(file));
                                            try {
                                                concurrentHashMapLJFF2 = new ConcurrentHashMap();
                                                ((ConcurrentHashMap) map).put(str, concurrentHashMapLJFF2);
                                                Object object2 = objectInputStream.readObject();
                                                if (object2 instanceof ConcurrentHashMap) {
                                                    obj2 = object2;
                                                }
                                                ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) obj2;
                                                if (concurrentHashMap2 != null) {
                                                    for (Map.Entry entry : concurrentHashMap2.entrySet()) {
                                                        String str4 = (String) entry.getKey();
                                                        MetaDataItem metaDataItem = (MetaDataItem) entry.getValue();
                                                        concurrentHashMapLJFF2.put(str4, new MetaDataItemNew(metaDataItem.getLastReadTimeStamp(), metaDataItem.getAllowUpdate(), 0L));
                                                    }
                                                    ((ConcurrentHashMap) LIZJ).put(str, Boolean.TRUE);
                                                    LJIIIZ();
                                                } else {
                                                    ConcurrentHashMap concurrentHashMapLJFF4 = LJFF(str);
                                                    CloseableUtils.close(objectInputStream);
                                                    return concurrentHashMapLJFF4;
                                                }
                                            } catch (Exception e2) {
                                                e = e2;
                                                objectInputStream2 = objectInputStream;
                                                CatcherTrace.reportThrowable(e, "c.b.gec5.pol3.met3.MetaDataManager", "getStoredMetaData", "java/lang/Exception", ProfileManager.VERSION);
                                                C1559850qaK.LIZ(EventSubType.BLOCK_IO_ERROR, e.getMessage(), "");
                                                ConcurrentHashMap concurrentHashMapLJFF32 = LJFF(str);
                                                CloseableUtils.close(objectInputStream2);
                                                concurrentHashMapLJFF = concurrentHashMapLJFF32;
                                                return concurrentHashMapLJFF;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                CloseableUtils.close(objectInputStream);
                                                throw th;
                                            }
                                        } else {
                                            concurrentHashMapLJFF2 = LJFF(str);
                                            objectInputStream = null;
                                        }
                                        concurrentHashMapLJFF = concurrentHashMapLJFF2;
                                        CloseableUtils.close(objectInputStream);
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                }
                                return concurrentHashMapLJFF;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            objectInputStream = null;
                        }
                    }
                }
                return (ConcurrentHashMap) concurrentHashMap.get(str);
            }
        }
        return null;
    }

    public static boolean LJI(String str, String str2) {
        ConcurrentHashMap concurrentHashMapLJ;
        MetaDataItemNew metaDataItemNew;
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0 && (concurrentHashMapLJ = LJ(str)) != null && (metaDataItemNew = (MetaDataItemNew) concurrentHashMapLJ.get(str2)) != null && !metaDataItemNew.getAllowUpdate()) {
            return true;
        }
        return false;
    }

    public static void LJII(String str, String str2) {
        MetaDataItemNew metaDataItemNew;
        ConcurrentHashMap concurrentHashMapLJ = LJ(str);
        if (concurrentHashMapLJ != null && (metaDataItemNew = (MetaDataItemNew) concurrentHashMapLJ.get(str2)) != null && !metaDataItemNew.getAllowUpdate()) {
            metaDataItemNew.setAllowUpdate(true);
            ((ConcurrentHashMap) LIZJ).put(str, Boolean.TRUE);
        }
    }

    public static Pair LJIIIIZZ(long j, String str, String str2) {
        ConcurrentHashMap concurrentHashMapLJ = LJ(str);
        long lastCleanTimeStamp = 0;
        if (concurrentHashMapLJ != null && concurrentHashMapLJ.get(str2) != null) {
            Object obj = concurrentHashMapLJ.get(str2);
            if (obj == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(obj, "channelMetaData[channel]!!");
            MetaDataItemNew metaDataItemNew = (MetaDataItemNew) obj;
            metaDataItemNew.setLastReadTimeStamp(j);
            ((ConcurrentHashMap) LIZJ).put(str, Boolean.TRUE);
            boolean z = !metaDataItemNew.getAllowUpdate();
            if (z && metaDataItemNew.getLastCleanTimeStamp() > 0) {
                lastCleanTimeStamp = j - metaDataItemNew.getLastCleanTimeStamp();
            }
            return new Pair(Boolean.valueOf(z), Long.valueOf(lastCleanTimeStamp));
        }
        return new Pair(Boolean.FALSE, 0L);
    }

    public static long LIZIZ(int i, int i2, boolean z, boolean z2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jLIZJ = 0;
        for (Map.Entry entry : ((ConcurrentHashMap) LIZ).entrySet()) {
            jLIZJ += LIZJ((String) entry.getKey(), (ConcurrentHashMap) entry.getValue(), jCurrentTimeMillis, z, i, i2);
        }
        if (z2) {
            LJIIIZ();
        }
        return jLIZJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long LIZJ(java.lang.String r22, java.util.Map r23, long r24, boolean r26, int r27, int r28) {
        /*
            r6 = r27
            long r0 = (long) r6
            r2 = 24
            long r2 = (long) r2
            long r0 = r0 * r2
            r2 = 60
            long r2 = (long) r2
            long r0 = r0 * r2
            long r0 = r0 * r2
            r2 = 1000(0x3e8, float:1.401E-42)
            long r2 = (long) r2
            long r0 = r0 * r2
            com.bytedance.geckox.GeckoGlobalManager r3 = com.bytedance.geckox.GeckoGlobalManager.inst()
            java.lang.String r2 = "GeckoGlobalManager.inst()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r3, r2)
            java.util.Map r2 = r3.getAccessKeyDirs()
            r7 = r22
            java.lang.Object r2 = r2.get(r7)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto Leb
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            r3.append(r2)
            java.lang.String r2 = java.io.File.separator
            r3.append(r2)
            r3.append(r7)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            java.util.Set r2 = r23.entrySet()
            java.util.Iterator r13 = r2.iterator()
            r11 = 0
        L44:
            boolean r2 = r13.hasNext()
            if (r2 == 0) goto Lea
            java.lang.Object r2 = r13.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r4 = r2.getKey()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r10 = r2.getValue()
            com.bytedance.geckox.policy.meta.MetaDataItemNew r10 = (com.bytedance.geckox.policy.meta.MetaDataItemNew) r10
            long r2 = r10.getLastReadTimeStamp()
            long r8 = r24 - r2
            int r2 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r2 < 0) goto L44
            java.io.File r9 = new java.io.File
            r9.<init>(r5, r4)
            boolean r2 = r9.exists()
            if (r2 == 0) goto L44
            long r2 = X.C1560420qbF.LJ(r9)
            long r11 = r11 + r2
            if (r26 == 0) goto L44
            long r2 = java.lang.System.currentTimeMillis()
            r8 = 0
            r10.setAllowUpdate(r8)
            r10.setLastCleanTimeStamp(r2)
            java.util.Map<java.lang.String, java.lang.Boolean> r3 = X.C1560330qb6.LIZJ
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            java.util.concurrent.ConcurrentHashMap r3 = (java.util.concurrent.ConcurrentHashMap) r3
            r3.put(r7, r2)
            X.C1560340qb7.LJFF(r7, r4)
            java.lang.Long r8 = X.C1540780q5Z.LIZ(r9)
            java.lang.String r3 = r9.getAbsolutePath()
            java.lang.String r2 = "channelDir.absolutePath"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r3, r2)
            boolean r2 = X.C1557400qWN.LJ(r3)
            if (r2 == 0) goto Le7
            java.io.File r2 = new java.io.File
            r2.<init>(r3)
            boolean r2 = X.C1560420qbF.LIZJ(r2)
            X.C1557400qWN.LJFF(r3)
            if (r2 == 0) goto Le7
            r21 = 202(0xca, float:2.83E-43)
        Lb2:
            X.0qWa r14 = new X.0qWa
            com.bytedance.iesgurd.statistic.model.CleanStrategy r15 = com.bytedance.iesgurd.statistic.model.CleanStrategy.EXPIRE_TIME
            if (r8 == 0) goto Le4
            long r19 = r8.longValue()
        Lbc:
            com.bytedance.geckox.AppSettingsManager r3 = com.bytedance.geckox.AppSettingsManager.inst()
            java.lang.String r2 = "AppSettingsManager.inst()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r3, r2)
            java.util.Map r2 = r3.getCleanGroupMap()
            java.lang.Object r2 = r2.get(r7)
            java.lang.String r2 = (java.lang.String) r2
            r16 = r28
            r22 = r6
            r23 = r2
            r18 = r4
            r17 = r7
            r14.<init>(r15, r16, r17, r18, r19, r21, r22, r23)
            r14.LIZIZ()
            X.C1557370qWK.LIZ(r7, r4)
            goto L44
        Le4:
            r19 = 0
            goto Lbc
        Le7:
            r21 = 203(0xcb, float:2.84E-43)
            goto Lb2
        Lea:
            return r11
        Leb:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1560330qb6.LIZJ(java.lang.String, java.util.Map, long, boolean, int, int):long");
    }
}
