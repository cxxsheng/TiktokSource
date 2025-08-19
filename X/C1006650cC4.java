package X;

import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.ss.android.ugc.aweme.feed.struct.PicCategory;

/* renamed from: X.0cC4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1006650cC4 extends DummyImageDisplayListener {
    public final C1004110c7y LIZIZ;
    public long LIZJ = System.currentTimeMillis();

    public C1006650cC4(C1004110c7y c1004110c7y) {
        this.LIZIZ = c1004110c7y;
    }

    @Override // com.bytedance.lighten.core.listener.DummyImageDisplayListener, com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onStart(Uri uri, View view) {
        PicCategory picCategory;
        super.onStart(uri, view);
        this.LIZJ = System.currentTimeMillis();
        C1004110c7y c1004110c7y = this.LIZIZ;
        if (c1004110c7y != null) {
            picCategory = c1004110c7y.LIZLLL;
        } else {
            picCategory = null;
        }
        if (picCategory == PicCategory.PIC_POI_HEADER) {
            InterfaceC1006670cC6 interfaceC1006670cC6LLLLLILLIL = C2401111IsM.LIZIZ.LLLLLILLIL();
            C1004110c7y c1004110c7y2 = this.LIZIZ;
            interfaceC1006670cC6LLLLLILLIL.LJII(c1004110c7y2.LIZIZ, c1004110c7y2.LIZJ);
        }
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onFailed(Uri uri, View view, Throwable th) {
        System.currentTimeMillis();
        C1004110c7y c1004110c7y = this.LIZIZ;
        if (c1004110c7y != null) {
            C2401111IsM.LIZIZ.LLLLLILLIL().LJI(false, c1004110c7y, this.LIZJ);
        }
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
        System.currentTimeMillis();
        C1004110c7y c1004110c7y = this.LIZIZ;
        if (c1004110c7y != null) {
            C2401111IsM.LIZIZ.LLLLLILLIL().LJI(true, c1004110c7y, this.LIZJ);
        }
    }
}
