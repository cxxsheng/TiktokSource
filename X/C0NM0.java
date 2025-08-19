package X;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NM0, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NM0 extends C0NL6<C0NM1> {
    public final AnonymousClass0407 r;

    @Override // X.C0NL6
    public final boolean o2() {
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NM0(AnonymousClass0407 bannerView) {
        super(bannerView);
        Intrinsics.checkNotNullParameter(bannerView, "bannerView");
        this.r = bannerView;
    }

    @Override // X.C0NL6
    public final Rect m2(int i) {
        return new Rect(0, C596250NKa.LIZ(16), 0, C596250NKa.LIZ(12));
    }

    @Override // X.C0NL6
    public final void l2(C0NPE c0npe) {
        int paddingTop;
        int paddingBottom;
        C0NM1 vo = (C0NM1) c0npe;
        Intrinsics.checkNotNullParameter(vo, "vo");
        this.r.getTextView().setText(vo.j);
        Integer num = vo.k;
        if (num != null) {
            paddingTop = C357840Dtj.LIZIZ(num);
        } else {
            paddingTop = this.r.getPaddingTop();
        }
        Integer num2 = vo.l;
        if (num2 != null) {
            paddingBottom = C357840Dtj.LIZIZ(num2);
        } else {
            paddingBottom = this.r.getPaddingBottom();
        }
        AnonymousClass0407 anonymousClass0407 = this.r;
        anonymousClass0407.setPadding(anonymousClass0407.getPaddingLeft(), paddingTop, this.r.getPaddingRight(), paddingBottom);
    }
}
