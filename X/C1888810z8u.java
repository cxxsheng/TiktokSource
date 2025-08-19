package X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import androidx.core.util.Pools;
import com.facebook.imageutils.BitmapUtil;

/* renamed from: X.0z8u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1888810z8u extends AbstractC1888710z8k {
    public C1888810z8u(InterfaceC1889010z9E interfaceC1889010z9E, int i, Pools.SynchronizedPool synchronizedPool) {
        super(interfaceC1889010z9E, i, synchronizedPool);
    }

    @Override // X.AbstractC1888710z8k
    public int getBitmapSize(int i, int i2, BitmapFactory.Options options) {
        ColorSpace colorSpace = options.outColorSpace;
        if (colorSpace != null && colorSpace.isWideGamut() && options.inPreferredConfig != Bitmap.Config.RGBA_F16) {
            return i * i2 * 8;
        }
        return i * i2 * BitmapUtil.LIZIZ(options.inPreferredConfig);
    }
}
