package com.bytedance.android.livesdk.interactivity.service.richcontent.resourceloader;

import X.C039O;
import X.C039Q;
import X.C1594220rTl;
import X.C1594230rTm;
import X.C1595820rWL;
import X.C1596880rY3;
import X.C1597030rYI;
import X.C1597060rYL;
import X.C1597080rYN;
import X.C1597100rYP;
import X.C1621630sBy;
import X.C21248617yr;
import X.InterfaceC1589480rM7;
import X.InterfaceC1595720rWB;
import X.InterfaceC1595860rWP;
import X.InterfaceC1604770rkm;
import X.InterfaceC1606730rnw;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.utils.ResizableImageLoader;
import com.bytedance.android.livesdk.chatroom.utils.pngloader.FlexData;
import com.bytedance.live.richcontent.model.style.ImageStyle;
import com.bytedance.live.richcontent.resource.cache.ResourceCache$CacheType;
import com.bytedance.live.richcontent.resource.cache.ResourceCache$ReferenceType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LiveNinePatchResourceLoader implements InterfaceC1595860rWP<C039Q>, InterfaceC1595720rWB<C039Q> {
    public final C1597030rYI LIZ;

    public LiveNinePatchResourceLoader() {
        int i = C1597060rYL.LJFF * 1024 * 1024;
        AFLambdaS355S0000000_3 getEntitySize = AFLambdaS355S0000000_3.get$arr$(499);
        Intrinsics.checkNotNullParameter(getEntitySize, "getEntitySize");
        this.LIZ = new C1597030rYI("LiveNinePatchResourceLoader", ResourceCache$CacheType.MaxMemorySize, ResourceCache$ReferenceType.StrongReference, i, getEntitySize);
    }

    public static float LIZLLL(InterfaceC1589480rM7 interfaceC1589480rM7) {
        ImageStyle imageStyleLIZLLL;
        C1596880rY3 c1596880rY3;
        ImageStyle imageStyleLIZLLL2;
        ImageStyle.AdjustType adjustType = null;
        if ((interfaceC1589480rM7 instanceof C1596880rY3) && (c1596880rY3 = (C1596880rY3) interfaceC1589480rM7) != null && (imageStyleLIZLLL2 = c1596880rY3.LIZLLL()) != null) {
            adjustType = imageStyleLIZLLL2.LIZ;
        }
        if (adjustType == ImageStyle.AdjustType.SCALE && (imageStyleLIZLLL = ((C1596880rY3) interfaceC1589480rM7).LIZLLL()) != null) {
            float f = imageStyleLIZLLL.LIZLLL;
            if (f > 0.0f) {
                return f;
            }
        }
        return C1621630sBy.LJIJI().getDisplayMetrics().density / 3.0f;
    }

    public static String LIZJ(C039Q c039q, InterfaceC1589480rM7 interfaceC1589480rM7) {
        String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) c039q.LIZ);
        if (str == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('&');
        sb.append(LIZLLL(interfaceC1589480rM7));
        return StringBuilderCache.release(sb);
    }

    public final NinePatchDrawable LJ(C039Q c039q, InterfaceC1589480rM7 interfaceC1589480rM7) {
        Object obj;
        String strLIZJ = LIZJ(c039q, interfaceC1589480rM7);
        if (strLIZJ == null) {
            return null;
        }
        C1597080rYN c1597080rYNLIZJ = LIZJ(strLIZJ);
        if (c1597080rYNLIZJ != null) {
            obj = c1597080rYNLIZJ.LIZ;
        } else {
            obj = null;
        }
        Triple triple = (Triple) obj;
        if (triple == null) {
            return null;
        }
        ResizableImageLoader resizableImageLoader = ResizableImageLoader.LIZLLL.get();
        resizableImageLoader.setFlexDataAndPadding((FlexData) triple.getSecond(), (Rect) triple.getThird());
        return resizableImageLoader.buildNinePatchDrawable((Bitmap) triple.getFirst(), null, LIZLLL(interfaceC1589480rM7), false);
    }

    @Override // X.InterfaceC1595720rWB
    public final Drawable LIZ(C1594230rTm loadConfig, C039O c039o, InterfaceC1589480rM7 content) {
        C1594220rTl c1594220rTl;
        NinePatchDrawable ninePatchDrawableLJ;
        C1594220rTl c1594220rTl2;
        String strLJJL;
        ResizableImageLoader resizableImageLoader;
        Pair<NinePatchDrawable, Bitmap> localResizableDrawable;
        String strLIZJ;
        int width;
        C039Q resourceInfo = (C039Q) c039o;
        Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
        Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
        Intrinsics.checkNotNullParameter(content, "content");
        boolean z = loadConfig instanceof C1594220rTl;
        NinePatchDrawable first = null;
        if (z) {
            c1594220rTl = (C1594220rTl) loadConfig;
        } else {
            c1594220rTl = null;
        }
        if (c1594220rTl != null && c1594220rTl.LJ) {
            ninePatchDrawableLJ = LJ(resourceInfo, content);
            if (ninePatchDrawableLJ == null) {
            }
            return ninePatchDrawableLJ;
        }
        ninePatchDrawableLJ = null;
        if (z && (c1594220rTl2 = (C1594220rTl) loadConfig) != null && c1594220rTl2.LJFF) {
            IImageModel iImageModel = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
            iImageModel.setUrls(resourceInfo.LIZ);
            InterfaceC1604770rkm interfaceC1604770rkm = (InterfaceC1604770rkm) ServiceManager.getService(InterfaceC1604770rkm.class);
            if (interfaceC1604770rkm != null) {
                strLJJL = interfaceC1604770rkm.LJJL(iImageModel);
            } else {
                strLJJL = null;
            }
            if (!TextUtils.isEmpty(strLJJL) && (localResizableDrawable = (resizableImageLoader = ResizableImageLoader.LIZLLL.get()).getLocalResizableDrawable(null, strLJJL, LIZLLL(content), false)) != null) {
                first = localResizableDrawable.getFirst();
                Bitmap bitmapCopy = localResizableDrawable.getSecond().copy(Bitmap.Config.ARGB_8888, false);
                FlexData flexData = resizableImageLoader.getFlexData();
                Rect padding = resizableImageLoader.getPadding();
                if (bitmapCopy != null && flexData != null && C1597100rYP.LIZ(loadConfig) && C1597060rYL.LJ && (strLIZJ = LIZJ(resourceInfo, content)) != null && (width = bitmapCopy.getWidth() * bitmapCopy.getHeight() * 8) > 0 && width <= C1597060rYL.LJI * 1024) {
                    C1597030rYI c1597030rYI = this.LIZ;
                    Triple triple = new Triple(bitmapCopy, flexData, padding);
                    c1597030rYI.LIZLLL.LJFF(strLIZJ, new C1597080rYN(triple, c1597030rYI.LIZJ.invoke(triple).intValue()));
                }
            }
            return first;
        }
        return ninePatchDrawableLJ;
    }

    @Override // X.InterfaceC1595860rWP
    public final void LIZIZ(C1594230rTm loadConfig, C039O c039o, InterfaceC1589480rM7 content, final C1595820rWL callback) {
        C1594220rTl c1594220rTl;
        NinePatchDrawable ninePatchDrawableLJ;
        C039Q resourceInfo = (C039Q) c039o;
        Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
        Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if ((loadConfig instanceof C1594220rTl) && (c1594220rTl = (C1594220rTl) loadConfig) != null && c1594220rTl.LJI && (ninePatchDrawableLJ = LJ(resourceInfo, content)) != null) {
            callback.LIZ(ninePatchDrawableLJ);
            return;
        }
        IImageModel iImageModel = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
        iImageModel.setUrls(resourceInfo.LIZ);
        ResizableImageLoader.Companion companion = ResizableImageLoader.LIZLLL;
        InterfaceC1606730rnw interfaceC1606730rnw = new InterfaceC1606730rnw() { // from class: X.0rXw
            @Override // X.InterfaceC1606730rnw
            public final void onFail() {
                callback.LIZIZ("ResizableImageLoader load failed", null);
            }

            @Override // X.InterfaceC1606730rnw
            public final void LIZ(NinePatchDrawable ninePatchDrawable) {
                Intrinsics.checkNotNullParameter(ninePatchDrawable, "ninePatchDrawable");
                callback.LIZ(ninePatchDrawable);
            }
        };
        float fLIZLLL = LIZLLL(content);
        companion.getClass();
        ResizableImageLoader.Companion.LIZ(null, iImageModel, interfaceC1606730rnw, fLIZLLL);
    }
}
