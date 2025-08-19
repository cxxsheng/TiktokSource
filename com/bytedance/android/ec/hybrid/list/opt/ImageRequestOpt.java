package com.bytedance.android.ec.hybrid.list.opt;

import X.C590490Mz6;
import X.C590510Mz8;
import X.InterfaceC589740Mxt;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS845S0100000_14;

/* loaded from: classes7.dex */
public final class ImageRequestOpt {
    public static final WeakHashMap<String, C590490Mz6> LIZ = new WeakHashMap<>();
    public static final Set<String> LIZIZ = new LinkedHashSet();

    public static void LIZ(String str, String str2, String str3) {
        InterfaceC589740Mxt iHybridHostFrescoService;
        Pair<List<ImageRequest>, Object> pairPrepareImageRequest;
        if (str == null || LIZIZ.contains(str)) {
            return;
        }
        if (str2 == null) {
            str2 = "ec_na_mall";
        }
        if (str3 == null) {
            str3 = "ec_na_mall_product";
        }
        C590510Mz8 c590510Mz8 = new C590510Mz8();
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (iHybridHostFrescoService = iHybridHostServiceObtainECHostService.getIHybridHostFrescoService()) != null && (pairPrepareImageRequest = iHybridHostFrescoService.prepareImageRequest(str, str2, str3, new ALambdaS845S0100000_14(c590510Mz8, 31))) != null && (!pairPrepareImageRequest.getFirst().isEmpty())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('-');
            sb.append(str2);
            sb.append('-');
            sb.append(str3);
            LIZ.put(StringBuilderCache.release(sb), new C590490Mz6(pairPrepareImageRequest.getFirst(), pairPrepareImageRequest.getSecond(), c590510Mz8));
        }
    }
}
