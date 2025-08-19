package X;

import android.graphics.Bitmap;
import androidx.core.util.Consumer;

/* renamed from: X.0m9z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1389760m9z implements Consumer<Bitmap> {
    public final /* synthetic */ InterfaceC1389740m9x LIZ;

    public C1389760m9z(InterfaceC1389740m9x interfaceC1389740m9x) {
        this.LIZ = interfaceC1389740m9x;
    }

    @Override // androidx.core.util.Consumer
    public final void accept(Bitmap bitmap) {
        final Bitmap bitmap2 = bitmap;
        C1389750m9y.LIZIZ(new Consumer<Bitmap>() { // from class: X.0mA0
            @Override // androidx.core.util.Consumer
            public final void accept(Bitmap bitmap3) {
                C1389750m9y.LIZ(bitmap2, bitmap3, this.LIZIZ.LIZ);
            }
        });
    }
}
