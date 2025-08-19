package X;

import com.facebook.binaryresource.BinaryResource;
import com.facebook.cache.common.CacheErrorLogger;
import com.facebook.cache.disk.DefaultDiskStorage;
import com.facebook.cache.disk.DiskCacheConfig;
import com.facebook.common.file.FileUtils;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.internal.Supplier;
import com.facebook.common.logging.FLog;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* renamed from: X.0zC9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1890820zC9 implements InterfaceC1890430zBW {
    public InterfaceC1894030zHK get(DiskCacheConfig diskCacheConfig) {
        final int version = diskCacheConfig.getVersion();
        final Supplier<File> baseDirectoryPathSupplier = diskCacheConfig.getBaseDirectoryPathSupplier();
        final String baseDirectoryName = diskCacheConfig.getBaseDirectoryName();
        final Supplier<File> configBaseDirectoryPathSupplier = diskCacheConfig.getConfigBaseDirectoryPathSupplier();
        final String configBaseDirectoryName = diskCacheConfig.getConfigBaseDirectoryName();
        final CacheErrorLogger cacheErrorLogger = diskCacheConfig.getCacheErrorLogger();
        return new InterfaceC1894030zHK(version, baseDirectoryPathSupplier, baseDirectoryName, configBaseDirectoryPathSupplier, configBaseDirectoryName, cacheErrorLogger) { // from class: X.0zHJ
            public static final Class<?> LJII = C1894020zHJ.class;
            public final int LIZ;
            public final Supplier<File> LIZIZ;
            public final String LIZJ;
            public final Supplier<File> LIZLLL;
            public final String LJ;
            public final CacheErrorLogger LJFF;
            public volatile C1894080zHP LJI = new C1894080zHP(null, null);

            @Override // X.InterfaceC1894030zHK
            public final void clearAll() {
                LJIIJJI().clearAll();
            }

            @Override // X.InterfaceC1894030zHK
            public final Collection<InterfaceC1893970zHE> LJFF() {
                return LJIIJJI().LJFF();
            }

            @Override // X.InterfaceC1894030zHK
            public final List<InterfaceC1893970zHE> LJII() {
                return LJIIJJI().LJII();
            }

            @Override // X.InterfaceC1894030zHK
            public final C1352580lC1 getDumpInfo() {
                return LJIIJJI().getDumpInfo();
            }

            @Override // X.InterfaceC1894030zHK
            public final Collection<InterfaceC1893970zHE> getEntries() {
                return LJIIJJI().getEntries();
            }

            @Override // X.InterfaceC1894030zHK
            public final boolean isEnabled() {
                try {
                    return LJIIJJI().isEnabled();
                } catch (IOException unused) {
                    return false;
                }
            }

            @Override // X.InterfaceC1894030zHK
            public final boolean isExternal() {
                try {
                    return LJIIJJI().isExternal();
                } catch (IOException unused) {
                    return false;
                }
            }

            @Override // X.InterfaceC1894030zHK
            public final void LIZ() {
                try {
                    LJIIJJI().LIZ();
                } catch (IOException e) {
                    FLog.e(LJII, "purgeUnexpectedResources", e);
                }
            }

            public final synchronized InterfaceC1894030zHK LJIIJJI() {
                InterfaceC1894030zHK interfaceC1894030zHK;
                File file;
                C1894080zHP c1894080zHP = this.LJI;
                if (c1894080zHP.LIZ == null || (file = c1894080zHP.LIZIZ) == null || !file.exists()) {
                    if (this.LJI.LIZ != null && this.LJI.LIZIZ != null) {
                        C1894180zHZ.LIZIZ(this.LJI.LIZIZ);
                    }
                    LJIIJ();
                }
                interfaceC1894030zHK = this.LJI.LIZ;
                Preconditions.checkNotNull(interfaceC1894030zHK);
                return interfaceC1894030zHK;
            }

            public final void LJIIJ() throws FileUtils.CreateDirectoryException {
                File file = new File(this.LIZIZ.get(), this.LIZJ);
                File file2 = new File(this.LIZLLL.get(), this.LJ);
                try {
                    FileUtils.LIZ(file);
                    Class<?> cls = LJII;
                    FLog.d(cls, "Created cache directory %s", file.getAbsolutePath());
                    try {
                        FileUtils.LIZ(file2);
                    } catch (FileUtils.CreateDirectoryException unused) {
                        FLog.e(cls, "create config directory %s failed", file2.getAbsoluteFile());
                    }
                    FLog.d(cls, "Created config directory %s", file2.getAbsolutePath());
                    this.LJI = new C1894080zHP(file, new DefaultDiskStorage(file, file2, this.LIZ, this.LJFF));
                } catch (FileUtils.CreateDirectoryException e) {
                    this.LJFF.getClass();
                    throw e;
                }
            }

            @Override // X.InterfaceC1894030zHK
            public final long LIZIZ(InterfaceC1893970zHE interfaceC1893970zHE) {
                return LJIIJJI().LIZIZ(interfaceC1893970zHE);
            }

            @Override // X.InterfaceC1894030zHK
            public final long LJ(String str) {
                return LJIIJJI().LJ(str);
            }

            @Override // X.InterfaceC1894030zHK
            public final long remove(String str) {
                return LJIIJJI().remove(str);
            }

            @Override // X.InterfaceC1894030zHK
            public final BinaryResource LIZJ(Object obj, String str) {
                return LJIIJJI().LIZJ(obj, str);
            }

            @Override // X.InterfaceC1894030zHK
            public final boolean LIZLLL(Object obj, String str) {
                return LJIIJJI().LIZLLL(obj, str);
            }

            @Override // X.InterfaceC1894030zHK
            public final boolean LJI(Object obj, String str) {
                return LJIIJJI().LJI(obj, str);
            }

            @Override // X.InterfaceC1894030zHK
            public final Map LJIIIIZZ(Object obj, String str) {
                return LJIIJJI().LJIIIIZZ(obj, str);
            }

            @Override // X.InterfaceC1894030zHK
            public final InterfaceC1894100zHR LJIIIZ(Object obj, String str) {
                return LJIIJJI().LJIIIZ(obj, str);
            }

            {
                this.LIZ = version;
                this.LJFF = cacheErrorLogger;
                this.LIZIZ = baseDirectoryPathSupplier;
                this.LIZJ = baseDirectoryName;
                this.LIZLLL = configBaseDirectoryPathSupplier;
                this.LJ = configBaseDirectoryName;
            }
        };
    }
}
