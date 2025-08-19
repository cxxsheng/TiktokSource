package X;

import com.bytedance.android.livesdkapi.depend.model.Sticker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oVt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1480220oVt implements InterfaceC1480270oVy {
    public final Sticker LIZ;

    @Override // X.InterfaceC1480270oVy
    public final String LIZ() {
        return this.LIZ.getStickerPanel();
    }

    public final String LIZIZ() {
        return this.LIZ.getUnzipPath();
    }

    @Override // X.InterfaceC1480270oVy
    public final long getId() {
        return this.LIZ.getId();
    }

    public C1480220oVt(Sticker delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LIZ = delegate;
    }
}
