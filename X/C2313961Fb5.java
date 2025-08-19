package X;

import bytekn.foundation.io.file.FileManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.property.ToolRecordUnifyDeleteEffectFile;
import com.ss.ugc.android.ckresource.cache.CKCacheDBManager;
import com.ss.ugc.android.ckresource.cache.CKCacheManager;
import com.ss.ugc.android.davinciresource.jni.CKCacheInfo;
import com.ss.ugc.android.davinciresource.jni.CacheType;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1Fb5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2313961Fb5 implements InterfaceC761370Tn2 {
    public final Set<String> LIZ;
    public final Set<String> LIZIZ;
    public final boolean LIZJ;
    public final CacheType LIZLLL;
    public boolean LJ;
    public final boolean LJFF;
    public final List<File> LJI;

    public final void LIZIZ() {
        Iterator it = ((ArrayList) this.LJI).iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            if (this.LIZJ) {
                C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("deleteFile: ");
                sb.append(file.getPath());
                C1G59.LJIILJJIL(c1339120kqJ, "PreFetchBeautyData", StringBuilderCache.release(sb));
                String path = file.getPath();
                Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                FileManager.LIZ.getClass();
                FileManager.LJIILJJIL(path);
                if (ToolRecordUnifyDeleteEffectFile.LIZ(8)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("deleteDataBase: ");
                    sb2.append(file.getName());
                    C1G59.LJIILJJIL(c1339120kqJ, "PreFetchBeautyData", StringBuilderCache.release(sb2));
                    CKCacheManager cKCacheManagerLIZ = CKCacheManager.LJII.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                    if (cKCacheManagerLIZ != null) {
                        CacheType cacheType = this.LIZLLL;
                        String name = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        CKCacheInfo cKCacheInfo = new CKCacheInfo();
                        cKCacheInfo.setPrimaryKey(name);
                        cKCacheInfo.setType(cacheType);
                        if (cKCacheInfo.getType() == CacheType.Algorithm) {
                            String primaryKey = cKCacheInfo.getPrimaryKey();
                            Intrinsics.checkExpressionValueIsNotNull(primaryKey, "cacheInfo.primaryKey");
                            cKCacheInfo.setPrimaryKey(CKCacheManager.LJ(primaryKey));
                        }
                        CKCacheDBManager cKCacheDBManagerLIZIZ = cKCacheManagerLIZ.LIZIZ();
                        String primaryKey2 = cKCacheInfo.getPrimaryKey();
                        Intrinsics.checkExpressionValueIsNotNull(primaryKey2, "cacheInfo.primaryKey");
                        CacheType type = cKCacheInfo.getType();
                        Intrinsics.checkExpressionValueIsNotNull(type, "cacheInfo.type");
                        cKCacheDBManagerLIZIZ.LJFF(type, primaryKey2);
                    }
                }
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
            C2268221DjV.LIZ().LIZ().getMonitor().LIZIZ(file);
        }
        ((ArrayList) this.LJI).clear();
    }

    @Override // X.InterfaceC761370Tn2
    public final void LIZ(File file, boolean z) {
        Intrinsics.checkNotNullParameter(file, "file");
        if (this.LJFF && z && file.isDirectory()) {
            return;
        }
        if (!this.LJ && file.isDirectory()) {
            return;
        }
        Iterator<T> it = this.LIZ.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String path = file.getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            if (StringsKt__StringsJVMKt.startsWith$default(path, (String) next, false, 2, null)) {
                if (i != -1) {
                    return;
                }
            } else {
                i++;
            }
        }
        Iterator<T> it2 = this.LIZIZ.iterator();
        int i2 = 0;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String path2 = file.getPath();
            Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
            if (StringsKt__StringsKt.contains$default((CharSequence) path2, (CharSequence) next2, false, 2, (Object) null)) {
                if (i2 != -1) {
                    return;
                }
            } else {
                i2++;
            }
        }
        ((ArrayList) this.LJI).add(0, file);
    }

    public C2313961Fb5(Set prefixWhiteList, Set inclusionWhiteList, boolean z, CacheType cacheType, int i) {
        prefixWhiteList = (i & 1) != 0 ? SetsKt__SetsKt.emptySet() : prefixWhiteList;
        inclusionWhiteList = (i & 2) != 0 ? SetsKt__SetsKt.emptySet() : inclusionWhiteList;
        z = (i & 4) != 0 ? false : z;
        cacheType = (i & 8) != 0 ? CacheType.Effect : cacheType;
        Intrinsics.checkNotNullParameter(prefixWhiteList, "prefixWhiteList");
        Intrinsics.checkNotNullParameter(inclusionWhiteList, "inclusionWhiteList");
        Intrinsics.checkNotNullParameter(cacheType, "cacheType");
        this.LIZ = prefixWhiteList;
        this.LIZIZ = inclusionWhiteList;
        this.LIZJ = z;
        this.LIZLLL = cacheType;
        this.LJFF = true;
        this.LJI = new ArrayList();
    }
}
