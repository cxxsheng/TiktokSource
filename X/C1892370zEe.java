package X;

import android.text.TextUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.config.DefaultLightenConfig;
import com.facebook.binaryresource.BinaryResource;
import com.facebook.binaryresource.FileBinaryResource;
import com.facebook.cache.common.CacheEvent;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.disk.FileCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.reflect.KProperty;

/* renamed from: X.0zEe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1892370zEe extends C1892600zF1 {
    public final ConcurrentHashMap<CacheKey, String> b = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<CacheKey, List<SoftReference<InterfaceC1892570zEy>>> a = new ConcurrentHashMap<>();

    public static File LIZIZ(CacheKey cacheKey) {
        File file;
        BinaryResource resource = Fresco.getImagePipelineFactory().getMainFileCache().getResource(cacheKey);
        if (resource == null) {
            resource = Fresco.getImagePipelineFactory().getSmallImageFileCache().getResource(cacheKey);
        }
        if ((resource instanceof FileBinaryResource) && (file = ((FileBinaryResource) resource).getFile()) != null && file.exists()) {
            return file;
        }
        return null;
    }

    @Override // com.facebook.cache.common.CacheEventListener
    public final void onWriteSuccess(CacheEvent cacheEvent) {
        boolean zBooleanValue;
        File fileLIZJ;
        if (C1891750zDe.LIZ) {
            DefaultLightenConfig.LJLJI.getClass();
            Lazy lazy = DefaultLightenConfig.LJLIIIL;
            KProperty[] kPropertyArr = DefaultLightenConfig.LIZ;
            zBooleanValue = ((Boolean) lazy.getValue()).booleanValue();
        } else {
            zBooleanValue = Lighten.LIZIZ().LJJZZI;
        }
        if (zBooleanValue) {
            CacheKey cacheKey = cacheEvent.getCacheKey();
            if (this.a.size() != 0 && cacheKey != null) {
                String str = this.b.get(cacheKey);
                if (TextUtils.isEmpty(str)) {
                    fileLIZJ = LIZIZ(cacheKey);
                } else {
                    fileLIZJ = LIZJ(cacheKey, str);
                }
                if (fileLIZJ != null) {
                    LIZ(cacheKey, fileLIZJ);
                    return;
                }
                return;
            }
            return;
        }
        final CacheKey cacheKey2 = cacheEvent.getCacheKey();
        C438810H2m.LIZ.execute(new Runnable() { // from class: X.0zEg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CacheKey cacheKey3;
                File fileLIZJ2;
                if (this.b.a.size() == 0 || (cacheKey3 = cacheKey2) == null) {
                    return;
                }
                String str2 = this.b.b.get(cacheKey3);
                if (TextUtils.isEmpty(str2)) {
                    C1892370zEe c1892370zEe = this.b;
                    CacheKey cacheKey4 = cacheKey2;
                    c1892370zEe.getClass();
                    fileLIZJ2 = C1892370zEe.LIZIZ(cacheKey4);
                } else {
                    C1892370zEe c1892370zEe2 = this.b;
                    CacheKey cacheKey5 = cacheKey2;
                    c1892370zEe2.getClass();
                    fileLIZJ2 = C1892370zEe.LIZJ(cacheKey5, str2);
                }
                if (fileLIZJ2 == null) {
                    return;
                }
                this.b.LIZ(cacheKey2, fileLIZJ2);
            }
        });
    }

    public final void LIZLLL(CacheKey cacheKey, C1892470zEo c1892470zEo) {
        List<SoftReference<InterfaceC1892570zEy>> linkedList = this.a.get(cacheKey);
        if (linkedList == null) {
            linkedList = new LinkedList<>();
            this.a.put(cacheKey, linkedList);
        }
        linkedList.add(new SoftReference<>(c1892470zEo));
    }

    public final void LIZ(CacheKey cacheKey, File file) {
        InterfaceC1892570zEy interfaceC1892570zEy;
        List<SoftReference<InterfaceC1892570zEy>> list = this.a.get(cacheKey);
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < list.size(); i++) {
                SoftReference<InterfaceC1892570zEy> softReference = list.get(i);
                if (softReference != null && (interfaceC1892570zEy = softReference.get()) != null) {
                    interfaceC1892570zEy.LIZ(file);
                }
            }
            this.a.remove(cacheKey);
            if (this.b.containsKey(cacheKey)) {
                this.b.remove(cacheKey);
            }
        }
    }

    public static File LIZJ(CacheKey cacheKey, String str) {
        HashMap<String, FileCache> customImageFileCacheMap;
        FileCache fileCache;
        File file;
        if (cacheKey == null) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            return LIZIZ(cacheKey);
        }
        ImagePipelineFactory imagePipelineFactory = Fresco.getImagePipelineFactory();
        if (imagePipelineFactory == null || (customImageFileCacheMap = imagePipelineFactory.getCustomImageFileCacheMap()) == null || !customImageFileCacheMap.containsKey(str) || (fileCache = customImageFileCacheMap.get(str)) == null) {
            return null;
        }
        BinaryResource resource = fileCache.getResource(cacheKey);
        if (!(resource instanceof FileBinaryResource) || (file = ((FileBinaryResource) resource).getFile()) == null || !file.exists()) {
            return null;
        }
        return file;
    }
}
