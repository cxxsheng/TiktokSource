package X;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.cardview.widget.CardView;

/* renamed from: X.0X1e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C846150X1e implements InterfaceC846180X1h {
    public Drawable LIZ;
    public final /* synthetic */ CardView LIZIZ;

    public C846150X1e(CardView cardView) {
        this.LIZIZ = cardView;
    }

    public final void LIZ(int i, int i2, int i3, int i4) {
        this.LIZIZ.mShadowBounds.set(i, i2, i3, i4);
        CardView cardView = this.LIZIZ;
        Rect rect = cardView.mContentPadding;
        super/*android.widget.FrameLayout*/.setPadding(i + rect.left, i2 + rect.top, i3 + rect.right, i4 + rect.bottom);
    }
}
