package X;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PpB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C660780PpB extends AbstractC660370PoW<C661110Ppi> {
    public Bitmap b;

    @Override // X.InterfaceC661080Ppf
    public final void LIZ(C660360PoV context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C660780PpB(C661110Ppi config) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.InterfaceC661080Ppf
    public final void LIZIZ(C661070Ppe subLayerCanvas, long j) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(subLayerCanvas, "subLayerCanvas");
        if (j <= 300 && (bitmap = this.b) != null) {
            subLayerCanvas.LIZ.LIZIZ(0, 0, bitmap);
        }
    }
}
