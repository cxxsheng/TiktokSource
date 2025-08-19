package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.sysoptimizer.HeapGCOptimizer;
import com.facebook.common.internal.Preconditions;
import com.facebook.imagepipeline.memory.BasePool;
import com.ss.android.ugc.aweme.ab.OutOfMemoryErrorHeapGCExperiment;

/* renamed from: X.0zAJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1889680zAJ extends BasePool<Bitmap> implements InterfaceC1889010z9E {
    @Override // com.facebook.imagepipeline.memory.BasePool
    public final int LJI(int i) {
        return i;
    }

    @Override // com.facebook.imagepipeline.memory.BasePool
    public final int LJIIIIZZ(int i) {
        return i;
    }

    @Override // com.facebook.imagepipeline.memory.BasePool
    public final Bitmap LIZ(int i) {
        return com_facebook_imagepipeline_memory_BucketsBitmapPool_com_ss_android_ugc_aweme_lancet_OutOfMemoryErrorHeapGCLancet_alloc(this, i);
    }

    @Override // com.facebook.imagepipeline.memory.BasePool
    public final void LIZLLL(Bitmap bitmap) {
        Bitmap bitmap2 = bitmap;
        Preconditions.checkNotNull(bitmap2);
        bitmap2.recycle();
    }

    @Override // com.facebook.imagepipeline.memory.BasePool
    public final int LJII(Bitmap bitmap) {
        Bitmap bitmap2 = bitmap;
        Preconditions.checkNotNull(bitmap2);
        return bitmap2.getAllocationByteCount();
    }

    @Override // com.facebook.imagepipeline.memory.BasePool
    public final Bitmap LJIIIZ(C1890720zBz<Bitmap> c1890720zBz) {
        Bitmap bitmap = (Bitmap) super.LJIIIZ(c1890720zBz);
        if (bitmap != null) {
            bitmap.eraseColor(0);
        }
        return bitmap;
    }

    @Override // com.facebook.imagepipeline.memory.BasePool
    public final boolean LJIIJJI(Bitmap bitmap) {
        Bitmap bitmap2 = bitmap;
        Preconditions.checkNotNull(bitmap2);
        if (!bitmap2.isRecycled() && bitmap2.isMutable()) {
            return true;
        }
        return false;
    }

    public Bitmap com_facebook_imagepipeline_memory_BucketsBitmapPool__alloc$___twin___(int i) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(1, (int) Math.ceil(i / 2.0d), Bitmap.Config.RGB_565);
    }

    public static Bitmap com_facebook_imagepipeline_memory_BucketsBitmapPool_com_ss_android_ugc_aweme_lancet_OutOfMemoryErrorHeapGCLancet_alloc(C1889680zAJ c1889680zAJ, int i) {
        try {
            return c1889680zAJ.com_facebook_imagepipeline_memory_BucketsBitmapPool__alloc$___twin___(i);
        } catch (OutOfMemoryError e) {
            int iLIZ = OutOfMemoryErrorHeapGCExperiment.LIZ();
            if (iLIZ > 0) {
                HeapGCOptimizer.VssConfig vssConfig = new HeapGCOptimizer.VssConfig();
                vssConfig.periodOfCheck = -1;
                vssConfig.periodOfShrink = -1.0f;
                vssConfig.shrinkStep = iLIZ;
                HeapGCOptimizer.optimizeRegionSpaceVSS(AppContextManager.INSTANCE.getApplicationContext(), vssConfig);
                return c1889680zAJ.com_facebook_imagepipeline_memory_BucketsBitmapPool__alloc$___twin___(i);
            }
            throw e;
        }
    }

    public C1889680zAJ(InterfaceC1889020z9F interfaceC1889020z9F, C1889730zAO c1889730zAO, InterfaceC1890790zC6 interfaceC1890790zC6) {
        super(interfaceC1889020z9F, c1889730zAO, interfaceC1890790zC6);
        this.b.registerMemoryTrimmable(this);
        this.h.setBasePool(this);
    }
}
