package Y;

import X.C1876530yp6;
import X.C1887150z6E;
import X.InterfaceC1876700ypN;
import X.InterfaceC1876710ypO;
import android.graphics.Bitmap;
import cn.everphoto.core.localmedia.Asset;
import cn.everphoto.model.AssetCVBean;
import cn.everphoto.onekey.CodeThrowable;
import cn.everphoto.onekey.OneKeySchedulerImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.cache.common.SimpleCacheKey;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.ImmutableQualityInfo;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class ACallableS32S1200000_37 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS32S1200000_37 aCallableS32S1200000_37) {
        int i;
        try {
            InterfaceC1876710ypO interfaceC1876710ypOLIZIZ = ((OneKeySchedulerImpl) aCallableS32S1200000_37.l1).LIZ.LIZIZ();
            try {
                AssetCVBean assetCVBeanLIZ = interfaceC1876710ypOLIZIZ.LIZ((Asset) aCallableS32S1200000_37.l2, 0, 1007L);
                Intrinsics.checkNotNull(assetCVBeanLIZ);
                ((InterfaceC1876700ypN) ((OneKeySchedulerImpl) aCallableS32S1200000_37.l1).LJI.getValue()).LIZ(CollectionsKt__CollectionsJVMKt.listOf(assetCVBeanLIZ));
                interfaceC1876710ypOLIZIZ.release();
                List<OneKeySchedulerImpl.OneKeyTemplateTaskImpl> list = ((OneKeySchedulerImpl) aCallableS32S1200000_37.l1).LJIIIIZZ;
                String str = aCallableS32S1200000_37.s0;
                Asset asset = (Asset) aCallableS32S1200000_37.l2;
                Iterator it = ((CopyOnWriteArrayList) list).iterator();
                while (it.hasNext()) {
                    OneKeySchedulerImpl.OneKeyTemplateTaskImpl oneKeyTemplateTaskImpl = (OneKeySchedulerImpl.OneKeyTemplateTaskImpl) it.next();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("finish bim ");
                    sb.append(str);
                    C1876530yp6.LIZ("OneKey", StringBuilderCache.release(sb));
                    oneKeyTemplateTaskImpl.LIZJ(asset, assetCVBeanLIZ);
                }
                return Unit.INSTANCE;
            } catch (Throwable th) {
                th = th;
                i = 2;
                throw new CodeThrowable(i, th);
            }
        } catch (Throwable th2) {
            th = th2;
            i = 1;
        }
    }

    public static final Object call$1(ACallableS32S1200000_37 aCallableS32S1200000_37) {
        if (((CloseableReference) aCallableS32S1200000_37.l1).isValid()) {
            CloseableReference<Bitmap> closeableReferenceCreateBitmap = ImagePipelineFactory.getInstance().getPlatformBitmapFactory().createBitmap((Bitmap) ((CloseableReference) aCallableS32S1200000_37.l1).get());
            CloseableReference<CloseableImage> closeableReferenceOf = CloseableReference.of(new CloseableStaticBitmap(closeableReferenceCreateBitmap, ImmutableQualityInfo.FULL_QUALITY, 0));
            CloseableReference<CloseableImage> closeableReferenceCache = ((C1887150z6E) aCallableS32S1200000_37.l2).LIZ.cache(new SimpleCacheKey(aCallableS32S1200000_37.s0), closeableReferenceOf);
            CloseableReference.closeSafely(closeableReferenceCreateBitmap);
            CloseableReference.closeSafely(closeableReferenceCache);
            CloseableReference.closeSafely(closeableReferenceOf);
            return null;
        }
        return null;
    }

    public ACallableS32S1200000_37(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
    }
}
