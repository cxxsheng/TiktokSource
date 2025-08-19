package X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.references.CloseableReference;
import com.facebook.imageformat.DefaultImageFormats;
import com.facebook.imagepipeline.image.EncodedImage;

/* renamed from: X.0z8n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1888740z8n implements InterfaceC1889060z9J {
    public final C1888450z8K LIZ;
    public final C1889530zA4 LIZIZ;

    public C1888740z8n(C1889540zA5 c1889540zA5) {
        this.LIZIZ = c1889540zA5.getFlexByteArrayPool();
        this.LIZ = new C1888450z8K(c1889540zA5.getPooledByteBufferFactory());
    }

    public Bitmap createNakedBitmap(int i, int i2, Bitmap.Config config) throws Throwable {
        EncodedImage encodedImage;
        CloseableReference<PooledByteBuffer> closeableReferenceGenerate = this.LIZ.generate((short) i, (short) i2);
        CloseableReference<byte[]> closeableReference = null;
        try {
            encodedImage = new EncodedImage(closeableReferenceGenerate);
        } catch (Throwable th) {
            th = th;
            encodedImage = null;
        }
        try {
            encodedImage.setImageFormat(DefaultImageFormats.JPEG);
            int sampleSize = encodedImage.getSampleSize();
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inDither = true;
            options.inPreferredConfig = config;
            options.inPurgeable = true;
            options.inInputShareable = true;
            options.inSampleSize = sampleSize;
            options.inMutable = true;
            int size = closeableReferenceGenerate.get().size();
            PooledByteBuffer pooledByteBuffer = closeableReferenceGenerate.get();
            closeableReference = this.LIZIZ.get(size + 2);
            byte[] bArr = closeableReference.get();
            pooledByteBuffer.read(0, bArr, 0, size);
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArr, 0, size, options);
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray.setHasAlpha(true);
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray.eraseColor(0);
            CloseableReference.closeSafely((CloseableReference<?>) closeableReference);
            EncodedImage.closeSafely(encodedImage);
            CloseableReference.closeSafely(closeableReferenceGenerate);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray;
        } catch (Throwable th2) {
            th = th2;
            CloseableReference.closeSafely((CloseableReference<?>) closeableReference);
            EncodedImage.closeSafely(encodedImage);
            CloseableReference.closeSafely(closeableReferenceGenerate);
            throw th;
        }
    }
}
