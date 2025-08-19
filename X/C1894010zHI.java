package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.binaryresource.BinaryResource;
import com.facebook.binaryresource.FileBinaryResource;
import com.facebook.cache.common.CacheErrorLogger;
import com.facebook.cache.common.CacheEventListener;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.common.MultiCacheKey;
import com.facebook.cache.disk.FileCache;
import com.facebook.common.logging.FLog;
import com.facebook.common.statfs.StatFsHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0zHI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1894010zHI implements FileCache {
    public static final Class<?> LJIIZILJ = C1894010zHI.class;
    public static final long LJIJ = TimeUnit.HOURS.toMillis(2);
    public static final long LJIJI = TimeUnit.MINUTES.toMillis(30);
    public static boolean LJIJJ = false;
    public final long LIZ;
    public final long LIZIZ;
    public final CountDownLatch LIZJ;
    public long LIZLLL;
    public final C1894040zHL LJ;
    public final Set<String> LJFF;
    public long LJI;
    public final long LJII;
    public final StatFsHelper LJIIIIZZ;
    public final InterfaceC1894030zHK LJIIIZ;
    public final InterfaceC1890890zCG LJIIJ;
    public final CacheErrorLogger LJIIJJI;
    public final boolean LJIIL;
    public final C1894060zHN LJIILIIL;
    public final C1894110zHS LJIILJJIL;
    public final Object LJIILL = new Object();
    public final float LJIILLIIL;

    @Override // com.facebook.cache.disk.FileCache
    public final void trimToNothing() {
        clearAll();
    }

    @Override // com.facebook.cache.disk.FileCache
    public final long getCount() {
        return this.LJIILIIL.LIZ();
    }

    @Override // com.facebook.cache.disk.FileCache
    public final C1352580lC1 getDumpInfo() {
        return this.LJIIIZ.getDumpInfo();
    }

    @Override // com.facebook.cache.disk.FileCache
    public final long getSize() {
        return this.LJIILIIL.LIZIZ();
    }

    @Override // com.facebook.cache.disk.FileCache
    public final boolean isEnabled() {
        return this.LJIIIZ.isEnabled();
    }

    public final boolean LJ() {
        boolean z;
        this.LJIILJJIL.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1894060zHN c1894060zHN = this.LJIILIIL;
        synchronized (c1894060zHN) {
            z = c1894060zHN.LIZ;
        }
        if (z) {
            long j = this.LJI;
            if (j != -1 && jCurrentTimeMillis - j <= LJIJI) {
                return false;
            }
        }
        return LJFF();
    }

    public final void LJIIIZ() {
        Collection<InterfaceC1893970zHE> collectionLJFF;
        List<InterfaceC1893970zHE> listLJII;
        synchronized (this.LJIILL) {
            try {
                collectionLJFF = this.LJIIIZ.LJFF();
                listLJII = this.LJIIIZ.LJII();
            } catch (IOException unused) {
                FLog.e(LJIIZILJ, "remove config file failed");
            }
            if (collectionLJFF.size() > listLJII.size()) {
                Iterator<InterfaceC1893970zHE> it = collectionLJFF.iterator();
                while (it.hasNext()) {
                    LJI(it.next().getId(), listLJII);
                }
            }
        }
    }

    public final void LJIIJ() {
        StatFsHelper.StorageType storageType;
        if (this.LJIIIZ.isExternal()) {
            storageType = StatFsHelper.StorageType.EXTERNAL;
        } else {
            storageType = StatFsHelper.StorageType.INTERNAL;
        }
        StatFsHelper statFsHelper = this.LJIIIIZZ;
        long jLIZIZ = this.LIZIZ - this.LJIILIIL.LIZIZ();
        statFsHelper.LIZ();
        long availableStorageSpace = statFsHelper.getAvailableStorageSpace(storageType);
        if (availableStorageSpace > 0 && availableStorageSpace >= jLIZIZ) {
            this.LIZLLL = this.LIZIZ;
        } else {
            this.LIZLLL = this.LIZ;
        }
    }

    @Override // com.facebook.cache.disk.FileCache
    public final void clearAll() {
        synchronized (this.LJIILL) {
            try {
                this.LJIIIZ.clearAll();
                ((HashSet) this.LJFF).clear();
                this.LJ.onCleared();
                C1893960zHD.LIZ();
            } catch (IOException | NullPointerException e) {
                CacheErrorLogger cacheErrorLogger = this.LJIIJJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("clearAll: ");
                sb.append(e.getMessage());
                StringBuilderCache.release(sb);
                cacheErrorLogger.getClass();
            }
            this.LJIILIIL.LIZLLL();
        }
    }

    @Override // com.facebook.cache.disk.FileCache
    public final void trimToMinimum() {
        synchronized (this.LJIILL) {
            LJ();
            long jLIZIZ = this.LJIILIIL.LIZIZ();
            long j = this.LJII;
            if (j > 0 && jLIZIZ > 0 && jLIZIZ >= j) {
                double d = 1.0d - (j / jLIZIZ);
                if (d > 0.02d) {
                    LJIIIIZZ(d);
                }
            }
        }
    }

    public final boolean LJFF() {
        Set<String> hashSet;
        boolean z;
        Set<String> set;
        this.LJIILJJIL.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = LJIJ + jCurrentTimeMillis;
        if (this.LJIIL && ((HashSet) this.LJFF).isEmpty()) {
            hashSet = this.LJFF;
        } else if (this.LJIIL) {
            hashSet = new HashSet<>();
        } else {
            hashSet = null;
        }
        try {
            long size = 0;
            long jMax = -1;
            boolean z2 = false;
            int i = 0;
            int i2 = 0;
            int size2 = 0;
            for (InterfaceC1893970zHE interfaceC1893970zHE : this.LJIIIZ.getEntries()) {
                i++;
                size += interfaceC1893970zHE.getSize();
                if (interfaceC1893970zHE.getTimestamp() > j) {
                    i2++;
                    size2 = (int) (size2 + interfaceC1893970zHE.getSize());
                    jMax = Math.max(interfaceC1893970zHE.getTimestamp() - jCurrentTimeMillis, jMax);
                    z2 = true;
                } else if (this.LJIIL) {
                    hashSet.add(interfaceC1893970zHE.getId());
                }
            }
            if (z2) {
                CacheErrorLogger cacheErrorLogger = this.LJIIJJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Future timestamp found in ");
                sb.append(i2);
                sb.append(" files , with a total size of ");
                sb.append(size2);
                sb.append(" bytes, and a maximum time delta of ");
                sb.append(jMax);
                sb.append("ms");
                StringBuilderCache.release(sb);
                cacheErrorLogger.getClass();
            }
            long j2 = i;
            if (this.LJIILIIL.LIZ() == j2 && this.LJIILIIL.LIZIZ() == size) {
                z = true;
            } else {
                if (this.LJIIL && (set = this.LJFF) != hashSet) {
                    ((HashSet) set).clear();
                    this.LJFF.addAll(hashSet);
                }
                C1894060zHN c1894060zHN = this.LJIILIIL;
                synchronized (c1894060zHN) {
                    c1894060zHN.LIZJ = j2;
                    c1894060zHN.LIZIZ = size;
                    z = true;
                    c1894060zHN.LIZ = true;
                }
            }
            LJIIIZ();
            this.LJI = jCurrentTimeMillis;
            return z;
        } catch (IOException e) {
            CacheErrorLogger cacheErrorLogger2 = this.LJIIJJI;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("calcFileCacheSize: ");
            sb2.append(e.getMessage());
            StringBuilderCache.release(sb2);
            cacheErrorLogger2.getClass();
            return false;
        }
    }

    @Override // com.facebook.cache.disk.FileCache
    public final Map<String, String> getResourceConfig(CacheKey cacheKey) {
        List<String> listLIZ = C1787060wUn.LIZ(cacheKey);
        Map mapLJIIIIZZ = null;
        for (int i = 0; i < listLIZ.size(); i++) {
            mapLJIIIIZZ = this.LJIIIZ.LJIIIIZZ(cacheKey, listLIZ.get(i));
            if (mapLJIIIIZZ != null) {
                break;
            }
        }
        return mapLJIIIIZZ;
    }

    public final void LJIIIIZZ(double d) {
        synchronized (this.LJIILL) {
            try {
                this.LJIILIIL.LIZLLL();
                LJ();
                long jLIZIZ = this.LJIILIIL.LIZIZ();
                LIZIZ(jLIZIZ - ((long) (d * jLIZIZ)), CacheEventListener.EvictionReason.CACHE_MANAGER_TRIMMED);
            } catch (IOException e) {
                CacheErrorLogger cacheErrorLogger = this.LJIIJJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("trimBy: ");
                sb.append(e.getMessage());
                StringBuilderCache.release(sb);
                cacheErrorLogger.getClass();
            }
        }
    }

    @Override // com.facebook.cache.disk.FileCache
    public final boolean hasKeySync(CacheKey cacheKey) {
        synchronized (this.LJIILL) {
            List<String> listLIZ = C1787060wUn.LIZ(cacheKey);
            for (int i = 0; i < listLIZ.size(); i++) {
                if (((HashSet) this.LJFF).contains(listLIZ.get(i))) {
                    return true;
                }
            }
            return false;
        }
    }

    public final Collection<InterfaceC1893970zHE> LIZLLL(Collection<InterfaceC1893970zHE> collection) {
        this.LJIILJJIL.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() + LJIJ;
        ArrayList arrayList = new ArrayList(collection.size());
        ArrayList arrayList2 = new ArrayList(collection.size());
        for (InterfaceC1893970zHE interfaceC1893970zHE : collection) {
            if (interfaceC1893970zHE.getTimestamp() > jCurrentTimeMillis) {
                arrayList.add(interfaceC1893970zHE);
            } else {
                arrayList2.add(interfaceC1893970zHE);
            }
        }
        Collections.sort(arrayList2, this.LJIIJ.get());
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    @Override // com.facebook.cache.disk.FileCache
    public final void clearByPercentage(Double d) {
        synchronized (this.LJIILL) {
            boolean zLJ = LJ();
            LJIIJ();
            long jLIZIZ = this.LJIILIIL.LIZIZ();
            if (jLIZIZ > this.LIZLLL && !zLJ) {
                this.LJIILIIL.LIZLLL();
                LJ();
            }
            if (jLIZIZ > ((int) (this.LIZLLL * (1.0d - d.doubleValue())))) {
                try {
                    LIZIZ((long) (this.LIZLLL * (1.0d - d.doubleValue())), CacheEventListener.EvictionReason.USER_FORCED);
                } catch (IOException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    @Override // com.facebook.cache.disk.FileCache
    public final BinaryResource getResource(CacheKey cacheKey) {
        BinaryResource binaryResourceLIZJ;
        C1894050zHM c1894050zHMLIZ = C1894050zHM.LIZ();
        c1894050zHMLIZ.LIZ = cacheKey;
        try {
            synchronized (this.LJIILL) {
                List<String> listLIZ = C1787060wUn.LIZ(cacheKey);
                int i = 0;
                String str = null;
                binaryResourceLIZJ = null;
                while (true) {
                    if (i < listLIZ.size()) {
                        str = listLIZ.get(i);
                        c1894050zHMLIZ.LIZIZ = str;
                        binaryResourceLIZJ = this.LJIIIZ.LIZJ(cacheKey, str);
                        if (binaryResourceLIZJ != null) {
                            this.LJ.onHit(c1894050zHMLIZ);
                            ((HashSet) this.LJFF).add(str);
                            C1893960zHD.LIZJ(str);
                            break;
                        }
                        i++;
                    } else {
                        this.LJ.onMiss(c1894050zHMLIZ);
                        ((HashSet) this.LJFF).remove(str);
                        break;
                    }
                }
            }
            return binaryResourceLIZJ;
        } catch (IOException e) {
            this.LJIIJJI.getClass();
            c1894050zHMLIZ.LJFF = e;
            this.LJ.onReadException(c1894050zHMLIZ);
            return null;
        } finally {
            c1894050zHMLIZ.LIZIZ();
        }
    }

    @Override // com.facebook.cache.disk.FileCache
    public final boolean probe(CacheKey cacheKey) throws Throwable {
        String str;
        String str2 = null;
        try {
            try {
                synchronized (this.LJIILL) {
                    try {
                        List<String> listLIZ = C1787060wUn.LIZ(cacheKey);
                        int i = 0;
                        while (i < listLIZ.size()) {
                            String str3 = listLIZ.get(i);
                            if (this.LJIIIZ.LJI(cacheKey, str3)) {
                                ((HashSet) this.LJFF).add(str3);
                                return true;
                            }
                            i++;
                            str2 = str3;
                        }
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        str = str2;
                        try {
                            throw th;
                        } catch (IOException e) {
                            e = e;
                            C1894050zHM c1894050zHMLIZ = C1894050zHM.LIZ();
                            c1894050zHMLIZ.LIZ = cacheKey;
                            c1894050zHMLIZ.LIZIZ = str;
                            c1894050zHMLIZ.LJFF = e;
                            this.LJ.onReadException(c1894050zHMLIZ);
                            c1894050zHMLIZ.LIZIZ();
                            return false;
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e2) {
            e = e2;
            str = null;
        }
    }

    @Override // com.facebook.cache.disk.FileCache
    public final void remove(CacheKey cacheKey) {
        synchronized (this.LJIILL) {
            try {
                List<String> listLIZ = C1787060wUn.LIZ(cacheKey);
                for (int i = 0; i < listLIZ.size(); i++) {
                    String str = listLIZ.get(i);
                    this.LJIIIZ.remove(str);
                    ((HashSet) this.LJFF).remove(str);
                    this.LJIIIZ.LJ(str);
                    C1893960zHD.LIZIZ(str);
                }
            } catch (IOException e) {
                CacheErrorLogger cacheErrorLogger = this.LJIIJJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("delete: ");
                sb.append(e.getMessage());
                StringBuilderCache.release(sb);
                cacheErrorLogger.getClass();
            }
        }
    }

    @Override // com.facebook.cache.disk.FileCache
    public final void clearByTimestamp(long j) {
        synchronized (this.LJIILL) {
            try {
                Collection collectionLIZJ = LIZJ(this.LJIIIZ.getEntries(), j);
                long jLIZIZ = this.LJIILIIL.LIZIZ();
                try {
                    Iterator it = ((ArrayList) collectionLIZJ).iterator();
                    int i = 0;
                    long j2 = 0;
                    while (it.hasNext()) {
                        InterfaceC1893970zHE interfaceC1893970zHE = (InterfaceC1893970zHE) it.next();
                        long jLIZIZ2 = this.LJIIIZ.LIZIZ(interfaceC1893970zHE);
                        ((HashSet) this.LJFF).remove(interfaceC1893970zHE.getId());
                        this.LJIIIZ.LJ(interfaceC1893970zHE.getId());
                        if (jLIZIZ2 > 0) {
                            i++;
                            j2 += jLIZIZ2;
                            C1894050zHM c1894050zHMLIZ = C1894050zHM.LIZ();
                            c1894050zHMLIZ.LIZIZ = interfaceC1893970zHE.getId();
                            c1894050zHMLIZ.LJI = CacheEventListener.EvictionReason.USER_FORCED;
                            c1894050zHMLIZ.LIZJ = jLIZIZ2;
                            c1894050zHMLIZ.LJ = jLIZIZ - j2;
                            this.LJ.onEviction(c1894050zHMLIZ);
                            c1894050zHMLIZ.LIZIZ();
                        }
                    }
                    this.LJIILIIL.LIZJ(-j2, -i);
                    this.LJIIIZ.LIZ();
                } catch (IOException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } catch (IOException e2) {
                CacheErrorLogger cacheErrorLogger = this.LJIIJJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("evictAboveSize: ");
                sb.append(e2.getMessage());
                StringBuilderCache.release(sb);
                cacheErrorLogger.getClass();
            }
        }
    }

    @Override // com.facebook.cache.disk.FileCache
    public final long clearOldEntries(long j) {
        long jMax;
        synchronized (this.LJIILL) {
            try {
                this.LJIILJJIL.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                Collection<InterfaceC1893970zHE> entries = this.LJIIIZ.getEntries();
                long jLIZIZ = this.LJIILIIL.LIZIZ();
                int i = 0;
                long j2 = 0;
                jMax = 0;
                for (InterfaceC1893970zHE interfaceC1893970zHE : entries) {
                    try {
                        long jMax2 = Math.max(1L, Math.abs(jCurrentTimeMillis - interfaceC1893970zHE.getTimestamp()));
                        if (jMax2 >= j) {
                            long jLIZIZ2 = this.LJIIIZ.LIZIZ(interfaceC1893970zHE);
                            ((HashSet) this.LJFF).remove(interfaceC1893970zHE.getId());
                            this.LJIIIZ.LJ(interfaceC1893970zHE.getId());
                            C1893960zHD.LIZIZ(interfaceC1893970zHE.getId());
                            if (jLIZIZ2 > 0) {
                                i++;
                                j2 += jLIZIZ2;
                                C1894050zHM c1894050zHMLIZ = C1894050zHM.LIZ();
                                c1894050zHMLIZ.LIZIZ = interfaceC1893970zHE.getId();
                                c1894050zHMLIZ.LJI = CacheEventListener.EvictionReason.CONTENT_STALE;
                                c1894050zHMLIZ.LIZJ = jLIZIZ2;
                                c1894050zHMLIZ.LJ = jLIZIZ - j2;
                                this.LJ.onEviction(c1894050zHMLIZ);
                                c1894050zHMLIZ.LIZIZ();
                            }
                        } else {
                            jMax = Math.max(jMax, jMax2);
                        }
                    } catch (IOException e) {
                        e = e;
                        CacheErrorLogger cacheErrorLogger = this.LJIIJJI;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("clearOldEntries: ");
                        sb.append(e.getMessage());
                        StringBuilderCache.release(sb);
                        cacheErrorLogger.getClass();
                        return jMax;
                    }
                }
                this.LJIIIZ.LIZ();
                if (i > 0) {
                    LJ();
                    this.LJIILIIL.LIZJ(-j2, -i);
                }
            } catch (IOException e2) {
                e = e2;
                jMax = 0;
            }
        }
        return jMax;
    }

    @Override // com.facebook.cache.disk.FileCache
    public final boolean hasKey(CacheKey cacheKey) {
        synchronized (this.LJIILL) {
            if (LJIJJ) {
                List<String> listLIZ = C1787060wUn.LIZ(cacheKey);
                for (int i = 0; i < listLIZ.size(); i++) {
                    if (((HashSet) this.LJFF).contains(listLIZ.get(i))) {
                        return true;
                    }
                }
                for (int i2 = 0; i2 < listLIZ.size(); i2++) {
                    try {
                        String str = listLIZ.get(i2);
                        if (this.LJIIIZ.LIZLLL(cacheKey, str)) {
                            ((HashSet) this.LJFF).add(str);
                            return true;
                        }
                    } catch (IOException unused) {
                        return false;
                    }
                }
                return false;
            }
            if (hasKeySync(cacheKey)) {
                return true;
            }
            try {
                List<String> listLIZ2 = C1787060wUn.LIZ(cacheKey);
                for (int i3 = 0; i3 < listLIZ2.size(); i3++) {
                    String str2 = listLIZ2.get(i3);
                    if (this.LJIIIZ.LIZLLL(cacheKey, str2)) {
                        ((HashSet) this.LJFF).add(str2);
                        return true;
                    }
                }
                return false;
            } catch (IOException unused2) {
                return false;
            }
        }
    }

    public static Collection LIZJ(Collection collection, long j) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            InterfaceC1893970zHE interfaceC1893970zHE = (InterfaceC1893970zHE) it.next();
            if (interfaceC1893970zHE.getTimestamp() < j) {
                arrayList.add(interfaceC1893970zHE);
            }
        }
        return arrayList;
    }

    public final void LJI(String str, Collection<InterfaceC1893970zHE> collection) throws IOException {
        Iterator<InterfaceC1893970zHE> it = collection.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().getId())) {
                return;
            }
        }
        try {
            this.LJIIIZ.LJ(str);
        } catch (IOException e) {
            throw e;
        }
    }

    public final InterfaceC1894100zHR LJII(CacheKey cacheKey, String str) {
        synchronized (this.LJIILL) {
            boolean zLJ = LJ();
            LJIIJ();
            long jLIZIZ = this.LJIILIIL.LIZIZ();
            if (jLIZIZ > this.LIZLLL && !zLJ) {
                this.LJIILIIL.LIZLLL();
                LJ();
            }
            long j = this.LIZLLL;
            if (jLIZIZ > j) {
                LIZIZ((long) (j * (1.0f - this.LJIILLIIL)), CacheEventListener.EvictionReason.CACHE_FULL);
            }
        }
        return this.LJIIIZ.LJIIIZ(cacheKey, str);
    }

    public final void LIZIZ(long j, CacheEventListener.EvictionReason evictionReason) throws IOException {
        try {
            Collection<InterfaceC1893970zHE> collectionLIZLLL = LIZLLL(this.LJIIIZ.getEntries());
            long jLIZIZ = this.LJIILIIL.LIZIZ();
            long j2 = jLIZIZ - j;
            Iterator it = ((ArrayList) collectionLIZLLL).iterator();
            int i = 0;
            long j3 = 0;
            while (it.hasNext()) {
                InterfaceC1893970zHE interfaceC1893970zHE = (InterfaceC1893970zHE) it.next();
                if (j3 > j2) {
                    break;
                }
                long jLIZIZ2 = this.LJIIIZ.LIZIZ(interfaceC1893970zHE);
                ((HashSet) this.LJFF).remove(interfaceC1893970zHE.getId());
                this.LJIIIZ.LJ(interfaceC1893970zHE.getId());
                if (jLIZIZ2 > 0) {
                    i++;
                    j3 += jLIZIZ2;
                    C1894050zHM c1894050zHMLIZ = C1894050zHM.LIZ();
                    c1894050zHMLIZ.LIZIZ = interfaceC1893970zHE.getId();
                    c1894050zHMLIZ.LJI = evictionReason;
                    c1894050zHMLIZ.LIZJ = jLIZIZ2;
                    c1894050zHMLIZ.LJ = jLIZIZ - j3;
                    c1894050zHMLIZ.LIZLLL = j;
                    this.LJ.onEviction(c1894050zHMLIZ);
                    c1894050zHMLIZ.LIZIZ();
                }
            }
            this.LJIILIIL.LIZJ(-j3, -i);
            this.LJIIIZ.LIZ();
        } catch (IOException e) {
            CacheErrorLogger cacheErrorLogger = this.LJIIJJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("evictAboveSize: ");
            sb.append(e.getMessage());
            StringBuilderCache.release(sb);
            cacheErrorLogger.getClass();
            throw e;
        }
    }

    @Override // com.facebook.cache.disk.FileCache
    public final BinaryResource insert(CacheKey cacheKey, InterfaceC1891090zCa interfaceC1891090zCa) {
        String strLIZIZ;
        C1894050zHM c1894050zHMLIZ = C1894050zHM.LIZ();
        c1894050zHMLIZ.LIZ = cacheKey;
        this.LJ.onWriteAttempt(c1894050zHMLIZ);
        synchronized (this.LJIILL) {
            try {
                if (cacheKey instanceof MultiCacheKey) {
                    strLIZIZ = C1787060wUn.LIZIZ(((MultiCacheKey) cacheKey).getCacheKeys().get(0));
                } else {
                    strLIZIZ = C1787060wUn.LIZIZ(cacheKey);
                }
            } catch (UnsupportedEncodingException e) {
                throw new RuntimeException(e);
            }
        }
        c1894050zHMLIZ.LIZIZ = strLIZIZ;
        try {
            try {
                InterfaceC1894100zHR interfaceC1894100zHRLJII = LJII(cacheKey, strLIZIZ);
                try {
                    C1894120zHT c1894120zHT = (C1894120zHT) interfaceC1894100zHRLJII;
                    c1894120zHT.LIZIZ(interfaceC1891090zCa);
                    FileBinaryResource fileBinaryResourceLIZ = LIZ(c1894120zHT, cacheKey, strLIZIZ);
                    c1894050zHMLIZ.LIZJ = fileBinaryResourceLIZ.size();
                    c1894050zHMLIZ.LJ = this.LJIILIIL.LIZIZ();
                    this.LJ.onWriteSuccess(c1894050zHMLIZ);
                    if (c1894120zHT.LIZIZ.exists() && !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(c1894120zHT.LIZIZ)) {
                        FLog.e(LJIIZILJ, "Failed to delete temp file");
                    }
                    return fileBinaryResourceLIZ;
                } catch (Throwable th) {
                    C1894120zHT c1894120zHT2 = (C1894120zHT) interfaceC1894100zHRLJII;
                    if (c1894120zHT2.LIZIZ.exists() && !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(c1894120zHT2.LIZIZ)) {
                        FLog.e(LJIIZILJ, "Failed to delete temp file");
                    }
                    throw th;
                }
            } finally {
                c1894050zHMLIZ.LIZIZ();
            }
        } catch (IOException e2) {
            c1894050zHMLIZ.LJFF = e2;
            this.LJ.onWriteException(c1894050zHMLIZ);
            FLog.e(LJIIZILJ, "Failed inserting a file into the cache", e2);
            throw e2;
        }
    }

    public final FileBinaryResource LIZ(C1894120zHT c1894120zHT, CacheKey cacheKey, String str) {
        FileBinaryResource fileBinaryResourceLIZ;
        synchronized (this.LJIILL) {
            fileBinaryResourceLIZ = c1894120zHT.LIZ();
            ((HashSet) this.LJFF).add(str);
            this.LJIILIIL.LIZJ(fileBinaryResourceLIZ.size(), 1L);
            if (C1893960zHD.LIZIZ) {
                try {
                    HashMap<String, Integer> map = C1893960zHD.LIZJ;
                    if (map.size() > C1893960zHD.LIZ) {
                        map.clear();
                    }
                    map.put(str, 1);
                } catch (Throwable th) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("newDiskCacheVisitCount: Throwable = ");
                    sb.append(th);
                    FLog.d("DiskCacheUtil", StringBuilderCache.release(sb));
                }
            }
        }
        return fileBinaryResourceLIZ;
    }

    public C1894010zHI(InterfaceC1894030zHK interfaceC1894030zHK, InterfaceC1890890zCG interfaceC1890890zCG, C1890840zCB c1890840zCB, CacheEventListener cacheEventListener, CacheErrorLogger cacheErrorLogger, Executor executor, boolean z, float f) {
        this.LIZ = c1890840zCB.LIZIZ;
        long j = c1890840zCB.LIZJ;
        this.LIZIZ = j;
        this.LIZLLL = j;
        this.LJIIIIZZ = StatFsHelper.getInstance();
        this.LJIIIZ = interfaceC1894030zHK;
        this.LJIIJ = interfaceC1890890zCG;
        this.LJI = -1L;
        C1894040zHL c1894040zHL = new C1894040zHL();
        this.LJ = c1894040zHL;
        ((CopyOnWriteArrayList) c1894040zHL.a).add(cacheEventListener);
        this.LJII = c1890840zCB.LIZ;
        this.LJIIJJI = cacheErrorLogger;
        this.LJIILIIL = new C1894060zHN();
        this.LJIILJJIL = C1894110zHS.LIZ;
        this.LJIILLIIL = f;
        this.LJIIL = z;
        this.LJFF = new HashSet();
        if (z) {
            this.LIZJ = new CountDownLatch(1);
            executor.execute(new Runnable() { // from class: X.0zHO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    synchronized (this.a.LJIILL) {
                        this.a.LJ();
                    }
                    this.a.getClass();
                    this.a.LIZJ.countDown();
                }
            });
        } else {
            this.LIZJ = new CountDownLatch(0);
        }
    }
}
