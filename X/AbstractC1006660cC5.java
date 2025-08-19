package X;

import android.graphics.Bitmap;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.ss.android.ugc.aweme.feed.struct.PicCategory;

/* renamed from: X.0cC5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1006660cC5 extends DummyImageLoadListener {
    public final C1004110c7y a;
    public final long b = System.currentTimeMillis();

    public AbstractC1006660cC5(C1004110c7y c1004110c7y) {
        this.a = c1004110c7y;
        if (c1004110c7y.LIZLLL == PicCategory.PIC_POI_HEADER) {
            C2401111IsM.LIZIZ.LLLLLILLIL().LJII(c1004110c7y.LIZIZ, c1004110c7y.LIZJ);
        }
    }

    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
    public void onCompleted(Bitmap bitmap) {
        System.currentTimeMillis();
        C1004110c7y c1004110c7y = this.a;
        if (c1004110c7y != null) {
            C2401111IsM.LIZIZ.LLLLLILLIL().LJI(true, c1004110c7y, this.b);
        }
    }

    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
    public void onFailed(Throwable th) {
        System.currentTimeMillis();
        C1004110c7y c1004110c7y = this.a;
        if (c1004110c7y != null) {
            C2401111IsM.LIZIZ.LLLLLILLIL().LJI(false, c1004110c7y, this.b);
        }
    }
}
