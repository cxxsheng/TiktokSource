package X;

import com.bytedance.lighten.loader.SmartImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ge8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1177810ge8 extends C1177670gdu {
    public float LJII;

    @Override // X.C1177600gdn
    public final float LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.C1177600gdn, X.InterfaceC1177850geC
    public final void setOffset(float f) {
        super.setOffset(this.LJII + f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1177810ge8(SmartImageView targetView) {
        super(targetView);
        Intrinsics.checkNotNullParameter(targetView, "targetView");
    }
}
