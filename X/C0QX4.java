package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.port.ViewZoomUtils;

/* renamed from: X.0QX4, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QX4 implements View.OnLayoutChangeListener {
    public final /* synthetic */ ViewGroup a;
    public final /* synthetic */ boolean b;

    public C0QX4(ViewGroup viewGroup, boolean z) {
        this.a = viewGroup;
        this.b = z;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ViewZoomUtils.LIZIZ(ViewZoomUtils.LIZ, this.a, ((Number) ViewZoomUtils.LIZJ.getValue()).floatValue(), ((Number) ViewZoomUtils.LIZIZ.getValue()).floatValue(), true, this.b, false, 32);
    }
}
