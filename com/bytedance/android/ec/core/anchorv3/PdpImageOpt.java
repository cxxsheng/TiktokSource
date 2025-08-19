package com.bytedance.android.ec.core.anchorv3;

import X.C337140D3l;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.SliceGroup;
import com.facebook.cache.common.CacheKey;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.cache.CountingMemoryCache;
import com.facebook.imagepipeline.cache.MemoryCacheParams;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes53.dex */
public final class PdpImageOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(142));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(143));

    public static void LIZ() {
        Object obj;
        Method method;
        MemoryCacheParams memoryCacheParams;
        CountingMemoryCache<CacheKey, CloseableImage> bitmapCountingMemoryCache = Fresco.getImagePipelineFactory().getBitmapCountingMemoryCache();
        int sizeInBytes = bitmapCountingMemoryCache.getSizeInBytes();
        Field field = (Field) LIZIZ.getValue();
        Integer numValueOf = null;
        if (field != null) {
            obj = field.get(bitmapCountingMemoryCache);
        } else {
            obj = null;
        }
        if ((obj instanceof MemoryCacheParams) && (memoryCacheParams = (MemoryCacheParams) obj) != null) {
            numValueOf = Integer.valueOf(memoryCacheParams.getMaxCacheSize());
        }
        float f = 1024;
        float fLIZ = C337140D3l.LIZIZ.LIZ() * f * f;
        if (numValueOf != null) {
            fLIZ = sizeInBytes - (numValueOf.intValue() - fLIZ);
        }
        if (sizeInBytes > 0 && fLIZ > 0.0f) {
            float f2 = fLIZ / sizeInBytes;
            if (f2 < 0.5f && (method = (Method) LIZ.getValue()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, bitmapCountingMemoryCache, new Object[]{Double.valueOf(f2)});
            }
        }
    }

    public static void LIZJ(ISlice iSlice, List images) {
        int size;
        Intrinsics.checkNotNullParameter(images, "images");
        if (iSlice == null) {
            return;
        }
        if (iSlice instanceof SliceGroup) {
            List<ISlice> slices = ((SliceGroup) iSlice).getSlices();
            if (slices != null) {
                Iterator<T> it = slices.iterator();
                while (it.hasNext()) {
                    LIZJ((ISlice) it.next(), images);
                }
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(iSlice.getSliceId(), "SkuPreview")) {
            size = ((ArrayList) images).size() + 7;
        } else {
            size = UserPublishActiveness.INVALID_VALUE;
        }
        LIZIZ(size, iSlice.getData(), images);
    }

    public static void LIZIZ(int i, Object obj, List list) {
        if (obj == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.size() >= i) {
            return;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (StringsKt__StringsJVMKt.endsWith$default(str, ".webp", false, 2, null) || StringsKt__StringsJVMKt.endsWith$default(str, ".png", false, 2, null) || StringsKt__StringsJVMKt.endsWith$default(str, ".jpg", false, 2, null)) {
                arrayList.add(obj);
                return;
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it = ((Map) obj).entrySet().iterator();
            while (it.hasNext()) {
                LIZIZ(i, ((Map.Entry) it.next()).getValue(), list);
            }
        } else {
            if (!(obj instanceof List)) {
                return;
            }
            Iterator it2 = ((Iterable) obj).iterator();
            while (it2.hasNext()) {
                LIZIZ(i, it2.next(), list);
            }
        }
    }
}
