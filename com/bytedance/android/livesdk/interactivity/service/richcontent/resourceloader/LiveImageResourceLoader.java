package com.bytedance.android.livesdk.interactivity.service.richcontent.resourceloader;

import X.C039O;
import X.C1486650ogG;
import X.C1594220rTl;
import X.C1594230rTm;
import X.C1595820rWL;
import X.C1596150rWs;
import X.C1596880rY3;
import X.C1597030rYI;
import X.C1597060rYL;
import X.C1597080rYN;
import X.C1614260s05;
import X.C1621630sBy;
import X.C21248617yr;
import X.InterfaceC1589480rM7;
import X.InterfaceC1595720rWB;
import X.InterfaceC1595860rWP;
import X.InterfaceC1595920rWV;
import X.InterfaceC1636390sZm;
import Y.AConsumerS119S0100000_32;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.live.richcontent.model.style.ImageStyle;
import com.bytedance.live.richcontent.resource.cache.ResourceCache$CacheType;
import com.bytedance.live.richcontent.resource.cache.ResourceCache$ReferenceType;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS38S0500000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LiveImageResourceLoader implements InterfaceC1595860rWP<C1596150rWs>, InterfaceC1595720rWB<C1596150rWs> {
    public final C1597030rYI LIZ;

    public LiveImageResourceLoader() {
        int i = C1597060rYL.LIZJ * 1024 * 1024;
        AFLambdaS380S0000000_22 getEntitySize = AFLambdaS380S0000000_22.get$arr$(BuildConfig.VERSION_CODE);
        Intrinsics.checkNotNullParameter(getEntitySize, "getEntitySize");
        this.LIZ = new C1597030rYI("LiveImageResourceLoader", ResourceCache$CacheType.MaxMemorySize, ResourceCache$ReferenceType.StrongReference, i, getEntitySize);
    }

    public static ImageStyle.AdjustType LIZLLL(InterfaceC1589480rM7 interfaceC1589480rM7) {
        C1596880rY3 c1596880rY3;
        ImageStyle imageStyleLIZLLL;
        if (!(interfaceC1589480rM7 instanceof C1596880rY3) || (c1596880rY3 = (C1596880rY3) interfaceC1589480rM7) == null || (imageStyleLIZLLL = c1596880rY3.LIZLLL()) == null) {
            return null;
        }
        return imageStyleLIZLLL.LIZ;
    }

    public static Integer LJFF(InterfaceC1589480rM7 interfaceC1589480rM7) {
        C1596880rY3 c1596880rY3;
        ImageStyle imageStyleLIZLLL;
        if (!(interfaceC1589480rM7 instanceof C1596880rY3) || (c1596880rY3 = (C1596880rY3) interfaceC1589480rM7) == null || (imageStyleLIZLLL = c1596880rY3.LIZLLL()) == null) {
            return null;
        }
        return Integer.valueOf(imageStyleLIZLLL.LIZIZ);
    }

    public static Integer LJI(InterfaceC1589480rM7 interfaceC1589480rM7) {
        C1596880rY3 c1596880rY3;
        ImageStyle imageStyleLIZLLL;
        if (!(interfaceC1589480rM7 instanceof C1596880rY3) || (c1596880rY3 = (C1596880rY3) interfaceC1589480rM7) == null || (imageStyleLIZLLL = c1596880rY3.LIZLLL()) == null) {
            return null;
        }
        return Integer.valueOf(imageStyleLIZLLL.LIZJ);
    }

    public static String LJ(C1596150rWs c1596150rWs, InterfaceC1589480rM7 interfaceC1589480rM7) {
        String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) c1596150rWs.LIZ);
        if (str == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('&');
        sb.append(LIZLLL(interfaceC1589480rM7));
        sb.append('&');
        sb.append(LJFF(interfaceC1589480rM7));
        sb.append('&');
        sb.append(LJI(interfaceC1589480rM7));
        return StringBuilderCache.release(sb);
    }

    public static Observable LJII(C1596150rWs c1596150rWs, InterfaceC1589480rM7 interfaceC1589480rM7) {
        int iIntValue;
        IImageModel iImageModel = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
        iImageModel.setUrls(c1596150rWs.LIZ);
        int iIntValue2 = 0;
        if (C1597060rYL.LIZ && LIZLLL(interfaceC1589480rM7) == ImageStyle.AdjustType.EXACTLY) {
            Integer numLJFF = LJFF(interfaceC1589480rM7);
            if (numLJFF != null) {
                iIntValue = numLJFF.intValue();
            } else {
                iIntValue = 0;
            }
            Integer numLJI = LJI(interfaceC1589480rM7);
            if (numLJI != null) {
                iIntValue2 = numLJI.intValue();
            }
        } else {
            iIntValue = 0;
        }
        Observable observableCreate = Observable.create(new C1614260s05(iImageModel, iIntValue2, iIntValue));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "loadFirstAvailableImageBitmapOpt(...)");
        return observableCreate;
    }

    public final void LIZJ(Bitmap bitmap, C1596150rWs c1596150rWs, InterfaceC1589480rM7 interfaceC1589480rM7) {
        String strLJ;
        int allocationByteCount;
        if (C1597060rYL.LIZIZ && (strLJ = LJ(c1596150rWs, interfaceC1589480rM7)) != null && (allocationByteCount = bitmap.getAllocationByteCount()) > 0 && allocationByteCount <= C1597060rYL.LIZLLL * 1024) {
            C1597030rYI c1597030rYI = this.LIZ;
            c1597030rYI.LIZLLL.LJFF(strLJ, new C1597080rYN(bitmap, c1597030rYI.LIZJ.invoke(bitmap).intValue()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC1595720rWB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable LIZ(X.C1594230rTm r12, X.C039O r13, X.InterfaceC1589480rM7 r14) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.service.richcontent.resourceloader.LiveImageResourceLoader.LIZ(X.0rTm, X.039O, X.0rM7):android.graphics.drawable.Drawable");
    }

    @Override // X.InterfaceC1595860rWP
    public final void LIZIZ(C1594230rTm loadConfig, C039O c039o, InterfaceC1589480rM7 content, C1595820rWL callback) {
        C1594220rTl c1594220rTl;
        String strLJ;
        C1596150rWs resource = (C1596150rWs) c039o;
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(callback, "callback");
        List<String> listConvertRichContentImageUrls = ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).convertRichContentImageUrls(resource.LIZ);
        if (listConvertRichContentImageUrls != null && !listConvertRichContentImageUrls.isEmpty()) {
            resource = new C1596150rWs(listConvertRichContentImageUrls, resource.LIZIZ);
        }
        Object obj = null;
        if ((loadConfig instanceof C1594220rTl) && (c1594220rTl = (C1594220rTl) loadConfig) != null && c1594220rTl.LJI && (strLJ = LJ(resource, content)) != null) {
            C1597080rYN c1597080rYNLIZJ = LIZJ(strLJ);
            if (c1597080rYNLIZJ != null) {
                obj = c1597080rYNLIZJ.LIZ;
            }
            Bitmap bitmap = (Bitmap) obj;
            if (bitmap != null) {
                callback.LIZ(new BitmapDrawable(C1621630sBy.LJIJI(), bitmap));
                return;
            }
        }
        if (C1597060rYL.LJII && resource.LIZIZ != null) {
            LJII(resource, content).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS38S0500000_32(loadConfig, this, resource, content, callback, 2), 405), new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(resource, callback, 242), 405));
        } else {
            LJII(resource, content).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS38S0500000_32(loadConfig, this, resource, content, callback, 3), 405), new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32((InterfaceC1595920rWV) callback, 906), 405));
        }
    }
}
