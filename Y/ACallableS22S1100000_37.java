package Y;

import O.O;
import X.C1887140z6D;
import X.C1900180zRF;
import X.C1900210zRI;
import X.InterfaceC1893020zFh;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.JsonReader;
import android.util.Log;
import bytedance.io.BdMediaFileSystem;
import com.airbnb.lottie.LottieCompositionFactory;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.bytedlottie.LynxBytedLottieView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.common.SimpleCacheKey;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.cache.CountingMemoryCache;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.ImmutableQualityInfo;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.zip.ZipInputStream;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class ACallableS22S1100000_37 implements Callable {
    public final int $t;
    public Object l1;
    public String s0;

    public static final Object call$10(ACallableS22S1100000_37 aCallableS22S1100000_37) {
        return LynxBytedLottieView.m487asyncLoadLottie$lambda5((LynxBytedLottieView) aCallableS22S1100000_37.l1, aCallableS22S1100000_37.s0);
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            default:
                return null;
        }
    }

    public static final Object call$2(ACallableS22S1100000_37 aCallableS22S1100000_37) {
        return LottieCompositionFactory.fromAssetSync((Context) aCallableS22S1100000_37.l1, aCallableS22S1100000_37.s0);
    }

    public static final Object call$3(ACallableS22S1100000_37 aCallableS22S1100000_37) {
        return LottieCompositionFactory.fromJsonSync((JSONObject) aCallableS22S1100000_37.l1, aCallableS22S1100000_37.s0);
    }

    public static final Object call$4(ACallableS22S1100000_37 aCallableS22S1100000_37) {
        return LottieCompositionFactory.fromJsonReaderSync((JsonReader) aCallableS22S1100000_37.l1, aCallableS22S1100000_37.s0);
    }

    public static final Object call$6(ACallableS22S1100000_37 aCallableS22S1100000_37) {
        return C1900210zRI.LIZJ((InputStream) aCallableS22S1100000_37.l1, aCallableS22S1100000_37.s0, true);
    }

    public static final Object call$7(ACallableS22S1100000_37 aCallableS22S1100000_37) {
        return C1900210zRI.LIZLLL((JsonReader) aCallableS22S1100000_37.l1, aCallableS22S1100000_37.s0, true);
    }

    public static final Object call$8(ACallableS22S1100000_37 aCallableS22S1100000_37) {
        return C1900210zRI.LJ((ZipInputStream) aCallableS22S1100000_37.l1, aCallableS22S1100000_37.s0);
    }

    public static final Object call$0(ACallableS22S1100000_37 aCallableS22S1100000_37) {
        if (((CloseableReference) aCallableS22S1100000_37.l1).isValid()) {
            CloseableImage closeableImage = (CloseableImage) ((CloseableReference) aCallableS22S1100000_37.l1).get();
            if (closeableImage instanceof CloseableStaticBitmap) {
                CloseableReference<Bitmap> closeableReferenceCreateBitmap = ImagePipelineFactory.getInstance().getPlatformBitmapFactory().createBitmap(((CloseableBitmap) closeableImage).getUnderlyingBitmap());
                CloseableReference<CloseableImage> closeableReferenceOf = CloseableReference.of(new CloseableStaticBitmap(closeableReferenceCreateBitmap, ImmutableQualityInfo.FULL_QUALITY, 0));
                CountingMemoryCache<CacheKey, CloseableImage> countingMemoryCache = C1887140z6D.LIZIZ;
                if (countingMemoryCache == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sPreviewCache");
                    countingMemoryCache = null;
                }
                CloseableReference<CloseableImage> closeableReferenceCache = countingMemoryCache.cache(new SimpleCacheKey(aCallableS22S1100000_37.s0), closeableReferenceOf);
                CloseableReference.closeSafely(closeableReferenceCreateBitmap);
                CloseableReference.closeSafely(closeableReferenceCache);
                CloseableReference.closeSafely(closeableReferenceOf);
            }
        }
        return null;
    }

    public static final Object call$1(ACallableS22S1100000_37 aCallableS22S1100000_37) {
        if (((CloseableReference) aCallableS22S1100000_37.l1).isValid()) {
            CloseableReference<Bitmap> closeableReferenceCreateBitmap = ImagePipelineFactory.getInstance().getPlatformBitmapFactory().createBitmap((Bitmap) ((CloseableReference) aCallableS22S1100000_37.l1).get());
            CloseableReference<CloseableImage> closeableReferenceOf = CloseableReference.of(new CloseableStaticBitmap(closeableReferenceCreateBitmap, ImmutableQualityInfo.FULL_QUALITY, 0));
            CountingMemoryCache<CacheKey, CloseableImage> countingMemoryCache = C1887140z6D.LIZIZ;
            if (countingMemoryCache == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sPreviewCache");
                countingMemoryCache = null;
            }
            CloseableReference<CloseableImage> closeableReferenceCache = countingMemoryCache.cache(new SimpleCacheKey(aCallableS22S1100000_37.s0), closeableReferenceOf);
            CloseableReference.closeSafely(closeableReferenceCreateBitmap);
            CloseableReference.closeSafely(closeableReferenceCache);
            CloseableReference.closeSafely(closeableReferenceOf);
        }
        return null;
    }

    public static final Object call$5(ACallableS22S1100000_37 aCallableS22S1100000_37) {
        Context context = (Context) aCallableS22S1100000_37.l1;
        String str = aCallableS22S1100000_37.s0;
        try {
            String strC = O.C("asset_", str);
            if (str.endsWith(".zip")) {
                return C1900210zRI.LJ(new ZipInputStream(context.getAssets().open(str)), strC);
            }
            return C1900210zRI.LIZJ(context.getAssets().open(str), strC, true);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.lot.LottieCompositionFactory", "fromAssetSync", "java/io/IOException", ProfileManager.VERSION);
            return new C1900180zRF(e);
        }
    }

    public static final Object call$9(ACallableS22S1100000_37 aCallableS22S1100000_37) {
        boolean zLJIIIZ;
        try {
            zLJIIIZ = BdMediaFileSystem.LJIIIZ(FileAdapterUtils.LIZ.LJ(), (Uri) aCallableS22S1100000_37.l1);
            FileAdapterUtils.LJIIL.put(aCallableS22S1100000_37.s0, Boolean.valueOf(zLJIIIZ));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.ut.FileAdapterUtils$isMediaUriExist$3", "cal", "java/lang/Exception", ProfileManager.VERSION);
            FileAdapterUtils fileAdapterUtils = FileAdapterUtils.LIZ;
            InterfaceC1893020zFh interfaceC1893020zFhLJIILLIIL = fileAdapterUtils.LJIILLIIL();
            if (interfaceC1893020zFhLJIILLIIL != null) {
                interfaceC1893020zFhLJIILLIIL.monitorMsg(9, O.C("path:", aCallableS22S1100000_37.s0, ", ", Log.getStackTraceString(e)));
            }
            InterfaceC1893020zFh interfaceC1893020zFhLJIILLIIL2 = fileAdapterUtils.LJIILLIIL();
            if (interfaceC1893020zFhLJIILLIIL2 != null) {
                interfaceC1893020zFhLJIILLIIL2.toolsLog(9, O.C("path:", aCallableS22S1100000_37.s0, ", ", Log.getStackTraceString(e)));
            }
            zLJIIIZ = false;
        }
        return Boolean.valueOf(zLJIIIZ);
    }

    public ACallableS22S1100000_37(ZipInputStream zipInputStream, int i) {
        this.$t = i;
        this.l1 = zipInputStream;
        this.s0 = null;
    }

    public ACallableS22S1100000_37(JsonReader jsonReader, int i) {
        this.$t = i;
        this.l1 = jsonReader;
        this.s0 = null;
    }

    public ACallableS22S1100000_37(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
