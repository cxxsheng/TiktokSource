package X;

import Y.ARunnableS168S0200000_37;
import android.graphics.Bitmap;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.bitmaps.SimpleBitmapReleaser;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.ImmutableQualityInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.vesdk.VEUtils;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0z4I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1885950z4I implements InterfaceC1885970z4K, ByteXGenericLifecycleObserver {
    public final String a;
    public final TransmitThreadPoolExecutor c;
    public boolean b = true;
    public final Map<Integer, InterfaceC1885960z4J> d = new ConcurrentHashMap();

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.b = true;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public C1885950z4I(LifecycleOwner lifecycleOwner, final String str, final int i, final int i2, int i3, float f) {
        this.a = str;
        lifecycleOwner.getLifecycle().addObserver(this);
        float f2 = 1000.0f * f;
        if (f2 <= 0.0f) {
            return;
        }
        int i4 = (int) (i3 / f2);
        final int[] iArr = new int[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            iArr[i5] = (int) (i5 * f2);
        }
        TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(0, 4, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadPoolExecutor.DiscardOldestPolicy());
        this.c = transmitThreadPoolExecutor;
        transmitThreadPoolExecutor.execute(new Runnable() { // from class: X.0z4H
            @Override // java.lang.Runnable
            public final void run() {
                final C1885950z4I c1885950z4I = this.a;
                String str2 = str;
                int[] iArr2 = iArr;
                int i6 = i;
                int i7 = i2;
                c1885950z4I.getClass();
                VEUtils.getVideoFrames(str2, iArr2, i6, i7, false, new InterfaceC1760420vnp() { // from class: X.0z4G
                    @Override // X.InterfaceC1760420vnp
                    public final boolean processFrame(ByteBuffer byteBuffer, int i8, int i9, int i10) {
                        C1885950z4I c1885950z4I2 = c1885950z4I;
                        if (byteBuffer != null) {
                            c1885950z4I2.getClass();
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i8, i9, Bitmap.Config.ARGB_8888);
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(byteBuffer.array()));
                            CloseableReference<CloseableImage> closeableReferenceOf = CloseableReference.of(new CloseableStaticBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, SimpleBitmapReleaser.getInstance(), ImmutableQualityInfo.FULL_QUALITY, 0));
                            CloseableReference<CloseableImage> closeableReferenceM680clone = closeableReferenceOf.m680clone();
                            InterfaceC1885960z4J interfaceC1885960z4J = (InterfaceC1885960z4J) ((ConcurrentHashMap) c1885950z4I2.d).get(Integer.valueOf(i10));
                            if (interfaceC1885960z4J != null) {
                                ((ConcurrentHashMap) c1885950z4I2.d).remove(Integer.valueOf(i10));
                                Worker.postMain(new ARunnableS168S0200000_37(interfaceC1885960z4J, closeableReferenceM680clone, 11));
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(c1885950z4I2.a);
                            sb.append(i10);
                            String strRelease = StringBuilderCache.release(sb);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("file://");
                            sb2.append(strRelease);
                            Fresco.getImagePipelineFactory().getBitmapMemoryCache().cache(DefaultCacheKeyFactory.getInstance().getBitmapCacheKey(ImageRequest.fromUri(StringBuilderCache.release(sb2)), null), closeableReferenceOf);
                        }
                        return c1885950z4I2.b;
                    }
                });
            }
        });
    }
}
