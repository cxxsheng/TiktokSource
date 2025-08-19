package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.common.SimpleCacheKey;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.request.Postprocessor;

/* renamed from: X.0wDa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1776390wDa implements Postprocessor {
    public final int LIZ;
    public final float LIZIZ;
    public final InterfaceC1776400wDb LIZJ;

    @Override // com.facebook.imagepipeline.request.Postprocessor
    public final String getName() {
        return "blurProcessor";
    }

    @Override // com.facebook.imagepipeline.request.Postprocessor
    public final CacheKey getPostprocessorCacheKey() {
        return new SimpleCacheKey("blur_bitmap_processor");
    }

    public C1776390wDa(int i) {
        this.LIZ = i;
    }

    @Override // com.facebook.imagepipeline.request.Postprocessor
    public final CloseableReference<Bitmap> process(Bitmap bitmap, PlatformBitmapFactory platformBitmapFactory) {
        float f;
        int i;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width >= 100 && height >= 100) {
            if (width >= 200 && height >= 200) {
                f = 0.1f;
            } else {
                f = 0.3f;
            }
        } else {
            f = 0.6f;
        }
        int iRound = Math.round(width * f);
        int iRound2 = Math.round(height * f);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, iRound, iRound2, false);
        if (this.LIZIZ != 0.0f) {
            float f2 = iRound;
            float f3 = iRound2;
            if (Math.abs((f2 / f3) - this.LIZ) > 0.2f) {
                float f4 = this.LIZIZ;
                int i2 = (int) (f2 / f4);
                if (i2 > iRound2) {
                    i = (int) (f3 * f4);
                    i2 = iRound2;
                } else {
                    i = iRound;
                }
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, (iRound - i) >> 1, (iRound2 - i2) >> 1, i, i2);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.recycle();
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                iRound = i;
                iRound2 = i2;
            }
        }
        CloseableReference<Bitmap> closeableReferenceCreateBitmap = platformBitmapFactory.createBitmap(iRound, iRound2);
        C2293841Ejj.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, closeableReferenceCreateBitmap.get(), this.LIZ);
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.recycle();
        InterfaceC1776400wDb interfaceC1776400wDb = this.LIZJ;
        if (interfaceC1776400wDb != null) {
            interfaceC1776400wDb.LIZ();
        }
        return closeableReferenceCreateBitmap;
    }

    public C1776390wDa(int i, float f, C1776410wDc c1776410wDc) {
        this.LIZIZ = f;
        this.LIZ = i;
        this.LIZJ = c1776410wDc;
    }
}
